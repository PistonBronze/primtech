package com.pistonbronze.primtech.screen.custom;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class BrickKilnScreen extends AbstractContainerScreen<BrickKilnMenu> {

    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(PrimTech.MODID,"textures/gui/brick_kiln/brick_kiln_gui.png");
    private static final Identifier ARROW_TEXTURE =
            Identifier.fromNamespaceAndPath(PrimTech.MODID,"textures/gui/brick_kiln/progress_arrow.png");

    public BrickKilnScreen(BrickKilnMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = this.leftPos;
        int y = this.topPos;

        graphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE, x, y, 0.0F, 0.0F, imageWidth, imageHeight, 176, 166);

        renderProgressArrow(graphics, x, y);
    }

    private void renderProgressArrow(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, ARROW_TEXTURE, x + 38, y + 53, 0.0F, 0.0F, menu.getScaledArrowProgress(), 16, 101, 16);
        }
    }
}
