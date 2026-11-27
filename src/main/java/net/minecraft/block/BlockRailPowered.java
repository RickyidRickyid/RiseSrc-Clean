package net.minecraft.block;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockRailPowered extends BlockRailBase {
   public static final PropertyEnum<BlockRailBase$EnumRailDirection> bcL = PropertyEnum.a(
      "shape", BlockRailBase$EnumRailDirection.class, new BlockRailPowered$1()
   );
   public static final PropertyBool bcM = PropertyBool.cv("powered");

   protected BlockRailPowered() {
      super(true);
      this.h(this.aWe.AE().a(bcL, BlockRailBase$EnumRailDirection.bco).a(bcM, false));
   }

   protected boolean a(World var1, b var2, IBlockState var3, boolean var4, int var5) {
      if (var5 >= 8) {
         return false;
      } else {
         int var6 = var2.xf();
         int var7 = var2.xg();
         int var8 = var2.xj();
         boolean var9 = true;
         BlockRailBase$EnumRailDirection var10 = var3.b(bcL);
         switch (var10) {
            case bco:
               if (var4) {
                  var8++;
               } else {
                  var8--;
               }
               break;
            case bcp:
               if (var4) {
                  var6--;
               } else {
                  var6++;
               }
               break;
            case bcq:
               if (var4) {
                  var6--;
               } else {
                  var6++;
                  var7++;
                  var9 = false;
               }

               var10 = BlockRailBase$EnumRailDirection.bcp;
               break;
            case bcr:
               if (var4) {
                  var6--;
                  var7++;
                  var9 = false;
               } else {
                  var6++;
               }

               var10 = BlockRailBase$EnumRailDirection.bcp;
               break;
            case bcs:
               if (var4) {
                  var8++;
               } else {
                  var8--;
                  var7++;
                  var9 = false;
               }

               var10 = BlockRailBase$EnumRailDirection.bco;
               break;
            case bct:
               if (var4) {
                  var8++;
                  var7++;
                  var9 = false;
               } else {
                  var8--;
               }

               var10 = BlockRailBase$EnumRailDirection.bco;
         }

         return this.a(var1, new b(var6, var7, var8), var4, var5, var10) || var9 && this.a(var1, new b(var6, var7 - 1, var8), var4, var5, var10);
      }
   }

   protected boolean a(World var1, b var2, boolean var3, int var4, BlockRailBase$EnumRailDirection var5) {
      IBlockState var6 = var1.L(var2);
      if (var6.dg() != this) {
         return false;
      } else {
         BlockRailBase$EnumRailDirection var7 = var6.b(bcL);
         return (
               var5 != BlockRailBase$EnumRailDirection.bcp
                  || var7 != BlockRailBase$EnumRailDirection.bco && var7 != BlockRailBase$EnumRailDirection.bcs && var7 != BlockRailBase$EnumRailDirection.bct
            )
            && (
               var5 != BlockRailBase$EnumRailDirection.bco
                  || var7 != BlockRailBase$EnumRailDirection.bcp && var7 != BlockRailBase$EnumRailDirection.bcq && var7 != BlockRailBase$EnumRailDirection.bcr
            )
            && var6.b(bcM)
            && (var1.bb(var2) || this.a(var1, var2, var6, var3, var4 + 1));
      }
   }

   @Override
   protected void b(World var1, b var2, IBlockState var3, Block var4) {
      boolean var5 = var3.b(bcM);
      boolean var6 = var1.bb(var2) || this.a(var1, var2, var3, true, 0) || this.a(var1, var2, var3, false, 0);
      if (var6 != var5) {
         var1.a(var2, var3.a(bcM, var6), 3);
         var1.c(var2.arK(), this);
         if (var3.b(bcL).zC()) {
            var1.c(var2.arJ(), this);
         }
      }
   }

   @Override
   public IProperty<BlockRailBase$EnumRailDirection> zB() {
      return bcL;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bcL, BlockRailBase$EnumRailDirection.bg(var1 & 7)).a(bcM, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bcL).yP();
      if (var1.b(bcM)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bcL, bcM);
   }
}
