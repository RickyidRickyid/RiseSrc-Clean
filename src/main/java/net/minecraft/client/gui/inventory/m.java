package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.y;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class m extends i {
   private static final ResourceLocation bAs = new ResourceLocation("textures/gui/container/crafting_table.png");

   public m(net.minecraft.entity.player.g var1, World var2) {
      this(var1, var2, net.minecraft.util.b.dxd);
   }

   public m(net.minecraft.entity.player.g var1, World var2, net.minecraft.util.b var3) {
      super(new y(var1, var2, var3));
   }

   @Override
   protected void u(int var1, int var2) {
      this.fontRendererObj.a(I18n.b("container.crafting"), 28.0, 6.0, 4210752);
      this.fontRendererObj.a(I18n.b("container.inventory"), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bAs);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
   }
}
