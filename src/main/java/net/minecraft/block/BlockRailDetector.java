package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.t;
import net.minecraft.entity.item.k;
import net.minecraft.inventory.ab;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ah;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockRailDetector extends BlockRailBase {
   public static final PropertyEnum<BlockRailBase$EnumRailDirection> bcJ = PropertyEnum.a(
      "shape", BlockRailBase$EnumRailDirection.class, new BlockRailDetector$1()
   );
   public static final PropertyBool bcK = PropertyBool.cv("powered");

   public BlockRailDetector() {
      super(true);
      this.h(this.aWe.AE().a(bcK, false).a(bcJ, BlockRailBase$EnumRailDirection.bco));
      this.P(true);
   }

   @Override
   public int c(World var1) {
      return 20;
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (!var1.dGM && !var3.b(bcK)) {
         this.w(var1, var2, var3);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM && var3.b(bcK)) {
         this.w(var1, var2, var3);
      }
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return var3.b(bcK) ? 15 : 0;
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return !var3.b(bcK) ? 0 : (var4 == ao.dzH ? 15 : 0);
   }

   private void w(World var1, b var2, IBlockState var3) {
      boolean var4 = var3.b(bcK);
      boolean var5 = false;
      List var6 = this.a(var1, var2, k.class);
      if (!var6.isEmpty()) {
         var5 = true;
      }

      if (var5 && !var4) {
         var1.a(var2, var3.a(bcK, true), 3);
         var1.c(var2, this);
         var1.c(var2.arK(), this);
         var1.f(var2, var2);
      }

      if (!var5 && var4) {
         var1.a(var2, var3.a(bcK, false), 3);
         var1.c(var2, this);
         var1.c(var2.arK(), this);
         var1.f(var2, var2);
      }

      if (var5) {
         var1.a(var2, this, this.c(var1));
      }

      var1.f(var2, this);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      super.c(var1, var2, var3);
      this.w(var1, var2, var3);
   }

   @Override
   public IProperty<BlockRailBase$EnumRailDirection> zB() {
      return bcJ;
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      if (var1.L(var2).b(bcK)) {
         List var3 = this.a(var1, var2, t.class);
         if (!var3.isEmpty()) {
            return ((t)var3.get(0)).Xa().Ti();
         }

         List var4 = this.a(var1, var2, k.class, ah.dyY);
         if (!var4.isEmpty()) {
            return net.minecraft.inventory.b.c((ab)var4.get(0));
         }
      }

      return 0;
   }

   protected <T extends k> List<T> a(World var1, b var2, Class<T> var3, Predicate<Entity>... var4) {
      AxisAlignedBB var5 = this.C(var2);
      return var4.length != 1 ? var1.a(var3, var5) : var1.a(var3, var5, var4[0]);
   }

   private AxisAlignedBB C(b var1) {
      float var2 = 0.2F;
      return new AxisAlignedBB(
         (double)((float)var1.xf() + 0.2F),
         (double)var1.xg(),
         (double)((float)var1.xj() + 0.2F),
         (double)((float)(var1.xf() + 1) - 0.2F),
         (double)((float)(var1.xg() + 1) - 0.2F),
         (double)((float)(var1.xj() + 1) - 0.2F)
      );
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bcJ, BlockRailBase$EnumRailDirection.bg(var1 & 7)).a(bcK, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bcJ).yP();
      if (var1.b(bcK)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bcJ, bcK);
   }
}
