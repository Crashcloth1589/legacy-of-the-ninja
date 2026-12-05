package com.legacyoftheninja;

import com.legacyoftheninja.item.client.*;
import com.mojang.logging.LogUtils;
import com.legacyoftheninja.block.ModBlocks;
import com.legacyoftheninja.entity.ModEntities;
import com.legacyoftheninja.item.custom.ModCreativeModeTabs;
import com.legacyoftheninja.item.custom.moditems;
import com.legacyoftheninja.power.ability.LotnAbilities;
import com.legacyoftheninja.sound.ModSounds;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import net.threetag.palladiumcore.forge.PalladiumCoreForge;
import org.slf4j.Logger;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(lotn.MOD_ID)
public class lotn {

    public static final String MOD_ID = "lotn";
    private static final Logger LOGGER = LogUtils.getLogger();





    public lotn() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        PalladiumCoreForge.registerModEventBus(lotn.MOD_ID, modEventBus);


        ModCreativeModeTabs.register(modEventBus);

        ModSounds.register(modEventBus);

        moditems.register(modEventBus);

        ModBlocks.register(modEventBus);

        ModEntities.register(modEventBus);


        LotnAbilities.init();



        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);


        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");
        LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {


            CuriosRendererRegistry.register(moditems.HEADBAND_ICON.get(), () -> new GiheadbandCuriosRenderer());
            CuriosRendererRegistry.register(moditems.ROPE_ICON.get(), () -> new GiropeCuriosRenderer());
            CuriosRendererRegistry.register(moditems.GI_HALF_MASK_AND_BANDANA.get(), () -> new GiheadbandmaskCuriosRenderer());
            CuriosRendererRegistry.register(moditems.GLOVES_ICON.get(), () -> new GiglovesCuriosRenderer());
            CuriosRendererRegistry.register(moditems.GI_UNDERSHIRT_ICON.get(), () -> new GiundershirtCuriosRenderer());
            CuriosRendererRegistry.register(moditems.BELT_ICON.get(), () -> new GibeltCuriosRenderer());

            EntityRenderers.register(ModEntities.IRON_SHURIKEN_PROJECTILE_ENTITY.get(), ThrownItemRenderer::new);


        }
    }
}
