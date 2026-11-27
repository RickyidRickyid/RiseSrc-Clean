package net.minecraft.client;

class e extends Thread {
   e(d var1, String var2) {
      super(var2);
      this.blu = var1;
   }

   @Override
   public void run() {
      while (this.blu.bln) {
         try {
            Thread.sleep(2147483647L);
         } catch (InterruptedException var2) {
         }
      }
   }
}
