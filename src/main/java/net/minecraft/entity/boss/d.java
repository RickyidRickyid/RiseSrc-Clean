package net.minecraft.entity.boss;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ah;
import net.minecraft.entity.aj;
import net.minecraft.entity.p;
import net.minecraft.entity.ai.ag;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.ai.v;
import net.minecraft.entity.ai.z;
import net.minecraft.entity.item.i;
import net.minecraft.entity.monster.aa;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.j;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.nbt.n;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class d extends aa implements ah, f {
   private final float[] cEK = new float[2];
   private final float[] cEL = new float[2];
   private final float[] cEM = new float[2];
   private final float[] cEN = new float[2];
   private final int[] cEO = new int[2];
   private final int[] cEP = new int[2];
   private int cEQ;
   private static final Predicate<Entity> cER = new e();

   public d(World var1) {
      super(var1);
      this.aY(this.getMaxHealth());
      this.p(0.9F, 3.5F);
      this.cvX = true;
      ((net.minecraft.pathfinding.f)this.VG()).bU(true);
      this.cxn.a(0, new au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.a(this, 1.0, 40, 20.0F));
      this.cxn.a(5, new bd(this, 1.0));
      this.cxn.a(6, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(7, new z(this));
      this.cxo.a(1, new v(this, false));
      this.cxo.a(2, new ag<>(this, p.class, 0, false, false, cER));
      this.cxh = 50;
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(17, new Integer(0));
      this.cvY.a(18, new Integer(0));
      this.cvY.a(19, new Integer(0));
      this.cvY.a(20, new Integer(0));
   }

   @Override
   public void d(n var1) {
      super.d(var1);
      var1.B("Invul", this.Yv());
   }

   @Override
   public void e(n var1) {
      super.e(var1);
      this.eY(var1.eJ("Invul"));
   }

   @Override
   protected String VN() {
      return "mob.wither.idle";
   }

   @Override
   protected String Wz() {
      return "mob.wither.hurt";
   }

   @Override
   protected String WA() {
      return "mob.wither.death";
   }

   @Override
   public void DZ() {
      this.ug *= 0.6F;
      if (!this.bes.dGM && this.eZ(0) > 0) {
         Entity var1 = this.bes.cn(this.eZ(0));
         if (var1 != null) {
            if (this.gX < var1.gX || !this.Yw() && this.gX < var1.gX + 5.0) {
               if (this.ug < 0.0) {
                  this.ug = 0.0;
               }

               this.ug = this.ug + (0.5 - this.ug) * 0.6F;
            }

            double var2 = var1.gW - this.gW;
            double var4 = var1.gY - this.gY;
            double var6 = var2 * var2 + var4 * var4;
            if (var6 > 9.0) {
               double var8 = (double)bt.aG(var6);
               this.uf = this.uf + (var2 / var8 * 0.5 - this.uf) * 0.6F;
               this.uh = this.uh + (var4 / var8 * 0.5 - this.uh) * 0.6F;
            }
         }
      }

      if (this.uf * this.uf + this.uh * this.uh > 0.05F) {
         this.pn = (float)bt.z(this.uh, this.uf) * (180.0F / (float)Math.PI) - 90.0F;
      }

      super.DZ();

      for (int var20 = 0; var20 < 2; var20++) {
         this.cEN[var20] = this.cEL[var20];
         this.cEM[var20] = this.cEK[var20];
      }

      for (int var21 = 0; var21 < 2; var21++) {
         int var23 = this.eZ(var21 + 1);
         Entity var3 = null;
         if (var23 > 0) {
            var3 = this.bes.cn(var23);
         }

         if (var3 != null) {
            double var27 = this.eT(var21 + 1);
            double var28 = this.eU(var21 + 1);
            double var29 = this.eV(var21 + 1);
            double var10 = var3.gW - var27;
            double var12 = var3.gX + (double)var3.getEyeHeight() - var28;
            double var14 = var3.gY - var29;
            double var16 = (double)bt.aG(var10 * var10 + var14 * var14);
            float var18 = (float)(bt.z(var14, var10) * 180.0 / Math.PI) - 90.0F;
            float var19 = (float)(-(bt.z(var12, var16) * 180.0 / Math.PI));
            this.cEK[var21] = this.x(this.cEK[var21], var19, 40.0F);
            this.cEL[var21] = this.x(this.cEL[var21], var18, 10.0F);
         } else {
            this.cEL[var21] = this.x(this.cEL[var21], this.cxY, 10.0F);
         }
      }

      boolean var22 = this.Yw();

      for (int var24 = 0; var24 < 3; var24++) {
         double var26 = this.eT(var24);
         double var5 = this.eU(var24);
         double var7 = this.eV(var24);
         this.bes.a(as.dAx, var26 + this.tc.nextGaussian() * 0.3F, var5 + this.tc.nextGaussian() * 0.3F, var7 + this.tc.nextGaussian() * 0.3F, 0.0, 0.0, 0.0);
         if (var22 && this.bes.dGA.nextInt(4) == 0) {
            this.bes
               .a(as.dAB, var26 + this.tc.nextGaussian() * 0.3F, var5 + this.tc.nextGaussian() * 0.3F, var7 + this.tc.nextGaussian() * 0.3F, 0.7F, 0.7F, 0.5);
         }
      }

      if (this.Yv() > 0) {
         for (int var25 = 0; var25 < 3; var25++) {
            this.bes
               .a(
                  as.dAB,
                  this.gW + this.tc.nextGaussian() * 1.0,
                  this.gX + (double)(this.tc.nextFloat() * 3.3F),
                  this.gY + this.tc.nextGaussian() * 1.0,
                  0.7F,
                  0.7F,
                  0.9F
               );
         }
      }
   }

   @Override
   protected void VR() {
      if (this.Yv() > 0) {
         int var1 = this.Yv() - 1;
         if (var1 <= 0) {
            this.bes.a(this, this.gW, this.gX + (double)this.getEyeHeight(), this.gY, 7.0F, false, this.bes.SU().gy("mobGriefing"));
            this.bes.d(1013, new net.minecraft.util.b(this), 0);
         }

         this.eY(var1);
         if (this.aUE % 10 == 0) {
            this.P(10.0F);
         }
      } else {
         super.VR();

         for (int var13 = 1; var13 < 3; var13++) {
            if (this.aUE >= this.cEO[var13 - 1]) {
               this.cEO[var13 - 1] = this.aUE + 10 + this.tc.nextInt(10);
               if (this.bes.agY() == net.minecraft.world.f.dFj || this.bes.agY() == net.minecraft.world.f.dFk) {
                  int var2 = var13 - 1;
                  int var3 = this.cEP[var13 - 1];
                  this.cEP[var2] = this.cEP[var13 - 1] + 1;
                  if (var3 > 15) {
                     float var4 = 10.0F;
                     float var5 = 5.0F;
                     double var6 = bt.b(this.tc, this.gW - 10.0, this.gW + 10.0);
                     double var8 = bt.b(this.tc, this.gX - 5.0, this.gX + 5.0);
                     double var10 = bt.b(this.tc, this.gY - 10.0, this.gY + 10.0);
                     this.a(var13 + 1, var6, var8, var10, true);
                     this.cEP[var13 - 1] = 0;
                  }
               }

               int var15 = this.eZ(var13);
               if (var15 > 0) {
                  Entity var18 = this.bes.cn(var15);
                  if (var18 == null || !var18.UE() || !(this.U(var18) <= 900.0) || !this.aj(var18)) {
                     this.aq(var13, 0);
                  } else if (var18 instanceof EntityPlayer && ((EntityPlayer)var18).cLJ.cMZ) {
                     this.aq(var13, 0);
                  } else {
                     this.a(var13 + 1, (EntityLivingBase)var18);
                     this.cEO[var13 - 1] = this.aUE + 40 + this.tc.nextInt(20);
                     this.cEP[var13 - 1] = 0;
                  }
               } else {
                  List var17 = this.bes.a(EntityLivingBase.class, this.Ve().af(20.0, 8.0, 20.0), Predicates.and(cER, net.minecraft.util.ah.dyZ));

                  for (int var20 = 0; var20 < 10 && !var17.isEmpty(); var20++) {
                     EntityLivingBase var22 = (EntityLivingBase)var17.get(this.tc.nextInt(var17.size()));
                     if (var22 != this && var22.UE() && this.aj(var22)) {
                        if (var22 instanceof EntityPlayer) {
                           if (!((EntityPlayer)var22).cLJ.cMZ) {
                              this.aq(var13, var22.getEntityId());
                           }
                        } else {
                           this.aq(var13, var22.getEntityId());
                        }
                        break;
                     }

                     var17.remove(var22);
                  }
               }
            }
         }

         if (this.VI() != null) {
            this.aq(0, this.VI().getEntityId());
         } else {
            this.aq(0, 0);
         }

         if (this.cEQ > 0) {
            this.cEQ--;
            if (this.cEQ == 0 && this.bes.SU().gy("mobGriefing")) {
               int var14 = bt.aI(this.gX);
               int var16 = bt.aI(this.gW);
               int var19 = bt.aI(this.gY);
               boolean var21 = false;

               for (int var23 = -1; var23 <= 1; var23++) {
                  for (int var24 = -1; var24 <= 1; var24++) {
                     for (int var7 = 0; var7 <= 3; var7++) {
                        int var25 = var16 + var23;
                        int var9 = var14 + var7;
                        int var26 = var19 + var24;
                        net.minecraft.util.b var11 = new net.minecraft.util.b(var25, var9, var26);
                        Block var12 = this.bes.L(var11).dg();
                        if (var12.xO() != Material.bhM && D(var12)) {
                           var21 = this.bes.c(var11, true) || var21;
                        }
                     }
                  }
               }

               if (var21) {
                  this.bes.b(null, 1012, new net.minecraft.util.b(this), 0);
               }
            }
         }

         if (this.aUE % 20 == 0) {
            this.P(1.0F);
         }
      }
   }

   public static boolean D(Block var0) {
      return var0 != Blocks.cOz && var0 != Blocks.cQX && var0 != Blocks.cQY && var0 != Blocks.cRp && var0 != Blocks.cRN;
   }

   public void Yu() {
      this.eY(220);
      this.aY(this.getMaxHealth() / 3.0F);
   }

   @Override
   public void UP() {
   }

   @Override
   public int WC() {
      return 4;
   }

   private double eT(int var1) {
      if (var1 <= 0) {
         return this.gW;
      } else {
         float var2 = (this.cxY + (float)(180 * (var1 - 1))) / 180.0F * (float) Math.PI;
         float var3 = bt.bB(var2);
         return this.gW + (double)var3 * 1.3;
      }
   }

   private double eU(int var1) {
      return var1 <= 0 ? this.gX + 3.0 : this.gX + 2.2;
   }

   private double eV(int var1) {
      if (var1 <= 0) {
         return this.gY;
      } else {
         float var2 = (this.cxY + (float)(180 * (var1 - 1))) / 180.0F * (float) Math.PI;
         float var3 = bt.bx(var2);
         return this.gY + (double)var3 * 1.3;
      }
   }

   private float x(float var1, float var2, float var3) {
      float var4 = bt.bN(var2 - var1);
      if (var4 > var3) {
         var4 = var3;
      }

      if (var4 < -var3) {
         var4 = -var3;
      }

      return var1 + var4;
   }

   private void a(int var1, EntityLivingBase var2) {
      this.a(var1, var2.gW, var2.gX + (double)var2.getEyeHeight() * 0.5, var2.gY, var1 == 0 && this.tc.nextFloat() < 0.001F);
   }

   private void a(int var1, double var2, double var4, double var6, boolean var8) {
      this.bes.b(null, 1014, new net.minecraft.util.b(this), 0);
      double var9 = this.eT(var1);
      double var11 = this.eU(var1);
      double var13 = this.eV(var1);
      double var15 = var2 - var9;
      double var17 = var4 - var11;
      double var19 = var6 - var13;
      j var21 = new j(this.bes, this, var15, var17, var19);
      if (var8) {
         var21.setInvulnerable(true);
      }

      var21.gX = var11;
      var21.gW = var9;
      var21.gY = var13;
      this.bes.H(var21);
   }

   @Override
   public void g(EntityLivingBase var1, float var2) {
      this.a(0, var1);
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (var1 == ad.dyw || var1.dl() instanceof d) {
         return false;
      } else if (this.Yv() > 0 && var1 != ad.dyA) {
         return false;
      } else {
         if (this.Yw()) {
            Entity var3 = var1.asR();
            if (var3 instanceof net.minecraft.entity.projectile.a) {
               return false;
            }
         }

         Entity var5 = var1.dl();
         if (var5 != null && !(var5 instanceof EntityPlayer) && var5 instanceof EntityLivingBase && ((EntityLivingBase)var5).WK() == this.WK()) {
            return false;
         } else {
            if (this.cEQ <= 0) {
               this.cEQ = 20;
            }

            for (int var4 = 0; var4 < this.cEP.length; var4++) {
               this.cEP[var4] = this.cEP[var4] + 3;
            }

            return super.a(var1, var2);
         }
      }
   }

   @Override
   protected void a(boolean var1, int var2) {
      i var3 = this.d(Items.cVt, 1);
      if (var3 != null) {
         var3.Zd();
      }

      if (!this.bes.dGM) {
         for (EntityPlayer var5 : this.bes.a(EntityPlayer.class, this.Ve().af(50.0, 100.0, 50.0))) {
            var5.a(net.minecraft.stats.b.dsy);
         }
      }
   }

   @Override
   protected void VQ() {
      this.cyf = 0;
   }

   @Override
   public int af(float var1) {
      return 15728880;
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   public void b(net.minecraft.potion.d var1) {
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(aj.czF).as(300.0);
      this.a(aj.czI).as(0.6F);
      this.a(aj.czG).as(40.0);
   }

   public float eW(int var1) {
      return this.cEL[var1];
   }

   public float eX(int var1) {
      return this.cEK[var1];
   }

   public int Yv() {
      return this.cvY.en(20);
   }

   public void eY(int var1) {
      this.cvY.b(20, var1);
   }

   public int eZ(int var1) {
      return this.cvY.en(17 + var1);
   }

   public void aq(int var1, int var2) {
      this.cvY.b(17 + var1, var2);
   }

   public boolean Yw() {
      return this.getHealth() <= this.getMaxHealth() / 2.0F;
   }

   @Override
   public net.minecraft.entity.z WK() {
      return net.minecraft.entity.z.czn;
   }

   @Override
   public void E(Entity var1) {
      this.cva = null;
   }
}
