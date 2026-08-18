package net.GGDUB.marvelmobs.item;

import net.GGDUB.marvelmobs.MarvelMobsMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Moditems {
    public static final DeferredRegister<Item> ITEMS =
          DeferredRegister.create(ForgeRegistries.ITEMS, MarvelMobsMod.MOD_ID);

    public static final RegistryObject<Item> POWER_STONE = ITEMS.register("power_stone",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPACE_STONE = ITEMS.register("space_stone",
            () -> new Item( new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
