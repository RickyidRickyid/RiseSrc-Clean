package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public abstract class BlockRedstoneDiode extends BlockDirectional {
   protected final boolean bde;

   protected BlockRedstoneDiode(boolean var1) {
      super(Material.bic);
      this.bde = var1;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean d(World var1, b var2) {
      return World.v(var1, var2.arK()) && super.d(var1, var2);
   }

   public boolean p(World var1, b var2) {
      return World.v(var1, var2.arK());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!this.b((l)var1, var2, var3)) {
         boolean var5 = this.y(var1, var2, var3);
         if (this.bde && !var5) {
            var1.a(var2, this.s(var3), 2);
         } else if (!this.bde) {
            var1.a(var2, this.r(var3), 2);
            if (!var5) {
               var1.a(var2, this.r(var3).dg(), this.u(var3), -1);
            }
         }
      }
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return var3.atx() != ap.dzY;
   }

   protected boolean t(IBlockState var1) {
      return this.bde;
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return this.a(var1, var2, var3, var4);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return !this.t(var3) ? 0 : (var3.b(aWZ) == var4 ? this.a(var1, var2, var3) : 0);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (this.p(var1, var2)) {
         this.r(var1, var2, var3);
      } else {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);

         for (ao var8 : ao.values()) {
            var1.c(var2.x(var8), this);
         }
      }
   }

   protected void r(World var1, b var2, IBlockState var3) {
      if (!this.b((l)var1, var2, var3)) {
         boolean var4 = this.y(var1, var2, var3);
         if ((this.bde && !var4 || !this.bde && var4) && !var1.e(var2, this)) {
            byte var5 = -1;
            if (this.C(var1, var2, var3)) {
               var5 = -3;
            } else if (this.bde) {
               var5 = -2;
            }

            var1.a(var2, this, this.q(var3), var5);
         }
      }
   }

   public boolean b(l var1, b var2, IBlockState var3) {
      return false;
   }

   protected boolean y(World var1, b var2, IBlockState var3) {
      return this.z(var1, var2, var3) > 0;
   }

   protected int z(World var1, b var2, IBlockState var3) {
      ao var4 = var3.b(aWZ);
      b var5 = var2.x(var4);
      int var6 = var1.k(var5, var4);
      if (var6 >= 15) {
         return var6;
      } else {
         IBlockState var7 = var1.L(var5);
         return Math.max(var6, var7.dg() == Blocks.cPx ? var7.b(BlockRedstoneWire.bdp) : 0);
      }
   }

   protected int c(l var1, b var2, IBlockState var3) {
      ao var4 = var3.b(aWZ);
      ao var5 = var4.atp();
      ao var6 = var4.ats();
      return Math.max(this.c(var1, var2.x(var5), var5), this.c(var1, var2.x(var6), var6));
   }

   protected int c(l var1, b var2, ao var3) {
      IBlockState var4 = var1.L(var2);
      Block var5 = var4.dg();
      return this.q(var5) ? (var5 == Blocks.cPx ? var4.b(BlockRedstoneWire.bdp) : var1.i(var2, var3)) : 0;
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aWZ, var8.Vc().ato());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      if (this.y(var1, var2, var3)) {
         var1.a(var2, this, 1);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.B(var1, var2, var3);
   }

   protected void B(World var1, b var2, IBlockState var3) {
      ao var4 = var3.b(aWZ);
      b var5 = var2.x(var4.ato());
      var1.d(var5, this);
      var1.a(var5, this, var4);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3) {
      if (this.bde) {
         for (ao var7 : ao.values()) {
            var1.c(var2.x(var7), this);
         }
      }

      super.b(var1, var2, var3);
   }

   @Override
   public boolean xX() {
      return false;
   }

   protected boolean q(Block var1) {
      return var1.yi();
   }

   protected int a(l var1, b var2, IBlockState var3) {
      return 15;
   }

   public static boolean r(Block var0) {
      return Blocks.cQt.s(var0) || Blocks.cRB.s(var0);
   }

   public boolean s(Block var1) {
      return var1 == this.r(this.yz()).dg() || var1 == this.s(this.yz()).dg();
   }

   public boolean C(World var1, b var2, IBlockState var3) {
      ao var4 = var3.b(aWZ).ato();
      b var5 = var2.x(var4);
      return r(var1.L(var5).dg()) && var1.L(var5).b(aWZ) != var4;
   }

   protected int u(IBlockState var1) {
      return this.q(var1);
   }

   protected abstract int q(IBlockState var1);

   protected abstract IBlockState r(IBlockState var1);

   protected abstract IBlockState s(IBlockState var1);

   @Override
   public boolean j(Block var1) {
      return this.s(var1);
   }

   @Override
   public av ya() {
      return av.dBn;
   }
}
