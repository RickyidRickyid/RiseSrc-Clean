package net.minecraft.entity.passive;

import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class c extends a {
   private net.minecraft.util.b cuN;

   public c(World var1) {
      super(var1);
      this.p(0.5F, 0.9F);
      this.bo(true);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, new Byte((byte)0));
   }

   @Override
   protected float WL() {
      return 0.1F;
   }

   @Override
   protected float WM() {
      return super.WM() * 0.95F;
   }

   @Override
   protected String VN() {
      return this.aaH() && this.tc.nextInt(4) != 0 ? null : "mob.bat.idle";
   }

   @Override
   protected String Wz() {
      return "mob.bat.hurt";
   }

   @Override
   protected String WA() {
      return "mob.bat.death";
   }

   @Override
   public boolean Jq() {
      return false;
   }

   @Override
   protected void ai(Entity var1) {
   }

   @Override
   protected void WT() {
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(6.0);
   }

   public boolean aaH() {
      return (this.cvY.el(16) & 1) != 0;
   }

   public void bo(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 1));
      } else {
         this.cvY.b(16, (byte)(var2 & -2));
      }
   }

   @Override
   public void DY() {
      super.DY();
      if (this.aaH()) {
         this.uf = this.ug = this.uh = 0.0;
         this.gX = (double)bt.aI(this.gX) + 1.0 - (double)this.height;
      } else {
         this.ug *= 0.6F;
      }
   }

   @Override
   protected void VR() {
      super.VR();
      net.minecraft.util.b var1 = new net.minecraft.util.b(this);
      net.minecraft.util.b var2 = var1.arJ();
      if (this.aaH()) {
         if (!this.bes.L(var2).dg().xQ()) {
            this.bo(false);
            this.bes.b(null, 1015, var1, 0);
         } else {
            if (this.tc.nextInt(200) == 0) {
               this.pp = (float)this.tc.nextInt(360);
            }

            if (this.bes.f(this, 4.0) != null) {
               this.bo(false);
               this.bes.b(null, 1015, var1, 0);
            }
         }
      } else {
         if (this.cuN != null && (!this.bes.aG(this.cuN) || this.cuN.xg() < 1)) {
            this.cuN = null;
         }

         if (this.cuN == null || this.tc.nextInt(30) == 0 || this.cuN.ao((double)((int)this.gW), (double)((int)this.gX), (double)((int)this.gY)) < 4.0) {
            this.cuN = new net.minecraft.util.b(
               (int)this.gW + this.tc.nextInt(7) - this.tc.nextInt(7),
               (int)this.gX + this.tc.nextInt(6) - 2,
               (int)this.gY + this.tc.nextInt(7) - this.tc.nextInt(7)
            );
         }

         double var3 = (double)this.cuN.xf() + 0.5 - this.gW;
         double var5 = (double)this.cuN.xg() + 0.1 - this.gX;
         double var7 = (double)this.cuN.xj() + 0.5 - this.gY;
         this.uf = this.uf + (Math.signum(var3) * 0.5 - this.uf) * 0.1F;
         this.ug = this.ug + (Math.signum(var5) * 0.7F - this.ug) * 0.1F;
         this.uh = this.uh + (Math.signum(var7) * 0.5 - this.uh) * 0.1F;
         float var9 = (float)(bt.z(this.uh, this.uf) * 180.0 / Math.PI) - 90.0F;
         float var10 = bt.bN(var9 - this.pn);
         this.cyp = 0.5F;
         this.pn += var10;
         if (this.tc.nextInt(100) == 0 && this.bes.L(var2).dg().xQ()) {
            this.bo(true);
         }
      }
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   protected void a(double var1, boolean var3, Block var4, net.minecraft.util.b var5) {
   }

   @Override
   public boolean UV() {
      return true;
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         if (!this.bes.dGM && this.aaH()) {
            this.bo(false);
         }

         return super.a(var1, var2);
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cvY.b(16, var1.eH("BatFlags"));
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.a("BatFlags", this.cvY.el(16));
   }

   @Override
   public boolean Vn() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.gW, this.Ve().dwY, this.gY);
      if (var1.xg() >= this.bes.awn()) {
         return false;
      } else {
         int var2 = this.bes.aP(var1);
         byte var3 = 4;
         if (this.a(this.bes.awA())) {
            var3 = 7;
         } else if (this.tc.nextBoolean()) {
            return false;
         }

         return var2 <= this.tc.nextInt(var3) && super.Vn();
      }
   }

   private boolean a(Calendar var1) {
      return var1.get(2) + 1 == 10 && var1.get(5) >= 20 || var1.get(2) + 1 == 11 && var1.get(5) <= 3;
   }

   @Override
   public float getEyeHeight() {
      return this.height / 2.0F;
   }
}
