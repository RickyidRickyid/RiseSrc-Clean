package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class ai extends a {
   @Override
   public String SJ() {
      return "spreadplayers";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.spreadplayers.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 6) {
         throw new bo("commands.spreadplayers.usage");
      } else {
         int var3 = 0;
         net.minecraft.util.b var4 = var1.yY();
         double var5 = b((double)var4.xf(), var2[var3++], true);
         double var7 = b((double)var4.xj(), var2[var3++], true);
         double var9 = a(var2[var3++], 0.0);
         double var11 = a(var2[var3++], var9 + 1.0);
         boolean var13 = dS(var2[var3++]);
         ArrayList var14 = Lists.newArrayList();

         while (var3 < var2.length) {
            String var15 = var2[var3++];
            if (az.dX(var15)) {
               List var16 = az.c(var1, var15, Entity.class);
               if (var16.size() == 0) {
                  throw new as();
               }

               var14.addAll(var16);
            } else {
               net.minecraft.entity.player.e var22 = MinecraftServer.age().amq().fJ(var15);
               if (var22 == null) {
                  throw new ay();
               }

               var14.add(var22);
            }
         }

         var1.a(ad.crF, var14.size());
         if (var14.isEmpty()) {
            throw new as();
         } else {
            var1.a(new net.minecraft.util.t("commands.spreadplayers.spreading." + (var13 ? "teams" : "players"), var14.size(), var11, var5, var7, var9));
            this.a(var1, var14, new aj(var5, var7), var9, var11, ((Entity)var14.get(0)).bes, var13);
         }
      }
   }

   private void a(aw var1, List<Entity> var2, aj var3, double var4, double var6, World var8, boolean var9) {
      Random var10 = new Random();
      double var11 = var3.crL - var6;
      double var13 = var3.crM - var6;
      double var15 = var3.crL + var6;
      double var17 = var3.crM + var6;
      aj[] var19 = this.a(var10, var9 ? this.A(var2) : var2.size(), var11, var13, var15, var17);
      int var20 = this.a(var3, var4, var8, var10, var11, var13, var15, var17, var19, var9);
      double var21 = this.a(var2, var8, var19, var9);
      a(var1, this, "commands.spreadplayers.success." + (var9 ? "teams" : "players"), new Object[]{var19.length, var3.crL, var3.crM});
      if (var19.length > 1) {
         var1.a(new net.minecraft.util.t("commands.spreadplayers.info." + (var9 ? "teams" : "players"), String.format("%.2f", var21), var20));
      }
   }

   private int A(List<Entity> var1) {
      HashSet var2 = Sets.newHashSet();

      for (Entity var4 : var1) {
         if (var4 instanceof EntityPlayer) {
            var2.add(((EntityPlayer)var4).Wi());
         } else {
            var2.add(null);
         }
      }

      return var2.size();
   }

   private int a(aj var1, double var2, World var4, Random var5, double var6, double var8, double var10, double var12, aj[] var14, boolean var15) {
      boolean var16 = true;
      double var17 = Float.MAX_VALUE;

      int var19;
      for (var19 = 0; var19 < 10000 && var16; var19++) {
         var16 = false;
         var17 = Float.MAX_VALUE;

         for (int var20 = 0; var20 < var14.length; var20++) {
            aj var21 = var14[var20];
            int var22 = 0;
            aj var23 = new aj();

            for (int var24 = 0; var24 < var14.length; var24++) {
               if (var20 != var24) {
                  aj var25 = var14[var24];
                  double var26 = var21.a(var25);
                  var17 = Math.min(var26, var17);
                  if (var26 < var2) {
                     var22++;
                     var23.crL = var23.crL + (var25.crL - var21.crL);
                     var23.crM = var23.crM + (var25.crM - var21.crM);
                  }
               }
            }

            if (var22 > 0) {
               var23.crL /= (double)var22;
               var23.crM /= (double)var22;
               double var32 = (double)var23.Td();
               if (var32 > 0.0) {
                  var23.Tc();
                  var21.b(var23);
               } else {
                  var21.a(var5, var6, var8, var10, var12);
               }

               var16 = true;
            }

            if (var21.j(var6, var8, var10, var12)) {
               var16 = true;
            }
         }

         if (!var16) {
            for (aj var31 : var14) {
               if (!var31.g(var4)) {
                  var31.a(var5, var6, var8, var10, var12);
                  var16 = true;
               }
            }
         }
      }

      if (var19 >= 10000) {
         throw new n("commands.spreadplayers.failure." + (var15 ? "teams" : "players"), var14.length, var1.crL, var1.crM, String.format("%.2f", var17));
      } else {
         return var19;
      }
   }

   private double a(List<Entity> var1, World var2, aj[] var3, boolean var4) {
      double var5 = 0.0;
      int var7 = 0;
      HashMap var8 = Maps.newHashMap();

      for (int var9 = 0; var9 < var1.size(); var9++) {
         Entity var10 = (Entity)var1.get(var9);
         aj var11;
         if (var4) {
            net.minecraft.scoreboard.l var12 = var10 instanceof EntityPlayer ? ((EntityPlayer)var10).Wi() : null;
            if (!var8.containsKey(var12)) {
               var8.put(var12, var3[var7++]);
            }

            var11 = (aj)var8.get(var12);
         } else {
            var11 = var3[var7++];
         }

         var10.S((double)((float)bt.aI(var11.crL) + 0.5F), (double)var11.f(var2), (double)bt.aI(var11.crM) + 0.5);
         double var17 = Double.MAX_VALUE;

         for (int var14 = 0; var14 < var3.length; var14++) {
            if (var11 != var3[var14]) {
               double var15 = var11.a(var3[var14]);
               var17 = Math.min(var15, var17);
            }
         }

         var5 += var17;
      }

      return var5 / (double)var1.size();
   }

   private aj[] a(Random var1, int var2, double var3, double var5, double var7, double var9) {
      aj[] var11 = new aj[var2];

      for (int var12 = 0; var12 < var11.length; var12++) {
         aj var13 = new aj();
         var13.a(var1, var3, var5, var7, var9);
         var11[var12] = var13;
      }

      return var11;
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length >= 1 && var2.length <= 2 ? b(var2, 0, var3) : null;
   }
}
