package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.ad;

public class c extends Entity {
   public int cFw;
   public int cFx;

   public c(World var1) {
      super(var1);
      this.cuX = true;
      this.p(2.0F, 2.0F);
      this.cFx = 5;
      this.cFw = this.tc.nextInt(100000);
   }

   public c(World var1, double var2, double var4, double var6) {
      this(var1);
      this.setPosition(var2, var4, var6);
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   protected void Jm() {
      this.cvY.a(8, this.cFx);
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.cFw++;
      this.cvY.b(8, this.cFx);
      int var1 = bt.aI(this.gW);
      int var2 = bt.aI(this.gX);
      int var3 = bt.aI(this.gY);
      if (this.bes.dGB instanceof ad && this.bes.L(new net.minecraft.util.b(var1, var2, var3)).dg() != Blocks.cPt) {
         this.bes.d(new net.minecraft.util.b(var1, var2, var3), Blocks.cPt.yz());
      }
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
   }

   @Override
   public boolean UA() {
      return true;
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         if (!this.cvw && !this.bes.dGM) {
            this.cFx = 0;
            if (this.cFx <= 0) {
               this.Uf();
               if (!this.bes.dGM) {
                  this.bes.a(null, this.gW, this.gX, this.gY, 6.0F, true);
               }
            }
         }

         return true;
      }
   }
}
