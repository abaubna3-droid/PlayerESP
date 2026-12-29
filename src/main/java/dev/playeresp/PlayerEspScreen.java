package dev.playeresp;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PlayerEspScreen extends Screen {

    public PlayerEspScreen() {
        super(Text.literal("PlayerESP Settings"));
    }

    @Override
    protected void init() {
        addDrawableChild(
            ButtonWidget.builder(
                Text.literal(PlayerEspClient.enabled ? "ESP: ON" : "ESP: OFF"),
                button -> {
                    PlayerEspClient.enabled = !PlayerEspClient.enabled;
                    button.setMessage(Text.literal(
                        PlayerEspClient.enabled ? "ESP: ON" : "ESP: OFF"
                    ));
                }
            ).dimensions(width / 2 - 100, height / 2 - 10, 200, 20).build()
        );
    }
}