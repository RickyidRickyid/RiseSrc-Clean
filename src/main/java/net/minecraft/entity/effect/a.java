package net.minecraft.entity.effect;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.world.f;

public class a extends b {
   private int cES;
   public long cET;
   private int cEU;

   public a(World var1, double var2, double var4, double var6) {
      super(var1);
      this.b(var2, var4, var6, 0.0F, 0.0F);
      this.cES = 2;
      this.cET = this.tc.nextLong();
      this.cEU = this.tc.nextInt(3) + 1;
      net.minecraft.util.b var8 = new net.minecraft.util.b(this);
      if (!var1.dGM && var1.SU().gy("doFireTick") && (var1.agY() == f.dFj || var1.agY() == f.dFk) && var1.f(var8, 10)) {
         if (var1.L(var8).dg().xO() == Material.bhM && Blocks.cPt.d(var1, var8)) {
            var1.d(var8, Blocks.cPt.yz());
         }

         for (int var9 = 0; var9 < 4; var9++) {
            net.minecraft.util.b var10 = var8.C(this.tc.nextInt(3) - 1, this.tc.nextInt(3) - 1, this.tc.nextInt(3) - 1);
            if (var1.L(var10).dg().xO() == Material.bhM && Blocks.cPt.d(var1, var10)) {
               var1.d(var10, Blocks.cPt.yz());
            }
         }
      }
   }

   @Override
   public void DY() {
      super.DY();
      if (this.cES == 2) {
         this.bes.a(this.gW, this.gX, this.gY, "ambient.weather.thunder", 10000.0F, 0.8F + this.tc.nextFloat() * 0.2F);
         this.bes.a(this.gW, this.gX, this.gY, "random.explode", 2.0F, 0.5F + this.tc.nextFloat() * 0.2F);
      }

      this.cES--;
      if (this.cES < 0) {
         if (this.cEU == 0) {
            this.Uf();
         } else if (this.cES < -this.tc.nextInt(10)) {
            this.cEU--;
            this.cES = 1;
            this.cET = this.tc.nextLong();
            net.minecraft.util.b var1 = new net.minecraft.util.b(this);
            if (!this.bes.dGM
               && this.bes.SU().gy("doFireTick")
               && this.bes.f(var1, 10)
               && this.bes.L(var1).dg().xO() == Material.bhM
               && Blocks.cPt.d(this.bes, var1)) {
               this.bes.d(var1, Blocks.cPt.yz());
            }
         }
      }

      if (this.cES >= 0) {
         if (this.bes.dGM) {
            this.bes.kw_if(2);
         } else {
            double var6 = 3.0;
            List var3 = this.bes.b(this, new AxisAlignedBB(this.gW - 3.0, this.gX - 3.0, this.gY - 3.0, this.gW + 3.0, this.gX + 6.0 + 3.0, this.gY + 3.0));

            for (int var4 = 0; var4 < var3.size(); var4++) {
               Entity var5 = (Entity)var3.get(var4);
               var5.b(this);
            }
         }
      }
   }

   @Override
   protected void Jm() {
   }

   @Override
   protected void e(n var1) {
   }

   @Override
   protected void d(n var1) {
   }
}
