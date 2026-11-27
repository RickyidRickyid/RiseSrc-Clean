package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.b;

public class ScriptPacketChatMessage extends ScriptPacket<b> {
   public ScriptPacketChatMessage(b var1) {
      super(var1);
   }

   public String getMessage() {
      return this.wrapped.getMessage();
   }
}
