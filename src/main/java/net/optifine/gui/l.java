package net.optifine.gui;

import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.cs;

public class l extends bp {
   protected void a(GuiButton var1) {
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      if (var3 == 1) {
         GuiButton var4 = a(var1, var2, this.buttonList);
         if (var4 != null && var4.enabled) {
            var4.playPressSound(aHu.Cj());
            this.a(var4);
         }
      }
   }

   public static GuiButton a(int var0, int var1, List<GuiButton> var2) {
      for (GuiButton var4 : var2) {
         if (var4.visible) {
            int var5 = cs.b(var4);
            int var6 = cs.c(var4);
            if (var0 >= var4.xPosition && var1 >= var4.yPosition && var0 < var4.xPosition + var5 && var1 < var4.yPosition + var6) {
               return var4;
            }
         }
      }

      return null;
   }
}
