package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.v;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.h;

public class BlockTNT extends Block {
   public static final PropertyBool bfU = PropertyBool.cv("explode");

   public BlockTNT() {
      super(Material.big);
      this.h(this.aWe.AE().a(bfU, false));
      this.a(a.csX);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      super.c(var1, var2, var3);
      if (var1.bb(var2)) {
         this.b(var1, var2, var3.a(bfU, true));
         var1.aL(var2);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (var1.bb(var2)) {
         this.b(var1, var2, var3.a(bfU, true));
         var1.aL(var2);
      }
   }

   @Override
   public void a(World var1, b var2, h var3) {
      if (!var1.dGM) {
         v var4 = new v(var1, (double)((float)var2.xf() + 0.5F), (double)var2.xg(), (double)((float)var2.xj() + 0.5F), var3.avR());
         var4.cHa = var1.dGA.nextInt(var4.cHa / 4) + var4.cHa / 8;
         var1.H(var4);
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3) {
      this.a(var1, var2, var3, null);
   }

   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4) {
      if (!var1.dGM && var3.b(bfU)) {
         v var5 = new v(var1, (double)((float)var2.xf() + 0.5F), (double)var2.xg(), (double)((float)var2.xj() + 0.5F), var4);
         var1.H(var5);
         var1.a(var5, "game.tnt.primed", 1.0F, 1.0F);
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var4.acA() != null) {
         Item var9 = var4.acA().bP();
         if (var9 == Items.cSx || var9 == Items.cVf) {
            this.a(var1, var2, var3.a(bfU, true), (EntityLivingBase)var4);
            var1.aL(var2);
            if (var9 == Items.cSx) {
               var4.acA().b(1, var4);
            } else if (!var4.cLJ.cNc) {
               var4.acA().dap--;
            }

            return true;
         }
      }

      return super.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (!var1.dGM && var4 instanceof net.minecraft.entity.projectile.a var5 && var5.isBurning()) {
         this.a(var1, var2, var1.L(var2).a(bfU, true), var5.cNo instanceof EntityLivingBase ? (EntityLivingBase)var5.cNo : null);
         var1.aL(var2);
      }
   }

   @Override
   public boolean a(h var1) {
      return false;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bfU, (var1 & 1) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bfU) ? 1 : 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bfU);
   }
}
