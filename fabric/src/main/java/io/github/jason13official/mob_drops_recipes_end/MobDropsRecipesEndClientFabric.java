package io.github.jason13official.mob_drops_recipes_end;

import net.fabricmc.api.ClientModInitializer;

public class MobDropsRecipesEndClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {

    MobDropsRecipesEndClient.init();
  }
}
