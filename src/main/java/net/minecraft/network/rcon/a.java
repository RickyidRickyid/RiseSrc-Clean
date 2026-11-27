package net.minecraft.network.rcon;

import net.minecraft.command.ad;
import net.minecraft.command.aw;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Vec3;
import net.minecraft.util.b;
import net.minecraft.util.ba;
import net.minecraft.util.s;
import net.minecraft.world.World;

public class a implements aw {
   private static final a dje = new a();
   private final StringBuffer djf = new StringBuffer();

   @Override
   public String yH() {
      return "Rcon";
   }

   @Override
   public ba yJ() {
      return new s(this.yH());
   }

   @Override
   public void a(ba var1) {
      this.djf.append(var1.asc());
   }

   @Override
   public boolean c(int var1, String var2) {
      return true;
   }

   @Override
   public b yY() {
      return new b(0, 0, 0);
   }

   @Override
   public Vec3 SP() {
      return new Vec3(0.0, 0.0, 0.0);
   }

   @Override
   public World SQ() {
      return MinecraftServer.age().SQ();
   }

   @Override
   public Entity SR() {
      return null;
   }

   @Override
   public boolean SS() {
      return true;
   }

   @Override
   public void a(ad var1, int var2) {
   }
}
