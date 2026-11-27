package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class as implements Packet<net.minecraft.network.play.a> {
   private int dha;
   private net.minecraft.util.b dhb;
   private int dhc;
   private boolean dhd;

   public as() {
   }

   public as(int var1, net.minecraft.util.b var2, int var3, boolean var4) {
      this.dha = var1;
      this.dhb = var2;
      this.dhc = var3;
      this.dhd = var4;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dha = var1.readInt();
      this.dhb = var1.agg();
      this.dhc = var1.readInt();
      this.dhd = var1.readBoolean();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.dha);
      var1.ak(this.dhb);
      var1.writeInt(this.dhc);
      var1.writeBoolean(this.dhd);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public boolean isSoundServerwide() {
      return this.dhd;
   }

   public int getSoundType() {
      return this.dha;
   }

   public int getSoundData() {
      return this.dhc;
   }

   public net.minecraft.util.b aic() {
      return this.dhb;
   }
}
