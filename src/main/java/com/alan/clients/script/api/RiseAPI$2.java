package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptCommand;
import hackclient.rise.Command;
import java.util.concurrent.atomic.AtomicReference;

class RiseAPI$2 extends Command {
   java.util.concurrent.atomic.AtomicReference val$scriptCommandReference;
   RiseAPI$2(RiseAPI var1, String var2, String[] var3, AtomicReference var4) {
      super(var2, var3);
      this.val$scriptCommandReference = var4;
   }

   @Override
   public void execute(String[] var1) {
      ScriptCommand var2 = (ScriptCommand)this.val$scriptCommandReference.get();
      if (var2 != null) {
         var2.call("onExecute", var1);
      }
   }
}
