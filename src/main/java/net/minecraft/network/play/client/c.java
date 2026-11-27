package net.minecraft.network.play.client;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class c implements Packet<net.minecraft.network.play.b> {
   private int cuU;
   private d deh;
   public Vec3 dei;

   public c() {
   }

   public c(Entity var1, d var2) {
      this.cuU = var1.getEntityId();
      this.deh = var2;
   }

   public c(Entity var1, Vec3 var2) {
      this(var1, d.del);
      this.dei = var2;
   }

   @Override
   public void a(ak var1) {
      this.cuU = var1.agi();
      this.deh = var1.k(d.class);
      if (this.deh == d.del) {
         this.dei = new Vec3((double)var1.readFloat(), (double)var1.readFloat(), (double)var1.readFloat());
      }
   }

   @Override
   public void b(ak var1) {
      var1.gr(this.cuU);
      var1.b(this.deh);
      if (this.deh == d.del) {
         var1.writeFloat((float)this.dei.dDW);
         var1.writeFloat((float)this.dei.dDX);
         var1.writeFloat((float)this.dei.dDY);
      }
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public Entity j(World var1) {
      return var1.cn(this.cuU);
   }

   public d agC() {
      return this.deh;
   }

   public Vec3 la() {
      return this.dei;
   }
}
