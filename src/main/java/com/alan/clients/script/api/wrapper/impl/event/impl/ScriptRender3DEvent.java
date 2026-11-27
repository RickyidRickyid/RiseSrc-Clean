package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.Event_fu;

public class ScriptRender3DEvent extends ScriptEvent<Event_fu> {
   public ScriptRender3DEvent(Event_fu var1) {
      super(var1);
   }

   public float getPartialTicks() {
      return this.wrapped.getPartialTicks();
   }

   @Override
   public String getHandlerName() {
      return "onRender3D";
   }
}
