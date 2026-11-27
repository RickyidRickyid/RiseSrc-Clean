package net.minecraft.world.biome;

import net.minecraft.init.Blocks;

public class q extends j {
   public q(int var1) {
      super(var1);
      this.dKy.clear();
      this.dKz.clear();
      this.dKA.clear();
      this.dKB.clear();
      this.dKy.add(new m(net.minecraft.entity.monster.e.class, 10, 4, 4));
      this.dKp = Blocks.cOv.yz();
      this.dKq = Blocks.cOv.yz();
      this.dKx = new i();
   }

   @Override
   public int cc(float var1) {
      return 0;
   }
}
