package hackclient.rise;

import java.util.Set;
import lombok.Generated;

public final class Event_fe extends Event_dh {
   private net.minecraft.network.play.client.e jP;
   private double gW;
   private double gX;
   private double gY;
   private float gZ;
   private float ha;
   private final Set<net.minecraft.network.play.server.j> jQ;

   @Generated
   public net.minecraft.network.play.client.e kw_do() {
      return this.jP;
   }

   @Generated
   public double getPosX() {
      return this.gW;
   }

   @Generated
   public double getPosY() {
      return this.gX;
   }

   @Generated
   public double getPosZ() {
      return this.gY;
   }

   @Generated
   public float getYaw() {
      return this.gZ;
   }

   @Generated
   public float getPitch() {
      return this.ha;
   }

   @Generated
   public Set<net.minecraft.network.play.server.j> dp() {
      return this.jQ;
   }

   @Generated
   public void a(net.minecraft.network.play.client.e var1) {
      this.jP = var1;
   }

   @Generated
   public void setPosX(double var1) {
      this.gW = var1;
   }

   @Generated
   public void setPosY(double var1) {
      this.gX = var1;
   }

   @Generated
   public void setPosZ(double var1) {
      this.gY = var1;
   }

   @Generated
   public void setYaw(float var1) {
      this.gZ = var1;
   }

   @Generated
   public void setPitch(float var1) {
      this.ha = var1;
   }

   @Generated
   public Event_fe(
      net.minecraft.network.play.client.e var1, double var2, double var4, double var6, float var8, float var9, Set<net.minecraft.network.play.server.j> var10
   ) {
      this.jP = var1;
      this.gW = var2;
      this.gX = var4;
      this.gY = var6;
      this.gZ = var8;
      this.ha = var9;
      this.jQ = var10;
   }
}
