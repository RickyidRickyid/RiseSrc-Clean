package net.minecraft.network.play.server;

import java.util.List;
import net.minecraft.network.Packet;

public class aq implements Packet<net.minecraft.network.play.a> {
   private int[] dgR;
   private int[] dgS;
   private ak[] dgT;
   private boolean dgU;

   public aq() {
   }

   public aq(List<net.minecraft.world.chunk.a> var1) {
      int var2 = var1.size();
      this.dgR = new int[var2];
      this.dgS = new int[var2];
      this.dgT = new ak[var2];
      this.dgU = !((net.minecraft.world.chunk.a)var1.get(0)).df().dGB.awR();

      for (int var3 = 0; var3 < var2; var3++) {
         net.minecraft.world.chunk.a var4 = (net.minecraft.world.chunk.a)var1.get(var3);
         ak var5 = aj.a(var4, true, this.dgU, 65535);
         this.dgR[var3] = var4.dMa;
         this.dgS[var3] = var4.dMb;
         this.dgT[var3] = var5;
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgU = var1.readBoolean();
      int var2 = var1.agi();
      this.dgR = new int[var2];
      this.dgS = new int[var2];
      this.dgT = new ak[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.dgR[var3] = var1.readInt();
         this.dgS[var3] = var1.readInt();
         this.dgT[var3] = new ak();
         this.dgT[var3].dgI = var1.readShort() & '\uffff';
         this.dgT[var3].avg = new byte[aj.b(Integer.bitCount(this.dgT[var3].dgI), this.dgU, true)];
      }

      for (int var4 = 0; var4 < var2; var4++) {
         var1.readBytes(this.dgT[var4].avg);
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeBoolean(this.dgU);
      var1.gr(this.dgT.length);

      for (int var2 = 0; var2 < this.dgR.length; var2++) {
         var1.writeInt(this.dgR[var2]);
         var1.writeInt(this.dgS[var2]);
         var1.writeShort((short)(this.dgT[var2].dgI & 65535));
      }

      for (int var3 = 0; var3 < this.dgR.length; var3++) {
         var1.writeBytes(this.dgT[var3].avg);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int gA(int var1) {
      return this.dgR[var1];
   }

   public int gB(int var1) {
      return this.dgS[var1];
   }

   public int getChunkCount() {
      return this.dgR.length;
   }

   public byte[] gC(int var1) {
      return this.dgT[var1].avg;
   }

   public int gD(int var1) {
      return this.dgT[var1].dgI;
   }
}
