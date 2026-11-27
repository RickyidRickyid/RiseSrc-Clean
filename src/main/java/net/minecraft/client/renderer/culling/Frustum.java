package net.minecraft.client.renderer.culling;

import net.minecraft.util.AxisAlignedBB;

public class Frustum implements ICamera {
   private final ClippingHelper bXD;
   private double bXE;
   private double bXF;
   private double bXG;

   public Frustum() {
      this(ClippingHelperImpl.NU());
   }

   public Frustum(ClippingHelper var1) {
      this.bXD = var1;
   }

   @Override
   public void setPosition(double var1, double var3, double var5) {
      this.bXE = var1;
      this.bXF = var3;
      this.bXG = var5;
   }

   public boolean f(double var1, double var3, double var5, double var7, double var9, double var11) {
      return this.bXD.f(var1 - this.bXE, var3 - this.bXF, var5 - this.bXG, var7 - this.bXE, var9 - this.bXF, var11 - this.bXG);
   }

   @Override
   public boolean k(AxisAlignedBB var1) {
      return this.f(var1.dwX, var1.dwY, var1.dwZ, var1.dxa, var1.dxb, var1.dxc);
   }

   public boolean g(double var1, double var3, double var5, double var7, double var9, double var11) {
      return this.bXD.g(var1 - this.bXE, var3 - this.bXF, var5 - this.bXG, var7 - this.bXE, var9 - this.bXF, var11 - this.bXG);
   }
}
