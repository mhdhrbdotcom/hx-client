package dev.hx.modules;

import dev.hx.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Je jedzenie z hotbaru, gdy glod spadnie do progu; potem wraca na poprzedni slot. */
public final class AutoEat extends Module {
    private static final int FOOD_THRESHOLD = 14; // <= 14 z 20; do dostrojenia
    private int previousSlot = -1;

    public AutoEat() { super("AutoEat"); }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p == null || mc.gameMode == null) return;

        boolean hungry = p.getFoodData().getFoodLevel() <= FOOD_THRESHOLD && p.getFoodData().needsFood();
        if (!hungry) { stopEating(mc); return; }

        if (previousSlot == -1) {
            int foodSlot = findFoodInHotbar(p);
            if (foodSlot == -1) return;
            previousSlot = p.getInventory().getSelectedSlot();
            p.getInventory().setSelectedSlot(foodSlot);
        }
        mc.options.keyUse.setDown(true);
    }

    private void stopEating(Minecraft mc) {
        if (previousSlot == -1) return;
        mc.options.keyUse.setDown(false);
        if (mc.player != null) mc.player.getInventory().setSelectedSlot(previousSlot);
        previousSlot = -1;
    }

    @Override
    protected void onDisable(Minecraft mc) { stopEating(mc); }

    private static int findFoodInHotbar(LocalPlayer p) {
        for (int i = 0; i < 9; i++) {
            ItemStack s = p.getInventory().getItem(i);
            if (s.isEmpty() || !s.has(DataComponents.FOOD)) continue;
            if (s.is(Items.ROTTEN_FLESH) || s.is(Items.SPIDER_EYE) || s.is(Items.POISONOUS_POTATO)
                || s.is(Items.PUFFERFISH) || s.is(Items.CHORUS_FRUIT)) continue;
            return i;
        }
        return -1;
    }
}
