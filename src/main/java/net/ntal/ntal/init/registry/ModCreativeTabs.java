package net.ntal.ntal.init.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.NtalMod;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NtalMod.MODID);

    // ===== 缓存所有物品列表 =====
    private static List<Item> allItemsCache = null;
    private static List<Item> normalItemsCache = null;
    private static List<Item> blockItemsCache = null;
    private static boolean cacheInitialized = false;

    // ===== 主创造模式标签页 =====
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> NTAL_TAB =
            CREATIVE_TABS.register("ntal_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("creativetab.ntal.ntal_tab"))
                            .icon(() -> {
                                // 使用第一个物品作为图标
                                List<Item> items = getAllItems();
                                return items.isEmpty() ?
                                        new ItemStack(net.minecraft.world.item.Items.STONE) :
                                        new ItemStack(items.get(0));
                            })
                            .displayItems((parameters, output) -> {
                                // 自动添加所有物品
                                for (Item item : getAllItems()) {
                                    output.accept(item);
                                }
                            })
                            .build()
            );

    // ===== 物品标签页（只含普通物品） =====
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> NTAL_ITEMS_TAB =
            CREATIVE_TABS.register("ntal_items_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("creativetab.ntal.items_tab"))
                            .icon(() -> {
                                List<Item> items = getNormalItems();
                                return items.isEmpty() ?
                                        new ItemStack(net.minecraft.world.item.Items.STONE) :
                                        new ItemStack(items.get(0));
                            })
                            .displayItems((parameters, output) -> {
                                for (Item item : getNormalItems()) {
                                    output.accept(item);
                                }
                            })
                            .build()
            );

    // ===== 方块标签页（只含方块物品） =====
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> NTAL_BLOCKS_TAB =
            CREATIVE_TABS.register("ntal_blocks_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("creativetab.ntal.blocks_tab"))
                            .icon(() -> {
                                List<Item> items = getBlockItems();
                                return items.isEmpty() ?
                                        new ItemStack(net.minecraft.world.item.Items.STONE) :
                                        new ItemStack(items.get(0));
                            })
                            .displayItems((parameters, output) -> {
                                for (Item item : getBlockItems()) {
                                    output.accept(item);
                                }
                            })
                            .build()
            );

    // ===== 初始化缓存 =====
    private static void initCache() {
        if (cacheInitialized) return;

        allItemsCache = new ArrayList<>();
        normalItemsCache = new ArrayList<>();
        blockItemsCache = new ArrayList<>();

        // 收集 ModItems 中的物品
        ModItems.ITEMS.getEntries().forEach(holder -> {
            Item item = holder.get();
            if (item != null && shouldShowInCreative(item)) {
                allItemsCache.add(item);
                normalItemsCache.add(item);
            }
        });

        // 收集 ModBlockItems 中的方块物品
        ModBlockItems.BLOCK_ITEMS.getEntries().forEach(holder -> {
            Item item = holder.get();
            if (item != null && shouldShowInCreative(item)) {
                allItemsCache.add(item);
                blockItemsCache.add(item);
            }
        });

        cacheInitialized = true;
    }

    private static boolean shouldShowInCreative(Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        if (id == null || !NtalMod.MODID.equals(id.getNamespace())) {
            return true;
        }
        return !id.getPath().equals("small_stemnquartz_bud")
                && !id.getPath().equals("large_stemnquartz_bud");
    }

    // ===== 获取所有物品 =====
    private static List<Item> getAllItems() {
        initCache();
        return allItemsCache;
    }

    // ===== 获取普通物品 =====
    private static List<Item> getNormalItems() {
        initCache();
        return normalItemsCache;
    }

    // ===== 获取方块物品 =====
    private static List<Item> getBlockItems() {
        initCache();
        return blockItemsCache;
    }

    // ===== 重新加载缓存（如果需要动态更新） =====
    public static void refreshCache() {
        cacheInitialized = false;
        initCache();
    }
}
