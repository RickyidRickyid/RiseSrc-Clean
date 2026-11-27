package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.az;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.util.cr;
import net.minecraft.world.World;

public class l extends b {
   private final m<ai> cJL;
   private int cJM = 0;
   private int cJN = 0;
   private boolean cJO = false;
   private boolean cJP = false;
   private int cJQ = 0;
   private q cJR = q.cKa;
   private int cJS = 0;
   private final EntityPlayer cJT = null;

   public l(World var1) {
      super(var1);
      this.p(0.6F, 0.7F);
      this.cxk = new r(this, this);
      this.cxj = new s(this);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxm.bw(2.5F);
      this.cxn.a(1, new au(this));
      this.cxn.a(1, new o(this, 1.33));
      this.cxn.a(2, new az(this, 1.0, Items.cVl, false));
      this.cxn.a(2, new az(this, 1.0, Items.cVq, false));
      this.cxn.a(2, new az(this, 1.0, Item.I(Blocks.cPf), false));
      this.cxn.a(3, new net.minecraft.entity.ai.aa(this, 0.8));
      this.cxn.a(5, new p(this));
      this.cxn.a(5, new bd(this, 0.6));
      this.cxn.a(11, new be(this, EntityPlayer.class, 10.0F));
      this.cJL = new m<>(this, ai.class, 16.0F, 1.33, 1.33);
      this.cxn.a(4, this.cJL);
      this.av(0.0);
   }

   @Override
   protected float WO() {
      return this.cxj.XX() && this.cxj.getY() > this.gX + 0.5 ? 0.5F : this.cJR.abP();
   }

   public void a(q var1) {
      this.cJR = var1;
   }

   public float bn(float var1) {
      return this.cJN == 0 ? 0.0F : ((float)this.cJM + var1) / (float)this.cJN;
   }

   public void av(double var1) {
      this.VG().setSpeed(var1);
      this.cxj.k(this.cxj.getX(), this.cxj.getY(), this.cxj.getZ(), var1);
   }

