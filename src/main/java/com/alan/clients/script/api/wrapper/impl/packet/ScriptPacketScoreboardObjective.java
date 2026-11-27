package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bn;

public class ScriptPacketScoreboardObjective extends ScriptPacket<bn> {
   public ScriptPacketScoreboardObjective(bn var1) {
      super(var1);
   }

   public String getObjectiveName() {
      return this.wrapped.getObjectiveName();
   }

   public String getObjectiveValue() {
      return this.wrapped.getObjectiveValue();
   }

   public int getAction() {
      return this.wrapped.aiE();
   }
}
