package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.ba;

public class ScriptPacketWindowItems extends ScriptPacket<ba> {
   public ScriptPacketWindowItems(ba var1) {
      super(var1);
   }

   public int getWindowId() {
      return this.wrapped.air();
   }

   public int getItemCount() {
      return this.wrapped.ais() != null ? this.wrapped.ais().length : 0;
   }
}
