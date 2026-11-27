package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.j;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.q;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockRedstoneComparator extends BlockRedstoneDiode implements ITileEntityProvider {
   public static final PropertyBool bcX = PropertyBool.cv("powered");
   public static final PropertyEnum<BlockRedstoneComparator$Mode> bcY = PropertyEnum.c("mode", BlockRedstoneComparator$Mode.class);

   public BlockRedstoneComparator(boolean var1) {
      super(var1);
      this.h(this.aWe.AE().a(aWZ, ao.dzI).a(bcX, false).a(bcY, BlockRedstoneComparator$Mode.bda));
      this.aVS = true;
   }

   @Override
   public String yn() {
      return cr.go("item.comparator.name");
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cVy;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cVy;
   }

   @Override
   protected int q(IBlockState var1) {
      return 2;
   }

   @Override
   protected IBlockState r(IBlockState var1) {
      Boolean var2 = var1.b(bcX);
      BlockRedstoneComparator$Mode var3 = var1.b(bcY);
      ao var4 = var1.b(aWZ);
      return Blocks.cRC.yz().a(aWZ, var4).a(bcX, var2).a(bcY, var3);
   }

   @Override
   protected IBlockState s(IBlockState var1) {
      Boolean var2 = var1.b(bcX);
      BlockRedstoneComparator$Mode var3 = var1.b(bcY);
      ao var4 = var1.b(aWZ);
      return Blocks.cRB.yz().a(aWZ, var4).a(bcX, var2).a(bcY, var3);
   }

   @Override
   protected boolean t(IBlockState var1) {
      return this.bde || var1.b(bcX);
   }

   @Override
   protected int a(l var1, b var2, IBlockState var3) {
      d var4 = var1.K(var2);
      return var4 instanceof q ? ((q)var4).arh() : 0;
   }

   private int x(World var1, b var2, IBlockState var3) {
      return var3.b(bcY) == BlockRedstoneComparator$Mode.bdb ? Math.max(this.z(var1, var2, var3) - this.c(var1, var2, var3), 0) : this.z(var1, var2, var3);
   }

   @Override
   protected boolean y(World var1, b var2, IBlockState var3) {
      int var4 = this.z(var1, var2, var3);
      if (var4 >= 15) {
         return true;
      } else if (var4 == 0) {
         return false;
      } else {
         int var5 = this.c(var1, var2, var3);
         return var5 == 0 || var4 >= var5;
      }
   }

   @Override
   protected int z(World var1, b var2, IBlockState var3) {
      int var4 = super.z(var1, var2, var3);
      ao var5 = var3.b(aWZ);
      b var6 = var2.x(var5);
      Block var7 = var1.L(var6).dg();
      if (var7.yw()) {
         var4 = var7.h(var1, var6);
      } else if (var4 < 15 && var7.xQ()) {
         var6 = var6.x(var5);
         var7 = var1.L(var6).dg();
         if (var7.yw()) {
            var4 = var7.h(var1, var6);
         } else if (var7.xO() == Material.bhM) {
            j var8 = this.a(var1, var5, var6);
            if (var8 != null) {
               var4 = var8.Zh();
            }
         }
      }

      return var4;
   }

   private j a(World var1, ao var2, b var3) {
      List var4 = var1.a(
         j.class,
         new AxisAlignedBB((double)var3.xf(), (double)var3.xg(), (double)var3.xj(), (double)(var3.xf() + 1), (double)(var3.xg() + 1), (double)(var3.xj() + 1)),
         new BlockRedstoneComparator$1(this, var2)
      );
      return var4.size() == 1 ? (j)var4.get(0) : null;
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (!var4.cLJ.cNd) {
         return false;
      } else {
         var3 = var3.c(bcY);
         var1.a(
            (double)var2.xf() + 0.5,
            (double)var2.xg() + 0.5,
            (double)var2.xj() + 0.5,
            "random.click",
            0.3F,
            var3.b(bcY) == BlockRedstoneComparator$Mode.bdb ? 0.55F : 0.5F
         );
         var1.a(var2, var3, 2);
         this.A(var1, var2, var3);
         return true;
      }
   }

   @Override
   protected void r(World var1, b var2, IBlockState var3) {
      if (!var1.e(var2, this)) {
         int var4 = this.x(var1, var2, var3);
         d var5 = var1.K(var2);
         int var6 = var5 instanceof q ? ((q)var5).arh() : 0;
         if (var4 != var6 || this.t(var3) != this.y(var1, var2, var3)) {
            if (this.C(var1, var2, var3)) {
               var1.a(var2, this, 2, -1);
            } else {
               var1.a(var2, this, 2, 0);
            }
         }
      }
   }

   private void A(World var1, b var2, IBlockState var3) {
      int var4 = this.x(var1, var2, var3);
      d var5 = var1.K(var2);
      int var6 = 0;
      if (var5 instanceof q var7) {
         var6 = var7.arh();
         var7.hm(var4);
      }

      if (var6 != var4 || var3.b(bcY) == BlockRedstoneComparator$Mode.bda) {
         boolean var9 = this.y(var1, var2, var3);
         boolean var8 = this.t(var3);
         if (var8 && !var9) {
            var1.a(var2, var3.a(bcX, false), 2);
         } else if (!var8 && var9) {
            var1.a(var2, var3.a(bcX, true), 2);
         }

         this.B(var1, var2, var3);
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (this.bde) {
         var1.a(var2, this.s(var3).a(bcX, true), 4);
      }

      this.A(var1, var2, var3);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      super.c(var1, var2, var3);
      var1.a(var2, this.a(var1, 0));
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      super.d(var1, var2, var3);
      var1.aU(var2);
      this.B(var1, var2, var3);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, int var4, int var5) {
      super.a(var1, var2, var3, var4, var5);
      d var6 = var1.K(var2);
      return var6 != null && var6.aE(var4, var5);
   }

   @Override
   public d a(World var1, int var2) {
      return new q();
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWZ, ao.hz(var1)).a(bcX, (var1 & 8) > 0).a(bcY, (var1 & 4) > 0 ? BlockRedstoneComparator$Mode.bdb : BlockRedstoneComparator$Mode.bda);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aWZ).atm();
      if (var1.b(bcX)) {
         var2 |= 8;
      }

      if (var1.b(bcY) == BlockRedstoneComparator$Mode.bdb) {
         var2 |= 4;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWZ, bcY, bcX);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aWZ, var8.Vc().ato()).a(bcX, false).a(bcY, BlockRedstoneComparator$Mode.bda);
   }
}
