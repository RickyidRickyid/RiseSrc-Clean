package net.minecraft.network.play.server;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;

public class p implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private int aom;
   private int aon;
   private int aUP;
   private int dfT;
   private int dfU;
   private int dfV;
   private int dfW;
   private int Em;
   private int blD;
   private int dfX;

   public p() {
   }

   public p(Entity var1, int var2) {
      this(var1, var2, 0);
   }

   public p(Entity var1, int var2, int var3) {
      this.cuU = var1.getEntityId();
      this.aom = net.minecraft.util.bt.aI(var1.gW * 32.0);
      this.aon = net.minecraft.util.bt.aI(var1.gX * 32.0);
      this.aUP = net.minecraft.util.bt.aI(var1.gY * 32.0);
      this.dfW = net.minecraft.util.bt.bL(var1.po * 256.0F / 360.0F);
      this.Em = net.minecraft.util.bt.bL(var1.pn * 256.0F / 360.0F);
      this.blD = var2;
      this.dfX = var3;
      if (var3 > 0) {
         double var4 = var1.uf;
         double var6 = var1.ug;
         double var8 = var1.uh;
         double var10 = 3.9;
         if (var4 < -3.9) {
            var4 = -3.9;
         }

         if (var6 < -3.9) {
            var6 = -3.9;
         }

         if (var8 < -3.9) {
            var8 = -3.9;
         }

         if (var4 > 3.9) {
            var4 = 3.9;
         }

         if (var6 > 3.9) {
            var6 = 3.9;
         }

         if (var8 > 3.9) {
            var8 = 3.9;
         }

         this.dfT = (int)(var4 * 8000.0);
         this.dfU = (int)(var6 * 8000.0);
         this.dfV = (int)(var8 * 8000.0);
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.blD = var1.readByte();
      this.aom = var1.readInt();
      this.aon = var1.readInt();
      this.aUP = var1.readInt();
      this.dfW = var1.readByte();
      this.Em = var1.readByte();
      this.dfX = var1.readInt();
      if (this.dfX > 0) {
         this.dfT = var1.readShort();
         this.dfU = var1.readShort();
         this.dfV = var1.readShort();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.blD);
      var1.writeInt(this.aom);
      var1.writeInt(this.aon);
      var1.writeInt(this.aUP);
      var1.writeByte(this.dfW);
      var1.writeByte(this.Em);
      var1.writeInt(this.dfX);
      if (this.dfX > 0) {
         var1.writeShort(this.dfT);
         var1.writeShort(this.dfU);
         var1.writeShort(this.dfV);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityID() {
      return this.cuU;
   }

   public int xf() {
      return this.aom;
   }

   public int xg() {
      return this.aon;
   }

   public int xj() {
      return this.aUP;
   }

   public int ahn() {
      return this.dfT;
   }

   public int aho() {
      return this.dfU;
   }

   public int ahp() {
      return this.dfV;
   }

   public int ahq() {
      return this.dfW;
   }

   public int ahr() {
      return this.Em;
   }

   public int ahs() {
      return this.blD;
   }

   public int aht() {
      return this.dfX;
   }

   public void aG(int var1) {
      this.aom = var1;
   }

   public void aH(int var1) {
      this.aon = var1;
   }

   public void aI(int var1) {
      this.aUP = var1;
   }

   public void gw(int var1) {
      this.dfT = var1;
   }

   public void gx(int var1) {
      this.dfU = var1;
   }

   public void gy(int var1) {
      this.dfV = var1;
   }

   public void gz(int var1) {
      this.dfX = var1;
   }
}
