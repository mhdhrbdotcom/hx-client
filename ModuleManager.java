package dev.hx;

import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void register(Module... list) { modules.addAll(List.of(list)); }

    public List<Module> all() { return List.copyOf(modules); }

    public Optional<Module> find(String name) {
        String n = name.toLowerCase(Locale.ROOT);
        return modules.stream().filter(m -> m.name().toLowerCase(Locale.ROOT).equals(n)).findFirst();
    }

    public void tick(Minecraft mc) {
        for (Module m : modules) {
            if (!m.enabled()) continue;
            try {
                m.onTick(mc);
            } catch (RuntimeException e) {
                m.setEnabled(false); // jeden zepsuty modul nie ma wywalac gry
                HxClient.LOGGER.error("Modul {} wylaczony po bledzie", m.name(), e);
            }
        }
    }
}
