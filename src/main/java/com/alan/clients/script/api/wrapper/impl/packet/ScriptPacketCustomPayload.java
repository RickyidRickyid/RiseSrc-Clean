package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.ab;

public class ScriptPacketCustomPayload extends ScriptPacket<ab> {
   public ScriptPacketCustomPayload(ab var1) {
      super(var1);
   }

   public String getChannelName() {
      return this.wrapped.getChannelName();
   }

   public void setChannel(String var1) {
      this.wrapped.setChannel(var1);
   }
}
