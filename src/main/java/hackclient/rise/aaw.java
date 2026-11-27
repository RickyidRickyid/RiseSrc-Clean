package hackclient.rise;

import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import lombok.Generated;

public final class aaw {
   private List<String> aAg;
   private aau[] aAh;
   private Thread aAi;
   private boolean OA;

   public void init() {
   }

   public void a(aav var1) {
   }

   public void oM() {
   }

   public void oN() {
   }

   private boolean oO() {
      try {
         try {
            this.getClass().getDeclaredMethod("crash");
         } catch (NoSuchMethodException var10) {
            return true;
         }

         String var2 = "/" + this.getClass().getName().replace('.', '/') + ".class";
         InputStream var3 = this.getClass().getResourceAsStream(var2);
         if (var3 == null) {
            return true;
         } else {
            byte[] var4 = var3.readAllBytes();
            var3.close();
            if (var4.length < 50) {
               return false;
            } else {
               HashSet var5 = new HashSet();

               for (byte var9 : var4) {
                  var5.add(var9);
               }

               return var5.size() >= 5;
            }
         }
      } catch (Throwable var11) {
         return true;
      }
   }

   private void oP() {
   }

   @Generated
   public List<String> oQ() {
      return this.aAg;
   }

   @Generated
   public aau[] oR() {
      return this.aAh;
   }

   @Generated
   public Thread oS() {
      return this.aAi;
   }

   @Generated
   public boolean oT() {
      return this.OA;
   }

   private void D() {
      while (true) {
         try {
            this.a(aav.aAc);
            Thread.sleep(1000L);
         } catch (Throwable var1) {
            this.oN();
         }
      }
   }
}
