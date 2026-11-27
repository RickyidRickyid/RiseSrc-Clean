package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.e;

public class ScriptPacketPlayer extends ScriptPacket<e> {
   public ScriptPacketPlayer(e var1) {
      super(var1);
   }

   public boolean isOnGround() {
      return this.wrapped.isOnGround();
   }

   public boolean isMoving() {
      return this.wrapped.isMoving();
   }

   public boolean isRotating() {
      return this.wrapped.agH();
   }

   public void setOnGround(boolean var1) {
      this.wrapped.setOnGround(var1);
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
}
