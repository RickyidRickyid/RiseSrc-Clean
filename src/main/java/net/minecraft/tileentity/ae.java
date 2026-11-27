package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.bi;

public class ae extends d implements bi {
   private IBlockState dwF;
   private ao dwG;
   private boolean dwH;
   private boolean dwI;
   private float dwJ;
   private float dwK;
   private final List<Entity> dwL = Lists.newArrayList();

   public ae() {
   }

   public ae(IBlockState var1, ao var2, boolean var3, boolean var4) {
      this.dwF = var1;
      this.dwG = var2;
      this.dwH = var3;
      this.dwI = var4;
   }

   public IBlockState arw() {
      return this.dwF;
   }

   @Override
   public int zS() {
      return 0;
   }

   public boolean arx() {
      return this.dwH;
   }

   public ao zj() {
      return this.dwG;
   }

   public boolean ary() {
      return this.dwI;
   }

   public float bF(float var1) {
      if (var1 > 1.0F) {
         var1 = 1.0F;
      }

      return this.dwK + (this.dwJ - this.dwK) * var1;
   }

   public float bG(float var1) {
      return this.dwH ? (this.bF(var1) - 1.0F) * (float)this.dwG.att() : (1.0F - this.bF(var1)) * (float)this.dwG.att();
   }

   public float bH(float var1) {
      return this.dwH ? (this.bF(var1) - 1.0F) * (float)this.dwG.atu() : (1.0F - this.bF(var1)) * (float)this.dwG.atu();
   }

   public float bI(float var1) {
      return this.dwH ? (this.bF(var1) - 1.0F) * (float)this.dwG.atv() : (1.0F - this.bF(var1)) * (float)this.dwG.atv();
   }

   private void x(float var1, float var2) {
      if (this.dwH) {
         var1 = 1.0F - var1;
      } else {
         var1--;
      }

      AxisAlignedBB var3 = Blocks.cPe.a(this.bes, this.bcD, this.dwF, var1, this.dwG);
      if (var3 != null) {
         List var4 = this.bes.b(null, var3);
         if (!var4.isEmpty()) {
            this.dwL.addAll(var4);

            for (Entity var6 : this.dwL) {
               if (this.dwF.dg() == Blocks.cRW && this.dwH) {
                  switch (this.dwG.atx()) {
                     case dzX:
                        var6.uf = (double)this.dwG.att();
                        break;
                     case dzY:
                        var6.ug = (double)this.dwG.atu();
                        break;
                     case dzZ:
                        var6.uh = (double)this.dwG.atv();
                  }
               } else {
                  var6.A((double)(var2 * (float)this.dwG.att()), (double)(var2 * (float)this.dwG.atu()), (double)(var2 * (float)this.dwG.atv()));
               }
            }

            this.dwL.clear();
         }
      }
   }

   public void arz() {
      if (this.dwK < 1.0F && this.bes != null) {
         this.dwK = this.dwJ = 1.0F;
         this.bes.aU(this.bcD);
         this.aqE();
         if (this.bes.L(this.bcD).dg() == Blocks.cPe) {
            this.bes.a(this.bcD, this.dwF, 3);
            this.bes.d(this.bcD, this.dwF.dg());
         }
      }
   }

   @Override
   public void jR() {
      this.dwK = this.dwJ;
      if (this.dwK >= 1.0F) {
         this.x(1.0F, 0.25F);
         this.bes.aU(this.bcD);
         this.aqE();
         if (this.bes.L(this.bcD).dg() == Blocks.cPe) {
            this.bes.a(this.bcD, this.dwF, 3);
            this.bes.d(this.bcD, this.dwF.dg());
         }
      } else {
         this.dwJ += 0.5F;
         if (this.dwJ >= 1.0F) {
            this.dwJ = 1.0F;
         }

         if (this.dwH) {
            this.x(this.dwJ, this.dwJ - this.dwK + 0.0625F);
         }
      }
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dwF = Block.aK(var1.eJ("blockId")).aM(var1.eJ("blockData"));
      this.dwG = ao.hy(var1.eJ("facing"));
      this.dwK = this.dwJ = var1.eL("progress");
      this.dwH = var1.eR("extending");
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.B("blockId", Block.i(this.dwF.dg()));
      var1.B("blockData", this.dwF.dg().c(this.dwF));
      var1.B("facing", this.dwG.PK());
      var1.a("progress", this.dwK);
      var1.o("extending", this.dwH);
   }
}
