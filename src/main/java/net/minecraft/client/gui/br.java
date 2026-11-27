package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import java.net.IDN;

class br implements Predicate<String> {
   br(bq var1) {
   }

   public boolean cS(String var1) {
      if (var1.length() == 0) {
         return true;
      } else {
         String[] var2 = var1.split(":");
         if (var2.length == 0) {
            return true;
         } else {
            try {
               String var3 = IDN.toASCII(var2[0]);
               return true;
            } catch (IllegalArgumentException var4) {
               return false;
            }
         }
      }
   }
}
