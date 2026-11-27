package hackclient.rise;

import lombok.Generated;

public class Event_fs implements Event {
   private double kf;
   private float kg;
   private net.minecraft.util.ce kh;

   public Event_fs(double var1, float var3) {
      this.kf = var1;
      this.kg = var3;
   }

   @Generated
   public double dC() {
      return this.kf;
   }

   @Generated
   public float dD() {
      return this.kg;
   }

   @Generated
   public net.minecraft.util.ce dE() {
      return this.kh;
   }

   @Generated
   public void i(double var1) {
      this.kf = var1;
   }

   @Generated
   public void c(float var1) {
      this.kg = var1;
   }

   @Generated
   public void a(net.minecraft.util.ce var1) {
      this.kh = var1;
   }
}
