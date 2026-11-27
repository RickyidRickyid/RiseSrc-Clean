package net.minecraft.profiler;

import com.google.common.collect.Maps;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.UUID;
import java.util.Map.Entry;

public class b {
   final Map<String, Object> dkX = Maps.newHashMap();
   final Map<String, Object> dkY = Maps.newHashMap();
   final String dkZ = UUID.randomUUID().toString();
   final URL dla;
   final a dlb;
   private final Timer dlc = new Timer("Snooper Timer", true);
   final Object dld = new Object();
   private final long dle;
   private boolean cDk;
   int dlf;

   public b(String var1, a var2, long var3) {
      try {
         this.dla = new URL("http://snoop.minecraft.net/" + var1 + "?version=2");
      } catch (MalformedURLException var6) {
         throw new IllegalArgumentException();
      }

      this.dlb = var2;
      this.dle = var3;
   }

   public void ajX() {
      if (!this.cDk) {
         this.cDk = true;
         this.ajY();
         this.dlc.schedule(new c(this), 0L, 900000L);
      }
   }

   private void ajY() {
      this.ajZ();
      this.c("snooper_token", this.dkZ);
      this.d("snooper_token", this.dkZ);
      this.d("os_name", System.getProperty("os.name"));
      this.d("os_version", System.getProperty("os.version"));
      this.d("os_architecture", System.getProperty("os.arch"));
      this.d("java_version", System.getProperty("java.version"));
      this.c("version", "1.8.9");
      this.dlb.b(this);
   }

   private void ajZ() {
      RuntimeMXBean var1 = ManagementFactory.getRuntimeMXBean();
      List var2 = var1.getInputArguments();
      int var3 = 0;

      for (String var5 : var2) {
         if (var5.startsWith("-X")) {
            this.c("jvm_arg[" + var3++ + "]", var5);
         }
      }

      this.c("jvm_args", var3);
   }

   public void aka() {
      this.d("memory_total", Runtime.getRuntime().totalMemory());
      this.d("memory_max", Runtime.getRuntime().maxMemory());
      this.d("memory_free", Runtime.getRuntime().freeMemory());
      this.d("cpu_cores", Runtime.getRuntime().availableProcessors());
      this.dlb.a(this);
   }

   public void c(String var1, Object var2) {
      synchronized (this.dld) {
         this.dkY.put(var1, var2);
      }
   }

   public void d(String var1, Object var2) {
      synchronized (this.dld) {
         this.dkX.put(var1, var2);
      }
   }

   public Map<String, String> akb() {
      LinkedHashMap var1 = Maps.newLinkedHashMap();
      synchronized (this.dld) {
         this.aka();

         for (Entry var4 : this.dkX.entrySet()) {
            var1.put((String)var4.getKey(), var4.getValue().toString());
         }

         for (Entry var8 : this.dkY.entrySet()) {
            var1.put((String)var8.getKey(), var8.getValue().toString());
         }

         return var1;
      }
   }

   public boolean akc() {
      return this.cDk;
   }

   public void akd() {
      this.dlc.cancel();
   }

   public String ake() {
      return this.dkZ;
   }

   public long akf() {
      return this.dle;
   }
}
