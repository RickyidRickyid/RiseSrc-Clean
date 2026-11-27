package hackclient.rise;

import java.io.File;
import java.util.ArrayList;
import lombok.Generated;

public class agh extends ArrayList<agg> {
   public static final File aKZ = new File(agb.aKM, "configs");
   private agg aLa;
   private final rip.vantage.commons.util.time.a aLb = new rip.vantage.commons.util.time.a();

   public void init() {
      if (!aKZ.exists()) {
         aKZ.mkdir();
      }

      this.aLb.i(5000L);
      this.update();
   }

   public void tW() {
      File var1 = new File(aKZ, "latest.json");
      agg var2 = new agg(var1, agc.aKO);
      var2.tV();
      var2.tN();
      this.aLa = var2;
   }

   public agg bL(String var1) {
      File var2 = new File(aKZ, var1 + ".json");
      return new agg(var2, agc.aKO);
   }

   public void d(String var1, boolean var2) {
      File var3 = new File(aKZ, var1 + ".json");
      agg var4 = this.bL(var1);
      if (var2) {
         var4.tV();
      }

      if (var4 == null) {
         var4 = new agg(var3, agc.aKO);
         this.add(var4);
         System.out.println("Creating new config...");
      } else {
         System.out.println("Overwriting existing config...");
      }

      var4.tO();
      System.out.println("Config saved to files.");
   }

   public boolean update() {
      this.clear();
      File[] var1 = aKZ.listFiles();
      if (var1 == null) {
         return false;
      } else {
         for (File var5 : var1) {
            if (var5.getName().endsWith(".json")) {
               this.add(new agg(var5, agc.aKO, var5.getName().replace(".json", "")));
            }
         }

         return true;
      }
   }

   public boolean bM(String var1) {
      agg var2 = this.bL(var1);
      if (var2 == null) {
         return false;
      } else {
         this.remove(var2);
         return var2.tt().delete();
      }
   }

   public rip.vantage.commons.util.time.a nC() {
      return this.aLb;
   }

   @Generated
   public agg tX() {
      return this.aLa;
   }
}
