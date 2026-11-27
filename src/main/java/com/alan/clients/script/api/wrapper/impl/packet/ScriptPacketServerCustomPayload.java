package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bs;

public class ScriptPacketServerCustomPayload extends ScriptPacket<bs> {
   public ScriptPacketServerCustomPayload(bs var1) {
      super(var1);
   }

   public String getChannelName() {
      return this.wrapped.getChannelName();
   }
}
