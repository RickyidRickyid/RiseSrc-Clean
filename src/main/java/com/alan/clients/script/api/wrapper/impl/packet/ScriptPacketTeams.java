package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.br;

public class ScriptPacketTeams extends ScriptPacket<br> {
   public ScriptPacketTeams(br var1) {
      super(var1);
   }

   public String getName() {
      return this.wrapped.aiP();
   }

   public String getDisplayName() {
      return this.wrapped.aiQ();
   }

   public String getPrefix() {
      return this.wrapped.aiR();
   }

   public String getSuffix() {
      return this.wrapped.aiS();
   }

   public int getAction() {
      return this.wrapped.aiU();
   }

   public int getPlayerCount() {
      return this.wrapped.aiT() != null ? this.wrapped.aiT().size() : 0;
   }

   public int getFriendlyFireMode() {
      return this.wrapped.aiV();
   }
}
