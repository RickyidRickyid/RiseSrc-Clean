package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.resources.ResourcePackListEntry;

public abstract class bn extends ai {
   protected final net.minecraft.client.d buA;
   protected final List<ResourcePackListEntry> buB;

   public bn(net.minecraft.client.d var1, int var2, int var3, List<ResourcePackListEntry> var4) {
      super(var1, var2, var3, 32, var3 - 55 + 4, 36);
      this.buA = var1;
      this.buB = var4;
      this.field_148163_i = false;
      this.setHasListHeader(true, (int)((float)RiseFontRenderer.aLi * 1.5F));
   }

   @Override
   protected void drawListHeader(int var1, int var2, Tessellator var3) {
      String var4 = "" + net.minecraft.util.an.dzv + net.minecraft.util.an.dzt + this.Gm();
      this.buA.fontRendererObj.a(var4, (double)(var1 + this.width / 2 - this.buA.fontRendererObj.bQ(var4) / 2), (double)Math.min(this.top + 3, var2), 16777215);
   }

   protected abstract String Gm();

   public List<ResourcePackListEntry> Gn() {
      return this.buB;
   }

   @Override
   protected int getSize() {
      return this.Gn().size();
   }

   public ResourcePackListEntry bK(int var1) {
      return this.Gn().get(var1);
   }

   @Override
   public int getListWidth() {
      return this.width;
   }

   @Override
   protected int getScrollBarX() {
      return this.right - 6;
   }
}
