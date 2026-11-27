package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Map;

public enum cq {
   dDl("legacy"),
   dDm("mojang");

   private static final Map<String, cq> dDn = Maps.newHashMap();
   private final String dDo;

   private cq(String var3) {
      this.dDo = var3;
   }

   public static cq gn(String var0) {
      return dDn.get(var0.toLowerCase());
   }

   static {
      for (cq var3 : values()) {
         dDn.put(var3.dDo, var3);
      }
   }
}
