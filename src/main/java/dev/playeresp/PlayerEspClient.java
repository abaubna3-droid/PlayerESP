
package dev.playeresp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.shape.VoxelShapes;
import org.lwjgl.glfw.GLFW;

public class PlayerEspClient implements ClientModInitializer {
    public static boolean enabled = true;
    public static int colorIndex = 0;
    public static float lineWidth = 2.0f;

    private static final int[] COLORS = {
        0xFF35E86B, 0xFF35BFFF, 0xFFFFC43D,
        0xFFFF4B65, 0xFFFFFFFF
    };

    public static int getColor() {
        return COLORS[colorIndex];
    }

    public static void nextColor() {
        colorIndex = (colorIndex + 1) % COLORS.length;
    }

    public static void changeLineWidth() {
        lineWidth = lineWidth >= 4.0f ? 1.0f : lineWidth + 1.0f;
    }

    @Override
    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.playeresp.settings",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) {
                client.setScreen(new PlayerEspScreen());
            }
        });

        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (!enabled || client.world == null || client.player == null) {
                return;
            }

            var camera = context.gameRenderer().getCamera().getCameraPos();
            var matrices = context.matrices();
            var consumers = context.consumers();

            if (consumers == null) return;

            var vertex = consumers.getBuffer(RenderLayers.LINES);

            matrices.push();
            try {
                for (var player : client.world.getPlayers()) {
                    if (player == client.player || !player.isAlive()) continue;

                    var box = player.getBoundingBox();

                    VertexRendering.drawOutline(
                        matrices,
                        vertex,
                        VoxelShapes.cuboid(box),
                        -camera.x,
                        -camera.y,
                        -camera.z,
                        getColor(),
                        lineWidth
                    );
                }
            } finally {
                matrices.pop();
            }
        });
    }
}
