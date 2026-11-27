package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bv;

public class ScriptPacketCombatEvent extends ScriptPacket<bv> {
   public ScriptPacketCombatEvent(bv var1) {
      super(var1);
   }

   public String getEventType() {
      return this.wrapped.diu != null ? this.wrapped.diu.name() : "";
   }

   public int getPlayerId() {
      return this.wrapped.div;
   }

   public int getEntityId() {
      return this.wrapped.diw;
   }
}
