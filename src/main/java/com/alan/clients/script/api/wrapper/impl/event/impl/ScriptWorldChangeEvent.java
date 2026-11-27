package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.fh;

public class ScriptWorldChangeEvent extends ScriptEvent<fh> {
   public ScriptWorldChangeEvent(fh var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onWorldChange";
   }
}
