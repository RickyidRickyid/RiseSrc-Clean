package net.minecraft.event;

import com.google.common.collect.Maps;
import java.util.Map;

public enum b {
   cNY("open_url", true),
   cNZ("open_file", false),
   cOa("run_command", true),
   cOb("twitch_user_info", false),
   cOc("suggest_command", true),
   cOd("change_page", true);

   private static final Map<String, b> cOe = Maps.newHashMap();
   private final boolean cOf;
   private final String cOg;

   private b(String var3, boolean var4) {
      this.cOg = var3;
      this.cOf = var4;
   }

   public boolean adF() {
      return this.cOf;
   }

   public String adG() {
      return this.cOg;
   }

   public static b ep(String var0) {
      return cOe.get(var0);
   }

   static {
      for (b var3 : values()) {
         cOe.put(var3.adG(), var3);
      }
   }
}
