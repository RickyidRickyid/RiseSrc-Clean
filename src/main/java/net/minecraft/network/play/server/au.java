package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class au implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.as dhg;
   private float dhh;
   private float dhi;
   private float dhj;
   private float dhk;
   private float dhl;
   private float dhm;
   private float dhn;
   private int dho;
   private boolean dhp;
   private int[] dhq;

   public au() {
   }

   public au(
      net.minecraft.util.as var1, boolean var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int... var11
   ) {
      this.dhg = var1;
      this.dhp = var2;
      this.dhh = var3;
      this.dhi = var4;
      this.dhj = var5;
      this.dhk = var6;
      this.dhl = var7;
      this.dhm = var8;
      this.dhn = var9;
      this.dho = var10;
      this.dhq = var11;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhg = net.minecraft.util.as.hA(var1.readInt());
      if (this.dhg == null) {
         this.dhg = net.minecraft.util.as.dAV;
      }

      this.dhp = var1.readBoolean();
      this.dhh = var1.readFloat();
      this.dhi = var1.readFloat();
      this.dhj = var1.readFloat();
      this.dhk = var1.readFloat();
      this.dhl = var1.readFloat();
      this.dhm = var1.readFloat();
      this.dhn = var1.readFloat();
      this.dho = var1.readInt();
      int var2 = this.dhg.atL();
      this.dhq = new int[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.dhq[var3] = var1.agi();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.dhg.atK());
      var1.writeBoolean(this.dhp);
      var1.writeFloat(this.dhh);
      var1.writeFloat(this.dhi);
      var1.writeFloat(this.dhj);
      var1.writeFloat(this.dhk);
      var1.writeFloat(this.dhl);
      var1.writeFloat(this.dhm);
      var1.writeFloat(this.dhn);
      var1.writeInt(this.dho);
      int var2 = this.dhg.atL();

      for (int var3 = 0; var3 < var2; var3++) {
         var1.gr(this.dhq[var3]);
      }
   }

   public net.minecraft.util.as aai() {
      return this.dhg;
   }

   public boolean isLongDistance() {
      return this.dhp;
   }

   public double aid() {
      return (double)this.dhh;
   }

   public double aie() {
      return (double)this.dhi;
   }

   public double aif() {
      return (double)this.dhj;
   }

   public float getXOffset() {
      return this.dhk;
   }

   public float getYOffset() {
      return this.dhl;
   }

   public float getZOffset() {
      return this.dhm;
   }

   public float getParticleSpeed() {
      return this.dhn;
   }

   public int getParticleCount() {
      return this.dho;
   }

   public int[] aig() {
      return this.dhq;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }
}
