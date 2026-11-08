package com.legacyoftheninja.sound;

import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, lotn.MOD_ID);

    public static final RegistryObject<SoundEvent> LIGHTNING = RegisterSoundEvents("lightning");
    public static final RegistryObject<SoundEvent> LIGHTNING_BEAM_LOOP = RegisterSoundEvents("lightning_beam_loop");
    public static final RegistryObject<SoundEvent> SPINJITZU_LOOP = RegisterSoundEvents("spinjitzu_loop");
    public static final RegistryObject<SoundEvent> SPINJITZU_END = RegisterSoundEvents("spinjitzu_end");
    public static final RegistryObject<SoundEvent> SPINJITZU_START = RegisterSoundEvents("spinjitzu_start");

    public static final RegistryObject<SoundEvent> SOUND_BLOCK_BREAK = RegisterSoundEvents("sound_block_break");
    public static final RegistryObject<SoundEvent> SOUND_BLOCK_STEP = RegisterSoundEvents("sound_block_step");
    public static final RegistryObject<SoundEvent> SOUND_BLOCK_FALL = RegisterSoundEvents("sound_block_fall");
    public static final RegistryObject<SoundEvent> SOUND_BLOCK_PLACE = RegisterSoundEvents("sound_block_place");
    public static final RegistryObject<SoundEvent> SOUND_BLOCK_HIT = RegisterSoundEvents("sound_block_hit");


    public static final ForgeSoundType SOUNDS_BLOCK_SOUNDS = new ForgeSoundType(1f, 1f,
            ModSounds.SOUND_BLOCK_BREAK, ModSounds.SOUND_BLOCK_STEP, ModSounds.SOUND_BLOCK_FALL, ModSounds.SOUND_BLOCK_PLACE,
            ModSounds.SOUND_BLOCK_HIT);


    private static RegistryObject<SoundEvent> RegisterSoundEvents(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(lotn.MOD_ID, name)));
    }

    public static void register(IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }

}
