package dev.hx;

import net.minecraft.client.Minecraft;

public abstract class Module {
    private final String name;
    private boolean enabled;

    protected Module(String name) { this.name = name; }

    public final String name() { return name; }
    public final boolean enabled() { return enabled; }

    public final void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) onEnable(Minecraft.getInstance()); else onDisable(Minecraft.getInstance());
    }

    public final void toggle() { setEnabled(!enabled); }

    protected void onEnable(Minecraft mc) {}
    protected void onDisable(Minecraft mc) {}
    public void onTick(Minecraft mc) {}
}
