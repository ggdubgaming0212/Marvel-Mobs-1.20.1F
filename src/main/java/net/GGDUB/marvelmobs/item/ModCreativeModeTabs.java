package net.GGDUB.marvelmobs.item;

import net.GGDUB.marvelmobs.MarvelMobsMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MarvelMobsMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MARVEL_COSMIC = CREATIVE_MODE_TABS.register("marvel_mobs_cosmic",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(Moditems.POWER_STONE.get()))
                    .title(Component.translatable("creativetab.marvel_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(Moditems.POWER_STONE.get());
                        pOutput.accept(Moditems.SPACE_STONE.get());

                    })
                    .build());

    public  static void register(IEventBus eventBus) {
    CREATIVE_MODE_TABS.register(eventBus);
    }
}
