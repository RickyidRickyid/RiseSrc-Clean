package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.ce;

public class ScriptPacketResourcePackSend extends ScriptPacket<ce> {
   public ScriptPacketResourcePackSend(ce var1) {
      super(var1);
   }

   public String getURL() {
      return this.wrapped.getURL();
   }

   public String getHash() {
      return this.wrapped.getHash();
   }
}
