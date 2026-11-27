package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.al;

public class ScriptPacketMultiBlockChange extends ScriptPacket<al> {
   public ScriptPacketMultiBlockChange(al var1) {
      super(var1);
   }

   public int getChangedBlockCount() {
      return this.wrapped.ahU() != null ? this.wrapped.ahU().length : 0;
   }
}
