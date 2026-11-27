package net.minecraft.enchantment;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import hackclient.rise.aeh;
import hackclient.rise.bu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ad;
import net.minecraft.util.de;

public class l implements aeh {
   private static final Random cue = new Random();
   private static final p cuf = new p();
   private static final q cug = new q();
   private static final n cuh = new n();
   private static final m cui = new m();

   public static int d(int var0, ItemStack var1) {
      if (var1 == null) {
         return 0;
      } else {
         net.minecraft.nbt.v var2 = var1.aeX();
         if (var2 == null) {
            return 0;
         } else {
            for (int var3 = 0; var3 < var2.afE(); var3++) {
               short var4 = var2.gi(var3).eI("id");
               short var5 = var2.gi(var3).eI("lvl");
               if (var4 == var0) {
                  return var5;
               }
            }

            return 0;
         }
      }
   }

   public static float a(ItemStack var0, net.minecraft.entity.z var1) {
      cug.cun = 0.0F;
      cug.cuo = var1;
      a(cug, var0);
      return cug.cun;
   }

   public static Map<Integer, Integer> U(ItemStack var0) {
      LinkedHashMap var1 = Maps.newLinkedHashMap();
      net.minecraft.nbt.v var2 = var0.bP() == Items.cVx ? Items.cVx.aD(var0) : var0.aeX();
      if (var2 != null) {
         for (int var3 = 0; var3 < var2.afE(); var3++) {
            short var4 = var2.gi(var3).eI("id");
            short var5 = var2.gi(var3).eI("lvl");
            var1.put(Integer.valueOf(var4), Integer.valueOf(var5));
         }
      }

      return var1;
   }

   public static void a(Map<Integer, Integer> var0, ItemStack var1) {
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var4 : var0.keySet()) {
         a var5 = a.eh(var4);
         if (var5 != null) {
            net.minecraft.nbt.n var6 = new net.minecraft.nbt.n();
            var6.a("id", (short)var4);
            var6.a("lvl", (short)((Integer)var0.get(var4)).intValue());
            var2.a(var6);
            if (var1.bP() == Items.cVx) {
               Items.cVx.a(var1, new g(var5, (Integer)var0.get(var4)));
            }
         }
      }

