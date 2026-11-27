package net.optifine.shaders.uniform;

import java.util.ArrayList;
import java.util.List;

public class p {
   private final List<n> eNW = new ArrayList<>();

   public void kp(int var1) {
      for (int var2 = 0; var2 < this.eNW.size(); var2++) {
         n var3 = this.eNW.get(var2);
         var3.kp(var1);
      }
   }

   public void aX() {
      for (int var1 = 0; var1 < this.eNW.size(); var1++) {
         n var2 = this.eNW.get(var1);
         var2.aX();
      }
   }

   public h jT(String var1) {
      h var2 = new h(var1);
      this.eNW.add(var2);
      return var2;
   }

   public j jU(String var1) {
      j var2 = new j(var1);
      this.eNW.add(var2);
      return var2;
   }

   public m jV(String var1) {
      m var2 = new m(var1);
      this.eNW.add(var2);
      return var2;
   }

   public g jW(String var1) {
      g var2 = new g(var1);
      this.eNW.add(var2);
      return var2;
   }

   public k jX(String var1) {
      k var2 = new k(var1);
      this.eNW.add(var2);
      return var2;
   }

   public l jY(String var1) {
      l var2 = new l(var1);
      this.eNW.add(var2);
      return var2;
   }

   public o jZ(String var1) {
      o var2 = new o(var1);
      this.eNW.add(var2);
      return var2;
   }
}
