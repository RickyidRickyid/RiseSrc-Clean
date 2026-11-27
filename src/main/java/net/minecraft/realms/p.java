package net.minecraft.realms;

public class p {
   private final String dmm;
   private final int dmn;

   protected p(String var1, int var2) {
      this.dmm = var1;
      this.dmn = var2;
   }

   public String akL() {
      return this.dmm;
   }

   public int getPort() {
      return this.dmn;
   }

   public static p fl(String var0) {
      net.minecraft.client.multiplayer.e var1 = net.minecraft.client.multiplayer.e.dd(var0);
      return new p(var1.Io(), var1.getPort());
   }
}
