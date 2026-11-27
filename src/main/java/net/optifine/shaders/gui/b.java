package net.optifine.shaders.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.optifine.shaders.ah;

public class b extends GuiButton {
   private net.optifine.shaders.config.a eLu = null;

   public b(net.optifine.shaders.config.a var1, int var2, int var3, int var4, int var5) {
      super(var1.ordinal(), var2, var3, var4, var5, c(var1));
      this.eLu = var1;
   }

   public net.optifine.shaders.config.a aJe() {
      return this.eLu;
   }

   private static String c(net.optifine.shaders.config.a var0) {
      String var1 = I18n.b(var0.acR()) + ": ";
      switch (var0) {
         case eIU:
            return var1 + f.kn(ah.eGy);
         case eIV:
            return var1 + f.cT(ah.eGu);
         case eIW:
            return var1 + f.cT(ah.eGv);
         case eIX:
            return var1 + f.cl(ah.eGl);
         case eIY:
            return var1 + f.cl(ah.eGm);
         case eIZ:
            return var1 + f.cm(ah.eGk);
         case eJa:
            return var1 + f.cT(ah.eGj);
         case eJb:
            return var1 + ah.eGx.aIg();
         case eJc:
            return var1 + ah.eGw.aIg();
         case eJf:
            return var1 + f.cT(ah.eGt);
         case eJe:
            return var1 + f.cT(ah.eGi);
         default:
            return var1 + ah.b(var0);
      }
   }

   public void aJf() {
      this.displayString = c(this.eLu);
   }
}
