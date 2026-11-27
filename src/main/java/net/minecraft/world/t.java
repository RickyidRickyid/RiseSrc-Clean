package net.minecraft.world;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.util.de;

public final class t {
   private static final int dFV = (int)Math.pow(17.0, 2.0);
   private final Set<b> dFW = Sets.newHashSet();
   private final Map<Class, net.minecraft.entity.p> dFX = new HashMap<>();
   private int dFY = Integer.MAX_VALUE;
   private int dFZ = Integer.MAX_VALUE;
   private int dGa;

   public int a(ai var1, boolean var2, boolean var3, boolean var4) {
      if (!var2 && !var3) {
         return 0;
      } else {
         boolean var5 = true;
         EntityPlayer var6 = null;
         if (var1.dGo.size() == 1) {
            var6 = var1.dGo.get(0);
            if (this.dFW.size() > 0 && var6 != null && var6.cwc == this.dFY && var6.cwe == this.dFZ) {
               var5 = false;
            }
         }

         if (var5) {
            this.dFW.clear();
            int var7 = 0;

            for (EntityPlayer var9 : var1.dGo) {
               if (!var9.DL()) {
                  int var10 = bt.aI(var9.gW / 16.0);
                  int var11 = bt.aI(var9.gY / 16.0);
                  byte var12 = 8;

                  for (int var13 = -8; var13 <= 8; var13++) {
                     for (int var14 = -8; var14 <= 8; var14++) {
                        boolean var15 = var13 == -8 || var13 == 8 || var14 == -8 || var14 == 8;
                        b var16 = new b(var13 + var10, var14 + var11);
                        if (!this.dFW.contains(var16)) {
                           var7++;
                           if (!var15 && var1.Th().a(var16)) {
                              this.dFW.add(var16);
                           }
                        }
                     }
                  }
               }
            }

            this.dGa = var7;
            if (var6 != null) {
               this.dFY = var6.cwc;
               this.dFZ = var6.cwe;
            }
         }

         int var40 = 0;
         net.minecraft.util.b var41 = var1.awq();
         net.optifine.d var42 = new net.optifine.d(0, 0, 0);
         new net.minecraft.util.g();

         for (net.minecraft.entity.aa var46 : net.minecraft.entity.aa.values()) {
            if ((!var46.Xi() || var3) && (var46.Xi() || var2) && (!var46.Xj() || var4)) {
               int var47 = net.optifine.reflect.g.etb.aEm() ? net.optifine.reflect.g.c(var1, net.optifine.reflect.g.etb, var46, true) : var1.r(var46.Xg());
               int var48 = var46.Xh() * this.dGa / dFV;
               if (var47 <= var48) {
                  Object var49 = this.dFW;
                  if (net.optifine.reflect.g.esj.aEm()) {
                     ArrayList var17 = Lists.newArrayList((Iterable)var49);
                     Collections.shuffle(var17);
                     var49 = var17;
                  }

                  label166:
                  for (b var18 : var49) {
                     net.optifine.d var19 = a(var1, var18.dFa, var18.dFb, var42);
                     int var20 = var19.xf();
                     int var21 = var19.xg();
                     int var22 = var19.xj();
                     Block var23 = var1.L(var19).dg();
                     if (!var23.xQ()) {
                        int var24 = 0;

                        for (int var25 = 0; var25 < 3; var25++) {
                           int var26 = var20;
                           int var27 = var21;
                           int var28 = var22;
                           byte var29 = 6;
                           net.minecraft.world.biome.m var30 = null;
                           net.minecraft.entity.ab var31 = null;

                           for (int var32 = 0; var32 < 4; var32++) {
                              var26 += var1.dGA.nextInt(6) - var1.dGA.nextInt(6);
                              var27 += var1.dGA.nextInt(1) - var1.dGA.nextInt(1);
                              var28 += var1.dGA.nextInt(6) - var1.dGA.nextInt(6);
                              net.minecraft.util.b var33 = new net.minecraft.util.b(var26, var27, var28);
                              float var34 = (float)var26 + 0.5F;
                              float var35 = (float)var28 + 0.5F;
                              if (!var1.p((double)var34, (double)var27, (double)var35, 24.0) && var41.ao((double)var34, (double)var27, (double)var35) >= 576.0) {
                                 if (var30 == null) {
                                    var30 = var1.b(var46, var33);
                                    if (var30 == null) {
                                       break;
                                    }
                                 }

                                 if (var1.a(var46, var30, var33) && a(net.minecraft.entity.v.j(var30.bXM), var1, var33)) {
                                    net.minecraft.entity.p var36;
                                    try {
                                       var36 = this.dFX.get(var30.bXM);
                                       if (var36 == null) {
                                          var36 = var30.bXM.getConstructor(World.class).newInstance(var1);
                                          this.dFX.put(var30.bXM, var36);
                                       }
                                    } catch (Exception var39) {
                                       var39.printStackTrace();
                                       return var40;
                                    }

                                    var36.b((double)var34, (double)var27, (double)var35, var1.dGA.nextFloat() * 360.0F, 0.0F);
                                    boolean var37 = net.optifine.reflect.g.erU.aEm()
                                       ? net.optifine.reflect.l.a(var36, var1, var34, (float)var27, var35)
                                       : var36.Vn() && var36.VT();
                                    if (var37) {
                                       this.dFX.remove(var30.bXM);
                                       if (!net.optifine.reflect.l.a(var36, var1, var34, var27, var35)) {
                                          var31 = var36.a(var1.bg(new net.minecraft.util.b(var36)), var31);
                                       }

                                       if (var36.VT()) {
                                          var24++;
                                          var1.H(var36);
                                       }

                                       int var38 = net.optifine.reflect.g.erW.aEm() ? net.optifine.reflect.g.c(net.optifine.reflect.g.erW, var36) : var36.VV();
                                       if (var24 >= var38) {
                                          continue label166;
                                       }
                                    }

                                    var40 += var24;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var40;
      }
   }

   protected static net.minecraft.util.b a(World var0, int var1, int var2) {
      net.minecraft.world.chunk.a var3 = var0.aN(var1, var2);
      int var4 = var1 * 16 + var0.dGA.nextInt(16);
      int var5 = var2 * 16 + var0.dGA.nextInt(16);
      int var6 = bt.aJ(var3.bn(new net.minecraft.util.b(var4, 0, var5)) + 1, 16);
      int var7 = var0.dGA.nextInt(var6 > 0 ? var6 : var3.ayh() + 16 - 1);
      return new net.minecraft.util.b(var4, var7, var5);
   }

   private static net.optifine.d a(World var0, int var1, int var2, net.optifine.d var3) {
      net.minecraft.world.chunk.a var4 = var0.aN(var1, var2);
      int var5 = var1 * 16 + var0.dGA.nextInt(16);
      int var6 = var2 * 16 + var0.dGA.nextInt(16);
      int var7 = bt.aJ(var4.aW(var5 & 15, var6 & 15) + 1, 16);
      int var8 = var0.dGA.nextInt(var7 > 0 ? var7 : var4.ayh() + 16 - 1);
      var3.ah(var5, var8, var6);
      return var3;
   }

   public static boolean a(net.minecraft.entity.q var0, World var1, net.minecraft.util.b var2) {
      if (!var1.Th().bm(var2)) {
         return false;
      } else if (var0 == null) {
         return false;
      } else {
         Block var3 = var1.L(var2).dg();
         if (var0 == net.minecraft.entity.q.cxC) {
            return var3.xO().Ah() && var1.L(var2.arK()).dg().xO().Ah() && !var1.L(var2.arJ()).dg().xQ();
         } else {
            net.minecraft.util.b var4 = var2.arK();
            IBlockState var5 = var1.L(var4);
            boolean var6 = net.optifine.reflect.g.ery.aEm()
               ? net.optifine.reflect.g.b(var5.dg(), net.optifine.reflect.g.ery, var1, var4, var0)
               : World.v(var1, var4);
            if (!var6) {
               return false;
            } else {
               Block var7 = var1.L(var4).dg();
               boolean var8 = var7 != Blocks.cOz && var7 != Blocks.cRN;
               return var8 && !var3.xQ() && !var3.xO().Ah() && !var1.L(var2.arJ()).dg().xQ();
            }
         }
      }
   }

   public static void a(World var0, net.minecraft.world.biome.j var1, int var2, int var3, int var4, int var5, Random var6) {
      List var7 = var1.a(net.minecraft.entity.aa.czr);
      if (!var7.isEmpty()) {
         while (var6.nextFloat() < var1.axL()) {
            net.minecraft.world.biome.m var8 = de.a(var0.dGA, var7);
            int var9 = var8.dKL + var6.nextInt(1 + var8.dKM - var8.dKL);
            net.minecraft.entity.ab var10 = null;
            int var11 = var2 + var6.nextInt(var4);
            int var12 = var3 + var6.nextInt(var5);
            int var13 = var11;
            int var14 = var12;

            for (int var15 = 0; var15 < var9; var15++) {
               boolean var16 = false;

               for (int var17 = 0; !var16 && var17 < 4; var17++) {
                  net.minecraft.util.b var18 = var0.aT(new net.minecraft.util.b(var11, 0, var12));
                  if (a(net.minecraft.entity.q.cxA, var0, var18)) {
                     net.minecraft.entity.p var19;
                     try {
                        var19 = var8.bXM.getConstructor(World.class).newInstance(var0);
                     } catch (Exception var21) {
                        var21.printStackTrace();
                        continue;
                     }

                     if (net.optifine.reflect.g.erU.aEm()) {
                        Object var20 = net.optifine.reflect.g.g(net.optifine.reflect.g.erU, var19, var0, (float)var11 + 0.5F, var18.xg(), (float)var12 + 0.5F);
                        if (var20 == net.optifine.reflect.l.ewx) {
                           continue;
                        }
                     }

                     var19.b((double)((float)var11 + 0.5F), (double)var18.xg(), (double)((float)var12 + 0.5F), var6.nextFloat() * 360.0F, 0.0F);
                     var0.H(var19);
                     var10 = var19.a(var0.bg(new net.minecraft.util.b(var19)), var10);
                     var16 = true;
                  }

                  var11 += var6.nextInt(5) - var6.nextInt(5);

                  for (var12 += var6.nextInt(5) - var6.nextInt(5);
                     var11 < var2 || var11 >= var2 + var4 || var12 < var3 || var12 >= var3 + var4;
                     var12 = var14 + var6.nextInt(5) - var6.nextInt(5)
                  ) {
                     var11 = var13 + var6.nextInt(5) - var6.nextInt(5);
                  }
               }
            }
         }
      }
   }
}
