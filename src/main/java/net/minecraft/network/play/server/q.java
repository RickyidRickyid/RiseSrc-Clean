package net.minecraft.network.play.server;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;

public class q implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private int blD;
   private int aom;
   private int aon;
   private int aUP;
   private int dfY;
   private int dfZ;
   private int dga;
   private byte dfO;
   private byte dfP;
   private byte dgb;
   private net.minecraft.entity.a dgc;
   private List<net.minecraft.entity.b> dgd;

   public q() {
   }

   public q(EntityLivingBase var1) {
      this.cuU = var1.getEntityId();
      this.blD = (byte)net.minecraft.entity.n.ad(var1);
      this.aom = net.minecraft.util.bt.aI(var1.gW * 32.0);
      this.aon = net.minecraft.util.bt.aI(var1.gX * 32.0);
      this.aUP = net.minecraft.util.bt.aI(var1.gY * 32.0);
      this.dfO = (byte)((int)(var1.pn * 256.0F / 360.0F));
      this.dfP = (byte)((int)(var1.po * 256.0F / 360.0F));
      this.dgb = (byte)((int)(var1.pp * 256.0F / 360.0F));
      double var2 = 3.9;
      double var4 = var1.uf;
      double var6 = var1.ug;
      double var8 = var1.uh;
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

      this.dfY = (int)(var4 * 8000.0);
      this.dfZ = (int)(var6 * 8000.0);
      this.dga = (int)(var8 * 8000.0);
      this.dgc = var1.Ub();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.blD = var1.readByte() & 255;
      this.aom = var1.readInt();
      this.aon = var1.readInt();
      this.aUP = var1.readInt();
      this.dfO = var1.readByte();
      this.dfP = var1.readByte();
      this.dgb = var1.readByte();
      this.dfY = var1.readShort();
      this.dfZ = var1.readShort();
      this.dga = var1.readShort();
      this.dgd = net.minecraft.entity.a.d(var1);
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.writeByte(this.blD & 0xFF);
      var1.writeInt(this.aom);
      var1.writeInt(this.aon);
      var1.writeInt(this.aUP);
      var1.writeByte(this.dfO);
      var1.writeByte(this.dfP);
      var1.writeByte(this.dgb);
      var1.writeShort(this.dfY);
      var1.writeShort(this.dfZ);
      var1.writeShort(this.dga);
      this.dgc.c(var1);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public List<net.minecraft.entity.b> ahu() {
      if (this.dgd == null) {
         this.dgd = this.dgc.TU();
      }

      return this.dgd;
   }

   public int getEntityID() {
      return this.cuU;
   }

   public int getEntityType() {
      return this.blD;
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

   public int ahv() {
      return this.dfY;
   }

   public int ahw() {
      return this.dfZ;
   }

   public int ahx() {
      return this.dga;
   }

   public byte ahj() {
      return this.dfO;
   }

   public byte ahk() {
      return this.dfP;
   }

   public byte ahy() {
      return this.dgb;
   }
}
