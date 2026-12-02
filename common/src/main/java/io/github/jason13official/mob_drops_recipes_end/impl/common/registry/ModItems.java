package io.github.jason13official.mob_drops_recipes_end.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_end.MobDropsRecipesEnd;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {

  public static Item END_ESSENCE_COMMON;
  public static Item END_ESSENCE_UNCOMMON;
  public static Item END_ESSENCE_RARE;
  public static Item END_ESSENCE_EPIC;

  public static void register(BiConsumer<Item, ResourceLocation> consumer) {

    END_ESSENCE_COMMON = register(consumer, "end_essence_common", 16, Rarity.COMMON);
    END_ESSENCE_UNCOMMON = register(consumer, "end_essence_uncommon", 8, Rarity.UNCOMMON);
    END_ESSENCE_RARE = register(consumer, "end_essence_rare", 4, Rarity.RARE);
    END_ESSENCE_EPIC = register(consumer, "end_essence_epic", 1, Rarity.EPIC);
  }

  private static Item register(BiConsumer<Item, ResourceLocation> consumer, String name, int stackSize, Rarity rarity) {

    Item item = new Item(new Item.Properties().stacksTo(stackSize).rarity(rarity));
    consumer.accept(item, MobDropsRecipesEnd.identifier(name));
    return item;
  }
}
