package de.knifemod;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class Knives {
    public static final List<String> TYPES = List.of("butterfly", "karambit");

    /** Stufe des Schwertes oder null, wenn es kein unterstuetztes Schwert ist. */
    public static String tier(ItemStack s) {
        if (s.is(Items.WOODEN_SWORD)) return "wood";
        if (s.is(Items.STONE_SWORD)) return "stone";
        if (s.is(Items.IRON_SWORD)) return "iron";
        if (s.is(Items.DIAMOND_SWORD)) return "diamond";
        if (s.is(Items.NETHERITE_SWORD)) return "netherite";
        return null;
    }
}
