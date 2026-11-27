package net.minecraft.client.model;

import net.minecraft.util.Vec3;

public class ax {
   public Vec3 bGx;
   public float bGy;
   public float bGz;

   public ax(float var1, float var2, float var3, float var4, float var5) {
      this(new Vec3((double)var1, (double)var2, (double)var3), var4, var5);
   }

   public ax k(float var1, float var2) {
      return new ax(this, var1, var2);
   }

   public ax(ax var1, float var2, float var3) {
      this.bGx = var1.bGx;
      this.bGy = var2;
      this.bGz = var3;
   }

   public ax(Vec3 var1, float var2, float var3) {
      this.bGx = var1;
      this.bGy = var2;
      this.bGz = var3;
   }
}
