package net.minecraft.network;

class am implements Runnable {
   am(Packet var1, g var2) {
      this.ddK = var1;
      this.ddL = var2;
   }

   @Override
   public void run() {
      al.F(this.ddK);
      this.ddK.a(this.ddL);
   }
}
