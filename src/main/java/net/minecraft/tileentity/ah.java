package net.minecraft.tileentity;

import net.minecraft.command.aw;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.util.ba;
import net.minecraft.world.World;

class ah implements aw {
   ah(ag var1) {
      this.dwR = var1;
   }

   @Override
   public String yH() {
      return "Sign";
   }

   @Override
   public ba yJ() {
      return new net.minecraft.util.s(this.yH());
   }

   @Override
   public void a(ba var1) {
   }

   @Override
   public boolean c(int var1, String var2) {
      return true;
   }

   @Override
   public net.minecraft.util.b yY() {
      return this.dwR.bcD;
   }

   @Override
   public Vec3 SP() {
      return new Vec3((double)this.dwR.bcD.xf() + 0.5, (double)this.dwR.bcD.xg() + 0.5, (double)this.dwR.bcD.xj() + 0.5);
   }

   @Override
   public World SQ() {
      return this.dwR.bes;
   }

   @Override
   public Entity SR() {
      return null;
   }

   @Override
   public boolean SS() {
      return false;
   }

   @Override
   public void a(net.minecraft.command.ad var1, int var2) {
   }
}
