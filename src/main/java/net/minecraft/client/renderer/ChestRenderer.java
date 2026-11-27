package net.minecraft.client.renderer;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.item.ItemStack;

public class ChestRenderer {
   public void a(Block var1, float var2) {
      GlStateManager.e(var2, var2, var2, 1.0F);
      GlStateManager.d(90.0F, 0.0F, 1.0F, 0.0F);
      TileEntityItemStackRenderer.cel.S(new ItemStack(var1));
   }
}
