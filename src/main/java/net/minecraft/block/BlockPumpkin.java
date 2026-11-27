package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.block.state.pattern.FactoryBlockPattern;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.w;
import net.minecraft.init.Blocks;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockPumpkin extends BlockDirectional {
   private BlockPattern bbV;
   private BlockPattern bbW;
   private BlockPattern bbX;
   private BlockPattern bbY;
   private static final Predicate<IBlockState> bbZ = new BlockPumpkin$1();

   protected BlockPumpkin() {
      super(Material.bio, MapColor.bhp);
      this.h(this.aWe.AE().a(aWZ, ao.dzI));
      this.P(true);
      this.a(a.csV);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      super.c(var1, var2, var3);
      this.O(var1, var2);
   }

   public boolean N(World var1, b var2) {
      return this.zw().Y(var1, var2) != null || this.zy().Y(var1, var2) != null;
   }

   private void O(World var1, b var2) {
      BlockPattern$PatternHelper var3;
      if ((var3 = this.zx().Y(var1, var2)) != null) {
         for (int var4 = 0; var4 < this.zx().AO(); var4++) {
            BlockWorldState var5 = var3.n(0, var4, 0);
            var1.a(var5.AN(), Blocks.cOs.yz(), 2);
         }

         net.minecraft.entity.monster.ao var10 = new net.minecraft.entity.monster.ao(var1);
         b var13 = var3.n(0, 2, 0).AN();
         var10.b((double)var13.xf() + 0.5, (double)var13.xg() + 0.05, (double)var13.xj() + 0.5, 0.0F, 0.0F);
         var1.H(var10);

         for (int var6 = 0; var6 < 120; var6++) {
            var1.a(
               as.dAS,
               (double)var13.xf() + var1.dGA.nextDouble(),
               (double)var13.xg() + var1.dGA.nextDouble() * 2.5,
               (double)var13.xj() + var1.dGA.nextDouble(),
               0.0,
               0.0,
               0.0
            );
         }

         for (int var16 = 0; var16 < this.zx().AO(); var16++) {
            BlockWorldState var7 = var3.n(0, var16, 0);
            var1.b(var7.AN(), Blocks.cOs);
         }
      } else if ((var3 = this.zz().Y(var1, var2)) != null) {
         for (int var11 = 0; var11 < this.zz().AP(); var11++) {
            for (int var14 = 0; var14 < this.zz().AO(); var14++) {
               var1.a(var3.n(var11, var14, 0).AN(), Blocks.cOs.yz(), 2);
            }
         }

         b var12 = var3.n(1, 2, 0).AN();
         w var15 = new w(var1);
         var15.bh(true);
         var15.b((double)var12.xf() + 0.5, (double)var12.xg() + 0.05, (double)var12.xj() + 0.5, 0.0F, 0.0F);
         var1.H(var15);

         for (int var17 = 0; var17 < 120; var17++) {
            var1.a(
               as.dAR,
               (double)var12.xf() + var1.dGA.nextDouble(),
               (double)var12.xg() + var1.dGA.nextDouble() * 3.9,
               (double)var12.xj() + var1.dGA.nextDouble(),
               0.0,
               0.0,
               0.0
            );
         }

         for (int var18 = 0; var18 < this.zz().AP(); var18++) {
            for (int var19 = 0; var19 < this.zz().AO(); var19++) {
               BlockWorldState var8 = var3.n(var18, var19, 0);
               var1.b(var8.AN(), Blocks.cOs);
            }
         }
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      return var1.L(var2).dg().aWb.Aq() && World.v(var1, var2.arK());
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aWZ, var8.Vc().ato());
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWZ, ao.hz(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWZ).atm();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWZ);
   }

   protected BlockPattern zw() {
      if (this.bbV == null) {
         this.bbV = FactoryBlockPattern.AV().g(" ", "#", "#").a('#', BlockWorldState.a(BlockStateHelper.y(Blocks.cQb))).AW();
      }

      return this.bbV;
   }

   protected BlockPattern zx() {
      if (this.bbW == null) {
         this.bbW = FactoryBlockPattern.AV().g("^", "#", "#").a('^', BlockWorldState.a(bbZ)).a('#', BlockWorldState.a(BlockStateHelper.y(Blocks.cQb))).AW();
      }

      return this.bbW;
   }

   protected BlockPattern zy() {
      if (this.bbX == null) {
         this.bbX = FactoryBlockPattern.AV()
            .g("~ ~", "###", "~#~")
            .a('#', BlockWorldState.a(BlockStateHelper.y(Blocks.cPk)))
            .a('~', BlockWorldState.a(BlockStateHelper.y(Blocks.cOs)))
            .AW();
      }

      return this.bbX;
   }

   protected BlockPattern zz() {
      if (this.bbY == null) {
         this.bbY = FactoryBlockPattern.AV()
            .g("~^~", "###", "~#~")
            .a('^', BlockWorldState.a(bbZ))
            .a('#', BlockWorldState.a(BlockStateHelper.y(Blocks.cPk)))
            .a('~', BlockWorldState.a(BlockStateHelper.y(Blocks.cOs)))
            .AW();
      }

      return this.bbY;
   }
}
