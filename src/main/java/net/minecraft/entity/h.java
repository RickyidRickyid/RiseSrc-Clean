package net.minecraft.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class h extends j {
   protected int cwD;
   protected int cwE;
   protected int cwF;
   private float cwG = -1.0F;
   private float cwH;

   public h(World var1) {
      super(var1);
   }

   public abstract h a(h var1);

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cVd) {
         if (!this.bes.dGM) {
            Class var3 = n.eE(var2.yP());
            if (var3 != null && this.getClass() == var3) {
               h var4 = this.a(this);
               if (var4 != null) {
                  var4.eC(-24000);
                  var4.b(this.gW, this.gX, this.gY, 0.0F, 0.0F);
                  this.bes.H(var4);
                  if (var2.aeZ()) {
                     var4.ef(var2.getDisplayName());
                  }

                  if (!var1.cLJ.cNc) {
                     var2.dap--;
                     if (var2.dap <= 0) {
                        var1.cLn.g(var1.cLn.cMU, null);
                     }
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(12, (byte)0);
   }

   public int Vj() {
      return this.bes.dGM ? this.cvY.el(12) : this.cwD;
   }

   public void m(int var1, boolean var2) {
      int var3 = this.Vj();
      var3 += var1 * 20;
      if (var3 > 0) {
         var3 = 0;
         if (var3 < 0) {
            this.Vk();
         }
      }

      int var5 = var3 - var3;
      this.eC(var3);
      if (var2) {
         this.cwE += var5;
         if (this.cwF == 0) {
            this.cwF = 40;
         }
      }

      if (this.Vj() == 0) {
         this.eC(this.cwE);
      }
   }

   public void eB(int var1) {
      this.m(var1, false);
   }

   public void eC(int var1) {
      this.cvY.b(12, (byte)bt.F(var1, -1, 1));
      this.cwD = var1;
      this.aI(this.Vl());
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("Age", this.Vj());
      var1.B("ForcedAge", this.cwE);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.eC(var1.eJ("Age"));
      this.cwE = var1.eJ("ForcedAge");
   }

   @Override
   public void DZ() {
      super.DZ();
      if (this.bes.dGM) {
         if (this.cwF > 0) {
            if (this.cwF % 4 == 0) {
               this.bes
                  .a(
                     as.dAH,
                     this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                     this.gX + 0.5 + (double)(this.tc.nextFloat() * this.height),
                     this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                     0.0,
                     0.0,
                     0.0
                  );
            }

            this.cwF--;
         }

         this.aI(this.Vl());
      } else {
         int var1 = this.Vj();
         if (var1 < 0) {
            this.eC(++var1);
            if (var1 == 0) {
               this.Vk();
            }
         } else if (var1 > 0) {
            this.eC(--var1);
         }
      }
   }

   protected void Vk() {
   }

   @Override
   public boolean Vl() {
      return this.Vj() < 0;
   }

   public void aI(boolean var1) {
      this.aU(var1 ? 0.5F : 1.0F);
   }

   @Override
   public final void p(float var1, float var2) {
      boolean var3 = this.cwG > 0.0F;
      this.cwG = var1;
      this.cwH = var2;
      if (!var3) {
         this.aU(1.0F);
      }
   }

   protected final void aU(float var1) {
      super.p(this.cwG * var1, this.cwH * var1);
   }
}
