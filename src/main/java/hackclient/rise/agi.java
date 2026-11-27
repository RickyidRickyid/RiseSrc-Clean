package hackclient.rise;

import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class agi extends aga {
   private static final SimpleDateFormat aLc = new SimpleDateFormat("dd.MM.yyyy");
   private boolean aLd;

   public agi(File var1, agc var2) {
      super(var1, var2);
   }

   @Override
   public boolean tN() {
      if (!this.tt().exists()) {
         return false;
      } else {
         try {
            FileReader var1 = new FileReader(this.tt());
            BufferedReader var2 = new BufferedReader(var1);
            JsonObject var3 = (JsonObject)this.A().fromJson(var2, JsonObject.class);
            var2.close();
            var1.close();
            return var3 != null;
         } catch (IOException var4) {
            return false;
         }
      }
   }

   @Override
   public boolean tO() {
      try {
         this.tt().createNewFile();
         JsonObject var1 = new JsonObject();
         JsonObject var2 = new JsonObject();
         var2.addProperty("version", "6");
         var2.addProperty("creationDate", aLc.format(new Date()));
         var1.add("Metadata", var2);
         FileWriter var3 = new FileWriter(this.tt());
         BufferedWriter var4 = new BufferedWriter(var3);
         this.A().toJson(var1, var4);
         var4.flush();
         var4.close();
         return true;
      } catch (IOException var5) {
         var5.printStackTrace();
         return false;
      }
   }

   public void tY() {
      this.aLd = true;
   }
}
