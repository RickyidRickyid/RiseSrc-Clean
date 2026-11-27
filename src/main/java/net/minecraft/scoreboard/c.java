package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.Map;

public enum c {
   dmO("integer"),
   dmP("hearts");

   private static final Map<String, c> dmQ = Maps.newHashMap();
   private final String dmR;

   private c(String var3) {
      this.dmR = var3;
   }

   public String akV() {
      return this.dmR;
   }

   public static c fm(String var0) {
      c var1 = dmQ.get(var0);
      return var1 == null ? dmO : var1;
   }

   static {
      for (c var3 : values()) {
         dmQ.put(var3.akV(), var3);
      }
   }
}
