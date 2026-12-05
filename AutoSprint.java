package dev.hx.modules;

import dev.hx.Module;
import net.minecraft.client.Minecraft;

/** Trzyma sprint, gdy idziesz do przodu i nie uzywasz przedmiotu. */
public final class AutoSprint extends Module {
    public AutoSprint() { super("AutoSprint"); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player == null) return;
        mc.options.keySprint.setDown(mc.options.keyUp.isDown() && !mc.player.isUsingItem());
    }

    @Override
    protected void onDisable(Minecraft mc) { mc.options.keySprint.setDown(false); }
}
