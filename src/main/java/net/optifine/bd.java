package net.optifine;

import hackclient.rise.fh;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class bd {
   private static final Map<String, bf> eha = new HashMap<>();
   private static boolean dj = false;
   private static RenderGlobal bke;
   private static final be ehb = new be();
   private static TileEntityRendererDispatcher ehc;
   private static final bh ehd = new bh();
   private static boolean ehe = false;
   public static final String ehf = ".png";
   public static final String ehg = ".properties";
   public static final String ehh = "textures/entity/";
   public static final String ehi = "textures/painting/";
   public static final String ehj = "textures/";
   public static final String ehk = "optifine/random/";
   public static final String ehl = "mcpatcher/mob/";
   private static final String[] ehm = new String[]{
      "_armor", "_eyes", "_exploding", "_shooting", "_fur", "_eyes", "_invulnerable", "_angry", "_tame", "_collar"
   };
   private static final String ehn = "horse/";
   private static final String[] eho = (String[])net.optifine.reflect.n.a(null, net.minecraft.entity.passive.f.class, String[].class, 0);
   private static final String[] ehp = (String[])net.optifine.reflect.n.a(null, net.minecraft.entity.passive.f.class, String[].class, 1);

   public static void a(Entity var0, World var1) {
      if (var1 != null) {
         net.minecraft.entity.a var2 = var0.Ub();
         var2.cuN = var0.yY();
         var2.cuM = var1.aF(var2.cuN);
         UUID var3 = var0.UX();
         if (var0 instanceof net.minecraft.entity.passive.z) {
            a(var3, (net.minecraft.entity.passive.z)var0);
         }
      }
   }

   public static void b(Entity var0, World var1) {
   }

   private static void a(UUID var0, net.minecraft.entity.passive.z var1) {
      if (net.optifine.util.n.o(var0) instanceof net.minecraft.entity.passive.z var3) {
         int var4 = var3.acc();
         var1.fA(var4);
         int var5 = net.optifine.reflect.g.a(var3, net.optifine.reflect.g.eun, 0);
         net.optifine.reflect.g.b(var1, net.optifine.reflect.g.eun, var5);
         int var6 = net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euo, 0);
         net.optifine.reflect.g.b(var1, net.optifine.reflect.g.euo, var6);
      }
   }

   public static void a(World var0, World var1) {
      hackclient.rise.a.a.e().d(new fh());
      if (var1 != null) {
         for (Object var4 : var1.awm()) {
            Entity var5 = (Entity)var4;
            a(var5, var1);
         }
      }

      ehb.aI(null);
      ehd.h(null);
   }

   public static ResourceLocation I(ResourceLocation var0) {
      if (!dj) {
         return var0;
      } else if (ehe) {
         return var0;
      } else {
         ResourceLocation var5;
         try {
            ehe = true;
            at var2 = aCu();
            if (var2 == null) {
               return var0;
            }

            String var12 = var0.aum();
            if (var12.startsWith("horse/")) {
               var12 = K(var12, "horse/".length());
            }

            if (var12.startsWith("textures/entity/") || var12.startsWith("textures/painting/")) {
               bf var4 = eha.get(var12);
               if (var4 == null) {
                  return var0;
               }

               return var4.a(var0, var2);
            }

            var5 = var0;
         } catch (Exception var10) {
            return var0;
         } finally {
            ehe = false;
         }

         return var5;
      }
   }

   private static String K(String var0, int var1) {
      if (eho != null && ehp != null) {
         for (int var2 = 0; var2 < ehp.length; var2++) {
            String var3 = ehp[var2];
            if (var0.startsWith(var3, var1)) {
               return eho[var2];
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static at aCu() {
      if (bke.bSh != null) {
         ehb.aI(bke.bSh);
         return ehb;
      } else {
         if (ehc.ceC != null) {
            net.minecraft.tileentity.d var0 = ehc.ceC;
            if (var0.df() != null) {
               ehd.h(var0);
               return ehd;
            }
         }

         return null;
      }
   }

   private static bf b(ResourceLocation var0, boolean var1) {
      String var2 = var0.aum();
      ResourceLocation var3 = c(var0, var1);
      if (var3 != null) {
         bf var4 = a(var3, var0);
         if (var4 != null) {
            return var4;
         }
      }

      ResourceLocation[] var5 = e(var0, var1);
      return var5 == null ? null : new bf(var2, var5);
   }

   private static bf a(ResourceLocation var0, ResourceLocation var1) {
      try {
         String var2 = var0.aum();
         fQ(var1.aum() + ", properties: " + var2);
         InputStream var3 = net.minecraft.src.a.u(var0);
         if (var3 == null) {
            warn("Properties not found: " + var2);
            return null;
         } else {
            net.optifine.util.af var4 = new net.optifine.util.af();
            var4.load(var3);
            var3.close();
            bf var5 = new bf(var4, var2, var1);
            return !var5.ha(var2) ? null : var5;
         }
      } catch (FileNotFoundException var6) {
         warn("File not found: " + var1.aum());
         return null;
      } catch (IOException var7) {
         var7.printStackTrace();
         return null;
      }
   }

   private static ResourceLocation c(ResourceLocation var0, boolean var1) {
      ResourceLocation var2 = d(var0, var1);
      if (var2 == null) {
         return null;
      } else {
         String var3 = var2.aun();
         String var4 = var2.aum();
         String var5 = net.optifine.util.aj.ay(var4, ".png");
         String var6 = var5 + ".properties";
         ResourceLocation var7 = new ResourceLocation(var3, var6);
         if (net.minecraft.src.a.F(var7)) {
            return var7;
         } else {
            String var8 = hK(var5);
            if (var8 == null) {
               return null;
            } else {
               ResourceLocation var9 = new ResourceLocation(var3, var8 + ".properties");
               return net.minecraft.src.a.F(var9) ? var9 : null;
            }
         }
      }
   }

   protected static ResourceLocation d(ResourceLocation var0, boolean var1) {
      String var2 = var0.aun();
      String var3 = var0.aum();
      String var4 = "textures/";
      String var5 = "optifine/random/";
      if (var1) {
         var4 = "textures/entity/";
         var5 = "mcpatcher/mob/";
      }

      if (!var3.startsWith(var4)) {
         return null;
      } else {
         String var6 = net.optifine.util.aj.i(var3, var4, var5);
         return new ResourceLocation(var2, var6);
      }
   }

   private static String hJ(String var0) {
      return var0.startsWith("optifine/random/")
         ? net.optifine.util.aj.i(var0, "optifine/random/", "textures/")
         : (var0.startsWith("mcpatcher/mob/") ? net.optifine.util.aj.i(var0, "mcpatcher/mob/", "textures/entity/") : null);
   }

   protected static ResourceLocation b(ResourceLocation var0, int var1) {
      if (var0 == null) {
         return null;
      } else {
         String var2 = var0.aum();
         int var3 = var2.lastIndexOf(46);
         if (var3 < 0) {
            return null;
         } else {
            String var4 = var2.substring(0, var3);
            String var5 = var2.substring(var3);
            String var6 = var4 + var1 + var5;
            return new ResourceLocation(var0.aun(), var6);
         }
      }
   }

   private static String hK(String var0) {
      for (int var1 = 0; var1 < ehm.length; var1++) {
         String var2 = ehm[var1];
         if (var0.endsWith(var2)) {
            return net.optifine.util.aj.ay(var0, var2);
         }
      }

      return null;
   }

   private static ResourceLocation[] e(ResourceLocation var0, boolean var1) {
      ArrayList var2 = new ArrayList();
      var2.add(var0);
      ResourceLocation var3 = d(var0, var1);
      if (var3 == null) {
         return null;
      } else {
         for (int var4 = 1; var4 < var2.size() + 10; var4++) {
            int var5 = var4 + 1;
            ResourceLocation var6 = b(var3, var5);
            if (net.minecraft.src.a.F(var6)) {
               var2.add(var6);
            }
         }

         if (var2.size() <= 1) {
            return null;
         } else {
            ResourceLocation[] var7 = var2.toArray(new ResourceLocation[var2.size()]);
            fQ(var0.aum() + ", variants: " + var7.length);
            return var7;
         }
      }
   }

   public static void jR() {
      eha.clear();
      dj = false;
      if (net.minecraft.src.a.apg()) {
         oV();
      }
   }

   private static void oV() {
      bke = net.minecraft.src.a.aoD();
      ehc = TileEntityRendererDispatcher.cet;
      String[] var0 = new String[]{"optifine/random/", "mcpatcher/mob/"};
      String[] var1 = new String[]{".png", ".properties"};
      String[] var2 = net.optifine.util.ah.b(var0, var1);
      HashSet var3 = new HashSet();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         var5 = net.optifine.util.aj.e(var5, var1);
         var5 = net.optifine.util.aj.aD(var5, "0123456789");
         var5 = var5 + ".png";
         String var6 = hJ(var5);
         if (!var3.contains(var6)) {
            var3.add(var6);
            ResourceLocation var7 = new ResourceLocation(var6);
            if (net.minecraft.src.a.F(var7)) {
               bf var8 = eha.get(var6);
               if (var8 == null) {
                  var8 = b(var7, false);
                  if (var8 == null) {
                     var8 = b(var7, true);
                  }

                  if (var8 != null) {
                     eha.put(var6, var8);
                  }
               }
            }
         }
      }

      dj = !eha.isEmpty();
   }

   public static void fQ(String var0) {
      net.minecraft.src.a.fQ("RandomEntities: " + var0);
   }

   public static void warn(String var0) {
      net.minecraft.src.a.warn("RandomEntities: " + var0);
   }
}