   public void a(boolean var1, q var2) {
      super.aL(var1);
      if (!var1) {
         if (this.cJR == q.cKd) {
            this.cJR = q.cKa;
         }
      } else {
         this.av(1.5 * (double)var2.abO());
         this.a(this.abJ(), this.WL(), ((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F) * 0.8F);
      }

      this.cJO = var1;
   }

   public void b(q var1) {
      this.a(true, var1);
      this.cJN = var1.abQ();
      this.cJM = 0;
   }

   public boolean abE() {
      return this.cJO;
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(18, (byte)0);
   }

   @Override
   public void VR() {
      if (this.cxj.getSpeed() > 0.8) {
         this.a(q.cKc);
      } else if (this.cJR != q.cKd) {
         this.a(q.cKa);
      }

      if (this.cJQ > 0) {
         this.cJQ--;
      }

      if (this.cJS > 0) {
         this.cJS = this.cJS - this.tc.nextInt(3);
         if (this.cJS < 0) {
            this.cJS = 0;
         }
      }

      if (this.aO) {
         if (!this.cJP) {
            this.a(false, q.cJZ);
            this.abI();
         }

         if (this.abK() == 99 && this.cJQ == 0) {
            EntityLivingBase var1 = this.VI();
            if (var1 != null && this.U((Entity)var1) < 16.0) {
               this.u(var1.gW, var1.gY);
               this.cxj.k(var1.gW, var1.gX, var1.gY, this.cxj.getSpeed());
               this.b(q.cKd);
               this.cJP = true;
            }
         }

         r var4 = (r)this.cxk;
         if (!var4.abS()) {
            if (this.cxj.XX() && this.cJQ == 0) {
               net.minecraft.pathfinding.b var2 = this.cxm.ajt();
               Vec3 var3 = new Vec3(this.cxj.getX(), this.cxj.getY(), this.cxj.getZ());
               if (var2 != null && var2.ajq() < var2.ajp()) {
                  var3 = var2.au(this);
               }

               this.u(var3.dDW, var3.dDY);
               this.b(this.cJR);
            }
         } else if (!var4.abT()) {
            this.abF();
         }
      }

      this.cJP = this.aO;
   }

   @Override
   public void Uv() {
   }

   private void u(double var1, double var3) {
      this.pn = (float)(bt.z(var3 - this.gY, var1 - this.gW) * 180.0 / Math.PI) - 90.0F;
   }

   private void abF() {
      ((r)this.cxk).bB(true);
   }

   private void abG() {
      ((r)this.cxk).bB(false);
   }

   private void abH() {
      this.cJQ = this.abM();
   }

   private void abI() {
      this.abH();
      this.abG();
   }

   @Override
   public void DZ() {
      super.DZ();
      if (this.cJM != this.cJN) {
         if (this.cJM == 0 && !this.bes.dGM) {
            this.bes.a(this, (byte)1);
         }

         this.cJM++;
      } else if (this.cJN != 0) {
         this.cJM = 0;
         this.cJN = 0;
      }
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(10.0);
      this.a(net.minecraft.entity.aj.czI).as(0.3F);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("RabbitType", this.abK());
      var1.B("MoreCarrotTicks", this.cJS);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.fz(var1.eJ("RabbitType"));
      this.cJS = var1.eJ("MoreCarrotTicks");
   }

   protected String abJ() {
      return "mob.rabbit.hop";
   }

   @Override
   protected String VN() {
      return "mob.rabbit.idle";
   }

   @Override
   protected String Wz() {
      return "mob.rabbit.hurt";
   }

   @Override
   protected String WA() {
      return "mob.rabbit.death";
   }

   @Override
   public boolean ah(Entity var1) {
      if (this.abK() == 99) {
         this.a("mob.attack", 1.0F, (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
         return var1.a(net.minecraft.util.ad.ac(this), 8.0F);
      } else {
         return var1.a(net.minecraft.util.ad.ac(this), 3.0F);
      }
   }

   @Override
   public int WC() {
      return this.abK() == 99 ? 8 : super.WC();
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      return !this.a(var1) && super.a(var1, var2);
   }

   @Override
   protected void WB() {
      this.a(new ItemStack(Items.cUL, 1), 0.0F);
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(2) + this.tc.nextInt(1 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         this.d(Items.cUM, 1);
      }

      var3 = this.tc.nextInt(2);

      for (int var6 = 0; var6 < var3; var6++) {
         if (this.isBurning()) {
            this.d(Items.cUJ, 1);
         } else {
            this.d(Items.cUI, 1);
         }
      }
   }

   private boolean k(Item var1) {
      return var1 == Items.cVl || var1 == Items.cVq || var1 == Item.I(Blocks.cPf);
   }

   public l g(net.minecraft.entity.h var1) {
      l var2 = new l(this.bes);
      if (var1 instanceof l) {
         var2.fz(this.tc.nextBoolean() ? this.abK() : ((l)var1).abK());
      }

      return var2;
   }

   @Override
   public boolean ac(ItemStack var1) {
      return var1 != null && this.k(var1.bP());
   }

   public int abK() {
      return this.cvY.el(18);
   }

   public void fz(int var1) {
      if (var1 == 99) {
         this.cxn.a(this.cJL);
         this.cxn.a(4, new n(this));
         this.cxo.a(1, new net.minecraft.entity.ai.v(this, false));
         this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
         this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, ai.class, true));
         if (!this.yI()) {
            this.ef(cr.go("entity.KillerBunny.name"));
         }
      }

      this.cvY.b(18, (byte)var1);
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      int var3 = this.tc.nextInt(6);
      boolean var4 = false;
      if (var2 instanceof t) {
         var3 = ((t)var2).cKm;
         var4 = true;
      } else {
         var2 = new t(var3);
      }

      this.fz(var3);
      if (var4) {
         this.eC(-24000);
      }

      return var2;
   }

   boolean abL() {
      return this.cJS == 0;
   }

   protected int abM() {
      return this.cJR.getDuration();
   }

   protected void abN() {
      this.bes
         .a(
            as.dAY,
            this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
            this.gX + 0.5 + (double)(this.tc.nextFloat() * this.height),
            this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
            0.0,
            0.0,
            0.0,
            Block.a(Blocks.cRt.aM(7))
         );
      this.cJS = 100;
   }

   @Override
   public void a(byte var1) {
      if (var1 == 1) {
         this.Uw();
         this.cJN = 10;
         this.cJM = 0;
      } else {
         super.a(var1);
      }
   }
}
