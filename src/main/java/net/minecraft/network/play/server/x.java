package net.minecraft.network.play.server;

public class x extends v {
   public x() {
      this.dgo = true;
   }

   public x(int var1, byte var2, byte var3, boolean var4) {
      super(var1);
      this.dfO = var2;
      this.dfP = var3;
      this.dgo = true;
      this.aO = var4;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      super.a(var1);
      this.dfO = var1.readByte();
      this.dfP = var1.readByte();
      this.aO = var1.readBoolean();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      super.b(var1);
      var1.writeByte(this.dfO);
      var1.writeByte(this.dfP);
      var1.writeBoolean(this.aO);
   }
}
