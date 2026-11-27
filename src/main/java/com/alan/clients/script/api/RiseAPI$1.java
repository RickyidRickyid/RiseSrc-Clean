package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptModule;
import hackclient.rise.gj;
import hackclient.rise.gm;
import java.util.concurrent.atomic.AtomicReference;

class RiseAPI$1 extends gj {
   java.util.concurrent.atomic.AtomicReference val$scriptModuleReference;
   RiseAPI$1(RiseAPI var1, gm var2, AtomicReference var3) {
      super(var2);
      this.val$scriptModuleReference = var3;
   }

   @Override
   public void onEnable() {
      ScriptModule var1 = (ScriptModule)this.val$scriptModuleReference.get();
      if (var1 != null) {
         var1.call("onEnable");
      }
   }

   @Override
   public void onDisable() {
      ScriptModule var1 = (ScriptModule)this.val$scriptModuleReference.get();
      if (var1 != null) {
         var1.call("onDisable");
      }
   }
}
