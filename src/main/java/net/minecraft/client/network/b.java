package net.minecraft.client.network;

public class b {
   private final String bHR;
   private final String bHS;
   private long bHT;

   public b(String var1, String var2) {
      this.bHR = var1;
      this.bHS = var2;
      this.bHT = net.minecraft.client.d.BV();
   }

   public String II() {
      return this.bHR;
   }

   public String IJ() {
      return this.bHS;
   }

   public void IK() {
      this.bHT = net.minecraft.client.d.BV();
   }
}
