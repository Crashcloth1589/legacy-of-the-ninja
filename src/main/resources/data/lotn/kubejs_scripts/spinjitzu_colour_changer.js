// Made by FSang18
PalladiumEvents.registerProperties((event) => {
    // Only register for players
    if (event.getEntityType() === "minecraft:player") {
        event.registerProperty('lotn_spinjitzu_r','integer',255);
        event.registerProperty('lotn_spinjitzu_b','integer',255);
        event.registerProperty('lotn_spinjitzu_g','integer',255)
    }
});

