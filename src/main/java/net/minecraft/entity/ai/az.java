package net.minecraft.entity.ai;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class az extends e {
   private final net.minecraft.entity.j cDg;
   private final double cDh;
   private double anC;
   private double aTn;
   private double anB;
   private double aL;
   private double aK;
   private EntityPlayer cDi;
   private int cDj;
   private boolean cDk;
   private final Item cDl;
   private final boolean cDm;
   private boolean cDn;

   public az(net.minecraft.entity.j var1, double var2, Item var4, boolean var5) {
      this.cDg = var1;
      this.cDh = var2;
      this.cDl = var4;
      this.cDm = var5;
      this.eO(3);
      if (!(var1.VG() instanceof net.minecraft.pathfinding.f)) {
         throw new IllegalArgumentException("Unsupported mob type for TemptGoal");
      }
   }

   @Override
   public boolean Xo() {
      if (this.cDj > 0) {
         this.cDj--;
         return false;
      } else {
         this.cDi = this.cDg.bes.f(this.cDg, 10.0);
         if (this.cDi == null) {
            return false;
         } else {
            ItemStack var1 = this.cDi.acA();
            return var1 != null && var1.bP() == this.cDl;
         }
      }
   }

   @Override
   public boolean Xp() {
      if (this.cDm) {
         if (this.cDg.U(this.cDi) < 36.0) {
            if (this.cDi.O(this.anC, this.aTn, this.anB) > 0.010000000000000002) {
               return false;
            }

            if (Math.abs((double)this.cDi.po - this.aL) > 5.0 || Math.abs((double)this.cDi.pn - this.aK) > 5.0) {
               return false;
            }
         } else {
            this.anC = this.cDi.gW;
            this.aTn = this.cDi.gX;
            this.anB = this.cDi.gY;
         }

         this.aL = (double)this.cDi.po;
         this.aK = (double)this.cDi.pn;
      }

      return this.Xo();
   }

   @Override
   public void Xs() {
      this.anC = this.cDi.gW;
      this.aTn = this.cDi.gX;
      this.anB = this.cDi.gY;
      this.cDk = true;
      this.cDn = ((net.minecraft.pathfinding.f)this.cDg.VG()).ajD();
      ((net.minecraft.pathfinding.f)this.cDg.VG()).bR(false);
   }

   @Override
   public void Xq() {
      this.cDi = null;
      this.cDg.VG().ajx();
      this.cDj = 100;
      this.cDk = false;
      ((net.minecraft.pathfinding.f)this.cDg.VG()).bR(this.cDn);
   }

   @Override
   public void Xr() {
      this.cDg.VD().b(this.cDi, 30.0F, (float)this.cDg.VS());
      if (this.cDg.U(this.cDi) < 6.25) {
         this.cDg.VG().ajx();
      } else {
         this.cDg.VG().e(this.cDi, this.cDh);
      }
   }

   public boolean XJ() {
      return this.cDk;
   }
}
