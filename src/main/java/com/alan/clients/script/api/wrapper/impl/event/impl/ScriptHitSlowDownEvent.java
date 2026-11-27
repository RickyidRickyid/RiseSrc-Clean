package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_ed;

public class ScriptHitSlowDownEvent extends ScriptEvent<Event_ed> {
   public ScriptHitSlowDownEvent(Event_ed var1) {
      super(var1);
   }

   public void setSlowDown(double var1) {
      this.wrapped.setSlowDown(var1);
   }

   public void setSprint(boolean var1) {
      this.wrapped.setSprint(var1);
   }

   public double getSlowDown() {
      return this.wrapped.getSlowDown();
   }

   public boolean isSprint() {
      return this.wrapped.isSprint();
   }

   @Override
   public String getHandlerName() {
      return "onHitSlowDown";
   }
}
