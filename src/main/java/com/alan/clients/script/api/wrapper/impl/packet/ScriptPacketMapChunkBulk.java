package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.aq;

public class ScriptPacketMapChunkBulk extends ScriptPacket<aq> {
   public ScriptPacketMapChunkBulk(aq var1) {
      super(var1);
   }

   public int getChunkCount() {
      return this.wrapped.getChunkCount();
   }
}
