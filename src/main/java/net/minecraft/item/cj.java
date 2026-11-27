package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlab$EnumBlockHalf;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class cj extends af {
   private final BlockSlab dal;
   private final BlockSlab dam;

   public cj(Block var1, BlockSlab var2, BlockSlab var3) {
      super(var1);
      this.dal = var2;
      this.dam = var3;
      this.fW(0);
      this.bN(true);
   }

   @Override
   public int fV(int var1) {
      return var1;
   }

   @Override
   public String ao(ItemStack var1) {
      return this.dal.bm(var1.yP());
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var1.dap == 0) {
         return false;
      } else if (!var2.a(var4.x(var5), var5, var1)) {
         return false;
      } else {
         Object var9 = this.dal.F(var1);
         IBlockState var10 = var3.L(var4);
         if (var10.dg() == this.dal) {
            IProperty var11 = this.dal.zQ();
            Comparable var12 = var10.b(var11);
            BlockSlab$EnumBlockHalf var13 = var10.b(BlockSlab.bem);
            if ((
                  var5 == net.minecraft.util.ao.dzH && var13 == BlockSlab$EnumBlockHalf.beo
                     || var5 == net.minecraft.util.ao.dzG && var13 == BlockSlab$EnumBlockHalf.ben
               )
               && var12 == var9) {
               IBlockState var14 = this.dam.yz().a(var11, var12);
               if (var3.s(this.dam.a(var3, var4, var14)) && var3.a(var4, var14, 3)) {
                  var3.a(
                     (double)((float)var4.xf() + 0.5F),
                     (double)((float)var4.xg() + 0.5F),
                     (double)((float)var4.xj() + 0.5F),
                     this.dam.aVZ.yD(),
                     (this.dam.aVZ.getVolume() + 1.0F) / 2.0F,
                     this.dam.aVZ.yG() * 0.8F
                  );
                  var1.dap--;
               }

               return true;
            }
         }

         return this.a(var1, var3, var4.x(var5), var9) || super.a(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   @Override
   public boolean a(World var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, EntityPlayer var4, ItemStack var5) {
      IProperty var7 = this.dal.zQ();
      Object var8 = this.dal.F(var5);
      IBlockState var9 = var1.L(var2);
      if (var9.dg() == this.dal) {
         boolean var10 = var9.b(BlockSlab.bem) == BlockSlab$EnumBlockHalf.ben;
         if ((var3 == net.minecraft.util.ao.dzH && !var10 || var3 == net.minecraft.util.ao.dzG && var10) && var8 == var9.b(var7)) {
            return true;
         }
      }

      net.minecraft.util.b var11 = var2.x(var3);
      IBlockState var12 = var1.L(var11);
      return var12.dg() == this.dal && var8 == var12.b(var7) || super.a(var1, var2, var3, var4, var5);
   }

   private boolean a(ItemStack var1, World var2, net.minecraft.util.b var3, Object var4) {
      IBlockState var5 = var2.L(var3);
      if (var5.dg() == this.dal) {
         Comparable var6 = var5.b((IProperty<Comparable>)this.dal.zQ());
         if (var6 == var4) {
            IBlockState var7 = this.dam.yz().a(this.dal.zQ(), var6);
            if (var2.s(this.dam.a(var2, var3, var7)) && var2.a(var3, var7, 3)) {
               var2.a(
                  (double)((float)var3.xf() + 0.5F),
                  (double)((float)var3.xg() + 0.5F),
                  (double)((float)var3.xj() + 0.5F),
                  this.dam.aVZ.yD(),
                  (this.dam.aVZ.getVolume() + 1.0F) / 2.0F,
                  this.dam.aVZ.yG() * 0.8F
               );
               var1.dap--;
            }

            return true;
         }
      }

      return false;
   }
}
