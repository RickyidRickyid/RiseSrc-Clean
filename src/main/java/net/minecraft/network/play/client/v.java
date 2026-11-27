package net.minecraft.network.play.client;

import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.util.ba;
import net.minecraft.util.bb;

public class v implements Packet<net.minecraft.network.play.b> {
   private net.minecraft.util.b bcD;
   private ba[] deW;

   public v() {
   }

   public v(net.minecraft.util.b var1, ba[] var2) {
      this.bcD = var1;
      this.deW = new ba[]{var2[0], var2[1], var2[2], var2[3]};
   }

   @Override
   public void a(ak var1) {
      this.bcD = var1.agg();
      this.deW = new ba[4];

      for (int var2 = 0; var2 < 4; var2++) {
         String var3 = var1.gs(384);
         ba var4 = bb.gk(var3);
         this.deW[var2] = var4;
      }
   }

   @Override
   public void b(ak var1) {
      var1.ak(this.bcD);

      for (int var2 = 0; var2 < 4; var2++) {
         ba var3 = this.deW[var2];
         String var4 = bb.q(var3);
         var1.eV(var4);
      }
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public net.minecraft.util.b yY() {
      return this.bcD;
   }

   public ba[] agQ() {
      return this.deW;
   }
}
