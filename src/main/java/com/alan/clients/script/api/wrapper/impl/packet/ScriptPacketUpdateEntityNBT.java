package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.cf;

public class ScriptPacketUpdateEntityNBT extends ScriptPacket<cf> {
   public ScriptPacketUpdateEntityNBT(cf var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.l(MC.bkd) != null ? this.wrapped.l(MC.bkd).getEntityId() : -1;
   }
}
