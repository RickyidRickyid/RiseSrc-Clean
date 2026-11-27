package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.h;

public class ScriptPacketPosLook extends ScriptPacket<h> {
   public ScriptPacketPosLook(h var1) {
      super(var1);
   }

   public double getX() {
      return this.wrapped.agE();
   }

   public double getY() {
      return this.wrapped.agF();
   }

   public double getZ() {
      return this.wrapped.agG();
   }

   public float getYaw() {
      return this.wrapped.getYaw();
   }

   public float getPitch() {
      return this.wrapped.getPitch();
   }

   public boolean isOnGround() {
      return this.wrapped.isOnGround();
   }

   public void setX(double var1) {
      this.wrapped.x = var1;
   }

   public void setY(double var1) {
      this.wrapped.y = var1;
   }

   public void setZ(double var1) {
      this.wrapped.z = var1;
   }

   public void setYaw(float var1) {
      this.wrapped.gZ = var1;
   }

   public void setPitch(float var1) {
      this.wrapped.ha = var1;
   }

   public void setOnGround(boolean var1) {
      this.wrapped.setOnGround(var1);
   }
}
