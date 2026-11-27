package com.alan.clients.script.api.wrapper.impl.vector;

import lombok.Generated;

public class ScriptVector3d {
   private double x;
   private double y;
   private double z;

   public double getX() {
      return this.x;
   }

   public void setX(double var1) {
      this.x = var1;
   }

   public double getY() {
      return this.y;
   }

   public void setY(double var1) {
      this.y = var1;
   }

   public double getZ() {
      return this.z;
   }

   public void setZ(double var1) {
      this.z = var1;
   }

   public void add(ScriptVector3d var1) {
      this.x = this.x + var1.getX();
      this.y = this.y + var1.getY();
      this.z = this.z + var1.getZ();
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ScriptVector3d var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else if (Double.compare(this.getX(), var2.getX()) != 0) {
         return false;
      } else {
         return Double.compare(this.getY(), var2.getY()) != 0 ? false : Double.compare(this.getZ(), var2.getZ()) == 0;
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof ScriptVector3d;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      long var3 = Double.doubleToLongBits(this.getX());
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      long var5 = Double.doubleToLongBits(this.getY());
      var2 = var2 * 59 + (int)(var5 >>> 32 ^ var5);
      long var7 = Double.doubleToLongBits(this.getZ());
      return var2 * 59 + (int)(var7 >>> 32 ^ var7);
   }

   @Generated
   @Override
   public String toString() {
      return "ScriptVector3d(x=" + this.getX() + ", y=" + this.getY() + ", z=" + this.getZ() + ")";
   }

   @Generated
   public ScriptVector3d(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }
}
