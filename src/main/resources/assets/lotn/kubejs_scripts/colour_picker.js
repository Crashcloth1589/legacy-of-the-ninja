const GLFW = Java.loadClass('org.lwjgl.glfw.GLFW');
const Minecraft = Java.loadClass('net.minecraft.client.Minecraft');

const TAB_ID = 'lotn:techqnique';
const KEYS = ['r', 'g', 'b'];
const BAR_W = 128, BAR_H = 8, GAP = 22;
const pick = { r: 128, g: 128, b: 128, drag: null, wasDown: false };

PalladiumEvents.renderPowerScreen(e => {
    if (String(e.tab) !== TAB_ID) return;

    const mc = Minecraft.getInstance();
    const win = mc.getWindow().getWindow();
    const down = GLFW.glfwGetMouseButton(win, GLFW.GLFW_MOUSE_BUTTON_LEFT) === GLFW.GLFW_PRESS;
    const pressed = down && !pick.wasDown;
    pick.wasDown = down;

    const g = e.guiGraphics;
    const x0 = Math.floor(e.screen.width / 2) - BAR_W / 2;
    const y0 = Math.floor(e.screen.height / 2) - 30;

    // button not held: finish any drag and send the values
    if (!down && pick.drag) {
        pick.drag = null;
        Client.player.sendData('colour_picker:set', { r: pick.r, g: pick.g, b: pick.b });
    }

    KEYS.forEach((k, i) => {
        const y = y0 + i * GAP;
        const inBar = e.mouseX >= x0 && e.mouseX <= x0 + BAR_W
            && e.mouseY >= y - 4 && e.mouseY <= y + BAR_H + 4;

        if (pressed && inBar) pick.drag = k;                 // start dragging this bar only
        if (down && pick.drag === k) {                       // update only while held
            const rel = Math.max(0, Math.min(BAR_W, e.mouseX - x0));
            pick[k] = Math.round(rel / BAR_W * 255);
        }

        g.fill(x0, y, x0 + BAR_W, y + BAR_H, 0xFF333333 | 0);                      // track
        g.fill(x0, y, x0 + Math.round(pick[k] / 255 * BAR_W), y + BAR_H, 0xFFCCCCCC | 0); // fill
        g.drawString(mc.font, k.toUpperCase() + ': ' + pick[k], x0 + BAR_W + 8, y, 0xFFFFFF);
    });

    const col = (0xFF000000 | (pick.r << 16) | (pick.g << 8) | pick.b) | 0;
    g.fill(x0, y0 + 3 * GAP, x0 + BAR_W, y0 + 3 * GAP + 20, col);                  // preview
});