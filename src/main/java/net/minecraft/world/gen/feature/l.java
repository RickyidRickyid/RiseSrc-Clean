package net.minecraft.world.gen.feature;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.util.ar;
import net.minecraft.util.dg;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class l extends ao {
   private static final Logger dRE = LogManager.getLogger();
   private static final String[] dRF = new String[]{"Skeleton", "Zombie", "Zombie", "Spider"};
   private static final List<dg> dRG = Lists.newArrayList(
      new dg[]{
         new dg(Items.cTU, 0, 1, 1, 10),
         new dg(Items.cSD, 0, 1, 4, 10),
         new dg(Items.cTj, 0, 1, 1, 10),
         new dg(Items.cTi, 0, 1, 4, 10),
         new dg(Items.cTb, 0, 1, 4, 10),
         new dg(Items.cSZ, 0, 1, 4, 10),
         new dg(Items.cTQ, 0, 1, 1, 10),
         new dg(Items.cTI, 0, 1, 1, 1),
         new dg(Items.cTW, 0, 1, 4, 10),
         new dg(Items.cVK, 0, 1, 1, 4),
         new dg(Items.cVL, 0, 1, 1, 4),
         new dg(Items.cVI, 0, 1, 1, 10),
         new dg(Items.cVF, 0, 1, 1, 2),
         new dg(Items.cVE, 0, 1, 1, 5),
         new dg(Items.cVG, 0, 1, 1, 1)
      }
   );

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      byte var4 = 3;
      int var5 = var2.nextInt(2) + 2;
      int var6 = -var5 - 1;
      int var7 = var5 + 1;
      byte var8 = -1;
      byte var9 = 4;
      int var10 = var2.nextInt(2) + 2;
      int var11 = -var10 - 1;
      int var12 = var10 + 1;
      int var13 = 0;

      for (int var14 = var6; var14 <= var7; var14++) {
         for (int var15 = -1; var15 <= 4; var15++) {
            for (int var16 = var11; var16 <= var12; var16++) {
               net.minecraft.util.b var17 = var3.C(var14, var15, var16);
               Material var18 = var1.L(var17).dg().xO();
               boolean var19 = var18.Ai();
               if (var15 == -1 && !var19) {
                  return false;
               }

               if (var15 == 4 && !var19) {
                  return false;
               }

               if ((var14 == var6 || var14 == var7 || var16 == var11 || var16 == var12) && var15 == 0 && var1.aG(var17) && var1.aG(var17.arJ())) {
                  var13++;
               }
            }
         }
      }

      if (var13 >= 1 && var13 <= 5) {
         for (int var23 = var6; var23 <= var7; var23++) {
            for (int var26 = 3; var26 >= -1; var26--) {
               for (int var28 = var11; var28 <= var12; var28++) {
                  net.minecraft.util.b var30 = var3.C(var23, var26, var28);
                  if (var23 != var6 && var26 != -1 && var28 != var11 && var23 != var7 && var26 != 4 && var28 != var12) {
                     if (var1.L(var30).dg() != Blocks.cPw) {
                        var1.aL(var30);
                     }
                  } else if (var30.xg() >= 0 && !var1.L(var30.arK()).dg().xO().Ai()) {
                     var1.aL(var30);
                  } else if (var1.L(var30).dg().xO().Ai() && var1.L(var30).dg() != Blocks.cPw) {
                     if (var26 == -1 && var2.nextInt(4) != 0) {
                        var1.a(var30, Blocks.cPq.yz(), 2);
                     } else {
                        var1.a(var30, Blocks.cOw.yz(), 2);
                     }
                  }
               }
            }
         }

         for (int var24 = 0; var24 < 2; var24++) {
            for (int var27 = 0; var27 < 3; var27++) {
               int var29 = var3.xf() + var2.nextInt(var5 * 2 + 1) - var5;
               int var31 = var3.xg();
               int var32 = var3.xj() + var2.nextInt(var10 * 2 + 1) - var10;
               net.minecraft.util.b var33 = new net.minecraft.util.b(var29, var31, var32);
               if (var1.aG(var33)) {
                  int var20 = 0;

                  for (net.minecraft.util.ao var22 : ar.dAj) {
                     if (var1.L(var33.x(var22)).dg().xO().Ai()) {
                        var20++;
                     }
                  }

                  if (var20 == 1) {
                     var1.a(var33, Blocks.cPw.j(var1, var33, Blocks.cPw.yz()), 2);
                     List var34 = dg.a(dRG, Items.cVx.f(var2));
                     net.minecraft.tileentity.d var35 = var1.K(var33);
                     if (var35 instanceof net.minecraft.tileentity.m) {
                        dg.a(var2, var34, (net.minecraft.tileentity.m)var35, 8);
                     }
                     break;
                  }
               }
            }
         }

         var1.a(var3, Blocks.cPu.yz(), 2);
         net.minecraft.tileentity.d var25 = var1.K(var3);
         if (var25 instanceof net.minecraft.tileentity.ab) {
            ((net.minecraft.tileentity.ab)var25).aru().fY(this.l(var2));
         } else {
            dRE.error("Failed to fetch mob spawner entity at (" + var3.xf() + ", " + var3.xg() + ", " + var3.xj() + ")");
         }

         return true;
      } else {
         return false;
      }
   }

   private String l(Random var1) {
      return dRF[var1.nextInt(dRF.length)];
   }
}
