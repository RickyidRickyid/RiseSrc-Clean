package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.ft;

public class ScriptRender2DEvent extends ScriptEvent<ft> {
   public ScriptRender2DEvent(ft var1) {
      super(var1);
   }

   public float getPartialTicks() {
      return this.wrapped.getPartialTicks();
   }

   public int getScaledWidth() {
      return this.wrapped.dz().getScaledWidth();
   }

   public int getScaledHeight() {
      return this.wrapped.dz().getScaledHeight();
   }

   public int getScaleFactor() {
      return this.wrapped.dz().getScaleFactor();
   }

   @Override
   public String getHandlerName() {
      return "onRender2D";
   }
}
