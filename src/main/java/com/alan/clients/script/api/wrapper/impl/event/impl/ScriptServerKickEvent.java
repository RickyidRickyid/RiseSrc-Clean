package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_fc;

public class ScriptServerKickEvent extends ScriptEvent<Event_fc> {
   public ScriptServerKickEvent(Event_fc var1) {
      super(var1);
   }

   public String[] getReason() {
      return this.wrapped.dn().toArray(new String[0]);
   }

   @Override
   public String getHandlerName() {
      return "onServerKick";
   }
}
