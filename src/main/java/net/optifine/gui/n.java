package net.optifine.gui;

import hackclient.rise.RiseFontRenderer;
import java.awt.Rectangle;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;

public class n {
   private final bp enu;
   private final o env;
   private int enw = 0;
   private int enx = 0;
   private long eny = 0L;

   public n(bp var1, o var2) {
      this.enu = var1;
      this.env = var2;
   }

   public void b(int var1, int var2, List var3) {
      if (Math.abs(var1 - this.enw) <= 5 && Math.abs(var2 - this.enx) <= 5) {
         short var4 = 700;
         if (System.currentTimeMillis() >= this.eny + 700L) {
            GuiButton var5 = l.a(var1, var2, var3);
            if (var5 != null) {
               Rectangle var6 = this.env.a(this.enu, var1, var2);
               String[] var7 = this.env.b(var5, var6.width);
               if (var7 != null) {
                  if (var7.length > 8) {
                     var7 = Arrays.copyOf(var7, 8);
                     var7[var7.length - 1] = var7[var7.length - 1] + " ...";
                  }

                  if (this.env.aDw()) {
                     int var8 = -528449408;
                     this.f(var6.x, var6.y, var6.x + var6.width, var6.y + var6.height, -528449408);
                  }

                  Gui.drawRect(var6.x, var6.y, var6.x + var6.width, var6.y + var6.height, -536870912);

                  for (int var12 = 0; var12 < var7.length; var12++) {
                     String var9 = var7[var12];
                     int var10 = 14540253;
                     if (var9.endsWith("!")) {
                        var10 = 16719904;
                     }

                     RiseFontRenderer var11 = net.minecraft.client.d.BL().fontRendererObj;
                     var11.b(var9, (double)((float)(var6.x + 5)), (double)((float)(var6.y + 6 + var12 * 11)), var10);
                  }
               }
            }
         }
      } else {
         this.enw = var1;
         this.enx = var2;
         this.eny = System.currentTimeMillis();
      }
   }

   private void f(int var1, int var2, int var3, int var4, int var5) {
      Gui.drawRect(var1, var2 - 1, var3, var2, var5);
      Gui.drawRect(var1, var4, var3, var4 + 1, var5);
      Gui.drawRect(var1 - 1, var2, var1, var4, var5);
      Gui.drawRect(var3, var2, var3 + 1, var4, var5);
   }
}
