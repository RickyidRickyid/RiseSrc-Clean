package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_eh;

public class ScriptPostMotionEvent extends ScriptEvent<Event_eh> {
   public ScriptPostMotionEvent(Event_eh var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onPostMotion";
   }
}
