package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class w extends q {
   private int cHW;
   net.minecraft.village.c cDv;
   private int cHE;
   private int cHX;

   public w(World var1) {
      super(var1);
      this.p(1.4F, 2.9F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(1, new net.minecraft.entity.ai.b(this, 1.0, true));
      this.cxn.a(2, new net.minecraft.entity.ai.af(this, 0.9, 32.0F));
      this.cxn.a(3, new net.minecraft.entity.ai.ac(this, 0.6, true));
      this.cxn.a(4, new net.minecraft.entity.ai.ae(this, 1.0));
      this.cxn.a(5, new net.minecraft.entity.ai.y(this));
      this.cxn.a(6, new bd(this, 0.6));
      this.cxn.a(7, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.j(this));
      this.cxo.a(2, new net.minecraft.entity.ai.v(this, false));
      this.cxo.a(3, new x<>(this, net.minecraft.entity.p.class, 10, false, true, aw.cIR));
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)0);
   }

   @Override
   protected void VR() {
      if (--this.cHW <= 0) {
         this.cHW = 70 + this.tc.nextInt(50);
         this.cDv = this.bes.awE().e(new net.minecraft.util.b(this), 32);
         if (this.cDv == null) {
            this.Vs();
         } else {
            net.minecraft.util.b var1 = this.cDv.auY();
            this.c(var1, (int)((float)this.cDv.auZ() * 0.6F));
         }
      }

      super.VR();
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(100.0);
      this.a(net.minecraft.entity.aj.czI).as(0.25);
   }

   @Override
   protected int eI(int var1) {
      return var1;
   }

   @Override
   protected void ai(Entity var1) {
      if (var1 instanceof aw && !(var1 instanceof d) && this.Wn().nextInt(20) == 0) {
         this.S((EntityLivingBase)var1);
      }

      super.ai(var1);
   }

   @Override
   public void DZ() {
      super.DZ();
      if (this.cHE > 0) {
         this.cHE--;
      }

      if (this.cHX > 0) {
         this.cHX--;
      }

      if (this.uf * this.uf + this.uh * this.uh > 2.5000003E-7F && this.tc.nextInt(5) == 0) {
         int var1 = bt.aI(this.gW);
         int var2 = bt.aI(this.gX - 0.2F);
         int var3 = bt.aI(this.gY);
         IBlockState var4 = this.bes.L(new net.minecraft.util.b(var1, var2, var3));
         Block var5 = var4.dg();
         if (var5.xO() != Material.bhM) {
            this.bes
               .a(
                  net.minecraft.util.as.dAX,
                  this.gW + ((double)this.tc.nextFloat() - 0.5) * (double)this.width,
                  this.Ve().dwY + 0.1,
                  this.gY + ((double)this.tc.nextFloat() - 0.5) * (double)this.width,
                  4.0 * ((double)this.tc.nextFloat() - 0.5),
                  0.5,
                  ((double)this.tc.nextFloat() - 0.5) * 4.0,
                  Block.a(var4)
               );
         }
      }
   }

   @Override
   public boolean i(Class<? extends EntityLivingBase> var1) {
      return (!this.aah() || !EntityPlayer.class.isAssignableFrom(var1)) && var1 != d.class && super.i(var1);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("PlayerCreated", this.aah());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bh(var1.eR("PlayerCreated"));
   }

   @Override
   public boolean ah(Entity var1) {
      this.cHE = 10;
      this.bes.a(this, (byte)4);
      boolean var2 = var1.a(net.minecraft.util.ad.ac(this), (float)(7 + this.tc.nextInt(15)));
      if (var2) {
         var1.ug += 0.4F;
         this.c(this, var1);
      }

      this.a("mob.irongolem.throw", 1.0F, 1.0F);
      return var2;
   }

   @Override
   public void a(byte var1) {
      if (var1 == 4) {
         this.cHE = 10;
         this.a("mob.irongolem.throw", 1.0F, 1.0F);
      } else if (var1 == 11) {
         this.cHX = 400;
      } else {
         super.a(var1);
      }
   }

   public net.minecraft.village.c aae() {
      return this.cDv;
   }

   public int aaf() {
      return this.cHE;
   }

   public void bg(boolean var1) {
      this.cHX = var1 ? 400 : 0;
      this.bes.a(this, (byte)11);
   }

   @Override
   protected String Wz() {
      return "mob.irongolem.hit";
   }

   @Override
   protected String WA() {
      return "mob.irongolem.death";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.irongolem.walk", 1.0F, 1.0F);
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3);

      for (int var4 = 0; var4 < var3; var4++) {
         this.a(Item.I(Blocks.cPg), 1, (float)BlockFlower$EnumFlowerType.aYz.yV());
      }

      int var6 = 3 + this.tc.nextInt(3);

      for (int var5 = 0; var5 < var6; var5++) {
         this.d(Items.cSD, 1);
      }
   }

   public int aag() {
      return this.cHX;
   }

   public boolean aah() {
      return (this.cvY.el(16) & 1) != 0;
   }

   public void bh(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 1));
      } else {
         this.cvY.b(16, (byte)(var2 & -2));
      }
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      if (!this.aah() && this.cyc != null && this.cDv != null) {
         this.cDv.H(this.cyc.yH(), -5);
      }

      super.b(var1);
   }
}
