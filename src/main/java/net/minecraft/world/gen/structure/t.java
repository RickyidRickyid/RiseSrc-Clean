package net.minecraft.world.gen.structure;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class t {
   private static final Logger dTH = LogManager.getLogger();
   private static final Map<String, Class<? extends cb>> dTI = Maps.newHashMap();
   private static final Map<Class<? extends cb>, String> dTJ = Maps.newHashMap();
   private static final Map<String, Class<? extends y>> dTK = Maps.newHashMap();
   private static final Map<Class<? extends y>, String> dTL = Maps.newHashMap();

   private static void c(Class<? extends cb> var0, String var1) {
      dTI.put(var1, var0);
      dTJ.put(var0, var1);
   }

   static void d(Class<? extends y> var0, String var1) {
      dTK.put(var1, var0);
      dTL.put(var0, var1);
   }

   public static String a(cb var0) {
      return dTJ.get(var0.getClass());
   }

   public static String a(y var0) {
      return dTL.get(var0.getClass());
   }

   public static cb b(net.minecraft.nbt.n var0, World var1) {
      cb var2 = null;

      try {
         Class var3 = dTI.get(var0.eN("id"));
         if (var3 != null) {
            var2 = (cb)var3.newInstance();
         }
      } catch (Exception var4) {
         dTH.warn("Failed Start with id " + var0.eN("id"));
         var4.printStackTrace();
      }

      if (var2 != null) {
         var2.c(var1, var0);
      } else {
         dTH.warn("Skipping Structure with id " + var0.eN("id"));
      }

      return var2;
   }

   public static y c(net.minecraft.nbt.n var0, World var1) {
      y var2 = null;

      try {
         Class var3 = dTK.get(var0.eN("id"));
         if (var3 != null) {
            var2 = (y)var3.newInstance();
         }
      } catch (Exception var4) {
         dTH.warn("Failed Piece with id " + var0.eN("id"));
         var4.printStackTrace();
      }

      if (var2 != null) {
         var2.b(var1, var0);
      } else {
         dTH.warn("Skipping Piece with id " + var0.eN("id"));
      }

      return var2;
   }

   static {
      c(ah.class, "Mineshaft");
      c(v.class, "Village");
      c(j.class, "Fortress");
      c(n.class, "Stronghold");
      c(l.class, "Temple");
      c(bc.class, "Monument");
      ab.azG();
      cx.azW();
      ai.azH();
      cc.azR();
      a.azp();
      bd.azK();
   }
}
