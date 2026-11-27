package net.minecraft.block;

import com.google.common.cache.LoadingCache;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.bs;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.aq;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockPortal extends BlockBreakable {
   public static final PropertyEnum<ap> bbt = PropertyEnum.a("axis", ap.class, ap.dzX, ap.dzZ);

   public BlockPortal() {
      super(Material.biq, false);
      this.h(this.aWe.AE().a(bbt, ap.dzX));
      this.P(true);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      super.b(var1, var2, var3, var4);
      if (var1.dGB.awI() && var1.SU().gy("doMobSpawning") && var4.nextInt(2000) < var1.agY().avL()) {
         int var5 = var2.xg();
         b var6 = var2;

         while (!World.v(var1, var6) && var6.xg() > 0) {
            var6 = var6.arK();
         }

         if (var5 > 0 && !var1.L(var6.arJ()).dg().xQ()) {
            Entity var7 = bs.a(var1, 57, (double)var6.xf() + 0.5, (double)var6.xg() + 1.1, (double)var6.xj() + 0.5);
            if (var7 != null) {
               var7.cwh = var7.UL();
            }
         }
      }
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public void c(l var1, b var2) {
      ap var3 = var1.L(var2).b(bbt);
      float var4 = 0.125F;
      float var5 = 0.125F;
      if (var3 == ap.dzX) {
         var4 = 0.5F;
      }

      if (var3 == ap.dzZ) {
         var5 = 0.5F;
      }

      this.a(0.5F - var4, 0.0F, 0.5F - var5, 0.5F + var4, 1.0F, 0.5F + var5);
   }

   public static int b(ap var0) {
      return var0 == ap.dzX ? 1 : (var0 == ap.dzZ ? 2 : 0);
   }

   @Override
   public boolean xS() {
      return false;
   }

   public boolean L(World var1, b var2) {
      BlockPortal$Size var3 = new BlockPortal$Size(var1, var2, ap.dzX);
      if (var3.zs() && var3.bby == 0) {
         var3.zt();
         return true;
      } else {
         BlockPortal$Size var4 = new BlockPortal$Size(var1, var2, ap.dzZ);
         if (var4.zs() && var4.bby == 0) {
            var4.zt();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      ap var5 = var3.b(bbt);
      if (var5 == ap.dzX) {
         BlockPortal$Size var6 = new BlockPortal$Size(var1, var2, ap.dzX);
         if (!var6.zs() || var6.bby < var6.bbB * var6.bbA) {
            var1.d(var2, Blocks.cOs.yz());
         }
      } else if (var5 == ap.dzZ) {
         BlockPortal$Size var7 = new BlockPortal$Size(var1, var2, ap.dzZ);
         if (!var7.zs() || var7.bby < var7.bbB * var7.bbA) {
            var1.d(var2, Blocks.cOs.yz());
         }
      }
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      ap var4 = null;
      IBlockState var5 = var1.L(var2);
      if (var1.L(var2).dg() == this) {
         var4 = var5.b(bbt);
         if (var4 == null) {
            return false;
         }

         if (var4 == ap.dzZ && var3 != ao.dzL && var3 != ao.dzK) {
            return false;
         }

         if (var4 == ap.dzX && var3 != ao.dzJ && var3 != ao.dzI) {
            return false;
         }
      }

      boolean var6 = var1.L(var2.arN()).dg() == this && var1.L(var2.hu(2)).dg() != this;
      boolean var7 = var1.L(var2.arO()).dg() == this && var1.L(var2.hv(2)).dg() != this;
      boolean var8 = var1.L(var2.arL()).dg() == this && var1.L(var2.hs(2)).dg() != this;
      boolean var9 = var1.L(var2.arM()).dg() == this && var1.L(var2.ht(2)).dg() != this;
      boolean var10 = var6 || var7 || var4 == ap.dzX;
      boolean var11 = var8 || var9 || var4 == ap.dzZ;
      return var10 && var3 == ao.dzK || var10 && var3 == ao.dzL || var11 && var3 == ao.dzI || var11 && var3 == ao.dzJ;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public av ya() {
      return av.dBo;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (var4.cva == null && var4.cuY == null) {
         var4.ac(var2);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (var4.nextInt(100) == 0) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "portal.portal", 0.5F, var4.nextFloat() * 0.4F + 0.8F, false);
      }

      for (int var5 = 0; var5 < 4; var5++) {
         double var6 = (double)((float)var2.xf() + var4.nextFloat());
         double var8 = (double)((float)var2.xg() + var4.nextFloat());
         double var10 = (double)((float)var2.xj() + var4.nextFloat());
         double var12 = ((double)var4.nextFloat() - 0.5) * 0.5;
         double var14 = ((double)var4.nextFloat() - 0.5) * 0.5;
         double var16 = ((double)var4.nextFloat() - 0.5) * 0.5;
         int var18 = var4.nextInt(2) * 2 - 1;
         if (var1.L(var2.arN()).dg() != this && var1.L(var2.arO()).dg() != this) {
            var6 = (double)var2.xf() + 0.5 + 0.25 * (double)var18;
            var12 = (double)(var4.nextFloat() * 2.0F * (float)var18);
         } else {
            var10 = (double)var2.xj() + 0.5 + 0.25 * (double)var18;
            var16 = (double)(var4.nextFloat() * 2.0F * (float)var18);
         }

         var1.a(as.dAK, var6, var8, var10, var12, var14, var16);
      }
   }

   @Override
   public Item e(World var1, b var2) {
      return null;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bbt, (var1 & 3) == 2 ? ap.dzZ : ap.dzX);
   }

   @Override
   public int c(IBlockState var1) {
      return b(var1.b(bbt));
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bbt);
   }

   public BlockPattern$PatternHelper M(World var1, b var2) {
      ap var3 = ap.dzZ;
      BlockPortal$Size var4 = new BlockPortal$Size(var1, var2, ap.dzX);
      LoadingCache var5 = BlockPattern.a(var1, true);
      if (!var4.zs()) {
         var3 = ap.dzX;
         var4 = new BlockPortal$Size(var1, var2, ap.dzZ);
      }

      if (!var4.zs()) {
         return new BlockPattern$PatternHelper(var2, ao.dzI, ao.dzH, var5, 1, 1, 1);
      } else {
         int[] var6 = new int[aq.values().length];
         ao var7 = var4.bbw.ats();
         b var8 = var4.bbz.hq(var4.zp() - 1);

         for (aq var12 : aq.values()) {
            BlockPattern$PatternHelper var13 = new BlockPattern$PatternHelper(
               var7.atn() == var12 ? var8 : var8.d(var4.bbw, var4.zq() - 1), ao.a(var12, var3), ao.dzH, var5, var4.zq(), var4.zp(), 1
            );

            for (int var14 = 0; var14 < var4.zq(); var14++) {
               for (int var15 = 0; var15 < var4.zp(); var15++) {
                  BlockWorldState var16 = var13.n(var14, var15, 1);
                  if (var16.zG() != null && var16.zG().dg().xO() != Material.bhM) {
                     var6[var12.ordinal()]++;
                  }
               }
            }
         }

         aq var17 = aq.dAe;

         for (aq var21 : aq.values()) {
            if (var6[var21.ordinal()] < var6[var17.ordinal()]) {
               var17 = var21;
            }
         }

         return new BlockPattern$PatternHelper(
            var7.atn() == var17 ? var8 : var8.d(var4.bbw, var4.zq() - 1), ao.a(var17, var3), ao.dzH, var5, var4.zq(), var4.zp(), 1
         );
      }
   }
}
