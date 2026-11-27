package net.minecraft.client.resources;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class Locale {
   private static final Splitter cgB = Splitter.on('=').limit(2);
   private static final Pattern cgC = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
   Map<String, String> cgD = Maps.newHashMap();
   private boolean cgE;

   public synchronized void a(IResourceManager var1, List<String> var2) {
      this.cgD.clear();

      for (String var4 : var2) {
         String var5 = String.format("lang/%s.lang", var4);

         for (String var7 : var1.PT()) {
            try {
               this.x(var1.w(new ResourceLocation(var7, var5)));
            } catch (IOException var9) {
            }
         }
      }

      this.Qf();
   }

   public boolean Bk() {
      return this.cgE;
   }

   private void Qf() {
      this.cgE = false;
      int var1 = 0;
      int var2 = 0;

      for (String var4 : this.cgD.values()) {
         int var5 = var4.length();
         var2 += var5;

         for (int var6 = 0; var6 < var5; var6++) {
            if (var4.charAt(var6) >= 256) {
               var1++;
            }
         }
      }

      float var7 = (float)var1 / (float)var2;
      this.cgE = (double)var7 > 0.1;
   }

   private void x(List<IResource> var1) {
      for (IResource var3 : var1) {
         InputStream var4 = var3.getInputStream();

         try {
            this.e(var4);
         } finally {
            IOUtils.closeQuietly(var4);
         }
      }
   }

   private void e(InputStream var1) {
      for (String var3 : IOUtils.readLines(var1, Charsets.UTF_8)) {
         if (!var3.isEmpty() && var3.charAt(0) != '#') {
            String[] var4 = (String[])Iterables.toArray(cgB.split(var3), String.class);
            if (var4 != null && var4.length == 2) {
               String var5 = var4[0];
               String var6 = cgC.matcher(var4[1]).replaceAll("%$1s");
               this.cgD.put(var5, var6);
            }
         }
      }
   }

   private String dB(String var1) {
      String var2 = this.cgD.get(var1);
      return var2 == null ? var1 : var2;
   }

   public String c(String var1, Object[] var2) {
      String var3 = this.dB(var1);

      try {
         return String.format(var3, var2);
      } catch (IllegalFormatException var5) {
         return "Format error: " + var3;
      }
   }
}
