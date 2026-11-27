package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bc;

public class ScriptPacketServerTransaction extends ScriptPacket<bc> {
   public ScriptPacketServerTransaction(bc var1) {
      super(var1);
   }

   public int getWindowId() {
      return this.wrapped.getWindowId();
   }

   public short getActionNumber() {
      return this.wrapped.getActionNumber();
   }

   public boolean isAccepted() {
      return this.wrapped.aiv();
   }
}
