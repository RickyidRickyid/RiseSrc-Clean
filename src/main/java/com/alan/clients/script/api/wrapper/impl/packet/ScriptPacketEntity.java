package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.v;

public class ScriptPacketEntity extends ScriptPacket<v> {
   public ScriptPacketEntity(v var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.l(MC.bkd) != null ? this.wrapped.l(MC.bkd).getEntityId() : -1;
   }

   public boolean isOnGround() {
      return this.wrapped.ahH();
   }
}
