package net.minecraft.entity.monster;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class z extends ai {
   public z(World var1) {
      super(var1);
      this.cvX = true;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czI).as(0.2F);
   }

   @Override
   public boolean Vn() {
      return this.bes.agY() != net.minecraft.world.f.dFh;
   }

   @Override
   public boolean VT() {
      return this.bes.a(this.Ve(), this) && this.bes.a(this, this.Ve()).isEmpty() && !this.bes.u(this.Ve());
   }

   @Override
   public int WC() {
      return this.aav() * 3;
   }

   @Override
   public int af(float var1) {
      return 15728880;
   }

   @Override
   public float ag(float var1) {
      return 1.0F;
   }

   @Override
   protected net.minecraft.util.as aai() {
      return net.minecraft.util.as.dAM;
   }

   @Override
   protected ai aaj() {
      return new z(this.bes);
   }

   @Override
   protected Item VO() {
      return Items.cUY;
   }

   @Override
   protected void a(boolean var1, int var2) {
      Item var3 = this.VO();
      if (var3 != null && this.aav() > 1) {
         int var4 = this.tc.nextInt(4) - 2;
         if (var2 > 0) {
            var4 += this.tc.nextInt(var2 + 1);
         }

         for (int var5 = 0; var5 < var4; var5++) {
            this.d(var3, 1);
         }
      }
   }

   @Override
   public boolean isBurning() {
      return false;
   }

   @Override
   protected int aak() {
      return super.aak() * 4;
   }

   @Override
   protected void aal() {
      this.cIn *= 0.9F;
   }

   @Override
   protected void jump() {
      this.ug = (double)(0.42F + (float)this.aav() * 0.1F);
      this.cwg = true;
   }

   @Override
   protected void WQ() {
      this.ug = (double)(0.22F + (float)this.aav() * 0.05F);
      this.cwg = true;
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   protected boolean aam() {
      return true;
   }

   @Override
   protected int aan() {
      return super.aan() + 2;
   }

   @Override
   protected String aao() {
      return this.aav() > 1 ? "mob.magmacube.big" : "mob.magmacube.small";
   }

   @Override
   protected boolean aap() {
      return true;
   }
}
