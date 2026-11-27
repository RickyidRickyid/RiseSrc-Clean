package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.server.e;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.o;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockCommandBlock extends BlockContainer {
   public static final PropertyBool aWV = PropertyBool.cv("triggered");

   public BlockCommandBlock() {
      super(Material.bhR, MapColor.bhp);
      this.h(this.aWe.AE().a(aWV, false));
   }

   @Override
   public d a(World var1, int var2) {
      return new o();
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         boolean var5 = var1.bb(var2);
         boolean var6 = var3.b(aWV);
         if (var5 && !var6) {
            var1.a(var2, var3.a(aWV, true), 4);
            var1.a(var2, this, this.c(var1));
         } else if (!var5 && var6) {
            var1.a(var2, var3.a(aWV, false), 4);
         }
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      d var5 = var1.K(var2);
      if (var5 instanceof o) {
         ((o)var5).Xa().h(var1);
         var1.f(var2, this);
      }
   }

   @Override
   public int c(World var1) {
      return 1;
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      d var9 = var1.K(var2);
      return var9 instanceof o && ((o)var9).Xa().m(var4);
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      d var3 = var1.K(var2);
      return var3 instanceof o ? ((o)var3).Xa().Ti() : 0;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      d var6 = var1.K(var2);
      if (var6 instanceof o) {
         e var7 = ((o)var6).Xa();
         if (var5.aeZ()) {
            var7.setName(var5.getDisplayName());
         }

         if (!var1.dGM) {
            var7.aB(var1.SU().gy("sendCommandFeedback"));
         }
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWV, (var1 & 1) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = 0;
      if (var1.b(aWV)) {
         var2 |= 1;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWV);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aWV, false);
   }
}
