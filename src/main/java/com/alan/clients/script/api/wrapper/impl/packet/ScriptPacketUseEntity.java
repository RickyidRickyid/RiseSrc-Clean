package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.c;

public class ScriptPacketUseEntity extends ScriptPacket<c> {
   public ScriptPacketUseEntity(c var1) {
      super(var1);
   }

   public String getAction() {
      return this.wrapped.agC().name();
   }

   public double getHitVecX() {
      return this.wrapped.la() != null ? this.wrapped.la().dDW : 0.0;
   }

   public double getHitVecY() {
      return this.wrapped.la() != null ? this.wrapped.la().dDX : 0.0;
   }

   public double getHitVecZ() {
      return this.wrapped.la() != null ? this.wrapped.la().dDY : 0.0;
   }
}
