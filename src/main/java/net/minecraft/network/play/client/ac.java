package net.minecraft.network.play.client;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.world.ai;

public class ac implements Packet<net.minecraft.network.play.b> {
   private UUID cDU;

   public ac() {
   }

   public ac(UUID var1) {
      this.cDU = var1;
   }

   @Override
   public void a(ak var1) {
      this.cDU = var1.agk();
   }

   @Override
   public void b(ak var1) {
      var1.i(this.cDU);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public Entity a(ai var1) {
      return var1.j(this.cDU);
   }
}
