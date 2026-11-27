package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.resources.I18n;

public class ac implements aj {
   private final String brz;
   private final int brA;

   public ac(ab var1, String var2) {
      this.brB = var1;
      this.brz = I18n.b(var2);
      this.brA = var1.brw.fontRendererObj.bQ(this.brz);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      this.brB.brw.fontRendererObj.a(this.brz, (double)(this.brB.brw.bkp.width / 2 - this.brA / 2), (double)(var3 + var5 - RiseFontRenderer.aLi - 1), 16777215);
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      return false;
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }
}
