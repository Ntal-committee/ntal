package net.ntal.ntal.init.registry;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.minecraft.world.item.equipment.ArmorType;
import net.ntal.ntal.common.item.armor.BloodSilverArmorItem;
import net.ntal.ntal.common.item.armor.ToughnessArmorItem;
import net.ntal.ntal.common.item.SkateboardItem;
import net.ntal.ntal.common.item.tools.bloodsilver.*;
import net.ntal.ntal.common.item.tools.toughness.*;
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
    public static final DeferredItem<Item> BLOOD_SILVER_WHIP = ITEMS.registerItem("blood_silver_whip", BloodSilverWhipItem::new);

    public static final DeferredItem<Item> BLOOD_SILVER_HELMET = ITEMS.registerItem("blood_silver_helmet", props -> new BloodSilverArmorItem(props, ArmorType.HELMET));
    public static final DeferredItem<Item> BLOOD_SILVER_CHESTPLATE = ITEMS.registerItem("blood_silver_chestplate", props -> new BloodSilverArmorItem(props, ArmorType.CHESTPLATE));
    public static final DeferredItem<Item> BLOOD_SILVER_LEGGINGS = ITEMS.registerItem("blood_silver_leggings", props -> new BloodSilverArmorItem(props, ArmorType.LEGGINGS));
    public static final DeferredItem<Item> BLOOD_SILVER_BOOTS = ITEMS.registerItem("blood_silver_boots", props -> new BloodSilverArmorItem(props, ArmorType.BOOTS));

    public static final DeferredItem<Item> TOUGHNESS_HELMET = ITEMS.registerItem("toughness_helmet", props -> new ToughnessArmorItem(props, ArmorType.HELMET));
    public static final DeferredItem<Item> TOUGHNESS_CHESTPLATE = ITEMS.registerItem("toughness_chestplate", props -> new ToughnessArmorItem(props, ArmorType.CHESTPLATE));
    public static final DeferredItem<Item> TOUGHNESS_LEGGINGS = ITEMS.registerItem("toughness_leggings", props -> new ToughnessArmorItem(props, ArmorType.LEGGINGS));
    public static final DeferredItem<Item> TOUGHNESS_BOOTS = ITEMS.registerItem("toughness_boots", props -> new ToughnessArmorItem(props, ArmorType.BOOTS));

    public static final DeferredItem<Item> VOID_NETTLE_LEAF = ITEMS.registerSimpleItem("void_nettle_leaf");
    public static final DeferredItem<Item> VOID_CANVAS = ITEMS.registerSimpleItem("void_canvas");
    public static final DeferredItem<Item> ENDER_FLOATING_SKATEBOARD =
            ITEMS.registerItem("ender_floating_skateboard", props -> new SkateboardItem(props.stacksTo(1)));
    public static final DeferredItem<Item> STEMQUARTZ = ITEMS.registerSimpleItem("stemnquartz");
    public static final DeferredItem<Item> NITRE = ITEMS.registerSimpleItem("nitre");
}
