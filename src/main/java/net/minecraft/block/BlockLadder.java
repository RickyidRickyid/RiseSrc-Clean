package net.minecraft.block;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockLadder extends Block {
   private float aZT;
   public static final PropertyDirection aZU = PropertyDirection.a("facing", ar.dAj);

   protected BlockLadder() {
      super(Material.bic);
      this.h(this.aWe.AE().a(aZU, ao.dzI));
      this.a(a.csW);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c((l)var1, var2);
      return super.a(var1, var2, var3);
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      this.c((l)var1, var2);
      return super.c(var1, var2);
   }

   @Override
   public void c(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      if (var3.dg() == this) {
         if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() > 47) {
            this.aZT = 0.1875F;
         } else {
            this.aZT = 0.125F;
         }

         switch ((ao)var3.b(aZU)) {
            case dzI:
               this.a(0.0F, 0.0F, 1.0F - this.aZT, 1.0F, 1.0F, 1.0F);
               break;
            case dzJ:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, this.aZT);
               break;
            case dzK:
               this.a(1.0F - this.aZT, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
               break;
            case dzL:
            default:
               this.a(0.0F, 0.0F, 0.0F, this.aZT, 1.0F, 1.0F);
         }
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
   public boolean d(World var1, b var2) {
      return var1.L(var2.arN()).dg().xQ() || var1.L(var2.arO()).dg().xQ() || var1.L(var2.arL()).dg().xQ() || var1.L(var2.arM()).dg().xQ();
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      if (var3.atx().atB() && this.e(var1, var2, var3)) {
         return this.yz().a(aZU, var3);
      } else {
         for (ao var10 : ar.dAj) {
            if (this.e(var1, var2, var10)) {
               return this.yz().a(aZU, var10);
            }
         }

         return this.yz();
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      ao var5 = var3.b(aZU);
      if (!this.e(var1, var2, var5)) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }

      super.a(var1, var2, var3, var4);
   }

   protected boolean e(World var1, b var2, ao var3) {
      return var1.L(var2.x(var3.ato())).dg().xQ();
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      ao var2 = ao.hy(var1);
      if (var2.atx() == ap.dzY) {
         var2 = ao.dzI;
      }

      return this.yz().a(aZU, var2);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aZU).PK();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aZU);
   }
}
