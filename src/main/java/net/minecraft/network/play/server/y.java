package net.minecraft.network.play.server;

public class y extends v {
   public y() {
      this.dgo = true;
   }

   public y(int var1, byte var2, byte var3, byte var4, byte var5, byte var6, boolean var7) {
      super(var1);
      this.dgl = var2;
      this.dgm = var3;
      this.dgn = var4;
      this.dfO = var5;
      this.dfP = var6;
      this.aO = var7;
      this.dgo = true;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      super.a(var1);
      this.dgl = var1.readByte();
      this.dgm = var1.readByte();
      this.dgn = var1.readByte();
      this.dfO = var1.readByte();
      this.dfP = var1.readByte();
      this.aO = var1.readBoolean();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      super.b(var1);
      var1.writeByte(this.dgl);
      var1.writeByte(this.dgm);
      var1.writeByte(this.dgn);
      var1.writeByte(this.dfO);
      var1.writeByte(this.dfP);
      var1.writeBoolean(this.aO);
   }
}
