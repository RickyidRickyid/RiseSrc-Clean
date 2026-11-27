package net.optifine.shaders.gui;

import net.minecraft.client.gui.GuiButton;
import net.optifine.shaders.config.o;

public class d extends GuiButton {
   private o eLw = null;

   public d(int var1, int var2, int var3, int var4, int var5, o var6, String var7) {
      super(var1, var2, var3, var4, var5, var7);
      this.eLw = var6;
   }

   public o aJg() {
      return this.eLw;
   }

   public void aJh() {
   }

   public boolean aJi() {
      return true;
   }
}
