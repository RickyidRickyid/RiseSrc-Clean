package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.n;

public class ScriptPacketSpawnPlayer extends ScriptPacket<n> {
   public ScriptPacketSpawnPlayer(n var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.getEntityID();
   }

   public String getPlayerUUID() {
      return this.wrapped.ahi() != null ? this.wrapped.ahi().toString() : "";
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

   public float getYaw() {
      return (float)this.wrapped.ahj() * 360.0F / 256.0F;
   }

   public float getPitch() {
      return (float)this.wrapped.ahk() * 360.0F / 256.0F;
   }
}
