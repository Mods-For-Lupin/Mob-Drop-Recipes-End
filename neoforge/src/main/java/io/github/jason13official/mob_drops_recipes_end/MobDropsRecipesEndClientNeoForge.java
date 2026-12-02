package io.github.jason13official.mob_drops_recipes_end;

import java.util.function.Consumer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

public class MobDropsRecipesEndClientNeoForge {

  public MobDropsRecipesEndClientNeoForge(final IEventBus modEventBus) {

    modEventBus.addListener((Consumer<FMLClientSetupEvent>) event -> MobDropsRecipesEndClient.init());
  }
}
