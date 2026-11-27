package net.optifine.render;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.util.AxisAlignedBB;

public class a extends AxisAlignedBB {
   private int avc = -1;
   private boolean ewC = false;

   public a(double var1, double var3, double var5, double var7, double var9, double var11) {
      super(var1, var3, var5, var7, var9, var11);
   }

   public boolean b(ICamera var1, int var2) {
      if (this.avc != var2) {
         this.ewC = var1 instanceof Frustum && ((Frustum)var1).g(this.dwX, this.dwY, this.dwZ, this.dxa, this.dxb, this.dxc);
         this.avc = var2;
      }

      return this.ewC;
   }
}
