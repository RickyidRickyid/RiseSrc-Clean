package net.minecraft.entity.passive;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public abstract class ah extends net.minecraft.entity.p implements ak {
   public ah(World var1) {
      super(var1);
   }

   @Override
   public boolean Wk() {
      return true;
   }

   @Override
   public boolean Vn() {
      return true;
   }

   @Override
   public boolean VT() {
      return this.bes.a(this.Ve(), this);
   }

   @Override
   public int VK() {
      return 120;
   }

   @Override
   protected boolean VP() {
      return true;
   }

   @Override
   protected int r(EntityPlayer var1) {
      return 1 + this.bes.dGA.nextInt(3);
   }

   @Override
   public void Ug() {
      int var1 = this.UO();
      super.Ug();
      if (this.UE() && !this.isInWater()) {
         this.ey(--var1);
         if (this.UO() == -20) {
            this.ey(0);
            this.a(net.minecraft.util.ad.dyw, 2.0F);
         }
      } else {
         this.ey(300);
      }
   }

   @Override
   public boolean UY() {
      return false;
   }
}
