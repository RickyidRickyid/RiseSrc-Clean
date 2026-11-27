package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_eq;

public class ScriptWaterEvent extends ScriptEvent<Event_eq> {
   public ScriptWaterEvent(Event_eq var1) {
      super(var1);
   }

   public void setWater(boolean var1) {
      this.wrapped.setWater(var1);
   }

   public boolean isWater() {
      return this.wrapped.isWater();
   }

   @Override
   public String getHandlerName() {
      return "onWater";
   }
}
