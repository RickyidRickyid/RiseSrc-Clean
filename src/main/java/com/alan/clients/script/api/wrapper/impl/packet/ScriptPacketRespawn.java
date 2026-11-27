package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.h;

public class ScriptPacketRespawn extends ScriptPacket<h> {
   public ScriptPacketRespawn(h var1) {
      super(var1);
   }

   public int getDimensionId() {
      return this.wrapped.ahc();
   }

   public String getDifficulty() {
      return this.wrapped.agY().avM();
   }

   public String getGameType() {
      return this.wrapped.IR().getName();
   }
}
