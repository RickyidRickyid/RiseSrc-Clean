package com.alan.clients.script.api.wrapper.impl;

import com.alan.clients.script.api.wrapper.ScriptHandlerWrapper;
import hackclient.rise.Command;
import hackclient.rise.a;

public final class ScriptCommand extends ScriptHandlerWrapper<Command> {
   public ScriptCommand(Command var1) {
      super(var1);
   }

   public void unregister() {
      a.a.i().aQ().remove(this.wrapped);
   }

   public String getName() {
      return this.wrapped.getExpressions()[0];
   }

   public String getDescription() {
      return this.wrapped.getDescription();
   }
}
