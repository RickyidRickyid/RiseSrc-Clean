package net.minecraft.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneDiode;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.world.World;
import org.apache.commons.lang3.Validate;

public abstract class l extends Entity {
   private int cwR;
   protected net.minecraft.util.b cwS;
   public ao cwT;

   public l(World var1) {
      super(var1);
      this.p(0.5F, 0.5F);
   }

   public l(World var1, net.minecraft.util.b var2) {
      this(var1);
      this.cwS = var2;
   }

   @Override
   protected void Jm() {
   }

   protected void t(ao var1) {
      Validate.notNull(var1);
      Validate.isTrue(var1.atx().atB());
      this.cwT = var1;
      this.cvh = this.pn = (float)(this.cwT.atm() * 90);
      this.Vv();
   }

   private void Vv() {
      if (this.cwT != null) {
         double var1 = (double)this.cwS.xf() + 0.5;
         double var3 = (double)this.cwS.xg() + 0.5;
         double var5 = (double)this.cwS.xj() + 0.5;
         double var7 = 0.46875;
         double var9 = this.eD(this.Vx());
         double var11 = this.eD(this.Vy());
         var1 -= (double)this.cwT.att() * 0.46875;
         var5 -= (double)this.cwT.atv() * 0.46875;
         var3 += var11;
         ao var13 = this.cwT.ats();
         var1 += var9 * (double)var13.att();
         var5 += var9 * (double)var13.atv();
         this.gW = var1;
         this.gX = var3;
         this.gY = var5;
         double var14 = (double)this.Vx();
         double var16 = (double)this.Vy();
         double var18 = (double)this.Vx();
         if (this.cwT.atx() == net.minecraft.util.ap.dzZ) {
            var18 = 1.0;
         } else {
            var14 = 1.0;
         }

         var14 /= 32.0;
         var16 /= 32.0;
         var18 /= 32.0;
         this.n(new AxisAlignedBB(var1 - var14, var3 - var16, var5 - var18, var1 + var14, var3 + var16, var5 + var18));
      }
   }

   private double eD(int var1) {
      return var1 % 32 == 0 ? 0.5 : 0.0;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.cwR++ == 100 && !this.bes.dGM) {
         this.cwR = 0;
         if (!this.cvw && !this.Vw()) {
            this.Uf();
            this.ac(null);
         }
      }
   }

   public boolean Vw() {
      if (!this.bes.a(this, this.Ve()).isEmpty()) {
         return false;
      } else {
         int var1 = Math.max(1, this.Vx() / 16);
         int var2 = Math.max(1, this.Vy() / 16);
         net.minecraft.util.b var3 = this.cwS.x(this.cwT.ato());
         ao var4 = this.cwT.ats();

         for (int var5 = 0; var5 < var1; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
               net.minecraft.util.b var7 = var3.d(var4, var5).hq(var6);
               Block var8 = this.bes.L(var7).dg();
               if (!var8.xO().Ai() && !BlockRedstoneDiode.r(var8)) {
                  return false;
               }
            }
         }

         for (Entity var10 : this.bes.b(this, this.Ve())) {
            if (var10 instanceof l) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public boolean UA() {
      return true;
   }

   @Override
   public boolean Y(Entity var1) {
      return var1 instanceof EntityPlayer && this.a(net.minecraft.util.ad.L((EntityPlayer)var1), 0.0F);
   }

   @Override
   public ao Vc() {
      return this.cwT;
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         if (!this.cvw && !this.bes.dGM) {
            this.Uf();
            this.Uy();
            this.ac(var1.dl());
         }

         return true;
      }
   }

   @Override
   public void A(double var1, double var3, double var5) {
      if (!this.bes.dGM && !this.cvw && var1 * var1 + var3 * var3 + var5 * var5 > 0.0) {
         this.Uf();
         this.ac(null);
      }
   }

   @Override
   public void P(double var1, double var3, double var5) {
      if (!this.bes.dGM && !this.cvw && var1 * var1 + var3 * var3 + var5 * var5 > 0.0) {
         this.Uf();
         this.ac(null);
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      var1.a("Facing", (byte)this.cwT.atm());
      var1.B("TileX", this.Vz().xf());
      var1.B("TileY", this.Vz().xg());
      var1.B("TileZ", this.Vz().xj());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      this.cwS = new net.minecraft.util.b(var1.eJ("TileX"), var1.eJ("TileY"), var1.eJ("TileZ"));
      ao var2;
      if (var1.C("Direction", 99)) {
         var2 = net.minecraft.util.ao.hz(var1.eH("Direction"));
         this.cwS = this.cwS.x(var2);
      } else if (var1.C("Facing", 99)) {
         var2 = net.minecraft.util.ao.hz(var1.eH("Facing"));
      } else {
         var2 = net.minecraft.util.ao.hz(var1.eH("Dir"));
      }

      this.t(var2);
   }

   public abstract int Vx();

   public abstract int Vy();

   public abstract void ac(Entity var1);

   @Override
   protected boolean UB() {
      return false;
   }

   @Override
   public void setPosition(double var1, double var3, double var5) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      net.minecraft.util.b var7 = this.cwS;
      this.cwS = new net.minecraft.util.b(var1, var3, var5);
      if (!this.cwS.equals(var7)) {
         this.Vv();
         this.cwg = true;
      }
   }

   public net.minecraft.util.b Vz() {
      return this.cwS;
   }
}
