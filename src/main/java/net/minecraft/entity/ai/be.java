package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class be extends e {
   protected net.minecraft.entity.p cDA;
   protected Entity cDB;
   protected float cDC;
   private int cBF;
   private final float cDD;
   protected Class<? extends Entity> cDE;

   public be(net.minecraft.entity.p var1, Class<? extends Entity> var2, float var3) {
      this.cDA = var1;
      this.cDE = var2;
      this.cDC = var3;
      this.cDD = 0.02F;
      this.eO(2);
   }

   public be(net.minecraft.entity.p var1, Class<? extends Entity> var2, float var3, float var4) {
      this.cDA = var1;
      this.cDE = var2;
      this.cDC = var3;
      this.cDD = var4;
      this.eO(2);
   }

   @Override
   public boolean Xo() {
      if (this.cDA.Wn().nextFloat() >= this.cDD) {
         return false;
      } else {
         if (this.cDA.VI() != null) {
            this.cDB = this.cDA.VI();
         }

         if (this.cDE == EntityPlayer.class) {
            this.cDB = this.cDA.bes.f(this.cDA, (double)this.cDC);
         } else {
            this.cDB = this.cDA.bes.a(this.cDE, this.cDA.Ve().af((double)this.cDC, 3.0, (double)this.cDC), this.cDA);
         }

         return this.cDB != null;
      }
   }

   @Override
   public boolean Xp() {
      return this.cDB.UE() && !(this.cDA.U(this.cDB) > (double)(this.cDC * this.cDC)) && this.cBF > 0;
   }

   @Override
   public void Xs() {
      this.cBF = 40 + this.cDA.Wn().nextInt(40);
   }

   @Override
   public void Xq() {
      this.cDB = null;
   }

   @Override
   public void Xr() {
      this.cDA.VD().d(this.cDB.gW, this.cDB.gX + (double)this.cDB.getEyeHeight(), this.cDB.gY, 10.0F, (float)this.cDA.VS());
      this.cBF--;
   }
}
