package net.ntal.ntal.init.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.minecraft.world.item.equipment.ArmorType;
import net.ntal.ntal.common.item.armor.BloodSilverArmorItem;
import net.ntal.ntal.common.item.armor.ToughnessArmorItem;
import net.ntal.ntal.common.item.SkateboardItem;
import net.ntal.ntal.common.item.tools.bloodsilver.*;
import net.ntal.ntal.common.item.tools.grimylead.GrimyLeadToolMaterial;
import net.ntal.ntal.common.item.tools.special.NitreBlastHammerItem;
import net.ntal.ntal.common.item.tools.special.StemnquartzSpearItem;
import net.ntal.ntal.common.item.tools.toughness.*;
import net.ntal.ntal.common.item.tools.vanilla.VanillaWhips;
import net.ntal.ntal.init.properties.NtalProperties;

import java.util.List;

public class ModItems {

    // 物品注册器
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(NtalMod.MODID);
    public static final DeferredItem<Item> BLOOD_SILVER_SWORD = ITEMS.registerItem("blood_silver_sword", BloodSilverSwordItem::new);
    public static final DeferredItem<Item> BLOOD_SILVER_PICKAXE = ITEMS.registerItem("blood_silver_pickaxe", BloodSilverPickaxeItem::new);
    public static final DeferredItem<Item> BLOOD_SILVER_AXE = ITEMS.registerItem("blood_silver_axe", BloodSilverAxeItem::new);
    public static final DeferredItem<Item> BLOOD_SILVER_SHOVEL = ITEMS.registerItem("blood_silver_shovel", BloodSilverShovelItem::new);
    public static final DeferredItem<Item> BLOOD_SILVER_HOE = ITEMS.registerItem("blood_silver_hoe", BloodSilverHoeItem::new);
    public static final DeferredItem<Item> BLOOD_SILVER_SPEAR = ITEMS.registerItem("blood_silver_spear", BloodSilverSpearItem::new);
    public static final DeferredItem<Item> BLOOD_SILVER_WHIP =
            ITEMS.registerItem("blood_silver_whip", BloodSilverWhipItem::new, () -> new NtalProperties().whip(1.5F));

    public static final DeferredItem<Item> BLOOD_SILVER_HELMET = ITEMS.registerItem("blood_silver_helmet", props -> new BloodSilverArmorItem(props, ArmorType.HELMET));
    public static final DeferredItem<Item> BLOOD_SILVER_CHESTPLATE = ITEMS.registerItem("blood_silver_chestplate", props -> new BloodSilverArmorItem(props, ArmorType.CHESTPLATE));
    public static final DeferredItem<Item> BLOOD_SILVER_LEGGINGS = ITEMS.registerItem("blood_silver_leggings", props -> new BloodSilverArmorItem(props, ArmorType.LEGGINGS));
    public static final DeferredItem<Item> BLOOD_SILVER_BOOTS = ITEMS.registerItem("blood_silver_boots", props -> new BloodSilverArmorItem(props, ArmorType.BOOTS));

    public static final DeferredItem<Item> TOUGHNESS_HELMET = ITEMS.registerItem("toughness_helmet", props -> new ToughnessArmorItem(props, ArmorType.HELMET));
    public static final DeferredItem<Item> TOUGHNESS_CHESTPLATE = ITEMS.registerItem("toughness_chestplate", props -> new ToughnessArmorItem(props, ArmorType.CHESTPLATE));
    public static final DeferredItem<Item> TOUGHNESS_LEGGINGS = ITEMS.registerItem("toughness_leggings", props -> new ToughnessArmorItem(props, ArmorType.LEGGINGS));
    public static final DeferredItem<Item> TOUGHNESS_BOOTS = ITEMS.registerItem("toughness_boots", props -> new ToughnessArmorItem(props, ArmorType.BOOTS));
    public static final DeferredItem<Item> LEATHER_WHIP =
            ITEMS.registerItem("leather_whip", VanillaWhips.LeatherWhipItem::new, () -> new NtalProperties().whip(0.8F));
    public static final DeferredItem<Item> STONE_WHIP =
            ITEMS.registerItem("stone_whip", VanillaWhips.StoneWhipItem::new, () -> new NtalProperties().whip(1.0F));
    public static final DeferredItem<Item> IRON_WHIP =
            ITEMS.registerItem("iron_whip", VanillaWhips.IronWhipItem::new, () -> new NtalProperties().whip(1.25F));
    public static final DeferredItem<Item> GOLDEN_WHIP =
            ITEMS.registerItem("golden_whip", VanillaWhips.GoldenWhipItem::new, () -> new NtalProperties().whip(1.0F));
    public static final DeferredItem<Item> DIAMOND_WHIP =
            ITEMS.registerItem("diamond_whip", VanillaWhips.DiamondWhipItem::new, () -> new NtalProperties().whip(1.5F));
    public static final DeferredItem<Item> NETHERITE_WHIP =
            ITEMS.registerItem("netherite_whip", VanillaWhips.NetheriteWhipItem::new, () -> new NtalProperties().whip(1.8F));

