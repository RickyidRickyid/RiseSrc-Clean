package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bb;

public class ScriptPacketWindowProperty extends ScriptPacket<bb> {
   public ScriptPacketWindowProperty(bb var1) {
      super(var1);
   }

   public int getWindowId() {
      return this.wrapped.getWindowId();
   }

   public int getPropertyIndex() {
      return this.wrapped.ait();
   }

   public int getPropertyValue() {
      return this.wrapped.aiu();
   }
}
