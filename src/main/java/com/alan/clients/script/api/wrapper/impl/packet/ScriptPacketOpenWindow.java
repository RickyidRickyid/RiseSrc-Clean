package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.ax;

public class ScriptPacketOpenWindow extends ScriptPacket<ax> {
   public ScriptPacketOpenWindow(ax var1) {
      super(var1);
   }

   public int getWindowId() {
      return this.wrapped.getWindowId();
   }

   public String getGuiId() {
      return this.wrapped.getGuiId();
   }

   public String getWindowTitle() {
      return this.wrapped.ain() != null ? this.wrapped.ain().asc() : "";
   }

   public int getSlotCount() {
      return this.wrapped.getSlotCount();
   }

   public boolean hasSlots() {
      return this.wrapped.hasSlots();
   }
}
