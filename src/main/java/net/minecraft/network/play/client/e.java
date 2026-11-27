package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class e implements Packet<net.minecraft.network.play.b> {
   public double x;
   public double y;
   public double z;
   public float gZ;
   public float ha;
   public boolean aO;
   public boolean den;
   public boolean nU;

   public e() {
   }

   public e(boolean var1) {
      this.aO = var1;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.c(this);
   }

   @Override
   public void a(ak var1) {
      this.aO = var1.readUnsignedByte() != 0;
   }

   @Override
   public void b(ak var1) {
      var1.writeByte(this.aO ? 1 : 0);
   }

   public double agE() {
      return this.x;
   }

   public double agF() {
      return this.y;
   }

   public double agG() {
      return this.z;
   }

   public float getYaw() {
      return this.gZ;
   }

   public float getPitch() {
      return this.ha;
   }

   public boolean isOnGround() {
      return this.aO;
   }

   public boolean isMoving() {
      return this.den;
   }

   public boolean agH() {
      return this.nU;
   }

   public void bP(boolean var1) {
      this.den = var1;
   }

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

   public void setYaw(float var1) {
      this.gZ = var1;
   }

   public void setPitch(float var1) {
      this.ha = var1;
   }

   public void setOnGround(boolean var1) {
      this.aO = var1;
   }

   public boolean isRotating() {
      return this.nU;
   }

   public void bQ(boolean var1) {
      this.nU = var1;
   }
}
