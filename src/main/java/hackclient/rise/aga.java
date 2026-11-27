package hackclient.rise;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import lombok.Generated;

public abstract class aga implements aeh {
   private final File aKK;
   private final agc aKL;

   public abstract boolean tN();

   public abstract boolean tO();

   public void a(String var1, ArrayList<String> var2) {
      PrintWriter var3;
      try {
         var3 = new PrintWriter(var1, "UTF-8");
      } catch (UnsupportedEncodingException | FileNotFoundException var6) {
         throw new RuntimeException(var6);
      }

      for (String var5 : var2) {
         var3.println(var5);
      }

      var3.close();
   }

   public ArrayList<String> tP() {
      ArrayList var1 = new ArrayList();

      try {
         FileReader var2 = new FileReader(this.tt());
         new BufferedReader(var2);
         return var1;
      } catch (FileNotFoundException var3) {
         throw new RuntimeException(var3);
      }
   }

   @Generated
   public File tt() {
      return this.aKK;
   }

   @Generated
   public agc tQ() {
      return this.aKL;
   }

   @Generated
   public aga(File var1, agc var2) {
      this.aKK = var1;
      this.aKL = var2;
   }
}
