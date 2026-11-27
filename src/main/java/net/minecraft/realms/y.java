package net.minecraft.realms;

import net.minecraft.client.renderer.Tessellator;

public class y {
   public static Tessellator dmC = Tessellator.LU();
   public static final y dmD = new y();

   public void wJ() {
      dmC.qu();
   }

   public y ac(double var1, double var3, double var5) {
      dmC.LV().H(var1, var3, var5);
      return this;
   }

   public void e(float var1, float var2, float var3, float var4) {
      dmC.LV().g(var1, var2, var3, var4);
   }

   public void a(short var1, short var2) {
      dmC.LV().ac(var1, var2);
   }

   public void E(float var1, float var2, float var3) {
      dmC.LV().n(var1, var2, var3);
   }

   public void a(int var1, w var2) {
      dmC.LV().a(var1, var2.Mn());
   }

   public void Mj() {
      dmC.LV().Mj();
   }

   public void Y(double var1, double var3, double var5) {
      dmC.LV().I(var1, var3, var5);
   }

   public e v(int var1, int var2, int var3, int var4) {
      return new e(dmC.LV().s(var1, var2, var3, var4));
   }

   public y x(double var1, double var3) {
      dmC.LV().s(var1, var3);
      return this;
   }
}
