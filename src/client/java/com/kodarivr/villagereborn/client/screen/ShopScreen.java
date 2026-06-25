package com.kodarivr.villagereborn.client.screen;

import com.kodarivr.villagereborn.block.entity.ShopBlockEntity;
import com.kodarivr.villagereborn.network.ShopBuyPayload;
import com.kodarivr.villagereborn.screen.ShopScreenHandler;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class ShopScreen extends HandledScreen<ShopScreenHandler> {

    private static final int ITEM_CELL_W = 76;
    private static final int ITEM_CELL_H = 50;
    private static final int ITEM_CELL_PAD = 4;

    public ShopScreen(ShopScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 202;
        this.titleY = 6;
        this.playerInventoryTitleY = this.backgroundHeight - 94;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = this.x;
        int y = this.y;

        // Overall background
        context.fill(x, y, x + backgroundWidth, y + backgroundHeight, 0xFF2D2D2D);
        context.fill(x + 1, y + 1, x + backgroundWidth - 1, y + backgroundHeight - 1, 0xFF3C3C3C);

        // Title bar
        context.fill(x, y, x + backgroundWidth, y + 16, 0xFF1A1A2E);

        // Shop offers area header
        context.fill(x + 2, y + 17, x + backgroundWidth - 2, y + 107, 0xFF252535);

        // Draw divider before player inventory
        context.fill(x + 7, y + 108, x + backgroundWidth - 7, y + 109, 0xFF555555);

        // Draw each offer cell
        for (int i = 0; i < ShopBlockEntity.OFFERS.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int cellX = x + 4 + col * (ITEM_CELL_W + ITEM_CELL_PAD);
            int cellY = y + 19 + row * (ITEM_CELL_H + 4);
            boolean hovered = isOverCell(mouseX, mouseY, cellX, cellY);

            context.fill(cellX, cellY, cellX + ITEM_CELL_W, cellY + ITEM_CELL_H,
                    hovered ? 0xFF4A4A6A : 0xFF3A3A5A);
            context.fill(cellX + 1, cellY + 1, cellX + ITEM_CELL_W - 1, cellY + ITEM_CELL_H - 1,
                    hovered ? 0xFF5A5A7A : 0xFF444466);

            ShopBlockEntity.ShopEntry offer = ShopBlockEntity.OFFERS[i];
            ItemStack stack = new ItemStack(offer.item());

            // Item icon centered
            context.drawItem(stack, cellX + 4, cellY + 8);
            context.drawItemInSlot(textRenderer, stack, cellX + 4, cellY + 8);

            // Item name
            String name = stack.getName().getString();
            if (name.length() > 10) name = name.substring(0, 9) + "…";
            context.drawText(textRenderer, name, cellX + 24, cellY + 10, 0xFFEEEEEE, false);

            // Price in coins
            String priceStr = offer.coinPrice() + " coins";
            context.drawText(textRenderer, priceStr, cellX + 24, cellY + 22, 0xFFFFCC44, false);

            // BUY button
            int btnX = cellX + 6;
            int btnY = cellY + 33;
            int btnW = ITEM_CELL_W - 12;
            context.fill(btnX, btnY, btnX + btnW, btnY + 12,
                    hovered ? 0xFF22AA55 : 0xFF1A844A);
            context.drawCenteredTextWithShadow(textRenderer,
                    Text.translatable("villagereborn.shop.buy"),
                    btnX + btnW / 2, btnY + 2, 0xFFFFFFFF);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (int i = 0; i < ShopBlockEntity.OFFERS.length; i++) {
                int col = i % 2;
                int row = i / 2;
                int cellX = this.x + 4 + col * (ITEM_CELL_W + ITEM_CELL_PAD);
                int cellY = this.y + 19 + row * (ITEM_CELL_H + 4);
                if (isOverCell((int) mouseX, (int) mouseY, cellX, cellY)) {
                    ClientPlayNetworking.send(new ShopBuyPayload(i));
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean isOverCell(int mouseX, int mouseY, int cellX, int cellY) {
        return mouseX >= cellX && mouseX < cellX + ITEM_CELL_W
                && mouseY >= cellY && mouseY < cellY + ITEM_CELL_H;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        context.drawText(textRenderer, title, titleX, titleY, 0xFFDDDDDD, false);
        context.drawText(textRenderer, playerInventoryTitle, playerInventoryTitleX,
                playerInventoryTitleY, 0xFFAAAAAA, false);
    }
}