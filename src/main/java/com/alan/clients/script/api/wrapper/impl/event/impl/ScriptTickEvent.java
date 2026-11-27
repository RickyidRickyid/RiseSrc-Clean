package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_ff;

public class ScriptTickEvent extends ScriptEvent<Event_ff> {
   public ScriptTickEvent(Event_ff var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onTick";
   }
}
