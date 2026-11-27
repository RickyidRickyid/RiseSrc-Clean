package hackclient.rise;

import java.util.Arrays;
import lombok.Generated;
import net.minecraft.entity.Entity;

public final class ait implements aeh {
   private static float aSc;
   private static float aSd;
   public static final double aSe = 0.221;
   public static final double aSf = 0.66;
   public static final double aSg = 1.3F;
   public static final double aSh = 0.3F;
   public static final double aSi = 2.5;
   public static final double aSj = 0.4751131221719457;
   public static final double aSk = 0.42F;
   public static final double aSl = 159.9F;
   public static final double aSm = 1.0E-5;
   public static final double aSn = 0.0626;
   public static final double aSo = 0.015625;
   public static final double aSp = 0.98F;
   public static final double aSq = 0.8F;
   public static final double aSr = 0.5;
   public static final double aSs = 0.5203620003898759;
   public static final double[] aSt = new double[]{1.0, 1.4304347400741908, 1.7347825295420372, 1.9217390955733897};
   public static final double aSu = -0.09800000190735147;
   public static final double aSv = -0.0784000015258789;

   public static boolean isMoving() {
      return aHu.bki.cyp != 0.0F || aHu.bki.cyo != 0.0F;
   }

   public static boolean enoughMovementForSprinting() {
      return Math.abs(aHu.bki.cyp) >= 0.8F || Math.abs(aHu.bki.cyo) >= 0.8F;
   }

   public static boolean canSprint(boolean var0) {
      return var0
         ? aHu.bki.cyp >= 0.8F
            && !aHu.bki.cvm
            && (aHu.bki.acK().getFoodLevel() > 6 || aHu.bki.cLJ.cNb)
            && !aHu.bki.a(net.minecraft.potion.a.dka)
            && !aHu.bki.isUsingItem()
            && !aHu.bki.isSneaking()
         : enoughMovementForSprinting();
   }

   public static double movementDelta() {
      return Math.hypot(aHu.bki.gW - aHu.bki.aTq, aHu.bki.gY - aHu.bki.aTs);
   }

   public static double speedPotionAmp(double var0) {
      return aHu.bki.a(net.minecraft.potion.a.djM) ? (double)(aHu.bki.b(net.minecraft.potion.a.djM).ajR() + 1) * var0 : 0.0;
   }

   public static double jumpMotion() {
      return jumpBoostMotion(0.42F);
   }

   public static double jumpBoostMotion(double var0) {
      return aHu.bki.a(net.minecraft.potion.a.djT) ? var0 + (double)((float)(aHu.bki.b(net.minecraft.potion.a.djT).ajR() + 1) * 0.1F) : var0;
   }

   public static javax.vecmath.Vector2d ae(double var0) {
      net.minecraft.util.cc var2 = aHu.bki.bnP;
      double var3 = (double)var2.cyp;
      double var5 = (double)var2.dCI;
      double var7 = (double)aHu.bki.pr;
      if (var3 == 0.0 && var5 == 0.0) {
         return new javax.vecmath.Vector2d(0.0, 0.0);
      } else {
         if (var5 > 0.0) {
            var5 = 1.0;
         } else if (var5 < 0.0) {
            var5 = -1.0;
         }

         if (var3 != 0.0) {
            if (var5 > 0.0) {
               var7 += var3 > 0.0 ? -45.0 : 45.0;
            } else if (var5 < 0.0) {
               var7 += var3 > 0.0 ? 45.0 : -45.0;
            }

            var5 = 0.0;
            if (var3 > 0.0) {
               var3 = 1.0;
            } else if (var3 < 0.0) {
               var3 = -1.0;
            }
         }

         double var9 = Math.cos(Math.toRadians(var7 + (double)abs.aKq));
         double var11 = Math.sin(Math.toRadians(var7 + (double)abs.aKq));
         return new javax.vecmath.Vector2d(var3 * var0 * var9 + var5 * var0 * var11, var3 * var0 * var11 - var5 * var0 * var9);
      }
   }

   public static int depthStriderLevel() {
      return net.minecraft.enchantment.l.S(aHu.bki);
   }

