package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.z;

public class ScriptPacketClientStatus extends ScriptPacket<z> {
   public ScriptPacketClientStatus(z var1) {
      super(var1);
   }

   public String getStatus() {
      return this.wrapped.agT().name();
   }
}
