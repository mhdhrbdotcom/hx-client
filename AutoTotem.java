package dev.hx.modules;

import dev.hx.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;

/** Wsuwa totem do off-handu przez swap (przycisk 40, jak klawisz F w ekwipunku). */
public final class AutoTotem extends Module {
    /** Opoznienie miedzy swapami w tickach. NIESKALIBROWANE pod zaden serwer. */
    private static final int COOLDOWN_TICKS = 2;
    private int cooldown;

    public AutoTotem() { super("AutoTotem"); }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p == null || mc.gameMode == null) return;
        if (cooldown > 0) { cooldown--; return; }
        if (p.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;

        var menu = p.inventoryMenu;
        // sloty InventoryMenu: 9..35 plecak, 36..44 hotbar (45 = off-hand)
        for (int slot = 9; slot <= 44; slot++) {
            if (menu.getSlot(slot).getItem().is(Items.TOTEM_OF_UNDYING)) {
                mc.gameMode.handleInventoryMouseClick(menu.containerId, slot, 40, ClickType.SWAP, p);
                cooldown = COOLDOWN_TICKS;
                return;
            }
        }
    }
}
