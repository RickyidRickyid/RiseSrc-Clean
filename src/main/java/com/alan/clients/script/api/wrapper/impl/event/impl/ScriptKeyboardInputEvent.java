package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_dx;

public class ScriptKeyboardInputEvent extends ScriptEvent<Event_dx> {
   public ScriptKeyboardInputEvent(Event_dx var1) {
      super(var1);
   }

   public int getKey() {
      return this.wrapped.cO();
   }

   @Override
   public String getHandlerName() {
      return "onKeyboardInput";
   }
}
