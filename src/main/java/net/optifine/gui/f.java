package net.optifine.gui;

import net.minecraft.client.gui.as;

public class f extends as implements m {
   private net.minecraft.client.settings.c enc = null;

   public f(int var1, int var2, int var3, net.minecraft.client.settings.c var4, String var5) {
      super(var1, var2, var3, var4, var5);
      this.enc = var4;
   }

   @Override
   public net.minecraft.client.settings.c aDv() {
      return this.enc;
   }
}
