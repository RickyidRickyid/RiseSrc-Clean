package net.minecraft.command;

import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

class ac implements aw {
   ac(ab var1, aw var2) {
      this.crC = var2;
   }

   @Override
   public String yH() {
      return this.crC.yH();
   }

   @Override
   public net.minecraft.util.ba yJ() {
      return this.crC.yJ();
   }

   @Override
   public void a(net.minecraft.util.ba var1) {
      this.crC.a(var1);
   }

   @Override
   public boolean c(int var1, String var2) {
      return true;
   }

   @Override
   public net.minecraft.util.b yY() {
      return this.crC.yY();
   }

   @Override
   public Vec3 SP() {
      return this.crC.SP();
   }

   @Override
   public World SQ() {
      return this.crC.SQ();
   }

   @Override
   public Entity SR() {
      return this.crC.SR();
   }

   @Override
   public boolean SS() {
      return this.crC.SS();
   }

   @Override
   public void a(ad var1, int var2) {
      this.crC.a(var1, var2);
   }
}
