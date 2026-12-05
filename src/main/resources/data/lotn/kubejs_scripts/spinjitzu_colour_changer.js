// Made by FSang18
PalladiumEvents.registerProperties((event) => {
    // Only register for players
    if (event.getEntityType() === "minecraft:player") {
        event.registerProperty('lotn_spinjitzu_r','integer',255);
        event.registerProperty('lotn_spinjitzu_b','integer',255);
        event.registerProperty('lotn_spinjitzu_g','integer',255)
    }

});
NetworkEvents.dataReceived('colour_picker:set', event => {
    const clamp = v => Math.max(0, Math.min(255, Math.round(v)));
    event.player.setProperty('lotn_spinjitzu_r', clamp(event.data.getInt('r')));
    event.player.setProperty('lotn_spinjitzu_g', clamp(event.data.getInt('g')));
    event.player.setProperty('lotn_spinjitzu_b', clamp(event.data.getInt('b')));
});
