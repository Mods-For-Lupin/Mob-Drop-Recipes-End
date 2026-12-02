package io.github.jason13official.mob_drops_recipes_end;

import java.util.function.Consumer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class MobDropsRecipesEndClientForge {

  public MobDropsRecipesEndClientForge(final IEventBus modEventBus) {

    modEventBus.addListener((Consumer<FMLClientSetupEvent>) event -> MobDropsRecipesEndClient.init());
  }
}
