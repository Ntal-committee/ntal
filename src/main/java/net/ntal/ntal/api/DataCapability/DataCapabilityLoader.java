package net.ntal.ntal.api.DataCapability;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.api.DataCapability.effect.ApplyMobEffectToSelfEffect;
import net.ntal.ntal.api.DataCapability.effect.ApplyMobEffectToTargetEffect;
import net.ntal.ntal.api.DataCapability.effect.DamageTargetEffect;
import net.ntal.ntal.api.DataCapability.effect.ExtraDamageToUndeadEffect;
import net.ntal.ntal.api.DataCapability.effect.IgniteTargetEffect;
import net.ntal.ntal.api.DataCapability.effect.KnockbackTargetEffect;
import net.ntal.ntal.api.DataCapability.effect.RepairOnBlockBreakEffect;
import net.ntal.ntal.api.DataCapability.effect.RepairOnHitEntityEffect;
import net.ntal.ntal.api.DataCapability.effect.RepairOnKillEntityEffect;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@EventBusSubscriber(modid = NtalMod.MODID)
public class DataCapabilityLoader extends SimplePreparableReloadListener<Map<Identifier, JsonElement>> {

    private static final Gson GSON = new Gson();
    private static final DataCapabilityLoader INSTANCE = new DataCapabilityLoader();

    private boolean gameplayLoaded = false;

    @SubscribeEvent
    public static void onAddServerReloadListeners(AddServerReloadListenersEvent event) {
        event.addListener(
                Identifier.fromNamespaceAndPath(NtalMod.MODID, "datacapability"),
                INSTANCE
        );
    }

    @Override
    protected Map<Identifier, JsonElement> prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
        Map<Identifier, JsonElement> dataMap = new HashMap<>();
        FileToIdConverter converter = FileToIdConverter.json("datacapability");

        for (Map.Entry<Identifier, Resource> entry : converter.listMatchingResources(resourceManager).entrySet()) {
            Identifier id = converter.fileToId(entry.getKey());
            try (Reader reader = entry.getValue().openAsReader()) {
                JsonElement json = GsonHelper.fromJson(GSON, reader, JsonElement.class);
                JsonElement previous = dataMap.put(id, json);
                if (previous != null) {
                    throw new IllegalStateException("Duplicate DataCapability: " + id);
                }
            } catch (Exception exception) {
                NtalMod.LOGGER.error("Failed to load DataCapability {}", id, exception);
            }
        }

