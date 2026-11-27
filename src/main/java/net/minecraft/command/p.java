package net.minecraft.command;

import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

class p implements aw {
   p(o var1, Entity var2, aw var3, net.minecraft.util.b var4, double var5, double var7, double var9) {
      this.cro = var2;
      this.crp = var3;
      this.crq = var4;
      this.crr = var5;
      this.crs = var7;
      this.crt = var9;
   }

   @Override
   public String yH() {
      return this.cro.yH();
   }

   @Override
   public net.minecraft.util.ba yJ() {
      return this.cro.yJ();
   }

   @Override
   public void a(net.minecraft.util.ba var1) {
      this.crp.a(var1);
   }

   @Override
   public boolean c(int var1, String var2) {
      return this.crp.c(var1, var2);
   }

   @Override
   public net.minecraft.util.b yY() {
      return this.crq;
   }

   @Override
   public Vec3 SP() {
      return new Vec3(this.crr, this.crs, this.crt);
   }

   @Override
   public World SQ() {
      return this.cro.bes;
   }

   @Override
   public Entity SR() {
      return this.cro;
   }

   @Override
   public boolean SS() {
      MinecraftServer var1 = MinecraftServer.age();
      return var1 == null || var1.dnW[0].SU().gy("commandBlockOutput");
   }

   @Override
   public void a(ad var1, int var2) {
      this.cro.a(var1, var2);
   }
}
