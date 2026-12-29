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
        int center = width / 2;
        int top = height / 2 - 45;

        addDrawableChild(ButtonWidget.builder(
            Text.literal(PlayerEspClient.enabled ? "ESP: ON" : "ESP: OFF"),
            button -> {
                PlayerEspClient.enabled = !PlayerEspClient.enabled;
                button.setMessage(Text.literal(
                    PlayerEspClient.enabled ? "ESP: ON" : "ESP: OFF"
                ));
            }
        ).dimensions(center - 100, top, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Color: " + colorName()),
            button -> {
                PlayerEspClient.nextColor();
                button.setMessage(Text.literal("Color: " + colorName()));
            }
        ).dimensions(center - 100, top + 25, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Line width: " + (int) PlayerEspClient.lineWidth),
            button -> {
                PlayerEspClient.changeLineWidth();
                button.setMessage(Text.literal(
                    "Line width: " + (int) PlayerEspClient.lineWidth
                ));
            }
        ).dimensions(center - 100, top + 50, 200, 20).build());
    }

    private String colorName() {
        return switch (PlayerEspClient.colorIndex) {
            case 0 -> "Green";
            case 1 -> "Cyan";
            case 2 -> "Yellow";
            case 3 -> "Red";
            default -> "White";
        };
    }
}