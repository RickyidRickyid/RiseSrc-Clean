package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.q;

public class ScriptPacketSpawnMob extends ScriptPacket<q> {
   public ScriptPacketSpawnMob(q var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.getEntityID();
   }

   public int getEntityType() {
      return this.wrapped.getEntityType();
   }

   public double getX() {
      return (double)this.wrapped.xf() / 32.0;
   }

   public double getY() {
      return (double)this.wrapped.xg() / 32.0;
   }

   public double getZ() {
      return (double)this.wrapped.xj() / 32.0;
   }

   public double getVelocityX() {
      return (double)this.wrapped.ahv() / 8000.0;
   }

   public double getVelocityY() {
      return (double)this.wrapped.ahw() / 8000.0;
   }

   public double getVelocityZ() {
      return (double)this.wrapped.ahx() / 8000.0;
   }

   public float getYaw() {
      return (float)this.wrapped.ahj() * 360.0F / 256.0F;
   }

   public float getPitch() {
      return (float)this.wrapped.ahk() * 360.0F / 256.0F;
   }

   public float getHeadPitch() {
      return (float)this.wrapped.ahy() * 360.0F / 256.0F;
   }
}