      if (var2.afE() > 0) {
         if (var1.bP() != Items.cVx) {
            var1.a("ench", var2);
         }
      } else if (var1.aeV()) {
         var1.aeW().eS("ench");
      }
   }

   public static int a(int var0, ItemStack[] var1) {
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 0;

         for (ItemStack var6 : var1) {
            int var7 = d(var0, var6);
            if (var7 > var2) {
               var2 = var7;
            }
         }

         return var2;
      }
   }

   private static void a(o var0, ItemStack var1) {
      if (var1 != null) {
         net.minecraft.nbt.v var2 = var1.aeX();
         if (var2 != null) {
            for (int var3 = 0; var3 < var2.afE(); var3++) {
               short var4 = var2.gi(var3).eI("id");
               short var5 = var2.gi(var3).eI("lvl");
               if (a.eh(var4) != null) {
                  var0.a(a.eh(var4), var5);
               }
            }
         }
      }
   }

   private static void a(o var0, ItemStack[] var1) {
      for (ItemStack var5 : var1) {
         a(var0, var5);
      }
   }

   public static int a(ItemStack[] var0, ad var1) {
      cuf.cul = 0;
      cuf.cum = var1;
      a(cuf, var0);
      if (cuf.cul > 25) {
         cuf.cul = 25;
      } else if (cuf.cul < 0) {
         cuf.cul = 0;
      }

      return (cuf.cul + 1 >> 1) + cue.nextInt((cuf.cul >> 1) + 1);
   }

   public static float b(ItemStack var0, net.minecraft.entity.z var1) {
      cug.cun = 0.0F;
      cug.cuo = var1;
      a(cug, var0);
      return cug.cun;
   }

   public static void a(EntityLivingBase var0, Entity var1) {
      cuh.cuk = var1;
      cuh.cuj = var0;
      if (var0 != null) {
         a(cuh, var0.UN());
      }

      if (var1 instanceof EntityPlayer) {
         a(cuh, var0.VW());
      }
   }

   public static void b(EntityLivingBase var0, Entity var1) {
      cui.cuj = var0;
      cui.by = var1;
      if (var0 != null) {
         a(cui, var0.UN());
      }

      if (var0 instanceof EntityPlayer) {
         a(cui, var0.VW());
      }
   }

   public static int I(EntityLivingBase var0) {
      return d(a.ctH.ctU, var0.VW());
   }

   public static int J(EntityLivingBase var0) {
      return d(a.ctI.ctU, var0.VW());
   }

   public static int R(Entity var0) {
      return a(a.ctA.ctU, var0.UN());
   }

   public static int S(Entity var0) {
      return a(a.ctD.ctU, var0.UN());
   }

   public static int K(EntityLivingBase var0) {
      int var10000 = a.ctK.ctU;
      bu var10001 = hackclient.rise.a.a.h().b(bu.class);
      return d(var10000, bu.bO());
   }

   public static boolean L(EntityLivingBase var0) {
      return d(a.ctL.ctU, var0.VW()) > 0;
   }

   public static int M(EntityLivingBase var0) {
      return d(a.ctN.ctU, var0.VW());
   }

   public static int N(EntityLivingBase var0) {
      return d(a.ctS.ctU, var0.VW());
   }

   public static int O(EntityLivingBase var0) {
      return d(a.ctT.ctU, var0.VW());
   }

   public static int P(EntityLivingBase var0) {
      return d(a.ctJ.ctU, var0.VW());
   }

   public static boolean Q(EntityLivingBase var0) {
      return a(a.ctB.ctU, var0.UN()) > 0;
   }

   public static ItemStack a(a var0, EntityLivingBase var1) {
      for (ItemStack var5 : var1.UN()) {
         if (var5 != null && d(var0.ctU, var5) > 0) {
            return var5;
         }
      }

      return null;
   }

   public static int a(Random var0, int var1, int var2, ItemStack var3) {
      Item var4 = var3.bP();
      int var5 = var4.aeo();
      if (var5 <= 0) {
         return 0;
      } else {
         if (var2 > 15) {
            var2 = 15;
         }

         int var6 = var0.nextInt(8) + 1 + (var2 >> 1) + var0.nextInt(var2 + 1);
         return var1 == 0 ? Math.max(var6 / 3, 1) : (var1 == 1 ? var6 * 2 / 3 + 1 : Math.max(var6, var2 * 2));
      }
   }

   public static ItemStack a(Random var0, ItemStack var1, int var2) {
      List var3 = b(var0, var1, var2);
      boolean var4 = var1.bP() == Items.cUf;
      if (var4) {
         var1.r(Items.cVx);
      }

      if (var3 != null) {
         for (g var6 : var3) {
            if (var4) {
               Items.cVx.a(var1, var6);
            } else {
               var1.b(var6.cuc, var6.cud);
            }
         }
      }

      return var1;
   }

   public static List<g> b(Random var0, ItemStack var1, int var2) {
      Item var3 = var1.bP();
      int var4 = var3.aeo();
      if (var4 <= 0) {
         return null;
      } else {
         var4 /= 2;
         var4 = 1 + var0.nextInt((var4 >> 1) + 1) + var0.nextInt((var4 >> 1) + 1);
         int var5 = var4 + var2;
         float var6 = (var0.nextFloat() + var0.nextFloat() - 1.0F) * 0.15F;
         int var7 = (int)((float)var5 * (1.0F + var6) + 0.5F);
         if (var7 < 1) {
            var7 = 1;
         }

         ArrayList var8 = null;
         Map var9 = e(var7, var1);
         if (var9 != null && !var9.isEmpty()) {
            g var10 = de.a(var0, var9.values());
            if (var10 != null) {
               var8 = Lists.newArrayList();
               var8.add(var10);

               for (int var11 = var7; var0.nextInt(50) <= var11; var11 >>= 1) {
                  Iterator var12 = var9.keySet().iterator();

                  while (var12.hasNext()) {
                     Integer var13 = (Integer)var12.next();
                     boolean var14 = true;

                     for (g var16 : var8) {
                        if (!var16.cuc.a(a.eh(var13))) {
                           var14 = false;
                           break;
                        }
                     }

                     if (!var14) {
                        var12.remove();
                     }
                  }

                  if (!var9.isEmpty()) {
                     g var19 = de.a(var0, var9.values());
                     var8.add(var19);
                  }
               }
            }
         }

         return var8;
      }
   }

   public static Map<Integer, g> e(int var0, ItemStack var1) {
      Item var2 = var1.bP();
      HashMap var3 = null;
      boolean var4 = var1.bP() == Items.cUf;

      for (a var8 : a.ctt) {
         if (var8 != null && (var8.ctW.i(var2) || var4)) {
            for (int var9 = var8.TP(); var9 <= var8.TQ(); var9++) {
               if (var0 >= var8.ei(var9) && var0 <= var8.ej(var9)) {
                  if (var3 == null) {
                     var3 = Maps.newHashMap();
                  }

                  var3.put(var8.ctU, new g(var8, var9));
               }
            }
         }
      }

      return var3;
   }
}
