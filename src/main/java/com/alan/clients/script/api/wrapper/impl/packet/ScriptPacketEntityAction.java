package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.n;

public class ScriptPacketEntityAction extends ScriptPacket<n> {
   public ScriptPacketEntityAction(n var1) {
      super(var1);
   }

   public String getAction() {
      return this.wrapped.agN().name();
   }

   public int getAuxData() {
      return this.wrapped.getAuxData();
   }
}
