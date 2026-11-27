package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockWall extends Block {
   public static final PropertyBool bgH = PropertyBool.cv("up");
   public static final PropertyBool bgI = PropertyBool.cv("north");
   public static final PropertyBool bgJ = PropertyBool.cv("east");
   public static final PropertyBool bgK = PropertyBool.cv("south");
   public static final PropertyBool bgL = PropertyBool.cv("west");
   public static final PropertyEnum<BlockWall$EnumType> bgM = PropertyEnum.c("variant", BlockWall$EnumType.class);

   public BlockWall(Block var1) {
      super(var1.aWb);
      this.h(this.aWe.AE().a(bgH, false).a(bgI, false).a(bgJ, false).a(bgK, false).a(bgL, false).a(bgM, BlockWall$EnumType.bgN));
      this.L(var1.aVO);
      this.K(var1.aVP / 3.0F);
      this.a(var1.aVZ);
      this.a(a.csV);
   }

   @Override
   public String yn() {
      return cr.go(this.yo() + "." + BlockWall$EnumType.bgN.yo() + ".name");
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2) {
      return false;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public void c(l var1, b var2) {
      boolean var3 = this.i(var1, var2.arL());
      boolean var4 = this.i(var1, var2.arM());
      boolean var5 = this.i(var1, var2.arN());
      boolean var6 = this.i(var1, var2.arO());
      float var7 = 0.25F;
      float var8 = 0.75F;
      float var9 = 0.25F;
      float var10 = 0.75F;
      float var11 = 1.0F;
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

      if (var3 && var4 && !var5 && !var6) {
         var11 = 0.8125F;
         var7 = 0.3125F;
         var8 = 0.6875F;
      } else if (!var3 && !var4 && var5 && var6) {
         var11 = 0.8125F;
         var9 = 0.3125F;
         var10 = 0.6875F;
      }

      this.a(var7, 0.0F, var9, var8, var11, var10);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c(var1, var2);
      this.aVX = 1.5;
      return super.a(var1, var2, var3);
   }

   public boolean i(l var1, b var2) {
      Block var3 = var1.L(var2).dg();
      return var3 != Blocks.cRN && (var3 == this || var3 instanceof BlockFenceGate || var3.aWb.isOpaque() && var3.xS() && var3.aWb != Material.bio);
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockWall$EnumType var7 : BlockWall$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bgM).yP();
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return var3 != ao.dzG || super.a(var1, var2, var3);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bgM, BlockWall$EnumType.bt(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bgM).yP();
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(bgH, !var2.aG(var3.arJ()))
         .a(bgI, this.i(var2, var3.arL()))
         .a(bgJ, this.i(var2, var3.arO()))
         .a(bgK, this.i(var2, var3.arM()))
         .a(bgL, this.i(var2, var3.arN()));
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bgH, bgI, bgJ, bgL, bgK, bgM);
   }
}
