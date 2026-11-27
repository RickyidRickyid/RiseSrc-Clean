package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bo;

public class ScriptPacketUpdateScore extends ScriptPacket<bo> {
   public ScriptPacketUpdateScore(bo var1) {
      super(var1);
   }

   public String getPlayerName() {
      return this.wrapped.getPlayerName();
   }

   public String getObjectiveName() {
      return this.wrapped.getObjectiveName();
   }

   public int getScoreValue() {
      return this.wrapped.getScoreValue();
   }

   public String getAction() {
      return this.wrapped.aiG() != null ? this.wrapped.aiG().name() : "";
   }
}
