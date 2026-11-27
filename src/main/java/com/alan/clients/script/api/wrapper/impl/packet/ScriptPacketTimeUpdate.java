package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.d;

public class ScriptPacketTimeUpdate extends ScriptPacket<d> {
   public ScriptPacketTimeUpdate(d var1) {
      super(var1);
   }

   public long getTotalWorldTime() {
      return this.wrapped.getTotalWorldTime();
   }

   public long getWorldTime() {
      return this.wrapped.getWorldTime();
   }
}
