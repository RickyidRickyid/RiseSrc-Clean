package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_ek;

public class ScriptPreUpdateEvent extends ScriptEvent<Event_ek> {
   public ScriptPreUpdateEvent(Event_ek var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onPreUpdate";
   }
}
