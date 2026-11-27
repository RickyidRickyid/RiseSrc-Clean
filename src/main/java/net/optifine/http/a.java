package net.optifine.http;

public class a extends Thread {
   private String enz = null;
   private m enA = null;

   public a(String var1, m var2) {
      this.enz = var1;
      this.enA = var2;
   }

   @Override
   public void run() {
      try {
         byte[] var1 = d.b(this.enz, net.minecraft.client.d.BL().Cb());
         this.enA.b(this.enz, var1, null);
      } catch (Exception var2) {
         this.enA.b(this.enz, null, var2);
      }
   }

   public String aDx() {
      return this.enz;
   }

   public m aDy() {
      return this.enA;
   }
}
