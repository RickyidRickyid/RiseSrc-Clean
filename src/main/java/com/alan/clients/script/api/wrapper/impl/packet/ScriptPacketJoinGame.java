package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.b;

public class ScriptPacketJoinGame extends ScriptPacket<b> {
   public ScriptPacketJoinGame(b var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.getEntityId();
   }

   public boolean isHardcoreMode() {
      return this.wrapped.isHardcoreMode();
   }

   public String getGameType() {
      return this.wrapped.IR().getName();
   }

   public int getDimension() {
      return this.wrapped.getDimension();
   }

   public String getDifficulty() {
      return this.wrapped.agY().avM();
   }

   public int getMaxPlayers() {
      return this.wrapped.getMaxPlayers();
   }

   public boolean isReducedDebugInfo() {
      return this.wrapped.isReducedDebugInfo();
   }
}
