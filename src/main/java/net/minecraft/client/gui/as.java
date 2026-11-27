package net.minecraft.client.gui;

import net.minecraft.client.settings.c;

public class as extends GuiButton {
   private final c btA;

   public as(int var1, int var2, int var3, String var4) {
      this(var1, var2, var3, null, var4);
   }

   public as(int var1, int var2, int var3, int var4, int var5, String var6) {
      super(var1, var2, var3, var4, var5, var6);
      this.btA = null;
   }

   public as(int var1, int var2, int var3, c var4, String var5) {
      super(var1, var2, var3, 150, 20, var5);
      this.btA = var4;
   }

   public c FM() {
      return this.btA;
   }
}
