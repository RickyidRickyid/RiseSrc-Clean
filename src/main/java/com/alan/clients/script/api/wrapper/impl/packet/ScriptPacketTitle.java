package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.ca;

public class ScriptPacketTitle extends ScriptPacket<ca> {
   public ScriptPacketTitle(ca var1) {
      super(var1);
   }

   @Override
   public String getType() {
      return this.wrapped.ajb() != null ? this.wrapped.ajb().name() : "";
   }

   public String getMessage() {
      return this.wrapped.ajc() != null ? this.wrapped.ajc().asc() : "";
   }

   public int getFadeInTime() {
      return this.wrapped.getFadeInTime();
   }

   public int getDisplayTime() {
      return this.wrapped.getDisplayTime();
   }

   public int getFadeOutTime() {
      return this.wrapped.getFadeOutTime();
   }
}
