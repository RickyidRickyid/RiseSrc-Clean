package hackclient.rise;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class agd extends aga {
   private static final SimpleDateFormat aKS = new SimpleDateFormat("dd.MM.yyyy");
   private static final long aKT = 172800000L;

   public agd(File var1, agc var2) {
      super(var1, var2);
   }

   private static boolean a(aev var0) {
      if (!(var0 instanceof aez)) {
         return false;
      } else {
         String var1 = ((aez)var0).sY();
         if (var1 != null && !var1.isEmpty()) {
            return false;
         } else {
            long var2 = var0.sT();
            return var2 > 0L && System.currentTimeMillis() - var2 > 172800000L;
         }
      }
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
            if (var3 == null) {
               return false;
            } else {
               List var4 = a.a.q().tU();
               var4.clear();
               JsonArray var5 = var3.getAsJsonArray("data");
               if (var5 != null) {
                  for (int var6 = 0; var6 < var5.size(); var6++) {
                     JsonObject var7 = var5.get(var6).getAsJsonObject();
                     Object var8 = new aev(aew.aIc, "", "", "");
                     ((aev)var8).b(var7);
                     switch (age.aKU[((aev)var8).sQ().ordinal()]) {
                        case 1:
                           var8 = new aey("");
                           ((aev)var8).b(var7);
                           break;
                        case 2:
                           var8 = new aez("", "", "", "");
                           ((aev)var8).b(var7);
                           break;
                        case 3:
                           var8 = new afa("", "", "", "");
                           ((aev)var8).b(var7);
                     }

                     if (a((aev)var8)) {
                        System.out.println("purging expired access-only account: " + ((aev)var8).getName());
                     } else {
                        var4.add(var8);
                        System.out.println("loading account: " + ((aev)var8).getName());
                     }
                  }
               }

               return true;
            }
         } catch (IOException var9) {
            return false;
         }
      }
   }

   @Override
   public boolean tO() {
      try {
         if (!this.tt().exists()) {
            this.tt().createNewFile();
         }

         var var1 = a.a.q().tU();
         if (var1.isEmpty()) {
            return true;
         } else {
            JsonObject var2 = new JsonObject();
            JsonObject var3 = new JsonObject();
            var3.addProperty("version", "6");
            var3.addProperty("creationDate", aKS.format(new Date()));
            var2.add("Metadata", var3);
            JsonArray var4 = new JsonArray();

            for (aev var6 : var1) {
               var4.add(var6.sP());
               System.out.println("writing account: " + var6.getName());
            }

            var2.add("data", var4);
            FileWriter var8 = new FileWriter(this.tt());
            BufferedWriter var9 = new BufferedWriter(var8);
            this.A().toJson(var2, var9);
            var9.flush();
            var9.close();
            var8.flush();
            var8.close();
            return true;
         }
      } catch (IOException var7) {
         return false;
      }
   }
}
