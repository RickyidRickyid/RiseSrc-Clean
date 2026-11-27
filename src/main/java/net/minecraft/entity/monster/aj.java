package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

class aj extends net.minecraft.entity.ai.e {
   private final ai cIr;
   private int cIs;

   public aj(ai var1) {
      this.cIr = var1;
      this.eO(2);
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.cIr.VI();
      return var1 != null && var1.UE() && (!(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).cLJ.cMZ);
   }

   @Override
   public void Xs() {
      this.cIs = 300;
      super.Xs();
   }

   @Override
   public boolean Xp() {
      EntityLivingBase var1 = this.cIr.VI();
      return var1 != null && var1.UE() && (!(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).cLJ.cMZ) && --this.cIs > 0;
   }

   @Override
   public void Xr() {
      this.cIr.a(this.cIr.VI(), 10.0F, 10.0F);
      ((an)this.cIr.VE()).c(this.cIr.pn, this.cIr.aam());
   }
}
