package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.CancellableScriptEvent;
import com.alan.clients.script.api.wrapper.impl.packet.ScriptPacket;
import com.alan.clients.script.api.wrapper.impl.packet.ScriptPacketFactory;
import hackclient.rise.Event_fj;

public class ScriptPacketSendEvent extends CancellableScriptEvent<Event_fj> {
   private ScriptPacket<?> wrappedPacket;

   public ScriptPacketSendEvent(Event_fj var1) {
      super(var1);
      this.wrappedPacket = ScriptPacketFactory.wrap(var1.ds());
   }

   public String getPacketName() {
      return this.wrapped.ds().getClass().getSimpleName();
   }

   public String getPacketClassName() {
      return this.wrapped.ds().getClass().getName();
   }

   public boolean isPacket(String var1) {
      return this.wrappedPacket.isType(var1);
   }

   public ScriptPacket<?> getPacket() {
      return this.wrappedPacket;
   }

   @Override
   public String getHandlerName() {
      return "onPacketSend";
   }
}
