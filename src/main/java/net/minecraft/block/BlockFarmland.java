package net.minecraft.block;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.g;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockFarmland extends Block {
   public static final PropertyInteger aYa = PropertyInteger.e("moisture", 0, 7);

   protected BlockFarmland() {
      super(Material.bhO);
      this.h(this.aWe.AE().a(aYa, 0));
      this.P(true);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.9375F, 1.0F);
      this.aN(255);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47
         ? new AxisAlignedBB((double)var2.xf(), (double)var2.xg(), (double)var2.xj(), (double)(var2.xf() + 1), (double)(var2.xg() + 1), (double)(var2.xj() + 1))
         : new AxisAlignedBB(
            (double)var2.xf(), (double)var2.xg(), (double)var2.xj(), (double)(var2.xf() + 1), (double)((float)var2.xg() + 0.9375F), (double)(var2.xj() + 1)
         );
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      int var5 = var3.b(aYa);
      if (!this.E(var1, var2) && !var1.be(var2.arJ())) {
         if (var5 > 0) {
            var1.a(var2, var3.a(aYa, var5 - 1), 2);
         } else if (!this.D(var1, var2)) {
            var1.d(var2, Blocks.cOv.yz());
         }
      } else if (var5 < 7) {
         var1.a(var2, var3.a(aYa, 7), 2);
      }
   }

   @Override
   public void a(World var1, b var2, Entity var3, float var4) {
      if (var3 instanceof EntityLivingBase) {
         if (!var1.dGM && var1.dGA.nextFloat() < var4 - 0.5F) {
            if (!(var3 instanceof EntityPlayer) && !var1.SU().gy("mobGriefing")) {
               return;
            }

            var1.d(var2, Blocks.cOv.yz());
         }

         super.a(var1, var2, var3, var4);
      }
   }

   private boolean D(World var1, b var2) {
      Block var3 = var1.L(var2.arJ()).dg();
      return var3 instanceof BlockCrops || var3 instanceof BlockStem;
   }

   private boolean E(World var1, b var2) {
      for (g var4 : b.c(var2.C(-4, 0, -4), var2.C(4, 1, 4))) {
         if (var1.L(var4).dg().xO() == Material.bhT) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      super.a(var1, var2, var3, var4);
      if (var1.L(var2.arJ()).dg().xO().Ai()) {
         var1.d(var2, Blocks.cOv.yz());
      }
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      switch (var3) {
         case dzH:
            return true;
         case dzI:
         case dzJ:
         case dzK:
         case dzL:
            Block var4 = var1.L(var2).dg();
            return !var4.xX() && var4 != Blocks.cPC;
         default:
            return super.a(var1, var2, var3);
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Blocks.cOv.a(Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXc), var2, var3);
   }

   @Override
   public Item e(World var1, b var2) {
      return Item.I(Blocks.cOv);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aYa, var1 & 7);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aYa);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aYa);
   }
}
