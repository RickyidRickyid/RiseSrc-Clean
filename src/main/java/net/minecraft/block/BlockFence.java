package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.bl;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockFence extends Block {
   public static final PropertyBool aYc = PropertyBool.cv("north");
   public static final PropertyBool aYd = PropertyBool.cv("east");
   public static final PropertyBool aYe = PropertyBool.cv("south");
   public static final PropertyBool aYf = PropertyBool.cv("west");

   public BlockFence(Material var1) {
      this(var1, var1.Aw());
   }

   public BlockFence(Material var1, MapColor var2) {
      super(var1, var2);
      this.h(this.aWe.AE().a(aYc, false).a(aYd, false).a(aYe, false).a(aYf, false));
      this.a(a.csW);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      boolean var7 = this.i(var1, var2.arL());
      boolean var8 = this.i(var1, var2.arM());
      boolean var9 = this.i(var1, var2.arN());
      boolean var10 = this.i(var1, var2.arO());
      float var11 = 0.375F;
      float var12 = 0.625F;
      float var13 = 0.375F;
      float var14 = 0.625F;
      if (var7) {
         var13 = 0.0F;
      }

      if (var8) {
         var14 = 1.0F;
      }

      if (var7 || var8) {
         this.a(var11, 0.0F, var13, var12, 1.5F, var14);
         super.a(var1, var2, var3, var4, var5, var6);
      }

      var13 = 0.375F;
      var14 = 0.625F;
      if (var9) {
         var11 = 0.0F;
      }

      if (var10) {
         var12 = 1.0F;
      }

      if (var9 || var10 || !var7 && !var8) {
         this.a(var11, 0.0F, var13, var12, 1.5F, var14);
         super.a(var1, var2, var3, var4, var5, var6);
      }

      if (var7) {
         var13 = 0.0F;
      }

      if (var8) {
         var14 = 1.0F;
      }

      this.a(var11, 0.0F, var13, var12, 1.0F, var14);
   }

   @Override
   public void c(l var1, b var2) {
      boolean var3 = this.i(var1, var2.arL());
      boolean var4 = this.i(var1, var2.arM());
      boolean var5 = this.i(var1, var2.arN());
      boolean var6 = this.i(var1, var2.arO());
      float var7 = 0.375F;
      float var8 = 0.625F;
      float var9 = 0.375F;
      float var10 = 0.625F;
      if (var3) {
         var9 = 0.0F;
      }

      if (var4) {
         var10 = 1.0F;
      }

      if (var5) {
         var7 = 0.0F;
      }

      if (var6) {
         var8 = 1.0F;
      }

      this.a(var7, 0.0F, var9, var8, 1.0F, var10);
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
   public boolean a(l var1, b var2) {
      return false;
   }

   public boolean i(l var1, b var2) {
      Block var3 = var1.L(var2).dg();
      return var3 != Blocks.cRN
         && (
            var3 instanceof BlockFence && var3.aWb == this.aWb
               || var3 instanceof BlockFenceGate
               || var3.aWb.isOpaque() && var3.xS() && var3.aWb != Material.bio
         );
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return true;
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      return var1.dGM || bl.b(var4, var1, var2);
   }

   @Override
   public int c(IBlockState var1) {
      return 0;
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(aYc, this.i(var2, var3.arL())).a(aYd, this.i(var2, var3.arO())).a(aYe, this.i(var2, var3.arM())).a(aYf, this.i(var2, var3.arN()));
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aYc, aYd, aYf, aYe);
   }
}
