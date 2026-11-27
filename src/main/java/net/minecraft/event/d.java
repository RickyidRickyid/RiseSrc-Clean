package net.minecraft.event;

import com.google.common.collect.Maps;
import java.util.Map;

public enum d {
   cOk("show_text", true),
   cOl("show_achievement", true),
   cOm("show_item", true),
   cOnn("show_entity", true);

   private static final Map<String, d> cOo = Maps.newHashMap();
   private final boolean cOp;
   private final String cOq;

   private d(String var3, boolean var4) {
      this.cOq = var3;
      this.cOp = var4;
   }

   public boolean adF() {
      return this.cOp;
   }

   public String adG() {
      return this.cOq;
   }

   public static d eq(String var0) {
      return cOo.get(var0);
   }

   static {
      for (d var3 : values()) {
         cOo.put(var3.adG(), var3);
      }
   }
}
