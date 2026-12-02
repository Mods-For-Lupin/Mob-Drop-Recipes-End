package io.github.jason13official.mob_drops_recipes_end.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_end.Constants;
import io.github.jason13official.mob_drops_recipes_end.MobDropsRecipesEnd;
import io.github.jason13official.mob_drops_recipes_end.platform.Services;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModTabs {

  public static CreativeModeTab END_TAB;

  public static void register(BiConsumer<CreativeModeTab, ResourceLocation> consumer) {

    END_TAB = Services.PLATFORM.tabBuilder()
        .icon(() -> new ItemStack(ModItems.END_ESSENCE_COMMON))
        .title(Component.translatable("itemGroup.mobDropsRecipesEnd"))
        .displayItems((parameters, output) -> {
          output.accept(ModItems.END_ESSENCE_COMMON);
          output.accept(ModItems.END_ESSENCE_UNCOMMON);
          output.accept(ModItems.END_ESSENCE_RARE);
          output.accept(ModItems.END_ESSENCE_EPIC);
        })
        .build();

    consumer.accept(END_TAB, MobDropsRecipesEnd.identifier(Constants.MOD_ID));
  }
}
