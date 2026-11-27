package hackclient.rise;

import lombok.Generated;
import net.minecraft.util.Vec3;

public class aim {
   private double x;
   private double y;
   private double z;

   public aim o(double var1, double var3, double var5) {
      return new aim(this.x + var1, this.y + var3, this.z + var5);
   }

   public aim vR() {
      return new aim(Math.floor(this.x), Math.floor(this.y), Math.floor(this.z));
   }

   public double c(aim var1) {
      return Math.pow(var1.x - this.x, 2.0) + Math.pow(var1.y - this.y, 2.0) + Math.pow(var1.z - this.z, 2.0);
   }

   public aim d(aim var1) {
      return this.o(var1.getX(), var1.getY(), var1.getZ());
   }

   public Vec3 vS() {
      return new Vec3(this.x, this.y, this.z);
   }

   @Override
   public String toString() {
      return "[" + this.x + ";" + this.y + ";" + this.z + "]";
   }

   @Generated
   public double getX() {
      return this.x;
   }

   @Generated
   public double getY() {
      return this.y;
   }

   @Generated
   public double getZ() {
      return this.z;
   }

   @Generated
   public void setX(double var1) {
      this.x = var1;
   }

   @Generated
   public void setY(double var1) {
      this.y = var1;
   }

   @Generated
   public void setZ(double var1) {
      this.z = var1;
   }

   @Generated
   public aim(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }
}
