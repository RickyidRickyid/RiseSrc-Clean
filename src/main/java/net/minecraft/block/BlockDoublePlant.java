package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;
import net.minecraft.world.biome.c;

public class BlockDoublePlant extends BlockBush implements IGrowable {
   public static final PropertyEnum<BlockDoublePlant$EnumPlantType> aXz = PropertyEnum.c("variant", BlockDoublePlant$EnumPlantType.class);
   public static final PropertyEnum<BlockDoublePlant$EnumBlockHalf> aXA = PropertyEnum.c("half", BlockDoublePlant$EnumBlockHalf.class);
   public static final PropertyEnum<ao> aXB = BlockDirectional.aWZ;

   public BlockDoublePlant() {
      super(Material.bhX);
      this.h(this.aWe.AE().a(aXz, BlockDoublePlant$EnumPlantType.aXF).a(aXA, BlockDoublePlant$EnumBlockHalf.aXD).a(aXB, ao.dzI));
      this.L(0.0F);
      this.a(aVz);
      this.cu("doublePlant");
   }

   @Override
   public void c(l var1, b var2) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   public BlockDoublePlant$EnumPlantType h(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      if (var3.dg() == this) {
         var3 = this.a(var3, var1, var2);
         return var3.b(aXz);
      } else {
         return BlockDoublePlant$EnumPlantType.aXI;
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      return super.d(var1, var2) && var1.aG(var2.arJ());
   }

   @Override
   public boolean a(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      if (var3.dg() != this) {
         return true;
      } else {
         BlockDoublePlant$EnumPlantType var4 = this.a(var3, var1, var2).b(aXz);
         return var4 == BlockDoublePlant$EnumPlantType.aXI || var4 == BlockDoublePlant$EnumPlantType.aXH;
      }
   }

   @Override
   protected void e(World var1, b var2, IBlockState var3) {
      if (!this.f(var1, var2, var3)) {
         boolean var4 = var3.b(aXA) == BlockDoublePlant$EnumBlockHalf.aXC;
         b var5 = var4 ? var2 : var2.arJ();
         b var6 = var4 ? var2.arK() : var2;
         Object var7 = var4 ? this : var1.L(var5).dg();
         Object var8 = var4 ? var1.L(var6).dg() : this;
         if (var7 == this) {
            var1.a(var5, Blocks.cOs.yz(), 2);
         }

         if (var8 == this) {
            var1.a(var6, Blocks.cOs.yz(), 3);
            if (!var4) {
               this.a(var1, var6, var3, 0);
            }
         }
      }
   }

   @Override
   public boolean f(World var1, b var2, IBlockState var3) {
      if (var3.b(aXA) == BlockDoublePlant$EnumBlockHalf.aXC) {
         return var1.L(var2.arK()).dg() == this;
      } else {
         IBlockState var4 = var1.L(var2.arJ());
         return var4.dg() == this && super.f(var1, var2, var4);
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      if (var1.b(aXA) == BlockDoublePlant$EnumBlockHalf.aXC) {
         return null;
      } else {
         BlockDoublePlant$EnumPlantType var4 = var1.b(aXz);
         return var4 == BlockDoublePlant$EnumPlantType.aXI
            ? null
            : (var4 == BlockDoublePlant$EnumPlantType.aXH ? (var2.nextInt(8) == 0 ? Items.cTh : null) : Item.I(this));
      }
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(aXA) != BlockDoublePlant$EnumBlockHalf.aXC && var1.b(aXz) != BlockDoublePlant$EnumPlantType.aXH ? var1.b(aXz).yV() : 0;
   }

   @Override
   public int a(l var1, b var2, int var3) {
      BlockDoublePlant$EnumPlantType var4 = this.h(var1, var2);
      return var4 != BlockDoublePlant$EnumPlantType.aXH && var4 != BlockDoublePlant$EnumPlantType.aXI ? 16777215 : c.w(var1, var2);
   }

   public void a(World var1, b var2, BlockDoublePlant$EnumPlantType var3, int var4) {
      var1.a(var2, this.yz().a(aXA, BlockDoublePlant$EnumBlockHalf.aXD).a(aXz, var3), var4);
      var1.a(var2.arJ(), this.yz().a(aXA, BlockDoublePlant$EnumBlockHalf.aXC), var4);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      var1.a(var2.arJ(), this.yz().a(aXA, BlockDoublePlant$EnumBlockHalf.aXC), 2);
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      if (var1.dGM
         || var2.acA() == null
         || var2.acA().bP() != Items.cUy
         || var4.b(aXA) != BlockDoublePlant$EnumBlockHalf.aXD
         || !this.c(var1, var3, var4, var2)) {
         super.a(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      if (var3.b(aXA) == BlockDoublePlant$EnumBlockHalf.aXC) {
         if (var1.L(var2.arK()).dg() == this) {
            if (!var4.cLJ.cNc) {
               IBlockState var5 = var1.L(var2.arK());
               BlockDoublePlant$EnumPlantType var6 = var5.b(aXz);
               if (var6 != BlockDoublePlant$EnumPlantType.aXI && var6 != BlockDoublePlant$EnumPlantType.aXH) {
                  var1.c(var2.arK(), true);
               } else if (!var1.dGM) {
                  if (var4.acA() != null && var4.acA().bP() == Items.cUy) {
                     this.c(var1, var2, var5, var4);
                     var1.aL(var2.arK());
                  } else {
                     var1.c(var2.arK(), true);
                  }
               } else {
                  var1.aL(var2.arK());
               }
            } else {
               var1.aL(var2.arK());
            }
         }
      } else if (var4.cLJ.cNc && var1.L(var2.arJ()).dg() == this) {
         var1.a(var2.arJ(), Blocks.cOs.yz(), 2);
      }

      super.a(var1, var2, var3, var4);
   }

   private boolean c(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      BlockDoublePlant$EnumPlantType var5 = var3.b(aXz);
      if (var5 != BlockDoublePlant$EnumPlantType.aXI && var5 != BlockDoublePlant$EnumPlantType.aXH) {
         return false;
      } else {
         var4.a(n.dtS[Block.i(this)]);
         int var6 = (var5 == BlockDoublePlant$EnumPlantType.aXH ? BlockTallGrass$EnumType.bfX : BlockTallGrass$EnumType.bfY).yV();
         a(var1, var2, new ItemStack(Blocks.cOZ, 2, var6));
         return true;
      }
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockDoublePlant$EnumPlantType var7 : BlockDoublePlant$EnumPlantType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yV()));
      }
   }

   @Override
   public int f(World var1, b var2) {
      return this.h(var1, var2).yV();
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      BlockDoublePlant$EnumPlantType var5 = this.h(var1, var2);
      return var5 != BlockDoublePlant$EnumPlantType.aXH && var5 != BlockDoublePlant$EnumPlantType.aXI;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return true;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      a(var1, var3, new ItemStack(this, 1, this.h(var1, var3).yV()));
   }

   @Override
   public IBlockState aM(int var1) {
      return (var1 & 8) > 0
         ? this.yz().a(aXA, BlockDoublePlant$EnumBlockHalf.aXC)
         : this.yz().a(aXA, BlockDoublePlant$EnumBlockHalf.aXD).a(aXz, BlockDoublePlant$EnumPlantType.aW(var1 & 7));
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      if (var1.b(aXA) == BlockDoublePlant$EnumBlockHalf.aXC) {
         IBlockState var4 = var2.L(var3.arK());
         if (var4.dg() == this) {
            var1 = var1.a(aXz, var4.b(aXz));
         }
      }

      return var1;
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aXA) == BlockDoublePlant$EnumBlockHalf.aXC ? 8 | var1.b(aXB).atm() : var1.b(aXz).yV();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aXA, aXz, aXB);
   }

   @Override
   public Block$EnumOffsetType yA() {
      return Block$EnumOffsetType.aWi;
   }
}
