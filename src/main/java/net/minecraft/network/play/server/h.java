package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class h implements Packet<net.minecraft.network.play.a> {
   private int dfA;
   private net.minecraft.world.f cll;
   private net.minecraft.world.ao bIG;
   private net.minecraft.world.ap dfs;

   public h() {
   }

   public h(int var1, net.minecraft.world.f var2, net.minecraft.world.ap var3, net.minecraft.world.ao var4) {
      this.dfA = var1;
      this.cll = var2;
      this.bIG = var4;
      this.dfs = var3;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfA = var1.readInt();
      this.cll = net.minecraft.world.f.ib(var1.readUnsignedByte());
      this.bIG = net.minecraft.world.ao.ii(var1.readUnsignedByte());
      this.dfs = net.minecraft.world.ap.gF(var1.gs(16));
      if (this.dfs == null) {
         this.dfs = net.minecraft.world.ap.dHT;
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.dfA);
      var1.writeByte(this.cll.avL());
      var1.writeByte(this.bIG.axq());
      var1.eV(this.dfs.axu());
   }

   public int ahc() {
      return this.dfA;
   }

   public net.minecraft.world.f agY() {
      return this.cll;
   }

   public net.minecraft.world.ao IR() {
      return this.bIG;
   }

   public net.minecraft.world.ap agZ() {
      return this.dfs;
   }
}
