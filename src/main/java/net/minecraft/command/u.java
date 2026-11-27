package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class u implements av {
   private static final Logger cru = LogManager.getLogger();
   private final Map<String, au> crv = Maps.newHashMap();
   private final Set<au> crw = Sets.newHashSet();

   @Override
   public int i(aw var1, String var2) {
      var2 = var2.trim();
      if (var2.startsWith("/")) {
         var2 = var2.substring(1);
      }

      String[] var3 = var2.split(" ");
      String var4 = var3[0];
      var3 = i(var3);
      au var5 = this.crv.get(var4);
      int var6 = this.a(var5, var3);
      int var7 = 0;
      if (var5 == null) {
         net.minecraft.util.t var8 = new net.minecraft.util.t("commands.generic.notFound");
         var8.asb().b(net.minecraft.util.an.dzn);
         var1.a(var8);
      } else if (var5.a(var1)) {
         if (var6 > -1) {
            List var14 = az.c(var1, var3[var6], Entity.class);
            String var9 = var3[var6];
            var1.a(ad.crF, var14.size());

            for (Entity var11 : var14) {
               var3[var6] = var11.UX().toString();
               if (this.a(var1, var3, var5, var2)) {
                  var7++;
               }
            }

            var3[var6] = var9;
         } else {
            var1.a(ad.crF, 1);
            if (this.a(var1, var3, var5, var2)) {
               var7++;
            }
         }
      } else {
         net.minecraft.util.t var15 = new net.minecraft.util.t("commands.generic.permission");
         var15.asb().b(net.minecraft.util.an.dzn);
         var1.a(var15);
      }

      var1.a(ad.crD, var7);
      return var7;
   }

   protected boolean a(aw var1, String[] var2, au var3, String var4) {
      try {
         var3.a(var1, var2);
         return true;
      } catch (bo var7) {
         net.minecraft.util.t var11 = new net.minecraft.util.t("commands.generic.usage", new net.minecraft.util.t(var7.getMessage(), var7.SO()));
         var11.asb().b(net.minecraft.util.an.dzn);
         var1.a(var11);
      } catch (n var8) {
         net.minecraft.util.t var10 = new net.minecraft.util.t(var8.getMessage(), var8.SO());
         var10.asb().b(net.minecraft.util.an.dzn);
         var1.a(var10);
      } catch (Throwable var9) {
         net.minecraft.util.t var6 = new net.minecraft.util.t("commands.generic.exception");
         var6.asb().b(net.minecraft.util.an.dzn);
         var1.a(var6);
         cru.warn("Couldn't process command: '" + var4 + "'");
      }

      return false;
   }

   public au b(au var1) {
      this.crv.put(var1.SJ(), var1);
      this.crw.add(var1);

      for (String var3 : var1.SF()) {
         au var4 = this.crv.get(var3);
         if (var4 == null || !var4.SJ().equals(var3)) {
            this.crv.put(var3, var1);
         }
      }

      return var1;
   }

   private static String[] i(String[] var0) {
      String[] var1 = new String[var0.length - 1];
      System.arraycopy(var0, 1, var1, 0, var0.length - 1);
      return var1;
   }

   @Override
   public List<String> a(aw var1, String var2, net.minecraft.util.b var3) {
      String[] var4 = var2.split(" ", -1);
      String var5 = var4[0];
      if (var4.length == 1) {
         ArrayList var9 = Lists.newArrayList();

         for (Entry var8 : this.crv.entrySet()) {
            if (a.N(var5, (String)var8.getKey()) && ((au)var8.getValue()).a(var1)) {
               var9.add((String)var8.getKey());
            }
         }

         return var9;
      } else {
         if (var4.length > 1) {
            au var6 = this.crv.get(var5);
            if (var6 != null && var6.a(var1)) {
               return var6.a(var1, i(var4), var3);
            }
         }

         return null;
      }
   }

   @Override
   public List<au> d(aw var1) {
      ArrayList var2 = Lists.newArrayList();

      for (au var4 : this.crw) {
         if (var4.a(var1)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   @Override
   public Map<String, au> SW() {
      return this.crv;
   }

   private int a(au var1, String[] var2) {
      if (var1 == null) {
         return -1;
      } else {
         for (int var3 = 0; var3 < var2.length; var3++) {
            if (var1.d(var2, var3) && az.dW(var2[var3])) {
               return var3;
            }
         }

         return -1;
      }
   }
}
