package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bh;

public class ScriptPacketStatistics extends ScriptPacket<bh> {
   public ScriptPacketStatistics(bh var1) {
      super(var1);
   }

   public int getEntryCount() {
      return this.wrapped.aiy() != null ? this.wrapped.aiy().size() : 0;
   }
}
