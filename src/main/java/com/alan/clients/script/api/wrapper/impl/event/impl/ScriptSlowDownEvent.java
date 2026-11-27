package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.CancellableScriptEvent;
import hackclient.rise.Event_en;

public class ScriptSlowDownEvent extends CancellableScriptEvent<Event_en> {
   public ScriptSlowDownEvent(Event_en var1) {
      super(var1);
   }

   public void setStrafeMultiplier(float var1) {
      this.wrapped.setStrafeMultiplier(var1);
   }

   public void setForwardMultiplier(float var1) {
      this.wrapped.setStrafeMultiplier(var1);
   }

   public float getStrafeMultiplier() {
      return this.wrapped.getStrafeMultiplier();
   }

   public float getForwardMultiplier() {
      return this.wrapped.getForwardMultiplier();
   }

   @Override
   public String getHandlerName() {
      return "onSlowDown";
   }
}
