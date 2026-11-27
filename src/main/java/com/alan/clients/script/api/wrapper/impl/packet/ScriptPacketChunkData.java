package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.aj;

public class ScriptPacketChunkData extends ScriptPacket<aj> {
   public ScriptPacketChunkData(aj var1) {
      super(var1);
   }

   public int getChunkX() {
      return this.wrapped.getChunkX();
   }

   public int getChunkZ() {
      return this.wrapped.getChunkZ();
   }

   public boolean isFullChunk() {
      return this.wrapped.ahT();
   }
}
