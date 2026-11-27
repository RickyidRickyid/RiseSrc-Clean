package net.optifine.http;

import java.util.Map;

public class b extends Thread {
   private final String enB;
   private final Map enC;
   private final byte[] enD;
   private final n enE;

   public b(String var1, Map var2, byte[] var3, n var4) {
      this.enB = var1;
      this.enC = var2;
      this.enD = var3;
      this.enE = var4;
   }

   @Override
   public void run() {
      try {
         l.a(this.enB, this.enC, this.enD);
         this.enE.a(this.enB, this.enD, null);
      } catch (Exception var2) {
         this.enE.a(this.enB, this.enD, var2);
      }
   }

   public String aDx() {
      return this.enB;
   }

   public byte[] aDz() {
      return this.enD;
   }

   public n aDA() {
      return this.enE;
   }
}
