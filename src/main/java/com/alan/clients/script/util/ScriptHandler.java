package com.alan.clients.script.util;

import hackclient.rise.ChatUtil;
import java.util.HashMap;
import java.util.Map;
import org.openjdk.nashorn.api.scripting.JSObject;
import org.openjdk.nashorn.internal.runtime.ECMAException;

public class ScriptHandler {
   private final Map<String, JSObject> functionRegistry = new HashMap<>();

   public void handle(String var1, JSObject var2) {
      this.functionRegistry.put(var1, var2);
   }

   public void unhandle(String var1) {
      this.functionRegistry.remove(var1);
   }

   public void call(String var1, Object... var2) {
      JSObject var3 = this.functionRegistry.get(var1);
      if (var3 != null) {
         try {
            var3.call(this, var2);
         } catch (ECMAException var5) {
            ChatUtil.b(var5.toString());
         } catch (Exception var6) {
            var6.printStackTrace();
            ChatUtil.b("A script threw an exception, stacktrace printed.");
         }
      }
   }
}
