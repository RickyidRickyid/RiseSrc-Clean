package net.minecraft.network.play.server;

import net.minecraft.block.Block;
import net.minecraft.network.Packet;

public class al implements Packet<net.minecraft.network.play.a> {
   net.minecraft.world.b dgJ;
   private am[] dgK;

   public al() {
   }

   public al(int var1, short[] var2, net.minecraft.world.chunk.a var3) {
      this.dgJ = new net.minecraft.world.b(var3.dMa, var3.dMb);
      this.dgK = new am[var1];

      for (int var4 = 0; var4 < this.dgK.length; var4++) {
         this.dgK[var4] = new am(this, var2[var4], var3);
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgJ = new net.minecraft.world.b(var1.readInt(), var1.readInt());
      this.dgK = new am[var1.agi()];

      for (int var2 = 0; var2 < this.dgK.length; var2++) {
         this.dgK[var2] = new am(this, var1.readShort(), Block.aVu.hS(var1.agi()));
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.dgJ.dFa);
      var1.writeInt(this.dgJ.dFb);
      var1.gr(this.dgK.length);

      for (am var5 : this.dgK) {
         var1.writeShort(var5.ahV());
         var1.gr(Block.aVu.x(var5.zG()));
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public am[] ahU() {
      return this.dgK;
   }
}
