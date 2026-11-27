package net.minecraft.network.play.server;

public class w extends v {
   public w() {
   }

   public w(int var1, byte var2, byte var3, byte var4, boolean var5) {
      super(var1);
      this.dgl = var2;
      this.dgm = var3;
      this.dgn = var4;
      this.aO = var5;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      super.a(var1);
      this.dgl = var1.readByte();
      this.dgm = var1.readByte();
      this.dgn = var1.readByte();
      this.aO = var1.readBoolean();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      super.b(var1);
      var1.writeByte(this.dgl);
      var1.writeByte(this.dgm);
      var1.writeByte(this.dgn);
      var1.writeBoolean(this.aO);
   }
}
