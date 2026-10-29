package lotn.lotn.power.ability;

import lotn.lotn.lotn;
import net.threetag.palladium.power.ability.Ability;
import net.threetag.palladiumcore.registry.DeferredRegister;
import net.threetag.palladiumcore.registry.RegistrySupplier;

public class LotnAbilities {

    public static final DeferredRegister<Ability> ABILITIES = DeferredRegister.create(lotn.MOD_ID, Ability.REGISTRY);

    public static final RegistrySupplier<Ability> AOE = ABILITIES.register("aoe", aoe::new);

    public static void init(){
        ABILITIES.register();
    }
}
