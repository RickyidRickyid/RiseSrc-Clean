package net.optifine.gui;

import java.awt.Rectangle;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;

public class p implements o {
   @Override
   public Rectangle a(bp var1, int var2, int var3) {
      int var4 = var1.width - 450;
      byte var5 = 35;
      if (var4 < 10) {
         var4 = 10;
      }

      if (var3 <= var5 + 94) {
         var5 += 100;
      }

      int var6 = var4 + 150 + 150;
      int var7 = var5 + 84 + 10;
      return new Rectangle(var4, var5, var6 - var4, var7 - var5);
   }

   @Override
   public boolean aDw() {
      return true;
   }

   @Override
   public String[] b(GuiButton var1, int var2) {
      if (var1 instanceof net.optifine.shaders.gui.a) {
         return q.io("of.options.shaders.DOWNLOAD");
      } else if (!(var1 instanceof net.optifine.shaders.gui.b var3)) {
         return null;
      } else {
         net.optifine.shaders.config.a var4 = var3.aJe();
         return this.a(var4);
      }
   }

   private String[] a(net.optifine.shaders.config.a var1) {
      return q.io(var1.acR());
   }
}
