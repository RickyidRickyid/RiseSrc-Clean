package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockLever extends Block {
   public static final PropertyEnum<BlockLever$EnumOrientation> bac = PropertyEnum.c("facing", BlockLever$EnumOrientation.class);
   public static final PropertyBool bad = PropertyBool.cv("powered");

   protected BlockLever() {
      super(Material.bic);
      this.h(this.aWe.AE().a(bac, BlockLever$EnumOrientation.bak).a(bad, false));
      this.a(a.csX);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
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
   public boolean a(World var1, b var2, ao var3) {
      return f(var1, var2, var3.ato());
   }

   @Override
   public boolean d(World var1, b var2) {
      for (ao var6 : ao.values()) {
         if (f(var1, var2, var6)) {
            return true;
         }
      }

      return false;
   }

   protected static boolean f(World var0, b var1, ao var2) {
      return BlockButton.b(var0, var1, var2);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      IBlockState var9 = this.yz().a(bad, false);
      if (f(var1, var2, var3.ato())) {
         return var9.a(bac, BlockLever$EnumOrientation.a(var3, var8.Vc()));
      } else {
         for (ao var11 : ar.dAj) {
            if (var11 != var3 && f(var1, var2, var11.ato())) {
               return var9.a(bac, BlockLever$EnumOrientation.a(var11, var8.Vc()));
            }
         }

         return World.v(var1, var2.arK()) ? var9.a(bac, BlockLever$EnumOrientation.a(ao.dzH, var8.Vc())) : var9;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int c(ao var0) {
      switch (BlockLever$1.bae[var0.ordinal()]) {
         case 1:
            return 0;
         case 2:
            return 5;
         case 3:
            return 4;
         case 4:
            return 3;
         case 5:
            return 2;
         case 6:
            return 1;
         default:
            return -1;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (this.t(var1, var2, var3) && !f(var1, var2, var3.b(bac).zj().ato())) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }
   }

   private boolean t(World var1, b var2, IBlockState var3) {
      if (this.d(var1, var2)) {
         return true;
      } else {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
         return false;
      }
   }

   @Override
   public void c(l var1, b var2) {
      float var3 = 0.1875F;
      switch ((BlockLever$EnumOrientation)var1.L(var2).b(bac)) {
         case bag:
         case ban:
            var3 = 0.25F;
            this.a(0.5F - var3, 0.4F, 0.5F - var3, 0.5F + var3, 1.0F, 0.5F + var3);
            break;
         case bah:
            this.a(0.0F, 0.2F, 0.5F - var3, var3 * 2.0F, 0.8F, 0.5F + var3);
            break;
         case bai:
            this.a(1.0F - var3 * 2.0F, 0.2F, 0.5F - var3, 1.0F, 0.8F, 0.5F + var3);
            break;
         case baj:
            this.a(0.5F - var3, 0.2F, 0.0F, 0.5F + var3, 0.8F, var3 * 2.0F);
            break;
         case bak:
            this.a(0.5F - var3, 0.2F, 1.0F - var3 * 2.0F, 0.5F + var3, 0.8F, 1.0F);
            break;
         case bal:
         case bam:
            var3 = 0.25F;
            this.a(0.5F - var3, 0.0F, 0.5F - var3, 0.5F + var3, 0.6F, 0.5F + var3);
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         var3 = var3.c(bad);
         var1.a(var2, var3, 3);
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "random.click", 0.3F, var3.b(bad) ? 0.6F : 0.5F);
         var1.c(var2, this);
         ao var9 = var3.b(bac).zj();
         var1.c(var2.x(var9.ato()), this);
         return true;
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      if (var3.b(bad)) {
         var1.c(var2, this);
         ao var4 = var3.b(bac).zj();
         var1.c(var2.x(var4.ato()), this);
      }

      super.d(var1, var2, var3);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return var3.b(bad) ? 15 : 0;
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return !var3.b(bad) ? 0 : (var3.b(bac).zj() == var4 ? 15 : 0);
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bac, BlockLever$EnumOrientation.ba(var1 & 7)).a(bad, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bac).yP();
      if (var1.b(bad)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bac, bad);
   }
}
