package com.example;

import minegame.meteorclient.systems.modules.Category;
import minegame.meteorclient.systems.modules.Module;
import minegame.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;

public class ChayNhanhModule extends Module {
    public ChayNhanhModule(Category category) {
        super(category, "chay-nhanh", "Tu dong bat chay nhanh khi di chuyen.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (mc.player != null && mc.player.forwardSpeed > 0 && !mc.player.isSneaking()) {
            mc.player.setSprinting(true);
        }
    }
}
