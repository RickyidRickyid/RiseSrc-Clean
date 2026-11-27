package net.minecraft.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.InputStream;
import java.util.IllegalFormatException;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class cs {
   private static final Pattern dDs = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
   private static final Splitter dDt = Splitter.on('=').limit(2);
   private static final cs dDu = new cs();
   private final Map<String, String> dDv = Maps.newHashMap();
   private long dDw;

   public cs() {
      InputStream var1 = cs.class.getResourceAsStream("/assets/minecraft/lang/en_US.lang");

      for (String var3 : IOUtils.readLines(var1, Charsets.UTF_8)) {
         if (!var3.isEmpty() && var3.charAt(0) != '#') {
            String[] var4 = (String[])Iterables.toArray(dDt.split(var3), String.class);
            if (var4 != null && var4.length == 2) {
               String var5 = var4[0];
               String var6 = dDs.matcher(var4[1]).replaceAll("%$1s");
               this.dDv.put(var5, var6);
            }
         }
      }

      this.dDw = System.currentTimeMillis();
   }

   static cs auu() {
      return dDu;
   }

   public static synchronized void s(Map<String, String> var0) {
      dDu.dDv.clear();
      dDu.dDv.putAll(var0);
      dDu.dDw = System.currentTimeMillis();
   }

   public synchronized String gr(String var1) {
      return this.gs(var1);
   }

   public synchronized String e(String var1, Object... var2) {
      String var3 = this.gs(var1);

      try {
         return String.format(var3, var2);
      } catch (IllegalFormatException var5) {
         return "Format error: " + var3;
      }
   }

   private String gs(String var1) {
      String var2 = this.dDv.get(var1);
      return var2 == null ? var1 : var2;
   }

   public synchronized boolean gt(String var1) {
      return this.dDv.containsKey(var1);
   }

   public long auv() {
      return this.dDw;
   }
}
