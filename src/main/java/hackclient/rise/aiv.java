package hackclient.rise;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public final class aiv implements aeh {
   private static final HashMap<Integer, Integer> aSx = new aiw();

   public static Block p(double var0, double var2, double var4) {
      return aHu.bkd.L(new net.minecraft.util.b(var0, var2, var4)).dg();
   }

   public static Block u(net.minecraft.util.b var0) {
      return aHu.bkd.L(var0).dg();
   }

   public static Block a(Vec3i var0) {
      return u(new net.minecraft.util.b(var0));
   }

   public static Block c(Vector3d var0) {
      return p(var0.getX(), var0.getY(), var0.getZ());
   }

   public static Block a(net.minecraft.util.dd var0) {
      return u(new net.minecraft.util.b(new Vec3i(var0.dEe, var0.dEf, var0.dEg)));
   }

   public static double a(net.minecraft.util.b var0, net.minecraft.util.b var1) {
      double var2 = (double)(var0.xf() - var1.xf());
      double var4 = (double)(var0.xg() - var1.xg());
      double var6 = (double)(var0.xj() - var1.xj());
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public static boolean wa() {
      return av(0);
   }

   public static boolean av(int var0) {
      if (aHu.bki.aO && aHu.bki.cvm) {
         ako[] var1 = new ako[]{new ako(0, 1), new ako(1, 0), new ako(0, -1), new ako(-1, 0)};

         for (ako var5 : var1) {
            if (!(q((double)var5.aom, (double)var0, (double)var5.aon) instanceof BlockAir)
               && q((double)var5.aom, (double)(1 + var0), (double)var5.aon) instanceof BlockAir) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static Block q(double var0, double var2, double var4) {
      return p(aHu.bki.gW + var0, aHu.bki.gX + var2, aHu.bki.gY + var4);
   }

   public static Block p(double var0, double var2) {
      return q(-Math.sin(ait.direction()) * var0, var2, Math.cos(ait.direction()) * var0);
   }

   public static String g(EntityPlayer var0) {
      return var0.yH();
   }

   public static String R() {
      return aHu.bki.yH();
   }

   public static boolean D(EntityLivingBase var0) {
      if (var0.Wi() != null && aHu.bki.Wi() != null) {
         char var1 = var0.yJ().getFormattedText().charAt(1);
         char var2 = aHu.bki.yJ().getFormattedText().charAt(1);
         return var1 == var2;
      } else {
         return false;
      }
   }

   public static boolean af(double var0) {
      return a(var0, true);
   }

   public static boolean a(double var0, boolean var2) {
      if (var2) {
         AxisAlignedBB var3 = aHu.bki.Ve().ag(0.0, -var0, 0.0);
         if (!aHu.bkd.a(aHu.bki, var3).isEmpty()) {
            return true;
         }
      } else {
         for (int var4 = 0; (double)var4 < var0; var4++) {
            if (q(0.0, (double)(-var4), 0.0).isFullBlock()) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean b(double var0, boolean var2) {
      AxisAlignedBB var3 = aHu.bki.Ve().ag(0.0, var0 / 2.0, 0.0).af(0.0, var0 - (double)aHu.bki.height, 0.0);
      return !aHu.bkd.a(aHu.bki, var3).isEmpty();
   }

   public static boolean wb() {
      return af(10.0);
   }

   public static boolean ag(double var0) {
      AxisAlignedBB var2 = aHu.bki.Ve().ag(0.0, var0, 0.0);
      return !aHu.bkd.a(aHu.bki, var2).isEmpty();
   }

   public static double wc() {
      AxisAlignedBB var0 = aHu.bki.Ve();
      int var1 = net.minecraft.util.bt.aI(var0.dwX + 1.0E-7);
      int var2 = net.minecraft.util.bt.aI(var0.dxa - 1.0E-7);
      int var3 = net.minecraft.util.bt.aI(var0.dwZ + 1.0E-7);
      int var4 = net.minecraft.util.bt.aI(var0.dxc - 1.0E-7);
      double var5 = var0.dwY;
      double var7 = Double.POSITIVE_INFINITY;

      for (int var9 = var1; var9 <= var2; var9++) {
         for (int var10 = var3; var10 <= var4; var10++) {
            for (int var11 = net.minecraft.util.bt.aI(var5) - 1; var11 >= 0; var11--) {
               net.minecraft.util.b var12 = new net.minecraft.util.b(var9, var11, var10);
               IBlockState var13 = aHu.bkd.L(var12);
               AxisAlignedBB var14 = var13.dg().a(aHu.bkd, var12, var13);
               if (var14 != null) {
                  double var15 = var14.dxb;
                  if (var5 >= var15) {
                     double var17 = var5 - var15;
                     if (var17 < var7) {
                        var7 = var17;
                     }
                  } else {
                     var7 = 0.0;
                  }
                  break;
               }
            }
         }
      }

      return var7 == Double.POSITIVE_INFINITY ? -1.0 : var7;
   }

   public static boolean aw(int var0) {
      return aSx.containsKey(var0);
   }

   public static int ax(int var0) {
      return aSx.getOrDefault(var0, -1);
   }

   public static boolean wd() {
      return aHu.bki.isInWater() || aHu.bki.isInLava();
   }

   public static void fakeDamage() {
      aHu.bki.a((byte)2);
      aHu.bky.brr = (long)(aHu.bky.bqZ + 20);
   }

   public static boolean ay(int var0) {
      for (int var1 = -var0; var1 <= var0; var1++) {
         for (int var2 = -var0; var2 <= var0; var2++) {
            for (int var3 = -var0; var3 <= var0; var3++) {
               Block var4 = q((double)var1, (double)var2, (double)var3);
               if (!(var4 instanceof BlockAir)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean a(int var0, Material var1) {
      for (int var2 = -var0; var2 <= var0; var2++) {
         for (int var3 = -var0; var3 <= var0; var3++) {
            for (int var4 = -var0; var4 <= var0; var4++) {
               Block var5 = q((double)var2, (double)var3, (double)var4);
               if (var5.xO().equals(var1)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean we() {
      if (aHu.bki.aUE < 5) {
         return false;
      } else {
         net.minecraft.client.entity.c var0 = aHu.bki;
         net.minecraft.client.multiplayer.j var1 = aHu.bkd;
         AxisAlignedBB var2 = var0.Ve();

         for (int var3 = net.minecraft.util.bt.aI(var2.dwX); var3 < net.minecraft.util.bt.aI(var2.dxa) + 1; var3++) {
            for (int var4 = net.minecraft.util.bt.aI(var2.dwY); var4 < net.minecraft.util.bt.aI(var2.dxb) + 1; var4++) {
               for (int var5 = net.minecraft.util.bt.aI(var2.dwZ); var5 < net.minecraft.util.bt.aI(var2.dxc) + 1; var5++) {
                  Block var6 = var1.L(new net.minecraft.util.b(var3, var4, var5)).dg();
                  AxisAlignedBB var7;
                  if (var6 != null
                     && !(var6 instanceof BlockAir)
                     && (var7 = var6.a(var1, new net.minecraft.util.b(var3, var4, var5), var1.L(new net.minecraft.util.b(var3, var4, var5)))) != null
                     && var0.Ve().q(var7)) {
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   public static void h(int var0, boolean var1) {
      int var2 = var0 == 0 ? aHu.aLB.ckU.cO() : aHu.aLB.ckS.cO();
      net.minecraft.client.settings.d.k(var2, var1);
      if (var1) {
         net.minecraft.client.settings.d.ea(var2);
      }
   }

   public static boolean wf() {
      boolean var0 = false;
      AxisAlignedBB var1 = aHu.bki.Ve();
      net.minecraft.client.multiplayer.j var2 = aHu.bkd;
      int var3 = (int)var1.ag(0.0, -0.01, 0.0).dwY;

      for (int var4 = net.minecraft.util.bt.aI(var1.dwX); var4 < net.minecraft.util.bt.aI(var1.dxa) + 1; var4++) {
         for (int var5 = net.minecraft.util.bt.aI(var1.dwZ); var5 < net.minecraft.util.bt.aI(var1.dxc) + 1; var5++) {
            Block var6 = var2.L(new net.minecraft.util.b(var4, var3, var5)).dg();
            if (var6 != null && !(var6 instanceof BlockAir)) {
               if (!(var6 instanceof BlockLiquid)) {
                  return false;
               }

               var0 = true;
            }
         }
      }

      return var0;
   }

   public static aip e(Vec3 var0) {
      return a(var0, false);
   }

   public static aip a(Vec3 var0, boolean var1) {
      ArrayList<aip> var2 = new ArrayList<>();

      for (byte var3 = -1; var3 <= 1; var3 += 2) {
         if (!p(var0.dDW, var0.dDX, var0.dDY + (double)var3).a((World)aHu.bkd, new net.minecraft.util.b(var0.dDW, var0.dDX, var0.dDY + (double)var3))) {
            if (var3 < 0) {
               var2.add(new aip(net.minecraft.util.ao.dzJ, new Vec3(0.0, 0.0, (double)var3)));
            } else {
               var2.add(new aip(net.minecraft.util.ao.dzI, new Vec3(0.0, 0.0, (double)var3)));
            }
         }
      }

      for (byte var4 = -1; var4 <= 1; var4 += 2) {
         if (!p(var0.dDW + (double)var4, var0.dDX, var0.dDY).a((World)aHu.bkd, new net.minecraft.util.b(var0.dDW + (double)var4, var0.dDX, var0.dDY))) {
            if (var4 > 0) {
               var2.add(new aip(net.minecraft.util.ao.dzK, new Vec3((double)var4, 0.0, 0.0)));
            } else {
               var2.add(new aip(net.minecraft.util.ao.dzL, new Vec3((double)var4, 0.0, 0.0)));
            }
         }
      }

      var2.sort(Comparator.comparingDouble(var0x -> {
         double var1x = Math.toDegrees(Math.atan2(var0x.vV().dDY, var0x.vV().dDW)) % 360.0;
         double var3x = (double)(bs.fk.x % 360.0F + 90.0F);
         return Math.abs(ahr.n(var1x, var3x));
      }));
      if (!var2.isEmpty()) {
         return (aip)var2.get(0);
      } else {
         for (byte var5 = -1; var5 <= 1; var5 += 2) {
            if (!p(var0.dDW, var0.dDX + (double)var5, var0.dDY).a((World)aHu.bkd, new net.minecraft.util.b(var0.dDW, var0.dDX + (double)var5, var0.dDY))) {
               if (var5 < 0) {
                  return new aip(net.minecraft.util.ao.dzH, new Vec3(0.0, (double)var5, 0.0));
               }

               if (var1) {
                  return new aip(net.minecraft.util.ao.dzG, new Vec3(0.0, (double)var5, 0.0));
               }
            }
         }

         return null;
      }
   }

   public static Vec3 r(double var0, double var2, double var4) {
      return a(var0, var2, var4, null);
   }

   public static Vec3 a(double var0, double var2, double var4, Integer var6) {
      ArrayList<Vec3> var7 = new ArrayList<>();
      int var8 = (int)(5.0 + Math.abs(var0) + Math.abs(var4));

      for (int var9 = -var8; var9 <= var8; var9++) {
         for (int var10 = -var8; var10 <= var8; var10++) {
            for (int var11 = -var8; var11 <= var8; var11++) {
               net.minecraft.util.b var12 = new net.minecraft.util.b(aHu.bki.gW + (double)var9, aHu.bki.gX + (double)var10, aHu.bki.gY + (double)var11);
               Block var13 = aHu.bkd.L(var12).dg();
               if (var13 != Blocks.cPw
                  && var13 != Blocks.cRy
                  && var13 != Blocks.cRx
                  && var13 != Blocks.cPA
                  && var13 != Blocks.cPD
                  && var13 != Blocks.cPE
                  && var13 != Blocks.cRH
                  && var13 != Blocks.cRL
                  && var13 != Blocks.cOR
                  && var13 != Blocks.cOT
                  && var13 != Blocks.cQf) {
                  if ((!var13.isFullBlock() || !var13.xQ())
                     && !(var13 instanceof BlockStairs)
                     && var13 instanceof BlockSlab
                     && aHu.bki.aO
                     && Math.abs(aHu.bki.gX - (double)Math.round(aHu.bki.gX)) > 0.03) {
                  }

                  if (!var13.a((World)aHu.bkd, var12)) {
                     for (byte var14 = -1; var14 <= 1; var14 += 2) {
                        var7.add(new Vec3(aHu.bki.gW + (double)var9 + (double)var14, aHu.bki.gX + (double)var10, aHu.bki.gY + (double)var11));
                     }

                     for (byte var15 = -1; var15 <= 1; var15 += 2) {
                        var7.add(new Vec3(aHu.bki.gW + (double)var9, aHu.bki.gX + (double)var10 + (double)var15, aHu.bki.gY + (double)var11));
                     }

                     for (byte var16 = -1; var16 <= 1; var16 += 2) {
                        var7.add(new Vec3(aHu.bki.gW + (double)var9, aHu.bki.gX + (double)var10, aHu.bki.gY + (double)var11 + (double)var16));
                     }
                  }
               }
            }
         }
      }

      var7.removeIf(
         var0x -> aHu.bki.getDistance(var0x.dDW, var0x.dDX, var0x.dDY) > 5.0
               || !p(var0x.dDW, var0x.dDX, var0x.dDY).a((World)aHu.bkd, new net.minecraft.util.b(var0x.dDW, var0x.dDX, var0x.dDY))
      );
      if (var7.isEmpty()) {
         return null;
      } else {
         if (var6 != null) {
            var7.removeIf(var1 -> Math.floor(var1.dDX + 1.0) != (double)var6.intValue());
         }

         var7.sort(Comparator.comparingDouble(var6x -> {
            double var7x = aHu.bki.gW + var0 - var6x.dDW;
            double var9x = aHu.bki.gX - 1.0 + var2 - var6x.dDX;
            double var11x = aHu.bki.gY + var4 - var6x.dDY;
            return (double)net.minecraft.util.bt.aG(var7x * var7x + var9x * var9x + var11x * var11x);
         }));
         return var7.isEmpty() ? null : (Vec3)var7.getFirst();
      }
   }

   public static net.minecraft.client.entity.b c(net.minecraft.client.entity.b var0) {
      net.minecraft.client.entity.b var1 = new net.minecraft.client.entity.b(var0.SQ(), var0.IQ());
      var1.uf = var0.uf;
      var1.ug = var0.ug;
      var1.uh = var0.uh;
      var1.pn = var0.pn;
      var1.eu(var0.getEntityId());
      var1.cvC = var0.cvC;
      var1.cvD = var0.cvD;
      var1.cvE = var0.cvE;
      var1.setPosition(var0.gW, var0.gX, var0.gY);
      return var1;
   }

   public static double v(Entity var0) {
      if (var0 != null && aHu.bki != null) {
         AxisAlignedBB var1 = var0.Ve();
         if (var1 != null && !var1.arI() && w(var0)) {
            Vec3 var4 = aHu.bki.aQ(1.0F);
            if (ah(var4.dDW) && ah(var4.dDX) && ah(var4.dDY)) {
               Vector2f var5 = ajj.z(var0);
               if (var5 != null && ah((double)var5.getX()) && ah((double)var5.getY())) {
                  Vec3 var6 = aHu.bki.t(var5.getY(), var5.getX());
                  if (ah(var6.dDW) && ah(var6.dDX) && ah(var6.dDY)) {
                     net.minecraft.util.ce var7 = var1.af(0.1, 0.1, 0.1).c(var4, var4.an(var6.dDW * 1000.0, var6.dDX * 1000.0, var6.dDY * 1000.0));
                     if (var7 != null && var7.dei != null) {
                        double var8 = var7.dei.x(var4);
                        return ah(var8) ? var8 : (double)aHu.bki.T(var0);
                     } else {
                        return (double)aHu.bki.T(var0);
                     }
                  } else {
                     return (double)aHu.bki.T(var0);
                  }
               } else {
                  return (double)aHu.bki.T(var0);
               }
            } else {
               return (double)aHu.bki.T(var0);
            }
         } else {
            return (double)aHu.bki.T(var0);
         }
      } else {
         return Double.MAX_VALUE;
      }
   }

   private static boolean w(Entity var0) {
      return ah(var0.gW) && ah(var0.gX) && ah(var0.gY);
   }

   private static boolean ah(double var0) {
      return !Double.isNaN(var0) && !Double.isInfinite(var0);
   }

   @Generated
   private aiv() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
