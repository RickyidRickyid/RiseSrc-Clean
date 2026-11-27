package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.ex;

public class ScriptGameEvent extends ScriptEvent<ex> {
   public ScriptGameEvent(ex var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onGame";
   }
}
