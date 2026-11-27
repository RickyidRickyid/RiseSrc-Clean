package hackclient.rise;

import java.io.File;
import java.util.ArrayList;

public final class agl extends ArrayList<agk> {
   public static final File aLf = new File(agb.aKM, "insults");

   public void init() {
      if (!aLf.exists()) {
         aLf.mkdir();
      }
   }

   public agk bP(String var1) {
      for (agk var3 : this) {
         if (var3.tt().getName().equalsIgnoreCase(var1 + ".txt")) {
            return var3;
         }
      }

      return null;
   }

   public void bO(String var1) {
      File var2 = new File(aLf, var1 + ".txt");
      agk var3 = this.bP(var1);
      if (var3 == null) {
         var3 = new agk(var2, agc.aKP);
         this.add(var3);
         System.out.println("Creating new ..");
      } else {
         System.out.println("Overwriting existing ..");
      }

      var3.tO();
      System.out.println("Insults saved to files.");
   }

   public boolean update() {
      this.clear();
      File[] var1 = aLf.listFiles();
      if (var1 == null) {
         return false;
      } else {
         for (File var5 : var1) {
            if (var5.getName().endsWith(".txt")) {
               this.add(new agk(var5, agc.aKP));
            }
         }

         return true;
      }
   }

   public boolean bM(String var1) {
      agk var2 = this.bP(var1);
      if (var2 == null) {
         return false;
      } else {
         this.remove(var2);
         return var2.tt().delete();
      }
   }
}
