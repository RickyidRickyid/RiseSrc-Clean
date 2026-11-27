package net.minecraft.entity.monster;

import net.minecraft.world.World;

public class p extends aa {
   public p(World var1) {
      super(var1);
      this.p(this.width * 6.0F, this.height * 6.0F);
   }

   @Override
   public float getEyeHeight() {
      return 10.440001F;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(100.0);
      this.a(net.minecraft.entity.aj.czI).as(0.5);
      this.a(net.minecraft.entity.aj.czJ).as(50.0);
   }

   @Override
   public float ad(net.minecraft.util.b var1) {
      return this.bes.aR(var1) - 0.5F;
   }
}
