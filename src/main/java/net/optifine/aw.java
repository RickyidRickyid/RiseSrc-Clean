package net.optifine;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class aw {
   private static final Splitter egD = Splitter.on('=').limit(2);
   private static final Pattern egE = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");

   public static void aCm() {
      Map var0 = I18n.PV();
      ArrayList var1 = new ArrayList();
      String var2 = "optifine/lang/";
      String var3 = "en_US";
      String var4 = ".lang";
      var1.add("optifine/lang/en_US.lang");
      if (!net.minecraft.src.a.apt().cly.equals("en_US")) {
         var1.add("optifine/lang/" + net.minecraft.src.a.apt().cly + ".lang");
      }

      String[] var5 = var1.toArray(new String[var1.size()]);
      a(net.minecraft.src.a.aoC(), var5, var0);
      IResourcePack[] var6 = net.minecraft.src.a.aoA();

      for (int var7 = 0; var7 < var6.length; var7++) {
         IResourcePack var8 = var6[var7];
         a(var8, var5, var0);
      }
   }

   private static void a(IResourcePack var0, String[] var1, Map var2) {
      try {
         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            ResourceLocation var5 = new ResourceLocation(var4);
            if (var0.s(var5)) {
               InputStream var6 = var0.r(var5);
               if (var6 != null) {
                  a(var6, var2);
               }
            }
         }
      } catch (IOException var7) {
         var7.printStackTrace();
      }
   }

   public static void a(InputStream var0, Map var1) {
      for (String var3 : IOUtils.readLines(var0, Charsets.UTF_8)) {
         if (!var3.isEmpty() && var3.charAt(0) != '#') {
            String[] var4 = (String[])Iterables.toArray(egD.split(var3), String.class);
            if (var4 != null && var4.length == 2) {
               String var5 = var4[0];
               String var6 = egE.matcher(var4[1]).replaceAll("%$1s");
               var1.put(var5, var6);
            }
         }
      }
   }

   public static String cf(String var0) {
      return I18n.b(var0);
   }

   public static String ae(String var0, String var1) {
      String var2 = I18n.b(var0);
      return var2 != null && !var2.equals(var0) ? var2 : var1;
   }

   public static String aCn() {
      return I18n.b("options.on");
   }

   public static String aCo() {
      return I18n.b("options.off");
   }

   public static String aCp() {
      return I18n.b("options.graphics.fast");
   }

   public static String aCq() {
      return I18n.b("options.graphics.fancy");
   }

   public static String aCr() {
      return I18n.b("generator.default");
   }
}
