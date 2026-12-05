package dev.hx.modules;

import dev.hx.Module;
import net.minecraft.client.Minecraft;

/** Trzyma klawisz "do przodu" (AFK / dlugie trasy). Wylacza sie przy zamknieciu swiata. */
public final class AutoWalk extends Module {
    public AutoWalk() { super("AutoWalk"); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null) { setEnabled(false); return; }
        mc.options.keyUp.setDown(true);
    }

    @Override
    protected void onDisable(Minecraft mc) { mc.options.keyUp.setDown(false); }
}
