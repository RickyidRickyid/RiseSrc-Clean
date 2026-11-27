package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockTrapDoor extends Block {
   public static final PropertyDirection bgf = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyBool bgg = PropertyBool.cv("open");
   public static final PropertyEnum<BlockTrapDoor$DoorHalf> bgh = PropertyEnum.c("half", BlockTrapDoor$DoorHalf.class);

   protected BlockTrapDoor(Material var1) {
      super(var1);
      this.h(this.aWe.AE().a(bgf, ao.dzI).a(bgg, false).a(bgh, BlockTrapDoor$DoorHalf.bgk));
      float var2 = 0.5F;
      float var3 = 1.0F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.a(a.csX);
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
      return !var1.L(var2).b(bgg);
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      this.c((l)var1, var2);
      return super.c(var1, var2);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c((l)var1, var2);
      return super.a(var1, var2, var3);
   }

   @Override
   public void c(l var1, b var2) {
      this.y(var1.L(var2));
   }

   @Override
   public void yj() {
      float var1 = 0.1875F;
      this.a(0.0F, 0.40625F, 0.0F, 1.0F, 0.59375F, 1.0F);
   }

   public void y(IBlockState var1) {
      if (var1.dg() == this) {
         boolean var2 = var1.b(bgh) == BlockTrapDoor$DoorHalf.bgj;
         Boolean var3 = var1.b(bgg);
         ao var4 = var1.b(bgf);
         float var5 = 0.1875F;
         if (var2) {
            this.a(0.0F, 0.8125F, 0.0F, 1.0F, 1.0F, 1.0F);
         } else {
            this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.1875F, 1.0F);
         }

         if (var3) {
            if (var4 == ao.dzI) {
               this.a(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
            }

            if (var4 == ao.dzJ) {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
            }

            if (var4 == ao.dzK) {
               this.a(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }

            if (var4 == ao.dzL) {
               this.a(0.0F, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F);
            }
         }
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (this.aWb == Material.bhR) {
         return true;
      } else {
         var3 = var3.c(bgg);
         var1.a(var2, var3, 2);
         var1.b(var4, var3.b(bgg) ? 1003 : 1006, var2, 0);
         return true;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         b var5 = var2.x(var3.b(bgf).ato());
         if (!v(var1.L(var5).dg())) {
            var1.aL(var2);
            this.a(var1, var2, var3, 0);
         } else {
            boolean var6 = var1.bb(var2);
            if (var6 || var4.yi()) {
               boolean var7 = var3.b(bgg);
               if (var7 != var6) {
                  var1.a(var2, var3.a(bgg, var6), 2);
                  var1.b(null, var6 ? 1003 : 1006, var2, 0);
               }
            }
         }
      }
   }

   @Override
   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      this.c((l)var1, var2);
      return super.a(var1, var2, var3, var4);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      IBlockState var9 = this.yz();
      if (var3.atx().atB()) {
         var9 = var9.a(bgf, var3).a(bgg, false);
         var9 = var9.a(bgh, var5 > 0.5F ? BlockTrapDoor$DoorHalf.bgj : BlockTrapDoor$DoorHalf.bgk);
      }

      return var9;
   }

   @Override
   public boolean a(World var1, b var2, ao var3) {
      return !var3.atx().atA() && v(var1.L(var2.x(var3.ato())).dg());
   }

   protected static ao aQ(int var0) {
      switch (var0 & 3) {
         case 0:
            return ao.dzI;
         case 1:
            return ao.dzJ;
         case 2:
            return ao.dzK;
         case 3:
         default:
            return ao.dzL;
      }
   }

   protected static int d(ao var0) {
      switch (var0) {
         case dzI:
            return 0;
         case dzJ:
            return 1;
         case dzK:
            return 2;
         case dzL:
         default:
            return 3;
      }
   }

   private static boolean v(Block var0) {
      return var0.aWb.isOpaque() && var0.xS() || var0 == Blocks.cQp || var0 instanceof BlockSlab || var0 instanceof BlockStairs;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bgf, aQ(var1)).a(bgg, (var1 & 4) != 0).a(bgh, (var1 & 8) == 0 ? BlockTrapDoor$DoorHalf.bgk : BlockTrapDoor$DoorHalf.bgj);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= d(var1.b(bgf));
      if (var1.b(bgg)) {
         var2 |= 4;
      }

      if (var1.b(bgh) == BlockTrapDoor$DoorHalf.bgj) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bgf, bgg, bgh);
   }
}
