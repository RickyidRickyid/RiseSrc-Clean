package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.f;

public class ScriptPacketPosition extends ScriptPacket<f> {
   public ScriptPacketPosition(f var1) {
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

   public void setOnGround(boolean var1) {
      this.wrapped.setOnGround(var1);
   }
}