   public static float fallDistanceForDamage() {
      float var0 = 3.0F;
      if (aHu.bki.a(net.minecraft.potion.a.djT)) {
         int var1 = aHu.bki.b(net.minecraft.potion.a.djT).ajR();
         var0 += (float)(var1 + 1);
      }

      return var0;
   }

   public static double roundToGround(double var0) {
      return (double)Math.round(var0 / 0.015625) * 0.015625;
   }

   public static double predictedMotion(double var0) {
      return (var0 - 0.08) * 0.98F;
   }

   public static void forward(double var0) {
      double var2 = direction();
      aHu.bki.uf = -Math.sin(var2) * var0;
      aHu.bki.uh = Math.cos(var2) * var0;
   }

   public static double predictedMotion(double var0, int var2) {
      if (var2 == 0) {
         return var0;
      } else {
         double var3 = var0;

         for (int var5 = 0; var5 < var2; var5++) {
            var3 = (var3 - 0.08) * 0.98F;
         }

         return var3;
      }
   }

   public static float getMoveX(float var0) {
      return (float)(-Math.sin(Math.toRadians((double)var0)));
   }

   public static float getMoveZ(float var0) {
      return (float)Math.cos(Math.toRadians((double)var0));
   }

   public static float getMoveX() {
      return getMoveX(aHu.bki.pr);
   }

   public static float getMoveZ() {
      return getMoveZ(aHu.bki.pr);
   }

   public static double getLastVelocityDelta() {
      return Math.hypot(aHu.bki.cvP, aHu.bki.cvP);
   }

   public static double vX() {
      double var0 = 0.2873;
      if (aHu.bki.a(net.minecraft.potion.a.djM)) {
         var0 *= 1.0 + 0.2 * (double)(aHu.bki.b(net.minecraft.potion.a.djM).ajR() + 1);
      }

      return var0;
   }

   public static double getAllowedHorizontalDistance() {
      boolean var2 = false;
      double var0;
      if (aHu.bki.cvu) {
         var0 = 0.105;
      } else if (aiv.wd()) {
         var0 = 0.11500000208616258;
         int var3 = depthStriderLevel();
         if (var3 > 0) {
            var0 *= aSt[var3];
            var2 = true;
         }
      } else if (aHu.bki.isSneaking()) {
         var0 = 0.0663000026345253;
      } else {
         var0 = 0.221;
         var2 = true;
      }

      if (var2) {
         if (canSprint(false)) {
            var0 *= 1.3F;
         }

         ScaffoldModule var4 = a.a.g().c(ScaffoldModule.class);
         if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).cKg > 0 && (!var4.isEnabled() || !var4.ajt.xq())) {
            var0 *= 1.0 + 0.2 * (double)(aHu.bki.b(net.minecraft.potion.a.djM).ajR() + 1);
         }

