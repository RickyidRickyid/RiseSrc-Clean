package net.minecraft.entity.item;

import net.minecraft.block.BlockRailBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.world.World;

public class s extends k {
   private int cGr = -1;

   public s(World var1) {
      super(var1);
   }

   public s(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public m WY() {
      return m.cGb;
   }

   @Override
   public IBlockState WZ() {
      return Blocks.cPo.yz();
   }

   @Override
   public void DY() {
      super.DY();
      if (this.cGr > 0) {
         this.cGr--;
         this.bes.a(as.dAx, this.gW, this.gX + 0.5, this.gY, 0.0, 0.0, 0.0);
      } else if (this.cGr == 0) {
         this.au(this.uf * this.uf + this.uh * this.uh);
      }

      if (this.cvm) {
         double var1 = this.uf * this.uf + this.uh * this.uh;
         if (var1 >= 0.01F) {
            this.au(var1);
         }
      }
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (var1.asR() instanceof net.minecraft.entity.projectile.a var4 && var4.isBurning()) {
         this.au(var4.uf * var4.uf + var4.ug * var4.ug + var4.uh * var4.uh);
      }

      return super.a(var1, var2);
   }

   @Override
   public void c(ad var1) {
      super.c(var1);
      double var2 = this.uf * this.uf + this.uh * this.uh;
      if (!var1.asL() && this.bes.SU().gy("doEntityDrops")) {
         this.a(new ItemStack(Blocks.cPo, 1), 0.0F);
      }

      if (var1.asW() || var1.asL() || var2 >= 0.01F) {
         this.au(var2);
      }
   }

   protected void au(double var1) {
      if (!this.bes.dGM) {
         double var3 = Math.sqrt(var1);
         if (var3 > 5.0) {
            var3 = 5.0;
         }

         this.bes.a(this, this.gW, this.gX, this.gY, (float)(4.0 + this.tc.nextDouble() * 1.5 * var3), true);
         this.Uf();
      }
   }

   @Override
   public void r(float var1, float var2) {
      if (var1 >= 3.0F) {
         float var3 = var1 / 10.0F;
         this.au((double)(var3 * var3));
      }

      super.r(var1, var2);
   }

   @Override
   public void b(int var1, int var2, int var3, boolean var4) {
      if (var4 && this.cGr < 0) {
         this.ZD();
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 10) {
         this.ZD();
      } else {
         super.a(var1);
      }
   }

   public void ZD() {
      this.cGr = 80;
      if (!this.bes.dGM) {
         this.bes.a(this, (byte)10);
         if (!this.Uq()) {
            this.bes.a(this, "game.tnt.primed", 1.0F, 1.0F);
         }
      }
   }

   public int ZE() {
      return this.cGr;
   }

   public boolean ZF() {
      return this.cGr > -1;
   }

   @Override
   public float a(net.minecraft.world.h var1, World var2, net.minecraft.util.b var3, IBlockState var4) {
      return this.ZF() && (BlockRailBase.p(var4) || BlockRailBase.P(var2, var3.arJ())) ? 0.0F : super.a(var1, var2, var3, var4);
   }

   @Override
   public boolean a(net.minecraft.world.h var1, World var2, net.minecraft.util.b var3, IBlockState var4, float var5) {
      return (!this.ZF() || !BlockRailBase.p(var4) && !BlockRailBase.P(var2, var3.arJ())) && super.a(var1, var2, var3, var4, var5);
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      if (var1.C("TNTFuse", 99)) {
         this.cGr = var1.eJ("TNTFuse");
      }
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("TNTFuse", this.cGr);
   }
}