    public static final DeferredItem<Item> VOID_NETTLE_LEAF = ITEMS.registerSimpleItem("void_nettle_leaf");
    public static final DeferredItem<Item> VOID_CANVAS = ITEMS.registerSimpleItem("void_canvas");
    public static final DeferredItem<Item> ENDER_FLOATING_SKATEBOARD =
            ITEMS.registerItem("ender_floating_skateboard", props -> new SkateboardItem(props.stacksTo(1)));
    public static final DeferredItem<Item> STEMQUARTZ = ITEMS.registerSimpleItem("stemnquartz");
    public static final DeferredItem<Item> STEMQUARTZ_SPEAR =
            ITEMS.registerItem("stemnquartz_spear", StemnquartzSpearItem::new, () -> new NtalProperties());
    public static final DeferredItem<Item> NITRE = ITEMS.registerSimpleItem("nitre");
    public static final DeferredItem<Item> CYAN_GUNPOWDER = ITEMS.registerSimpleItem("cyan_gunpowder");
    public static final DeferredItem<Item> CHLORINE_GEL_BOTTLE = ITEMS.registerSimpleItem("chlorine_gel_bottle");
    public static final DeferredItem<Item> CRAB_MEAT =
            ITEMS.registerItem("crab_meat", props -> new Item(props.food(
                    new FoodProperties(3, 0.6F, false)
            )));
    public static final DeferredItem<Item> COOKED_CRAB_MEAT =
            ITEMS.registerItem("cooked_crab_meat", props -> new Item(props.food(
                    new FoodProperties(6, 1.1667F, false)
            )));
    public static final DeferredItem<Item> THORNY_ORANGE =
            ITEMS.registerItem("thorny_orange", props -> new Item(props.food(
                    new FoodProperties(3, 1.0F, true)
            )));
    public static final DeferredItem<Item> CRAB_CEVICHE =
            ITEMS.registerItem("crab_ceviche", props -> new Item(props.food(
                    new FoodProperties(9, 1.3333F, false),
                    Consumable.builder()
                            .animation(ItemUseAnimation.EAT)
                            .onConsume(new ApplyStatusEffectsConsumeEffect(
                                    List.of(
                                            new MobEffectInstance(MobEffects.WATER_BREATHING, 6000),
                                            new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 6000)
                                    )
                            ))
                            .build()
            )));
    public static final DeferredItem<Item> ANCIENT_BEAST_STEAK =
            ITEMS.registerItem("ancient_beast_steak", props -> new Item(props.food(
                    new FoodProperties(4, 3.0F, false)
            )));
    public static final DeferredItem<Item> COOKED_ANCIENT_BEAST_STEAK =
            ITEMS.registerItem("cooked_ancient_beast_steak", props -> new Item(props.food(
                    new FoodProperties(12, 15.0F, false),
                    Consumable.builder()
                            .animation(ItemUseAnimation.EAT)
                            .onConsume(new ApplyStatusEffectsConsumeEffect(
                                    List.of(
                                            new MobEffectInstance(MobEffects.HEALTH_BOOST, 1800, 1)
                                    )
                            ))
                            .build()
            )));
    public static final DeferredItem<Item> NITRE_BLAST_HAMMER =
            ITEMS.registerItem("nitre_blast_hammer", NitreBlastHammerItem::new, () -> new NtalProperties());

    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.registerSimpleItem("silver_ingot");
    public static final DeferredItem<Item> BLOOD_SILVER_INGOT = ITEMS.registerSimpleItem("blood_silver_ingot");
    public static final DeferredItem<Item> BLOOD_SILVER_NUGGET = ITEMS.registerSimpleItem("blood_silver_nugget");
    public static final DeferredItem<Item> RAW_BLOOD_SLIVER = ITEMS.registerSimpleItem("raw_blood_sliver");
    public static final DeferredItem<Item> ACTIVE_RAW_BLOOD_SLIVER = ITEMS.registerSimpleItem("active_raw_blood_sliver");
    public static final DeferredItem<Item> TOUGHNESS_INGOT = ITEMS.registerSimpleItem("toughness_ingot");
    public static final DeferredItem<Item> TOUGHNESS_SAND = ITEMS.registerSimpleItem("toughness_sand");
    public static final DeferredItem<Item> SLAG = ITEMS.registerSimpleItem("slag");
    public static final DeferredItem<Item> PHANTOM_RIB = ITEMS.registerSimpleItem("phantom_rib");
    public static final DeferredItem<Item> RAW_GRIMY_LEAD = ITEMS.registerSimpleItem("raw_grimy_lead");
    public static final DeferredItem<Item> GRIMY_LEAD_INGOT = ITEMS.registerSimpleItem("grimy_lead_ingot");
    public static final DeferredItem<Item> GRIMY_LEAD_SWORD = ITEMS.registerItem("grimy_lead_sword",
            props -> new Item(props.sword(GrimyLeadToolMaterial.INSTANCE, 3.0F, -2.4F)));
    public static final DeferredItem<Item> GRIMY_LEAD_PICKAXE = ITEMS.registerItem("grimy_lead_pickaxe",
            props -> new Item(props.pickaxe(GrimyLeadToolMaterial.INSTANCE, 1.0F, -2.8F)));
    public static final DeferredItem<Item> GRIMY_LEAD_AXE = ITEMS.registerItem("grimy_lead_axe",
            props -> new AxeItem(GrimyLeadToolMaterial.INSTANCE, 6.0F, -3.1F, props));
    public static final DeferredItem<Item> GRIMY_LEAD_SHOVEL = ITEMS.registerItem("grimy_lead_shovel",
            props -> new ShovelItem(GrimyLeadToolMaterial.INSTANCE, 1.5F, -3.0F, props));
    public static final DeferredItem<Item> GRIMY_LEAD_HOE = ITEMS.registerItem("grimy_lead_hoe",
            props -> new HoeItem(GrimyLeadToolMaterial.INSTANCE, -2.0F, -1.0F, props));
    public static final DeferredItem<Item> BLOOD_SILVER_UPGRADE_SMITHING_TEMPLATE =
            ITEMS.registerItem(
                    "blood_silver_upgrade_smithing_template",
                    props -> smithingTemplate(
                            props,
                            "item.ntal.blood_silver_upgrade_smithing_template.applies_to",
                            "item.ntal.blood_silver_upgrade_smithing_template.ingredients",
                            "item.ntal.blood_silver_upgrade_smithing_template.base_slot_description",
                            "item.ntal.blood_silver_upgrade_smithing_template.additions_slot_description",
                            bloodSilverTemplateIcons()
                    )
            );
    public static final DeferredItem<Item> TOUGHNESS_UPGRADE_SMITHING_TEMPLATE =
            ITEMS.registerItem(
                    "toughness_upgrade_smithing_template",
                    props -> smithingTemplate(
                            props,
                            "item.ntal.toughness_upgrade_smithing_template.applies_to",
                            "item.ntal.toughness_upgrade_smithing_template.ingredients",
                            "item.ntal.toughness_upgrade_smithing_template.base_slot_description",
                            "item.ntal.toughness_upgrade_smithing_template.additions_slot_description",
                            toughnessTemplateIcons()
                    )
            );
    public static final DeferredItem<Item> BLOOD_BOTTLE = ITEMS.registerSimpleItem("blood_bottle");

    private static SmithingTemplateItem smithingTemplate(
            Item.Properties properties,
            String appliesToKey,
            String ingredientsKey,
            String baseSlotKey,
            String additionSlotKey,
            List<Identifier> baseSlotIcons
    ) {
        return new SmithingTemplateItem(
                Component.translatable(appliesToKey),
                Component.translatable(ingredientsKey),
                Component.translatable(baseSlotKey),
                Component.translatable(additionSlotKey),
                baseSlotIcons,
                List.of(slotIcon("container/slot/ingot")),
                properties
        );
    }

    private static List<Identifier> bloodSilverTemplateIcons() {
        return List.of(
                slotIcon("container/slot/helmet"),
                slotIcon("container/slot/sword"),
                slotIcon("container/slot/chestplate"),
                slotIcon("container/slot/pickaxe"),
                slotIcon("container/slot/leggings"),
                slotIcon("container/slot/axe"),
                slotIcon("container/slot/boots"),
                slotIcon("container/slot/hoe"),
                slotIcon("container/slot/shovel"),
                slotIcon("container/slot/spear")
        );
    }

    private static List<Identifier> toughnessTemplateIcons() {
        return List.of(
                slotIcon("container/slot/helmet"),
                slotIcon("container/slot/chestplate"),
                slotIcon("container/slot/leggings"),
                slotIcon("container/slot/boots")
        );
    }

    private static Identifier slotIcon(String path) {
        return Identifier.fromNamespaceAndPath("minecraft", path);
    }
}
