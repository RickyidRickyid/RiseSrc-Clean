package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockFenceGate extends BlockDirectional {
   public static final PropertyBool aYg = PropertyBool.cv("open");
   public static final PropertyBool aYh = PropertyBool.cv("powered");
   public static final PropertyBool aYi = PropertyBool.cv("in_wall");

   public BlockFenceGate(BlockPlanks$EnumType var1) {
      super(Material.bhP, var1.zn());
      this.h(this.aWe.AE().a(aYg, false).a(aYh, false).a(aYi, false));
      this.a(a.csX);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      ap var4 = var1.b(aWZ).atx();
      if (var4 == ap.dzZ && (var2.L(var3.arN()).dg() == Blocks.cRr || var2.L(var3.arO()).dg() == Blocks.cRr)
         || var4 == ap.dzX && (var2.L(var3.arL()).dg() == Blocks.cRr || var2.L(var3.arM()).dg() == Blocks.cRr)) {
         var1 = var1.a(aYi, true);
      }

      return var1;
   }

   @Override
   public boolean d(World var1, b var2) {
      return var1.L(var2.arK()).dg().xO().Ai() && super.d(var1, var2);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      if (var3.b(aYg)) {
         return null;
      } else {
         ap var4 = var3.b(aWZ).atx();
         return var4 == ap.dzZ
            ? new AxisAlignedBB(
               (double)var2.xf(),
               (double)var2.xg(),
               (double)((float)var2.xj() + 0.375F),
               (double)(var2.xf() + 1),
               (double)((float)var2.xg() + 1.5F),
               (double)((float)var2.xj() + 0.625F)
            )
            : new AxisAlignedBB(
               (double)((float)var2.xf() + 0.375F),
               (double)var2.xg(),
               (double)var2.xj(),
               (double)((float)var2.xf() + 0.625F),
               (double)((float)var2.xg() + 1.5F),
               (double)(var2.xj() + 1)
            );
      }
   }

   @Override
   public void c(l var1, b var2) {
      ap var3 = var1.L(var2).b(aWZ).atx();
      if (var3 == ap.dzZ) {
         this.a(0.0F, 0.0F, 0.375F, 1.0F, 1.0F, 0.625F);
      } else {
         this.a(0.375F, 0.0F, 0.0F, 0.625F, 1.0F, 1.0F);
      }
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
      return var1.L(var2).b(aYg);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aWZ, var8.Vc()).a(aYg, false).a(aYh, false).a(aYi, false);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var3.b(aYg)) {
         var3 = var3.a(aYg, false);
         var1.a(var2, var3, 2);
      } else {
         ao var9 = ao.aF((double)var4.pn);
         if (var3.b(aWZ) == var9.ato()) {
            var3 = var3.a(aWZ, var9);
         }

         var3 = var3.a(aYg, true);
         var1.a(var2, var3, 2);
      }

      var1.b(var4, var3.b(aYg) ? 1003 : 1006, var2, 0);
      return true;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         boolean var5 = var1.bb(var2);
         if (var5 || var4.yi()) {
            if (var5 && !var3.b(aYg) && !var3.b(aYh)) {
               var1.a(var2, var3.a(aYg, true).a(aYh, true), 2);
               var1.b(null, 1003, var2, 0);
            } else if (!var5 && var3.b(aYg) && var3.b(aYh)) {
               var1.a(var2, var3.a(aYg, false).a(aYh, false), 2);
               var1.b(null, 1006, var2, 0);
            } else if (var5 != var3.b(aYh)) {
               var1.a(var2, var3.a(aYh, var5), 2);
            }
         }
      }
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return true;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWZ, ao.hz(var1)).a(aYg, (var1 & 4) != 0).a(aYh, (var1 & 8) != 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aWZ).atm();
      if (var1.b(aYh)) {
         var2 |= 8;
      }

      if (var1.b(aYg)) {
         var2 |= 4;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWZ, aYg, aYh, aYi);
   }
}
