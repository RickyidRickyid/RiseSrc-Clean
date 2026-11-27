package net.minecraft.network.play.server;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class l implements Packet<net.minecraft.network.play.a> {
   private int dfL;
   private net.minecraft.util.b dfM;

   public l() {
   }

   public l(EntityPlayer var1, net.minecraft.util.b var2) {
      this.dfL = var1.getEntityId();
      this.dfM = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfL = var1.agi();
      this.dfM = var1.agg();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dfL);
      var1.ak(this.dfM);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public EntityPlayer k(World var1) {
      return (EntityPlayer)var1.cn(this.dfL);
   }

   public net.minecraft.util.b ahg() {
      return this.dfM;
   }
}
