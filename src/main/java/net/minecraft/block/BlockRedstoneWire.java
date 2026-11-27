package net.minecraft.block;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockRedstoneWire extends Block {
   public static final PropertyEnum<BlockRedstoneWire$EnumAttachPosition> bdl = PropertyEnum.c("north", BlockRedstoneWire$EnumAttachPosition.class);
   public static final PropertyEnum<BlockRedstoneWire$EnumAttachPosition> bdm = PropertyEnum.c("east", BlockRedstoneWire$EnumAttachPosition.class);
   public static final PropertyEnum<BlockRedstoneWire$EnumAttachPosition> bdn = PropertyEnum.c("south", BlockRedstoneWire$EnumAttachPosition.class);
   public static final PropertyEnum<BlockRedstoneWire$EnumAttachPosition> bdo = PropertyEnum.c("west", BlockRedstoneWire$EnumAttachPosition.class);
   public static final PropertyInteger bdp = PropertyInteger.e("power", 0, 15);
   private boolean bdq = true;
   private final Set<b> bdr = Sets.newHashSet();

   public BlockRedstoneWire() {
      super(Material.bic);
      this.h(
         this.aWe
            .AE()
            .a(bdl, BlockRedstoneWire$EnumAttachPosition.bdu)
            .a(bdm, BlockRedstoneWire$EnumAttachPosition.bdu)
            .a(bdn, BlockRedstoneWire$EnumAttachPosition.bdu)
            .a(bdo, BlockRedstoneWire$EnumAttachPosition.bdu)
            .a(bdp, 0)
      );
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      var1 = var1.a(bdo, this.d(var2, var3, ao.dzK));
      var1 = var1.a(bdm, this.d(var2, var3, ao.dzL));
      var1 = var1.a(bdl, this.d(var2, var3, ao.dzI));
      return var1.a(bdn, this.d(var2, var3, ao.dzJ));
   }

   private BlockRedstoneWire$EnumAttachPosition d(l var1, b var2, ao var3) {
      b var4 = var2.x(var3);
      Block var5 = var1.L(var2.x(var3)).dg();
      if (!a(var1.L(var4), var3) && (var5.xP() || !v(var1.L(var4.arK())))) {
         Block var6 = var1.L(var2.arJ()).dg();
         return !var6.xP() && var5.xP() && v(var1.L(var4.arJ())) ? BlockRedstoneWire$EnumAttachPosition.bds : BlockRedstoneWire$EnumAttachPosition.bdu;
      } else {
         return BlockRedstoneWire$EnumAttachPosition.bdt;
      }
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
   public int a(l var1, b var2, int var3) {
      IBlockState var4 = var1.L(var2);
      return var4.dg() != this ? super.a(var1, var2, var3) : this.bi(var4.b(bdp));
   }

   @Override
   public boolean d(World var1, b var2) {
      return World.v(var1, var2.arK()) || var1.L(var2.arK()).dg() == Blocks.cQp;
   }

   private IBlockState E(World var1, b var2, IBlockState var3) {
      var3 = this.a(var1, var2, var2, var3);
      ArrayList var4 = Lists.newArrayList(this.bdr);
      this.bdr.clear();

      for (b var6 : var4) {
         var1.c(var6, this);
      }

      return var3;
   }

   private IBlockState a(World var1, b var2, b var3, IBlockState var4) {
      IBlockState var5 = var4;
      int var6 = var4.b(bdp);
      int var7 = 0;
      var7 = this.d(var1, var3, var7);
      this.bdq = false;
      int var8 = var1.bc(var2);
      this.bdq = true;
      if (var8 > 0 && var8 > var7 - 1) {
         var7 = var8;
      }

      int var9 = 0;

      for (ao var11 : ar.dAj) {
         b var12 = var2.x(var11);
         boolean var13 = var12.xf() != var3.xf() || var12.xj() != var3.xj();
         if (var13) {
            var9 = this.d(var1, var12, var9);
         }

         if (var1.L(var12).dg().xQ() && !var1.L(var2.arJ()).dg().xQ()) {
            if (var13 && var2.xg() >= var3.xg()) {
               var9 = this.d(var1, var12.arJ(), var9);
            }
         } else if (!var1.L(var12).dg().xQ() && var13 && var2.xg() <= var3.xg()) {
            var9 = this.d(var1, var12.arK(), var9);
         }
      }

      if (var9 > var7) {
         var7 = var9 - 1;
      } else if (var7 > 0) {
         var7--;
      } else {
         var7 = 0;
      }

      if (var8 > var7 - 1) {
         var7 = var8;
      }

      if (var6 != var7) {
         var4 = var4.a(bdp, var7);
         if (var1.L(var2) == var5) {
            var1.a(var2, var4, 2);
         }

         this.bdr.add(var2);

         for (ao var19 : ao.values()) {
            this.bdr.add(var2.x(var19));
         }
      }

      return var4;
   }

   private void S(World var1, b var2) {
      if (var1.L(var2).dg() == this) {
         var1.c(var2, this);

         for (ao var6 : ao.values()) {
            var1.c(var2.x(var6), this);
         }
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (!var1.dGM) {
         this.E(var1, var2, var3);

         for (ao var5 : ar.dAk) {
            var1.c(var2.x(var5), this);
         }

         for (ao var9 : ar.dAj) {
            this.S(var1, var2.x(var9));
         }

         for (ao var10 : ar.dAj) {
            b var6 = var2.x(var10);
            if (var1.L(var6).dg().xQ()) {
               this.S(var1, var6.arJ());
            } else {
               this.S(var1, var6.arK());
            }
         }
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      super.d(var1, var2, var3);
      if (!var1.dGM) {
         for (ao var7 : ao.values()) {
            var1.c(var2.x(var7), this);
         }

         this.E(var1, var2, var3);

         for (ao var10 : ar.dAj) {
            this.S(var1, var2.x(var10));
         }

         for (ao var11 : ar.dAj) {
            b var12 = var2.x(var11);
            if (var1.L(var12).dg().xQ()) {
               this.S(var1, var12.arJ());
            } else {
               this.S(var1, var12.arK());
            }
         }
      }
   }

   private int d(World var1, b var2, int var3) {
      if (var1.L(var2).dg() != this) {
         return var3;
      } else {
         int var4 = var1.L(var2).b(bdp);
         return var4 > var3 ? var4 : var3;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         if (this.d(var1, var2)) {
            this.E(var1, var2, var3);
         } else {
            this.a(var1, var2, var3, 0);
            var1.aL(var2);
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cTW;
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return !this.bdq ? 0 : this.a(var1, var2, var3, var4);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      if (!this.bdq) {
         return 0;
      } else {
         int var5 = var3.b(bdp);
         if (var5 == 0) {
            return 0;
         } else if (var4 == ao.dzH) {
            return var5;
         } else {
            EnumSet var6 = EnumSet.noneOf(ao.class);

            for (ao var8 : ar.dAj) {
               if (this.e(var1, var2, var8)) {
                  var6.add(var8);
               }
            }

            if (var4.atx().atB() && var6.isEmpty()) {
               return var5;
            } else {
               return var6.contains(var4) && !var6.contains(var4.ats()) && !var6.contains(var4.atp()) ? var5 : 0;
            }
         }
      }
   }

   private boolean e(l var1, b var2, ao var3) {
      b var4 = var2.x(var3);
      IBlockState var5 = var1.L(var4);
      Block var6 = var5.dg();
      boolean var7 = var6.xQ();
      boolean var8 = var1.L(var2.arJ()).dg().xQ();
      return !var8 && var7 && p(var1, var4.arJ())
         || a(var5, var3)
         || var6 == Blocks.cQu && var5.b(BlockRedstoneDiode.aWZ) == var3
         || !var7 && p(var1, var4.arK());
   }

   protected static boolean p(l var0, b var1) {
      return v(var0.L(var1));
   }

   protected static boolean v(IBlockState var0) {
      return a(var0, null);
   }

   protected static boolean a(IBlockState var0, ao var1) {
      Block var2 = var0.dg();
      if (var2 == Blocks.cPx) {
         return true;
      } else if (Blocks.cQt.s(var2)) {
         ao var3 = var0.b(BlockRedstoneRepeater.aWZ);
         return var3 == var1 || var3.ato() == var1;
      } else {
         return var2.yi() && var1 != null;
      }
   }

   @Override
   public boolean yi() {
      return this.bdq;
   }

   private int bi(int var1) {
      float var2 = (float)var1 / 15.0F;
      float var3 = var2 * 0.6F + 0.4F;
      if (var1 == 0) {
         var3 = 0.3F;
      }

      float var4 = var2 * var2 * 0.7F - 0.5F;
      float var5 = var2 * var2 * 0.6F - 0.7F;
      if (var4 < 0.0F) {
         var4 = 0.0F;
      }

      if (var5 < 0.0F) {
         var5 = 0.0F;
      }

      int var6 = bt.F((int)(var3 * 255.0F), 0, 255);
      int var7 = bt.F((int)(var4 * 255.0F), 0, 255);
      int var8 = bt.F((int)(var5 * 255.0F), 0, 255);
      return 0xFF000000 | var6 << 16 | var7 << 8 | var8;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      int var5 = var3.b(bdp);
      if (var5 != 0) {
         double var6 = (double)var2.xf() + 0.5 + ((double)var4.nextFloat() - 0.5) * 0.2;
         double var8 = (double)((float)var2.xg() + 0.0625F);
         double var10 = (double)var2.xj() + 0.5 + ((double)var4.nextFloat() - 0.5) * 0.2;
         float var12 = (float)var5 / 15.0F;
         float var13 = var12 * 0.6F + 0.4F;
         float var14 = Math.max(0.0F, var12 * var12 * 0.7F - 0.5F);
         float var15 = Math.max(0.0F, var12 * var12 * 0.6F - 0.7F);
         var1.a(as.dAQ, var6, var8, var10, (double)var13, (double)var14, (double)var15);
      }
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cTW;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bdp, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bdp);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdl, bdm, bdn, bdo, bdp);
   }
}
