package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.p;

public class ScriptPacketSpawnObject extends ScriptPacket<p> {
   public ScriptPacketSpawnObject(p var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.getEntityID();
   }

   public int getObjectType() {
      return this.wrapped.ahs();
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

   public double getSpeedX() {
      return (double)this.wrapped.ahn() / 8000.0;
   }

   public double getSpeedY() {
      return (double)this.wrapped.aho() / 8000.0;
   }

   public double getSpeedZ() {
      return (double)this.wrapped.ahp() / 8000.0;
   }
}
