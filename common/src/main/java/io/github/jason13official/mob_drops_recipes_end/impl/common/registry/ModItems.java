package io.github.jason13official.mob_drops_recipes_end.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_end.MobDropsRecipesEnd;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;

public class ModItems {

  public static Item END_ESSENCE_COMMON;
  public static Item END_ESSENCE_UNCOMMON;
  public static Item END_ESSENCE_RARE;
  public static Item END_ESSENCE_EPIC;

  public static void register(BiConsumer<Item, ResourceLocation> consumer) {

    END_ESSENCE_COMMON = new Item(new Properties().stacksTo(16).rarity(Rarity.COMMON));
    END_ESSENCE_UNCOMMON = new Item(new Properties().stacksTo(8).rarity(Rarity.UNCOMMON));
    END_ESSENCE_RARE = new Item(new Properties().stacksTo(4).rarity(Rarity.RARE));
    END_ESSENCE_EPIC = new Item(new Properties().stacksTo(1).rarity(Rarity.EPIC));

    consumer.accept(END_ESSENCE_COMMON, MobDropsRecipesEnd.identifier("end_essence_common"));
    consumer.accept(END_ESSENCE_UNCOMMON, MobDropsRecipesEnd.identifier("end_essence_uncommon"));
    consumer.accept(END_ESSENCE_RARE, MobDropsRecipesEnd.identifier("end_essence_rare"));
    consumer.accept(END_ESSENCE_EPIC, MobDropsRecipesEnd.identifier("end_essence_epic"));
  }
}
