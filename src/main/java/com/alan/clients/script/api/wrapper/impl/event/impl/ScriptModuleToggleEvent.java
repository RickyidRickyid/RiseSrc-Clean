package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.ScriptModule;
import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.ModuleToggleEvent;

public class ScriptModuleToggleEvent extends ScriptEvent<ModuleToggleEvent> {
   public ScriptModuleToggleEvent(ModuleToggleEvent var1) {
      super(var1);
   }

   public ScriptModule getModule() {
      return new ScriptModule(this.wrapped.dm());
   }

   @Override
   public String getHandlerName() {
      return "onModuleToggle";
   }
}
