package net.optifine.gui;

import net.minecraft.client.gui.at;

public class g extends at implements m {
   private net.minecraft.client.settings.c enc = null;

   public g(int var1, int var2, int var3, net.minecraft.client.settings.c var4) {
      super(var1, var2, var3, var4);
      this.enc = var4;
   }

   @Override
   public net.minecraft.client.settings.c aDv() {
      return this.enc;
   }
}
