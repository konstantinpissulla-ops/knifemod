package de.knifemod.client;

import de.knifemod.KnifePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class KnifeScreen extends Screen {
    public KnifeScreen() {
        super(Component.translatable("knifemod.menu.title"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 50;

        addRenderableWidget(Button.builder(Component.translatable("knifemod.knife.butterfly"),
                b -> send("butterfly")).pos(cx - 100, y).size(200, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("knifemod.knife.karambit"),
                b -> send("karambit")).pos(cx - 100, y + 28).size(200, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("knifemod.knife.default"),
                b -> send("default")).pos(cx - 100, y + 56).size(200, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.done"),
                b -> this.onClose()).pos(cx - 100, y + 90).size(200, 20).build());
    }

    private void send(String knife) {
        ClientPlayNetworking.send(new KnifePayload(knife));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 80, 0xFFFFFFFF);
        g.drawCenteredString(this.font, Component.translatable("knifemod.menu.hint"),
                this.width / 2, this.height / 2 - 66, 0xFFAAAAAA);
    }
}