        return dataMap;
    }

    @Override
    protected void apply(Map<Identifier, JsonElement> dataMap, ResourceManager resourceManager,
                         ProfilerFiller profiler) {
        if (!gameplayLoaded) {
            List<DataCapability> capabilities = new ArrayList<>();
            for (Map.Entry<Identifier, JsonElement> entry : dataMap.entrySet()) {
                capabilities.add(parseCapability(entry.getKey(), entry.getValue().getAsJsonObject()));
            }
            DataCapabilityRegistry.setAll(capabilities);
            gameplayLoaded = true;
            NtalMod.LOGGER.info("Loaded {} DataCapabilities", capabilities.size());
        } else {
            for (Map.Entry<Identifier, JsonElement> entry : dataMap.entrySet()) {
                JsonObject json = entry.getValue().getAsJsonObject();
                DataCapabilityRegistry.updateDisplay(entry.getKey(), parseDisplay(json));
            }
            NtalMod.LOGGER.info("Reloaded DataCapability tooltips");
        }
    }

    private static DataCapability parseCapability(Identifier id, JsonObject json) {
        List<DataCapability.ItemMatcher> matchers = new ArrayList<>();
        for (JsonElement element : json.getAsJsonArray("supported_items")) {
            String value = element.getAsString();
            if (value.startsWith("#")) {
                matchers.add(new DataCapability.ItemTagMatcher(
                        TagKey.create(Registries.ITEM, Identifier.parse(value.substring(1)))
                ));
            } else {
                matchers.add(new DataCapability.ItemIdMatcher(Identifier.parse(value)));
            }
        }

        DataCapabilityDisplay display = parseDisplay(json);
        List<DataCapabilityEffect> defaults = parseEffects(json.getAsJsonObject("defaults"));

        Map<Identifier, List<DataCapabilityEffect>> entries = new LinkedHashMap<>();
        Map<Identifier, DataCapabilityDisplay> entryDisplays = new LinkedHashMap<>();
        if (json.has("entries")) {
            JsonObject entriesJson = json.getAsJsonObject("entries");
            for (Map.Entry<String, JsonElement> entry : entriesJson.entrySet()) {
                JsonObject entryJson = entry.getValue().getAsJsonObject();
                entries.put(Identifier.parse(entry.getKey()), parseEffects(entryJson));
                if (entryJson.has("display")) {
                    entryDisplays.put(Identifier.parse(entry.getKey()), parseDisplay(entryJson));
                }
            }
        }

        return new DataCapability(id, matchers, display, defaults, entries, entryDisplays);
    }

    private static DataCapabilityDisplay parseDisplay(JsonObject json) {
        JsonObject display = json.getAsJsonObject("display");
        String nameKey = display.get("name_key").getAsString();
        ChatFormatting nameColor = parseColor(display, "color", ChatFormatting.BLUE);

        List<ChatFormatting> legacyColors = new ArrayList<>();
        if (display.has("description_colors")) {
            for (JsonElement element : display.getAsJsonArray("description_colors")) {
                legacyColors.add(parseColorName(element.getAsString(), ChatFormatting.AQUA));
            }
        }

        List<DataCapabilityDisplay.Description> descriptions = new ArrayList<>();
        JsonElement descriptionKeys = display.getAsJsonArray("description_keys");
        int index = 0;
        for (JsonElement element : descriptionKeys.getAsJsonArray()) {
            if (element.isJsonObject()) {
                JsonObject description = element.getAsJsonObject();
                descriptions.add(new DataCapabilityDisplay.Description(
                        description.get("key").getAsString(),
                        parseColor(description, "color", ChatFormatting.AQUA),
                        description.has("args")
                                ? parseArgs(description.getAsJsonArray("args"))
                                : List.of()
                ));
            } else {
                ChatFormatting color = index < legacyColors.size()
                        ? legacyColors.get(index)
                        : ChatFormatting.AQUA;
                descriptions.add(new DataCapabilityDisplay.Description(
                        element.getAsString(),
                        color,
                        List.of()
                ));
            }
            index++;
        }

        return new DataCapabilityDisplay(nameKey, nameColor, descriptions);
    }

    private static List<DataCapabilityEffect> parseEffects(JsonObject container) {
        List<DataCapabilityEffect> effects = new ArrayList<>();
        for (JsonElement element : container.getAsJsonArray("effects")) {
            effects.add(parseEffect(element.getAsJsonObject()));
        }
        return effects;
    }

    private static DataCapabilityEffect parseEffect(JsonObject obj) {
        String type = obj.get("type").getAsString();
        String trigger = obj.has("trigger") ? obj.get("trigger").getAsString() : "attack";

        return switch (type) {
            case "apply_mob_effect_to_target" -> configured(
                    new ApplyMobEffectToTargetEffect(
                            trigger,
                            obj.get("effect").getAsString(),
                            parseRange(obj.get("duration")),
                            parseRange(obj.get("amplifier")),
                            parseEntityFilter(obj)
                    ),
                    obj
            );
            case "apply_mob_effect_to_self" -> configured(
                    new ApplyMobEffectToSelfEffect(
                            trigger,
                            obj.get("effect").getAsString(),
                            parseRange(obj.get("duration")),
                            parseRange(obj.get("amplifier")),
                            parseEntityFilter(obj)
                    ),
                    obj
            );
            case "damage_target" -> configured(
                    new DamageTargetEffect(
                            trigger,
                            obj.get("damage_type").getAsString(),
                            parseRange(obj.get("amount"))
                    ),
                    obj
            );
            case "knockback_target" -> configured(
                    new KnockbackTargetEffect(
                            trigger,
                            obj.get("strength").getAsFloat()
                    ),
                    obj
            );
            case "ignite_target" -> configured(
                    new IgniteTargetEffect(
                            trigger,
                            parseRange(obj.get("seconds"))
                    ),
                    obj
            );
            case "repair_on_block_break" -> configured(
                    new RepairOnBlockBreakEffect(
                            trigger,
                            parseBlockFilter(obj),
                            obj.get("amount").getAsInt()
                    ),
                    obj
            );
            case "repair_on_hit_entity" -> configured(
                    new RepairOnHitEntityEffect(
                            trigger,
                            parseEntityFilter(obj),
                            obj.get("amount").getAsInt()
                    ),
                    obj
            );
            case "repair_on_kill_entity" -> configured(
                    new RepairOnKillEntityEffect(
                            trigger,
                            parseEntityFilter(obj),
                            obj.get("amount").getAsInt()
                    ),
                    obj
            );
            case "extra_damage_to_undead" -> configured(
                    new ExtraDamageToUndeadEffect(
                            trigger,
                            obj.get("amount").getAsFloat()
                    ),
                    obj
            );
            default -> throw new IllegalArgumentException("Unknown DataCapability effect type: " + type);
        };
    }

    private static DataCapabilityEffect configured(DataCapabilityEffect effect, JsonObject obj) {
        return new ConfiguredDataCapabilityEffect(effect, parseTooltipConfig(obj));
    }

    private static DataCapabilityEffect.EffectTooltipConfig parseTooltipConfig(JsonObject obj) {
        if (!obj.has("tooltip")) {
            return DataCapabilityEffect.EffectTooltipConfig.DEFAULT;
        }

        JsonObject tooltip = obj.getAsJsonObject("tooltip");
        boolean enabled = !tooltip.has("enabled") || tooltip.get("enabled").getAsBoolean();
        String key = tooltip.has("key") ? tooltip.get("key").getAsString() : "";
        ChatFormatting color = parseColor(tooltip, "color", ChatFormatting.GRAY);
        return new DataCapabilityEffect.EffectTooltipConfig(enabled, key, color);
    }

    private static List<Object> parseArgs(JsonArray array) {
        List<Object> args = new ArrayList<>();
        for (JsonElement element : array) {
            if (element.isJsonPrimitive()) {
                JsonPrimitive primitive = element.getAsJsonPrimitive();
                if (primitive.isNumber()) {
                    args.add(primitive.getAsNumber());
                } else if (primitive.isBoolean()) {
                    args.add(primitive.getAsBoolean());
                } else {
                    args.add(primitive.getAsString());
                }
            } else {
                args.add(element.toString());
            }
        }
        return args;
    }

    private static DataCapabilityEffect.ValueRange parseRange(JsonElement element) {
        if (element.isJsonPrimitive()) {
            float value = element.getAsFloat();
            return new DataCapabilityEffect.ValueRange(value, value);
        }
        JsonObject object = element.getAsJsonObject();
        return new DataCapabilityEffect.ValueRange(
                object.get("min").getAsFloat(),
                object.get("max").getAsFloat()
        );
    }

    private static DataCapabilityEffect.EntityFilter parseEntityFilter(JsonObject obj) {
        if (!obj.has("target_entity_filter") && !obj.has("entity_filter")) {
            return new DataCapabilityEffect.EntityFilter(null, null);
        }
        JsonObject filter = obj.has("target_entity_filter")
                ? obj.getAsJsonObject("target_entity_filter")
                : obj.getAsJsonObject("entity_filter");
        return new DataCapabilityEffect.EntityFilter(
                filter.has("id") ? filter.get("id").getAsString() : null,
                filter.has("type") ? filter.get("type").getAsString() : null
        );
    }

    private static DataCapabilityEffect.BlockFilter parseBlockFilter(JsonObject obj) {
        if (!obj.has("block_filter")) {
            return new DataCapabilityEffect.BlockFilter(null, null);
        }
        JsonObject filter = obj.getAsJsonObject("block_filter");
        return new DataCapabilityEffect.BlockFilter(
                filter.has("id") ? filter.get("id").getAsString() : null,
                filter.has("type") ? filter.get("type").getAsString() : null
        );
    }

    private static ChatFormatting parseColor(JsonObject obj, String field, ChatFormatting fallback) {
        if (!obj.has(field)) {
            return fallback;
        }
        return parseColorName(obj.get(field).getAsString(), fallback);
    }

    private static ChatFormatting parseColorName(String name, ChatFormatting fallback) {
        ChatFormatting color = ChatFormatting.getByName(name);
        return color != null ? color : fallback;
    }
}