         if (aHu.bki.a(net.minecraft.potion.a.djN)) {
            var0 = 0.29;
         }
      }

      return var0;
   }

   public static void jumpRandom(double var0) {
      aHu.bki.ug = var0 + Math.random() / 500.0;
   }

   public static void strafe() {
      a(speed(), aHu.bki);
   }

   public static void u(Entity var0) {
      a(speed(), var0);
   }

   public static void strafe(double var0) {
      a(var0, aHu.bki);
   }

   public static void a(double var0, Entity var2) {
      if (isMoving()) {
         double var3 = direction();
         var2.uf = (double)(-net.minecraft.util.bt.bx((float)var3)) * var0;
         var2.uh = (double)net.minecraft.util.bt.bB((float)var3) * var0;
      }
   }

   public static void a(double var0, float var2) {
      if (isMoving()) {
         var2 = (float)Math.toRadians((double)var2);
         aHu.bki.uf = (double)(-net.minecraft.util.bt.bx(var2)) * var0;
         aHu.bki.uh = (double)net.minecraft.util.bt.bB(var2) * var0;
      }
   }

   public static void stop() {
      aHu.bki.uf = 0.0;
      aHu.bki.uh = 0.0;
   }

   public static double direction() {
      float var0 = aHu.bki.pr;
      if (aHu.bki.cyp < 0.0F) {
         var0 += 180.0F;
      }

      float var1 = 1.0F;
      if (aHu.bki.cyp < 0.0F) {
         var1 = -0.5F;
      } else if (aHu.bki.cyp > 0.0F) {
         var1 = 0.5F;
      }

      if (aHu.bki.cyo > 0.0F) {
         var0 -= 90.0F * var1;
      }

      if (aHu.bki.cyo < 0.0F) {
         var0 += 90.0F * var1;
      }

      return Math.toRadians((double)var0);
   }

   public static float moveYaw(double var0, double var2) {
      return var0 == 0.0 && var2 == 0.0 ? aHu.bki.pn : (float)(Math.toDegrees(Math.atan2(var2, var0)) - 90.0);
   }

   public static double m(Event_ea var0) {
      float var1 = aHu.bki.pr;
      if (var0.getForward() < 0.0F) {
         var1 += 180.0F;
      }

      float var2 = 1.0F;
      if (var0.getForward() < 0.0F) {
         var2 = -0.5F;
      } else if (var0.getForward() > 0.0F) {
         var2 = 0.5F;
      }

      if (var0.getStrafe() > 0.0F) {
         var1 -= 70.0F * var2;
      }

      if (var0.getStrafe() < 0.0F) {
         var1 += 70.0F * var2;
      }

      return Math.toRadians((double)var1);
   }

   public static double h(float var0, float var1) {
      float var2 = aHu.bki.pr;
      if (var0 < 0.0F) {
         var2 += 180.0F;
      }

      float var3 = 1.0F;
      if (var0 < 0.0F) {
         var3 = -0.5F;
      } else if (var0 > 0.0F) {
         var3 = 0.5F;
      }

      if (var1 > 0.0F) {
         var2 -= 70.0F * var3;
      }

      if (var1 < 0.0F) {
         var2 += 70.0F * var3;
      }

      return Math.toRadians((double)var2);
   }

   public static double wrappedDirection() {
      float var0 = aHu.bki.pr;
      if (aHu.bki.cyp < 0.0F && aHu.bki.cyo == 0.0F) {
         var0 += 180.0F;
      }

      if (aHu.bki.cyo > 0.0F) {
         var0 -= 90.0F;
      }

      if (aHu.bki.cyo < 0.0F) {
         var0 += 90.0F;
      }

      return Math.toRadians((double)var0);
   }

   public static double direction(float var0, double var1, double var3) {
      if (var1 < 0.0) {
         var0 += 180.0F;
      }

      float var5 = 1.0F;
      if (var1 < 0.0) {
         var5 = -0.5F;
      } else if (var1 > 0.0) {
         var5 = 0.5F;
      }

      if (var3 > 0.0) {
         var0 -= 90.0F * var5;
      }

      if (var3 < 0.0) {
         var0 += 90.0F * var5;
      }

      return Math.toRadians((double)var0);
   }

   public static double speed() {
      return Math.hypot(aHu.bki.uf, aHu.bki.uh);
   }

   public static void c(Event_fa var0, double var1) {
      a(var0, var1, aHu.bki.pr, (double)aHu.bki.bnP.dCI, (double)aHu.bki.bnP.cyp);
   }

   public static void a(Event_fa var0, double var1, float var3, double var4, double var6) {
      double var8 = var6;
      double var10 = var4;
      float var12 = var3;
      if (var6 != 0.0) {
         if (var4 > 0.0) {
            var12 = var3 + (var6 > 0.0 ? -45.0F : 45.0F);
         } else if (var4 < 0.0) {
            var12 = var3 + (var6 > 0.0 ? 45.0F : -45.0F);
         }

         var10 = 0.0;
         if (var6 > 0.0) {
            var8 = 1.0;
         } else if (var6 < 0.0) {
            var8 = -1.0;
         }
      }

      double var13 = Math.cos(Math.toRadians((double)(var12 + abs.aKq)));
      double var15 = Math.sin(Math.toRadians((double)(var12 + abs.aKq)));
      var0.setPosX(var8 * var1 * var13 + var10 * var1 * var15);
      var0.setPosZ(var8 * var1 * var15 - var10 * var1 * var13);
   }

   public static void a(Event_ea var0, float var1) {
      float var2 = var0.getForward();
      float var3 = var0.getStrafe();
      double var4 = net.minecraft.util.bt.aM(Math.toDegrees(direction(aHu.bki.pn, (double)var2, (double)var3)));
      if (var2 != 0.0F || var3 != 0.0F) {
         float var6 = 0.0F;
         float var7 = 0.0F;
         float var8 = Float.MAX_VALUE;

         for (float var9 = -1.0F; var9 <= 1.0F; var9++) {
            for (float var10 = -1.0F; var10 <= 1.0F; var10++) {
               if (var10 != 0.0F || var9 != 0.0F) {
                  double var11 = net.minecraft.util.bt.aM(Math.toDegrees(direction(var1, (double)var9, (double)var10)));
                  double var13 = ahr.n(var4, var11);
                  if (var13 < (double)var8) {
                     var8 = (float)var13;
                     var6 = var9;
                     var7 = var10;
                  }
               }
            }
         }

         boolean var15 = var6 == 1.0F;
         boolean var16 = var6 == -1.0F;
         boolean var17 = var7 == 1.0F;
         if (var7 == -1.0F) {
            boolean var10000 = true;
         } else {
            boolean var18 = false;
         }

         aSc = var7;
         aSd = var6;
         var0.setForward(var6);
         var0.setStrafe(var7);
      }
   }

   public static double getMCFriction() {
      float var0 = 0.91F;
      if (aHu.bki.aO) {
         var0 = aHu.bkd
               .L(
                  new net.minecraft.util.b(
                     net.minecraft.util.bt.aI(aHu.bki.gW), net.minecraft.util.bt.aI(aHu.bki.Ve().dwY) - 1, net.minecraft.util.bt.aI(aHu.bki.gY)
                  )
               )
               .dg()
               .aWd
            * 0.91F;
      }

      return (double)var0;
   }

   public static double[] a(float var0, float var1, boolean var2, float var3, boolean var4) {
      float var5 = 0.02F;
      float var6 = aHu.bki.WR();
      if (var2) {
         float var7 = 0.54600006F;
         float var8 = 0.9999998F;
         var5 = var6 / 2.0F * 0.9999998F;
      }

      if (var4) {
         var5 = (float)((double)var5 + (double)(var2 ? var6 / 2.0F : 0.02F) * 0.3);
      }

      float var16 = var0 * var0 + var1 * var1;
      if (var16 >= 1.0E-4F) {
         var16 = net.minecraft.util.bt.bK(var16);
         if (var16 < 1.0F) {
            var16 = 1.0F;
         }

         var16 = var5 / var16;
         var0 *= var16;
         var1 *= var16;
         float var19 = net.minecraft.util.bt.bx(var3 * (float)abs.aKp / 180.0F);
         float var9 = net.minecraft.util.bt.bB(var3 * (float)abs.aKp / 180.0F);
         double var10 = (double)(var0 * var9 - var1 * var19);
         double var12 = (double)(var1 * var9 + var0 * var19);
         return new double[]{var10, var12};
      } else {
         return null;
      }
   }

   public static Vector2d b(float var0, float var1, boolean var2, float var3, boolean var4) {
      double[] var5 = a(var0, var1, var2, var3, var4);
      return var5 == null ? null : new Vector2d(var5[0], var5[1]);
   }

   public static Double moveFlyingSpeed(float var0, float var1, boolean var2, float var3, boolean var4) {
      double[] var5 = a(var0, var1, var2, var3, var4);
      return var5 == null ? null : Math.hypot(var5[0], var5[1]);
   }

   public static Double moveFlyingSpeed(boolean var0) {
      double[] var1 = a(0.98F, 0.98F, aHu.bki.aO, 180.0F, var0);
      return var1 == null ? null : Math.hypot(var1[0], var1[1]);
   }

   public static void partialStrafeMax(double var0) {
      b(var0, aHu.bki);
   }

   public static void b(double var0, Entity var2) {
      double var3 = var2.uf;
      double var5 = var2.uh;
      u(var2);
      var2.uf = var3 + Math.max(-var0, Math.min(var0, var2.uf - var3));
      var2.uh = var5 + Math.max(-var0, Math.min(var0, var2.uh - var5));
   }

   public static void partialStrafePercent(double var0) {
      var0 /= 100.0;
      var0 = Math.min(1.0, Math.max(0.0, var0));
      double var2 = aHu.bki.uf;
      double var4 = aHu.bki.uh;
      strafe();
      aHu.bki.uf = var2 + (aHu.bki.uf - var2) * var0;
      aHu.bki.uh = var4 + (aHu.bki.uh - var4) * var0;
   }

   public static double moveMaxFlying(boolean var0) {
      float var1 = 0.02F;
      float var2 = aHu.bki.WR() / 2.0F;
      float var3 = 0.98F;
      float var4 = 0.98F;
      float var5 = 180.0F;
      if (var0) {
         float var6 = 0.54600006F;
         float var7 = 0.9999998F;
         var1 = var2 * 0.9999998F;
      }

      var1 = (float)((double)var1 + (double)(var0 ? var2 : 0.02F) * 0.3);
      float var16 = var3 * var3 + var4 * var4;
      if (var16 >= 1.0E-4F) {
         var16 = (float)Math.sqrt((double)var16);
         if (var16 < 1.0F) {
            var16 = 1.0F;
         }

         var16 = var1 / var16;
         var3 *= var16;
         var4 *= var16;
         float var19 = net.minecraft.util.bt.bx(var5 * (float)abs.aKp / 180.0F);
         float var8 = net.minecraft.util.bt.bB(var5 * (float)abs.aKp / 180.0F);
         double var9 = (double)(var3 * var8 - var4 * var19);
         double var11 = (double)(var4 * var8 + var3 * var19);
         return Math.hypot(var9, var11);
      } else {
         return 0.0;
      }
   }

   public static float simulationStrafeAngle(float var0, float var1) {
      float var3 = (float)Math.toDegrees(direction());
      if (Math.abs(var0 - var3) <= var1) {
         var0 = var3;
      } else if (var0 > var3) {
         var0 -= var1;
      } else {
         var0 += var1;
      }

      a(speed(), var0);
      return var0;
   }

   public static float simulationStrafe(float var0) {
      double var1 = 0.02599999835384377;
      double var3 = 0.91F;
      double var5 = aHu.bki.Hg * var3;
      double var7 = aHu.bki.Hi * var3;
      float var9 = var0;
      float var10 = (float)Math.toDegrees(direction());

      for (int var11 = 0; var11 <= 360; var11++) {
         a(speed(), var0);
         double var12 = Math.abs(aHu.bki.uf);
         double var14 = Math.abs(aHu.bki.uh);
         double var16 = var5 - var1;
         double var18 = var7 - var1;
         if (var0 == var10 || var12 < var16 || var14 < var18) {
            break;
         }

         var9 = var0;
         if (Math.abs(var0 - var10) <= 1.0F) {
            var0 = var10;
         } else if (var0 > var10) {
            var0--;
         } else {
            var0++;
         }
      }

      a(speed(), var9);
      return var9;
   }

   public static void preventDiagonalSpeed() {
      net.minecraft.client.settings.d[] var0 = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckN, aHu.aLB.ckM, aHu.aLB.ckL};
      int[] var1 = new int[]{0};
      Arrays.stream(var0).forEach(var1x -> var1[0] += var1x.RQ() ? 1 : 0);
      boolean var2 = var1[0] == 1;
      if (!var2) {
         double var7 = aHu.bki.aO ? 0.0026000750109401644 : 5.199896488849598E-4;
         moveFlying(-var7);
      }
   }

   public static void useDiagonalSpeed() {
      net.minecraft.client.settings.d[] var0 = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckN, aHu.aLB.ckM, aHu.aLB.ckL};
      int[] var1 = new int[]{0};
      Arrays.stream(var0).forEach(var1x -> var1[0] += var1x.RQ() ? 1 : 0);
      boolean var2 = var1[0] == 1;
      if (var2) {
         double var7 = aHu.bki.aO ? 0.0026000750109401644 : 5.199896488849598E-4;
         moveFlying(var7);
      }
   }

   public static void c(double var0, Entity var2) {
      if (isMoving()) {
         double var3 = getMCFriction();
         double var5 = var3 > 1.0E-6 ? var0 / var3 : var0;
         double var7 = direction();
         var2.uf = (double)(-net.minecraft.util.bt.bx((float)var7)) * var5;
         var2.uh = (double)net.minecraft.util.bt.bB((float)var7) * var5;
      }
   }

   public static void strafeNoFriction(double var0) {
      c(var0, aHu.bki);
   }

   public static void moveFlying(double var0) {
      if (isMoving()) {
         double var2 = direction();
         aHu.bki.uf = aHu.bki.uf + (double)(-net.minecraft.util.bt.bx((float)var2)) * var0;
         aHu.bki.uh = aHu.bki.uh + (double)net.minecraft.util.bt.bB((float)var2) * var0;
      }
   }

   public static void moveFlying2(double var0, float var2) {
      aHu.bki.uf = aHu.bki.uf + (double)(-net.minecraft.util.bt.bx((float)Math.toRadians((double)var2))) * var0;
      aHu.bki.uh = aHu.bki.uh + (double)net.minecraft.util.bt.bB((float)Math.toRadians((double)var2)) * var0;
   }

   public static Vector3d a(Entity var0, Vector2f var1, int var2, boolean var3) {
      double var4 = var0.gW - var0.cvC;
      double var6 = var0.gY - var0.cvE;
      return a(new Vector3d(var0.gW, var0.gX, var0.gY), new Vector3d(var4, 0.0, var6), var0.pn, var1, var2, var3);
   }

   public static Vector3d a(Vector3d var0, Vector3d var1, float var2, Vector2f var3) {
      return a(var0, var1, var2, var3, 1, var3.x != 0.0F || var3.y != 0.0F);
   }

   public static Vector3d a(Vector3d var0, Vector3d var1, float var2, Vector2f var3, int var4, boolean var5) {
      for (int var6 = 0; var6 <= var4; var6++) {
         var1.z *= 0.54600006F;
         var1.x *= 0.54600006F;
         double[] var7 = a(var3.x, var3.y, true, var2, var5);
         if (var7 == null) {
            return var0;
         }

         var1.x = var1.x + var7[0];
         var1.y = 0.0;
         var1.z = var1.z + var7[1];
         var0 = var0.e(var1);
      }

      return var0;
   }

   public static Vector3d vY() {
      net.minecraft.client.entity.c var0 = new net.minecraft.client.entity.c(
         aHu, aHu.bkd, new net.minecraft.client.network.h(aHu, aHu.bkp, new net.minecraft.network.r(aHu.BG().dt().dcW), aHu.bki.IQ()), aHu.bki.Ej()
      );
      aHu.bkd.a(-99999, var0);
      var0.uf = aHu.bki.uf;
      var0.ug = aHu.bki.ug;
      var0.uh = aHu.bki.uh;
      var0.setPosition(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
      var0.pn = var0.pr = aHu.bki.pr;
      var0.aO = aHu.bki.aO;
      var0.setSprinting(aHu.bki.isSprinting());
      var0.bob = aHu.bki.bob;
      var0.bnP = new net.minecraft.util.cd(aHu.aLB);
      var0.bnP.auh();
      var0.cyp = var0.bnP.cyp;
      var0.cyo = var0.bnP.dCI;
      var0.DY();
      aHu.bkd.co(-99999);
      if (aHu.aLB.ckO.RQ() && aHu.bki.aO && aHu.bki.cyD <= 1) {
         var0.setPosition(var0.gW, var0.gX + jumpMotion(), var0.gY);
      }

      return new Vector3d(var0.gW, var0.gX, var0.gY);
   }

   @Generated
   private ait() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
