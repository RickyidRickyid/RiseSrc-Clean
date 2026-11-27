package net.minecraft.entity.ai;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class f extends e {
   private final net.minecraft.entity.passive.ai cAl;
   private EntityPlayer cAm;
   private final World cAn;
   private final float cAo;
   private int cAp;

   public f(net.minecraft.entity.passive.ai var1, float var2) {
      this.cAl = var1;
      this.cAn = var1.bes;
      this.cAo = var2;
      this.eO(2);
   }

   @Override
   public boolean Xo() {
      this.cAm = this.cAn.f(this.cAl, (double)this.cAo);
      return this.cAm != null && this.u(this.cAm);
   }

   @Override
   public boolean Xp() {
      return this.cAm.UE() && !(this.cAl.U(this.cAm) > (double)(this.cAo * this.cAo)) && this.cAp > 0 && this.u(this.cAm);
   }

   @Override
   public void Xs() {
      this.cAl.bJ(true);
      this.cAp = 40 + this.cAl.Wn().nextInt(40);
   }

   @Override
   public void Xq() {
      this.cAl.bJ(false);
      this.cAm = null;
   }

   @Override
   public void Xr() {
      this.cAl.VD().d(this.cAm.gW, this.cAm.gX + (double)this.cAm.getEyeHeight(), this.cAm.gY, 10.0F, (float)this.cAl.VS());
      this.cAp--;
   }

   private boolean u(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      return var2 != null && (!this.cAl.abX() && var2.bP() == Items.cUr || this.cAl.ac(var2));
   }
}
