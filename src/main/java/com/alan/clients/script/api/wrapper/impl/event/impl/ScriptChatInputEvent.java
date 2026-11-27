package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.CancellableScriptEvent;
import hackclient.rise.Event_dq;

public class ScriptChatInputEvent extends CancellableScriptEvent<Event_dq> {
   public ScriptChatInputEvent(Event_dq var1) {
      super(var1);
   }

   public String getMessage() {
      return this.wrapped.getMessage();
   }

   @Override
   public String getHandlerName() {
      return "onChatInput";
   }
}
