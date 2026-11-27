package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.ChatInputEvent;

public class ScriptServerJoinEvent extends ScriptEvent<ChatInputEvent> {
   public ScriptServerJoinEvent(ChatInputEvent var1) {
      super(var1);
   }

   public String getIp() {
      return this.wrapped.getIp();
   }

   public int getPort() {
      return this.wrapped.getPort();
   }

   @Override
   public String getHandlerName() {
      return "onServerJoin";
   }
}
