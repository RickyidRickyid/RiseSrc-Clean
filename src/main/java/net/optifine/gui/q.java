package net.optifine.gui;

import java.awt.Rectangle;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.optifine.aw;

public class q implements o {
   @Override
   public Rectangle a(bp var1, int var2, int var3) {
      int var4 = var1.width / 2 - 150;
      int var5 = var1.height / 6 - 7;
      if (var3 <= var5 + 98) {
         var5 += 105;
      }

      int var6 = var4 + 150 + 150;
      int var7 = var5 + 84 + 10;
      return new Rectangle(var4, var5, var6 - var4, var7 - var5);
   }

   @Override
   public boolean aDw() {
      return false;
   }

   @Override
   public String[] b(GuiButton var1, int var2) {
      if (!(var1 instanceof m var3)) {
         return null;
      } else {
         net.minecraft.client.settings.c var4 = var3.aDv();
         return io(var4.RK());
      }
   }

   public static String[] io(String var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < 10; var2++) {
         String var3 = var0 + ".tooltip." + (var2 + 1);
         String var4 = aw.ae(var3, null);
         if (var4 == null) {
            break;
         }

         var1.add(var4);
      }

      return var1.size() <= 0 ? null : var1.toArray(new String[var1.size()]);
   }
}
