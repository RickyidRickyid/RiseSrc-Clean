package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.ah;

public class ScriptPacketEntityProperties extends ScriptPacket<ah> {
   public ScriptPacketEntityProperties(ah var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.getEntityId();
   }
}
