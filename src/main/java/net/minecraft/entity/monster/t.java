package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

class t extends net.minecraft.entity.ai.e {
   private final r cHT;
   private int qJ;

   public t(r var1) {
      this.cHT = var1;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.cHT.VI();
      return var1 != null && var1.UE();
   }

   @Override
   public boolean Xp() {
      return super.Xp() && (this.cHT.aaa() || this.cHT.U((Entity)this.cHT.VI()) > 9.0);
   }

   @Override
   public void Xs() {
      this.qJ = -10;
      this.cHT.VG().ajx();
      this.cHT.VD().b(this.cHT.VI(), 90.0F, 90.0F);
      this.cHT.cwg = true;
   }

   @Override
   public void Xq() {
      this.cHT.fo(0);
      this.cHT.S(null);
      this.cHT.cHR.XM();
   }

   @Override
   public void Xr() {
      EntityLivingBase var1 = this.cHT.VI();
      this.cHT.VG().ajx();
      this.cHT.VD().b(var1, 90.0F, 90.0F);
      if (!this.cHT.aj(var1)) {
         this.cHT.S(null);
      } else {
         this.qJ++;
         if (this.qJ == 0) {
            this.cHT.fo(this.cHT.VI().getEntityId());
            this.cHT.bes.a(this.cHT, (byte)21);
         } else if (this.qJ >= this.cHT.ZZ()) {
            float var2 = 1.0F;
            if (this.cHT.bes.agY() == net.minecraft.world.f.dFk) {
               var2 += 2.0F;
            }

            if (this.cHT.aaa()) {
               var2 += 2.0F;
            }

            var1.a(net.minecraft.util.ad.d(this.cHT, this.cHT), var2);
            var1.a(net.minecraft.util.ad.ac(this.cHT), (float)this.cHT.a(net.minecraft.entity.aj.czJ).Yn());
            this.cHT.S(null);
         } else if (this.qJ >= 60 && this.qJ % 20 == 0) {
         }

         super.Xr();
      }
   }
}
