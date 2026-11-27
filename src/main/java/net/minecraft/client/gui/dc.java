package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.resources.I18n;

public class dc implements aj {
   private final net.minecraft.client.d bxQ = net.minecraft.client.d.BL();

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      int var9 = var3 + var5 / 2 - RiseFontRenderer.aLi / 2;
      this.bxQ
         .fontRendererObj
         .a(
            I18n.b("lanServer.scanning"),
            (double)(this.bxQ.bkp.width / 2 - this.bxQ.fontRendererObj.bQ(I18n.b("lanServer.scanning")) / 2),
            (double)var9,
            16777215
         );

      String var10 = switch ((int)(net.minecraft.client.d.BV() / 300L % 4L)) {
         default -> "O o o";
         case 1, 3 -> "o O o";
         case 2 -> "o o O";
      };
      this.bxQ
         .fontRendererObj
         .a(var10, (double)(this.bxQ.bkp.width / 2 - this.bxQ.fontRendererObj.bQ(var10) / 2), (double)(var9 + RiseFontRenderer.aLi), 8421504);
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      return false;
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }
}
