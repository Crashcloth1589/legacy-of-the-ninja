// Made by FSang18
PalladiumEvents.registerPropertiesClientSided((event) => {
    // Only register for players
    if (event.getEntityType() === "minecraft:player") {
        event.registerProperty('lotn_spinjitzu_r','interger',255);
        event.registerProperty('lotn_spinjitzu_b','interger',255);
        event.registerProperty('lotn_spinjitzu_g','interger',255)
    }
});