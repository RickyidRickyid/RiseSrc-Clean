package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.x;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockFlowerPot extends BlockContainer {
   public static final PropertyInteger aYP = PropertyInteger.e("legacy_data", 0, 15);
   public static final PropertyEnum<BlockFlowerPot$EnumFlowerType> aYQ = PropertyEnum.c("contents", BlockFlowerPot$EnumFlowerType.class);

   public BlockFlowerPot() {
      super(Material.bic);
      this.h(this.aWe.AE().a(aYQ, BlockFlowerPot$EnumFlowerType.aYT).a(aYP, 0));
      this.yj();
   }

   @Override
   public String yn() {
      return cr.go("item.flowerPot.name");
   }

   @Override
   public void yj() {
      float var1 = 0.375F;
      float var2 = 0.1875F;
      this.a(0.3125F, 0.0F, 0.3125F, 0.6875F, 0.375F, 0.6875F);
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public int a(l var1, b var2, int var3) {
      d var4 = var1.K(var2);
      if (var4 instanceof x) {
         Item var5 = ((x)var4).arl();
         if (var5 instanceof af) {
            return Block.f(var5).a(var1, var2, var3);
         }
      }

      return 16777215;
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      ItemStack var9 = var4.cLn.adq();
      if (var9 != null && var9.bP() instanceof af) {
         x var10 = this.I(var1, var2);
         if (var10 == null) {
            return false;
         } else if (var10.arl() != null) {
            return false;
         } else {
            Block var11 = Block.f(var9.bP());
            if (!this.e(var11, var9.yP())) {
               return false;
            } else {
               var10.f(var9.bP(), var9.yP());
               var10.Mi();
               var1.P(var2);
               var4.a(n.dtK);
               if (!var4.cLJ.cNc && --var9.dap <= 0) {
                  var4.cLn.g(var4.cLn.cMU, null);
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean e(Block var1, int var2) {
      return var1 == Blocks.cPf
         || var1 == Blocks.cPg
         || var1 == Blocks.cQc
         || var1 == Blocks.cPh
         || var1 == Blocks.cPi
         || var1 == Blocks.cOy
         || var1 == Blocks.cPa
         || var1 == Blocks.cOZ && var2 == BlockTallGrass$EnumType.bfY.yV();
   }

   @Override
   public Item e(World var1, b var2) {
      x var3 = this.I(var1, var2);
      return var3 != null && var3.arl() != null ? var3.arl() : Items.cVk;
   }

   @Override
   public int f(World var1, b var2) {
      x var3 = this.I(var1, var2);
      return var3 != null && var3.arl() != null ? var3.arm() : 0;
   }

   @Override
   public boolean yu() {
      return true;
   }

   @Override
   public boolean d(World var1, b var2) {
      return super.d(var1, var2) && World.v(var1, var2.arK());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!World.v(var1, var2.arK())) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      x var4 = this.I(var1, var2);
      if (var4 != null && var4.arl() != null) {
         a(var1, var2, new ItemStack(var4.arl(), 1, var4.arm()));
      }

      super.d(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      super.a(var1, var2, var3, var4);
      if (var4.cLJ.cNc) {
         x var5 = this.I(var1, var2);
         if (var5 != null) {
            var5.f(null, 0);
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cVk;
   }

   private x I(World var1, b var2) {
      d var3 = var1.K(var2);
      return var3 instanceof x ? (x)var3 : null;
   }

   @Override
   public d a(World var1, int var2) {
      Object var3 = null;
      int var4 = 0;
      switch (var2) {
         case 1:
            var3 = Blocks.cPg;
            var4 = BlockFlower$EnumFlowerType.aYz.yV();
            break;
         case 2:
            var3 = Blocks.cPf;
            break;
         case 3:
            var3 = Blocks.cOy;
            var4 = BlockPlanks$EnumType.bbh.yP();
            break;
         case 4:
            var3 = Blocks.cOy;
            var4 = BlockPlanks$EnumType.bbi.yP();
            break;
         case 5:
            var3 = Blocks.cOy;
            var4 = BlockPlanks$EnumType.bbj.yP();
            break;
         case 6:
            var3 = Blocks.cOy;
            var4 = BlockPlanks$EnumType.bbk.yP();
            break;
         case 7:
            var3 = Blocks.cPi;
            break;
         case 8:
            var3 = Blocks.cPh;
            break;
         case 9:
            var3 = Blocks.cQc;
            break;
         case 10:
            var3 = Blocks.cPa;
            break;
         case 11:
            var3 = Blocks.cOZ;
            var4 = BlockTallGrass$EnumType.bfY.yV();
            break;
         case 12:
            var3 = Blocks.cOy;
            var4 = BlockPlanks$EnumType.bbl.yP();
            break;
         case 13:
            var3 = Blocks.cOy;
            var4 = BlockPlanks$EnumType.bbm.yP();
      }

      return new x(Item.I((Block)var3), var4);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aYQ, aYP);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aYP);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      BlockFlowerPot$EnumFlowerType var4 = BlockFlowerPot$EnumFlowerType.aYT;
      if (var2.K(var3) instanceof x var6) {
         Item var7 = var6.arl();
         if (var7 instanceof af) {
            int var8 = var6.arm();
            Block var9 = Block.f(var7);
            if (var9 == Blocks.cOy) {
               switch (BlockPlanks$EnumType.bd(var8)) {
                  case bbh:
                     var4 = BlockFlowerPot$EnumFlowerType.aZe;
                     break;
                  case bbi:
                     var4 = BlockFlowerPot$EnumFlowerType.aZf;
                     break;
                  case bbj:
                     var4 = BlockFlowerPot$EnumFlowerType.aZg;
                     break;
                  case bbk:
                     var4 = BlockFlowerPot$EnumFlowerType.aZh;
                     break;
                  case bbl:
                     var4 = BlockFlowerPot$EnumFlowerType.aZi;
                     break;
                  case bbm:
                     var4 = BlockFlowerPot$EnumFlowerType.aZj;
                     break;
                  default:
                     var4 = BlockFlowerPot$EnumFlowerType.aYT;
               }
            } else if (var9 == Blocks.cOZ) {
               switch (var8) {
                  case 0:
                     var4 = BlockFlowerPot$EnumFlowerType.aZm;
                     break;
                  case 2:
                     var4 = BlockFlowerPot$EnumFlowerType.aZn;
                     break;
                  default:
                     var4 = BlockFlowerPot$EnumFlowerType.aYT;
               }
            } else if (var9 == Blocks.cPf) {
               var4 = BlockFlowerPot$EnumFlowerType.aZd;
            } else if (var9 == Blocks.cPg) {
               switch (BlockFlower$EnumFlowerType.a(BlockFlower$EnumFlowerColor.aYw, var8)) {
                  case aYz:
                     var4 = BlockFlowerPot$EnumFlowerType.aYU;
                     break;
                  case aYA:
                     var4 = BlockFlowerPot$EnumFlowerType.aYV;
                     break;
                  case aYB:
                     var4 = BlockFlowerPot$EnumFlowerType.aYW;
                     break;
                  case aYC:
                     var4 = BlockFlowerPot$EnumFlowerType.aYX;
                     break;
                  case aYD:
                     var4 = BlockFlowerPot$EnumFlowerType.aYY;
                     break;
                  case aYE:
                     var4 = BlockFlowerPot$EnumFlowerType.aYZ;
                     break;
                  case aYF:
                     var4 = BlockFlowerPot$EnumFlowerType.aZa;
                     break;
                  case aYG:
                     var4 = BlockFlowerPot$EnumFlowerType.aZb;
                     break;
                  case aYH:
                     var4 = BlockFlowerPot$EnumFlowerType.aZc;
                     break;
                  default:
                     var4 = BlockFlowerPot$EnumFlowerType.aYT;
               }
            } else if (var9 == Blocks.cPi) {
               var4 = BlockFlowerPot$EnumFlowerType.aZk;
            } else if (var9 == Blocks.cPh) {
               var4 = BlockFlowerPot$EnumFlowerType.aZl;
            } else if (var9 == Blocks.cPa) {
               var4 = BlockFlowerPot$EnumFlowerType.aZm;
            } else if (var9 == Blocks.cQc) {
               var4 = BlockFlowerPot$EnumFlowerType.aZo;
            }
         }
      }

      return var1.a(aYQ, var4);
   }

   @Override
   public av ya() {
      return av.dBn;
   }
}
