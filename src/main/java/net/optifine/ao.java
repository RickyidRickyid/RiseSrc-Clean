package net.optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ao {
   private static final ap efv = new ap();
   private static final Map<Class, Integer> efw = new HashMap<>();
   private static final Map<Item, Integer> efx = new HashMap<>();
   private static long efy = 0L;
   private static final double efz = 7.5;
   private static final double efA = 56.25;
   private static final int efB = 15;
   private static final int efC = 15;
   private static final int efD = 10;
   private static final int efE = 8;
   private static final int efF = 13;
   private static final int efG = 8;
   private static final int efH = 8;
   private static boolean OA;

   public static void a(Entity var0, RenderGlobal var1) {
   }

   public static void b(Entity var0, RenderGlobal var1) {
      if (var0 != null) {
         synchronized (efv) {
            an var3 = efv.ji(var0.getEntityId());
            if (var3 != null) {
               var3.b(var1);
            }
         }
      }
   }

   public static void a(RenderGlobal var0) {
      long var1 = System.currentTimeMillis();
      if (var1 >= efy + 50L) {
         efy = var1;
         if (!OA) {
            oV();
         }

         synchronized (efv) {
            c(var0);
            if (efv.size() > 0) {
               List var4 = efv.aBW();

               for (int var5 = 0; var5 < var4.size(); var5++) {
                  an var6 = (an)var4.get(var5);
                  var6.a(var0);
               }
            }
         }
      }
   }

   private static void oV() {
      OA = true;
      efw.clear();
      efx.clear();
      String[] var0 = net.optifine.reflect.l.aEt();

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var2 = var0[var1];

         try {
            ResourceLocation var3 = new ResourceLocation(var2, "optifine/dynamic_lights.properties");
            InputStream var4 = net.minecraft.src.a.u(var3);
            a(var4, var3.toString(), var2);
         } catch (IOException var5) {
         }
      }

      if (efw.size() > 0) {
         net.minecraft.src.a.fQ("DynamicLights entities: " + efw.size());
      }

      if (efx.size() > 0) {
         net.minecraft.src.a.fQ("DynamicLights items: " + efx.size());
      }
   }

   private static void a(InputStream var0, String var1, String var2) {
      if (var0 != null) {
         try {
            net.optifine.util.af var3 = new net.optifine.util.af();
            var3.load(var0);
            var0.close();
            net.minecraft.src.a.fQ("DynamicLights: Parsing " + var1);
            net.optifine.config.a var4 = new net.optifine.config.a("DynamicLights");
            a(var3.getProperty("entities"), efw, new net.optifine.config.d(), var4, var1, var2);
            a(var3.getProperty("items"), efx, new net.optifine.config.i(), var4, var1, var2);
         } catch (IOException var5) {
            net.minecraft.src.a.warn("DynamicLights: Error reading " + var1);
         }
      }
   }

   private static void a(String var0, Map var1, net.optifine.config.g var2, net.optifine.config.a var3, String var4, String var5) {
      if (var0 != null) {
         String[] var6 = net.minecraft.src.a.V(var0, " ");

         for (int var7 = 0; var7 < var6.length; var7++) {
            String var8 = var6[var7];
            String[] var9 = net.minecraft.src.a.V(var8, ":");
            if (var9.length != 2) {
               var3.warn("Invalid entry: " + var8 + ", in:" + var4);
            } else {
               String var10 = var9[0];
               String var11 = var9[1];
               String var12 = var5 + ":" + var10;
               ResourceLocation var13 = new ResourceLocation(var12);
               Object var14 = var2.L(var13);
               if (var14 == null) {
                  var3.warn("Object not found: " + var12);
               } else {
                  int var15 = var3.x(var11, -1);
                  if (var15 >= 0 && var15 <= 15) {
                     var1.put(var14, new Integer(var15));
                  } else {
                     var3.warn("Invalid light level: " + var8);
                  }
               }
            }
         }
      }
   }

   private static void c(RenderGlobal var0) {
      net.minecraft.client.multiplayer.j var1 = var0.LM();
      if (var1 != null) {
         for (Entity var3 : var1.awm()) {
            int var4 = aH(var3);
            if (var4 > 0) {
               int var5 = var3.getEntityId();
               an var6 = efv.jh(var5);
               if (var6 == null) {
                  var6 = new an(var3);
                  efv.a(var5, var6);
               }
            } else {
               int var7 = var3.getEntityId();
               an var9 = efv.ji(var7);
               if (var9 != null) {
                  var9.b(var0);
               }
            }
         }
      }
   }

   public static int b(net.minecraft.util.b var0, int var1) {
      double var2 = bz(var0);
      return b(var2, var1);
   }

   public static int f(Entity var0, int var1) {
      double var2 = (double)aH(var0);
      return b(var2, var1);
   }

   public static int b(double var0, int var2) {
      if (var0 > 0.0) {
         int var3 = (int)(var0 * 16.0);
         int var4 = var2 & 0xFF;
         if (var3 > var4) {
            var2 &= -256;
            var2 |= var3;
         }
      }

      return var2;
   }

   public static double bz(net.minecraft.util.b var0) {
      double var1 = 0.0;
      synchronized (efv) {
         List var4 = efv.aBW();

         for (int var5 = 0; var5 < var4.size(); var5++) {
            an var6 = (an)var4.get(var5);
            int var7 = var6.aBS();
            if (var7 > 0) {
               double var8 = var6.aBP();
               double var10 = var6.aBQ();
               double var12 = var6.aBR();
               double var14 = (double)var0.xf() - var8;
               double var16 = (double)var0.xg() - var10;
               double var18 = (double)var0.xj() - var12;
               double var20 = var14 * var14 + var16 * var16 + var18 * var18;
               if (var6.aBT() && !net.minecraft.src.a.aoQ()) {
                  var7 = net.minecraft.src.a.A(var7 - 2, 0, 15);
                  var20 *= 2.0;
               }

               if (var20 <= 56.25) {
                  double var22 = Math.sqrt(var20);
                  double var24 = 1.0 - var22 / 7.5;
                  double var26 = var24 * (double)var7;
                  if (var26 > var1) {
                     var1 = var26;
                  }
               }
            }
         }
      }

      return net.minecraft.src.a.ad(var1, 0.0, 15.0);
   }

   public static int bb(ItemStack var0) {
      if (var0 == null) {
         return 0;
      } else {
         Item var1 = var0.bP();
         if (var1 instanceof net.minecraft.item.af var2) {
            Block var3 = var2.dg();
            if (var3 != null) {
               return var3.xM();
            }
         }

         if (var1 == Items.cTS) {
            return Blocks.cOD.xM();
         } else if (var1 == Items.cUP || var1 == Items.cUX) {
            return 10;
         } else if (var1 == Items.cUn) {
            return 8;
         } else if (var1 == Items.cVX) {
            return 8;
         } else if (var1 == Items.cUY) {
            return 8;
         } else if (var1 == Items.cVt) {
            return Blocks.cRq.xM() / 2;
         } else {
            if (!efx.isEmpty()) {
               Integer var4 = efx.get(var1);
               if (var4 != null) {
                  return var4;
               }
            }

            return 0;
         }
      }
   }

   public static int aH(Entity var0) {
      if (var0 == net.minecraft.src.a.BL().Co() && !net.minecraft.src.a.apO()) {
         return 0;
      } else {
         if (var0 instanceof EntityPlayer var1 && var1.DL()) {
            return 0;
         }

         if (var0.isBurning()) {
            return 15;
         } else {
            if (!efw.isEmpty()) {
               Integer var6 = efw.get(var0.getClass());
               if (var6 != null) {
                  return var6;
               }
            }

            if (var0 instanceof net.minecraft.entity.projectile.c) {
               return 15;
            } else if (var0 instanceof net.minecraft.entity.item.v) {
               return 15;
            } else if (var0 instanceof net.minecraft.entity.monster.a var11) {
               return var11.ZL() ? 15 : 10;
            } else if (var0 instanceof net.minecraft.entity.monster.z var10) {
               return (double)var10.cIo > 0.6 ? 13 : 8;
            } else {
               if (var0 instanceof net.minecraft.entity.monster.d var7 && (double)var7.bf(0.0F) > 0.001) {
                  return 15;
               }

               if (var0 instanceof EntityLivingBase var9) {
                  ItemStack var12 = var9.VW();
                  int var3 = bb(var12);
                  ItemStack var4 = var9.eG(4);
                  int var5 = bb(var4);
                  return Math.max(var3, var5);
               } else if (var0 instanceof net.minecraft.entity.item.i var8) {
                  ItemStack var2 = e(var8);
                  return bb(var2);
               } else {
                  return 0;
               }
            }
         }
      }
   }

   public static void d(RenderGlobal var0) {
      synchronized (efv) {
         List var2 = efv.aBW();

         for (int var3 = 0; var3 < var2.size(); var3++) {
            an var4 = (an)var2.get(var3);
            var4.b(var0);
         }

         efv.clear();
      }
   }

   public static void clear() {
      synchronized (efv) {
         efv.clear();
      }
   }

   public static int akS() {
      synchronized (efv) {
         return efv.size();
      }
   }

   public static ItemStack e(net.minecraft.entity.item.i var0) {
      return var0.Ub().eq(10);
   }
}
