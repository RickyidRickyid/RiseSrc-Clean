package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_dr;

public class ScriptClickEvent extends ScriptEvent<Event_dr> {
   public ScriptClickEvent(Event_dr var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onClick";
   }
}
