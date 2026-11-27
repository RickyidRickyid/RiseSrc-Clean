package net.minecraft.network.play.server;

import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class bd implements Packet<net.minecraft.network.play.a> {
   private World jH;
   private net.minecraft.util.b jJ;
   private net.minecraft.util.ba[] deW;

   public bd() {
   }

   public bd(World var1, net.minecraft.util.b var2, net.minecraft.util.ba[] var3) {
      this.jH = var1;
      this.jJ = var2;
      this.deW = new net.minecraft.util.ba[]{var3[0], var3[1], var3[2], var3[3]};
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.jJ = var1.agg();
      this.deW = new net.minecraft.util.ba[4];

      for (int var2 = 0; var2 < 4; var2++) {
         this.deW[var2] = var1.agh();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.ak(this.jJ);

      for (int var2 = 0; var2 < 4; var2++) {
         var1.j(this.deW[var2]);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.b AN() {
      return this.jJ;
   }

   public net.minecraft.util.ba[] agQ() {
      return this.deW;
   }
}
