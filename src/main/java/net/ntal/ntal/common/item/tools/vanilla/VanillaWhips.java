package net.ntal.ntal.common.item.tools.vanilla;

import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Weapon;
import net.ntal.ntal.common.item.tools.WhipItem;
import net.ntal.ntal.init.properties.WhipProperties;

import java.util.List;

public class VanillaWhips {

    private VanillaWhips() {
    }

    private static final ToolMaterial LEATHER = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            59,
            2.0F,
            0.0F,
            15,
            ItemTags.REPAIRS_LEATHER_ARMOR
    );

    private static class VanillaWhipItem extends WhipItem {

        private VanillaWhipItem(Item.Properties properties, ToolMaterial material, float coefficient) {
            super(properties
                            .durability(material.durability())
                            .repairable(material.repairItems())
                            .enchantable(material.enchantmentValue())
                            .component(DataComponents.WEAPON, new Weapon(2, 0.0F))
                            .component(DataComponents.TOOL, new Tool(List.of(), 1.0F, 2, false))
                            .attributes(ItemAttributeModifiers.builder()
                                    .add(Attributes.ATTACK_DAMAGE,
                                            new AttributeModifier(
                                                    Item.BASE_ATTACK_DAMAGE_ID,
                                                    1.0F + material.attackDamageBonus(),
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.MAINHAND)
                                    .add(Attributes.ATTACK_SPEED,
                                            new AttributeModifier(
                                                    Item.BASE_ATTACK_SPEED_ID,
                                                    -2.8F,
                                                    AttributeModifier.Operation.ADD_VALUE
                                            ),
                                            EquipmentSlotGroup.MAINHAND)
                                    .build()),
                    new WhipProperties(coefficient));
        }
    }

    public static final class LeatherWhipItem extends VanillaWhipItem {
        public LeatherWhipItem(Item.Properties properties) {
            super(properties, LEATHER, 0.8F);
        }
    }

    public static final class StoneWhipItem extends VanillaWhipItem {
        public StoneWhipItem(Item.Properties properties) {
            super(properties, ToolMaterial.STONE, 1.0F);
        }
    }

    public static final class IronWhipItem extends VanillaWhipItem {
        public IronWhipItem(Item.Properties properties) {
            super(properties, ToolMaterial.IRON, 1.25F);
        }
    }

    public static final class GoldenWhipItem extends VanillaWhipItem {
        public GoldenWhipItem(Item.Properties properties) {
            super(properties, ToolMaterial.GOLD, 1.0F);
        }
    }

    public static final class DiamondWhipItem extends VanillaWhipItem {
        public DiamondWhipItem(Item.Properties properties) {
            super(properties, ToolMaterial.DIAMOND, 1.5F);
        }
    }

    public static final class NetheriteWhipItem extends VanillaWhipItem {
        public NetheriteWhipItem(Item.Properties properties) {
            super(properties, ToolMaterial.NETHERITE, 1.8F);
        }
    }
}