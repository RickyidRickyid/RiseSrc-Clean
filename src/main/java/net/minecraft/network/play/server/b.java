package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class b implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private boolean dfr;
   private net.minecraft.world.ao bIG;
   private int cwk;
   private net.minecraft.world.f cll;
   private int ddU;
   private net.minecraft.world.ap dfs;
   private boolean ckh;

   public b() {
   }

   public b(int var1, net.minecraft.world.ao var2, boolean var3, int var4, net.minecraft.world.f var5, int var6, net.minecraft.world.ap var7, boolean var8) {
      this.cuU = var1;
      this.cwk = var4;
      this.cll = var5;
      this.bIG = var2;
      this.ddU = var6;
      this.dfr = var3;
      this.dfs = var7;
      this.ckh = var8;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.readInt();
      int var2 = var1.readUnsignedByte();
      this.dfr = (var2 & 8) == 8;
      var2 &= -9;
      this.bIG = net.minecraft.world.ao.ii(var2);
      this.cwk = var1.readByte();
      this.cll = net.minecraft.world.f.ib(var1.readUnsignedByte());
      this.ddU = var1.readUnsignedByte();
      this.dfs = net.minecraft.world.ap.gF(var1.gs(16));
      if (this.dfs == null) {
         this.dfs = net.minecraft.world.ap.dHT;
      }

      this.ckh = var1.readBoolean();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.cuU);
      int var2 = this.bIG.axq();
      if (this.dfr) {
         var2 |= 8;
      }

      var1.writeByte(var2);
      var1.writeByte(this.cwk);
      var1.writeByte(this.cll.avL());
      var1.writeByte(this.ddU);
      var1.eV(this.dfs.axu());
      var1.writeBoolean(this.ckh);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getEntityId() {
      return this.cuU;
   }

   public boolean isHardcoreMode() {
      return this.dfr;
   }

   public net.minecraft.world.ao IR() {
      return this.bIG;
   }

   public int getDimension() {
      return this.cwk;
   }

   public net.minecraft.world.f agY() {
      return this.cll;
   }

   public int getMaxPlayers() {
      return this.ddU;
   }

   public net.minecraft.world.ap agZ() {
      return this.dfs;
   }

   public boolean isReducedDebugInfo() {
      return this.ckh;
   }
}
