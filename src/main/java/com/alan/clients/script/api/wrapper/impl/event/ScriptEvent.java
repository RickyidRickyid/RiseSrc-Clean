package com.alan.clients.script.api.wrapper.impl.event;

import com.alan.clients.script.api.wrapper.ScriptWrapper;
import hackclient.rise.Event;

public abstract class ScriptEvent<T extends Event> extends ScriptWrapper<T> {
   public ScriptEvent(T var1) {
      super((T)var1);
   }

   public abstract String getHandlerName();
}
