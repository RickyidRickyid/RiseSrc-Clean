package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class b extends IOException {
   private final List<c> cqZ = Lists.newArrayList();
   private final String cra;

   public b(String var1) {
      this.cqZ.add(new c());
      this.cra = var1;
   }

   public b(String var1, Throwable var2) {
      super(var2);
      this.cqZ.add(new c());
      this.cra = var1;
   }

   public void dM(String var1) {
      this.cqZ.get(0).dO(var1);
   }

   public void dN(String var1) {
      this.cqZ.get(0).crb = var1;
      this.cqZ.add(0, new c());
   }

   @Override
   public String getMessage() {
      return "Invalid " + this.cqZ.get(this.cqZ.size() - 1).toString() + ": " + this.cra;
   }

   public static b a(Exception var0) {
      if (var0 instanceof b) {
         return (b)var0;
      } else {
         String var1 = var0.getMessage();
         if (var0 instanceof FileNotFoundException) {
            var1 = "File not found";
         }

         return new b(var1, var0);
      }
   }
}
