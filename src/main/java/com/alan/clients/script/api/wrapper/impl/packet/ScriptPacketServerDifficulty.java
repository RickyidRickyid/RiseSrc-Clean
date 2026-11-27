package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bu;

public class ScriptPacketServerDifficulty extends ScriptPacket<bu> {
   public ScriptPacketServerDifficulty(bu var1) {
      super(var1);
   }

   public String getDifficulty() {
      return this.wrapped.agY() != null ? this.wrapped.agY().avM() : "";
   }

   public boolean isDifficultyLocked() {
      return this.wrapped.isDifficultyLocked();
   }
}
