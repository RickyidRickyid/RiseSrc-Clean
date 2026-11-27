package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bi;

public class ScriptPacketPlayerListItem extends ScriptPacket<bi> {
   public ScriptPacketPlayerListItem(bi var1) {
      super(var1);
   }

   public String getAction() {
      return this.wrapped.aiA() != null ? this.wrapped.aiA().name() : "";
   }

   public int getEntryCount() {
      return this.wrapped.aiz() != null ? this.wrapped.aiz().size() : 0;
   }
}
