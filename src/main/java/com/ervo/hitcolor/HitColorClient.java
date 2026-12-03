
package com.ervo.hitcolor;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3f;
import org.lwjgl.glfw.GLFW;

public class HitColorClient implements ClientModInitializer {

    public static boolean enabled = true;
    public static int hitColor = 0xFF3030;

    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {

        menuKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.hitcolor.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.hitcolor"
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                client.setScreen(new HitColorScreen());
            }
        });

        AttackEntityCallback.EVENT.register(
            (player, world, hand, entity, hitResult) -> {

                if (!world.isClient || !enabled) {
                    return ActionResult.PASS;
                }

                if (player != MinecraftClient.getInstance().player) {
                    return ActionResult.PASS;
                }

                ClientWorld clientWorld = (ClientWorld) world;

                float red = ((hitColor >> 16) & 255) / 255.0F;
                float green = ((hitColor >> 8) & 255) / 255.0F;
                float blue = (hitColor & 255) / 255.0F;

                DustParticleEffect effect =
                    new DustParticleEffect(
                        new Vec3f(red, green, blue),
                        1.0F
                    );

                for (int i = 0; i < 15; i++) {
                    double x = entity.getX()
                        + (world.random.nextDouble() - 0.5) * 1.2;
                    double y = entity.getBodyY(0.5)
                        + (world.random.nextDouble() - 0.5) * 1.0;
                    double z = entity.getZ()
                        + (world.random.nextDouble() - 0.5) * 1.2;

                    clientWorld.addParticle(
                        effect, x, y, z,
                        0, 0.05, 0
                    );
                }

                return ActionResult.PASS;
            }
        );
    }
}
