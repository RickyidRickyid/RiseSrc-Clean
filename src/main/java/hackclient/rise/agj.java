package hackclient.rise;

import java.io.File;
import java.util.ArrayList;

public class agj extends ArrayList<agi> {
   public static final File aLe = new File(agb.aKM, "data");

   public void init() {
      a.a.a(new ClickGUI());
      if (!aLe.exists()) {
         aLe.mkdir();
      }

      this.update();
   }

   public agi e(String var1, boolean var2) {
      File var3 = new File(aLe, var1 + ".json");
      agi var4 = new agi(var3, agc.aKO);
      if (var2) {
         var4.tY();
      }

      return var4;
   }

   public agi bN(String var1) {
      File var2 = new File(aLe, var1 + ".json");
      agi var3 = new agi(var2, agc.aKO);
      var3.tY();
      return var3;
   }

   public void bO(String var1) {
      File var2 = new File(aLe, var1 + ".json");
      agi var3 = this.bN(var1);
      if (var3 == null) {
         var3 = new agi(var2, agc.aKO);
         this.add(var3);
         System.out.println("Creating new config...");
      } else {
         System.out.println("Overwriting existing config...");
      }

      var3.tO();
      System.out.println("Config saved to files.");
   }

   public boolean update() {
      this.clear();
      File[] var1 = aLe.listFiles();
      if (var1 == null) {
         return false;
      } else {
         for (File var5 : var1) {
            if (var5.getName().endsWith(".json")) {
               this.add(new agi(var5, agc.aKO));
            }
         }

         return true;
      }
   }

   public boolean bM(String var1) {
      agi var2 = this.bN(var1);
      if (var2 == null) {
         return false;
      } else {
         this.remove(var2);
         return var2.tt().delete();
      }
   }
}
