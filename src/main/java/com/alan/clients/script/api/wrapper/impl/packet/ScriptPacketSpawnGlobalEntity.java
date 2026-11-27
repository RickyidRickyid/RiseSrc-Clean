package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.aw;

public class ScriptPacketSpawnGlobalEntity extends ScriptPacket<aw> {
   public ScriptPacketSpawnGlobalEntity(aw var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.aii();
   }

   public double getX() {
      return (double)this.wrapped.aij() / 32.0;
   }

   public double getY() {
      return (double)this.wrapped.aik() / 32.0;
   }

   public double getZ() {
      return (double)this.wrapped.ail() / 32.0;
   }

   public int getEntityType() {
      return this.wrapped.aim();
   }
}
