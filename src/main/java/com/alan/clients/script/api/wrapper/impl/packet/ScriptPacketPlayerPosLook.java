package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.i;

public class ScriptPacketPlayerPosLook extends ScriptPacket<i> {
   public ScriptPacketPlayerPosLook(i var1) {
      super(var1);
   }

   public double getX() {
      return this.wrapped.getX();
   }

   public double getY() {
      return this.wrapped.getY();
   }

   public double getZ() {
      return this.wrapped.getZ();
   }

   public float getYaw() {
      return this.wrapped.getYaw();
   }

   public float getPitch() {
      return this.wrapped.getPitch();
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
}
