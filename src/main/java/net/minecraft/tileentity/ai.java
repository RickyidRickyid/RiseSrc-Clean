package net.minecraft.tileentity;

import net.minecraft.command.aw;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import net.minecraft.util.ba;
import net.minecraft.world.World;

class ai implements aw {
   ai(ag var1, EntityPlayer var2) {
      this.dwT = var1;
      this.dwS = var2;
   }

   @Override
   public String yH() {
      return this.dwS.yH();
   }

   @Override
   public ba yJ() {
      return this.dwS.yJ();
   }

   @Override
   public void a(ba var1) {
   }

   @Override
   public boolean c(int var1, String var2) {
      return var1 <= 2;
   }

   @Override
   public net.minecraft.util.b yY() {
      return this.dwT.bcD;
   }

   @Override
   public Vec3 SP() {
      return new Vec3((double)this.dwT.bcD.xf() + 0.5, (double)this.dwT.bcD.xg() + 0.5, (double)this.dwT.bcD.xj() + 0.5);
   }

   @Override
   public World SQ() {
      return this.dwS.SQ();
   }

   @Override
   public Entity SR() {
      return this.dwS;
   }

   @Override
   public boolean SS() {
      return false;
   }

   @Override
   public void a(net.minecraft.command.ad var1, int var2) {
      this.dwT.dwQ.a(this, var1, var2);
   }
}
