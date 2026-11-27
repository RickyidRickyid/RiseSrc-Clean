package hackclient.rise;

import java.io.File;
import java.nio.file.Files;

public final class agk extends aga {
   public agk(File var1, agc var2) {
      super(var1, var2);
   }

   @Override
   public boolean tN() {
      if (this.tt().exists() && this.tt().isFile() && this.tt().canRead()) {
         try {
            InsultsModule var1 = a.a.g().c(InsultsModule.class);
            String var2 = this.tt().getName().replace(".txt", "");
            var1.Xr.add(new SubMode(var2));
            var1.Xs.put(var2, Files.readAllLines(this.tt().toPath()));
            return true;
         } catch (Exception var3) {
            var3.printStackTrace();
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean tO() {
      try {
         if (!this.tt().exists()) {
            this.tt().createNewFile();
         }

         return true;
      } catch (Exception var2) {
         var2.printStackTrace();
         return false;
      }
   }
}
