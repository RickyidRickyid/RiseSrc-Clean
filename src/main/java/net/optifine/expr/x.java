package net.optifine.expr;

import java.io.PushbackReader;
import java.io.StringReader;
import java.util.ArrayList;

public class x {
   public static w[] il(String var0) {
      StringReader var1 = new StringReader(var0);
      PushbackReader var2 = new PushbackReader(var1);
      ArrayList var3 = new ArrayList();

      while (true) {
         int var4 = var2.read();
         if (var4 < 0) {
            return var3.toArray(new w[var3.size()]);
         }

         char var5 = (char)var4;
         if (!Character.isWhitespace(var5)) {
            y var6 = y.p(var5);
            if (var6 == null) {
               throw new u("Invalid character: '" + var5 + "', in: " + var0);
            }

            w var7 = a(var5, var6, var2);
            var3.add(var7);
         }
      }
   }

   private static w a(char var0, y var1, PushbackReader var2) {
      StringBuffer var3 = new StringBuffer();
      var3.append(var0);

      while (true) {
         int var4 = var2.read();
         if (var4 < 0) {
            break;
         }

         char var5 = (char)var4;
         if (!var1.q(var5)) {
            var2.unread(var5);
            break;
         }

         var3.append(var5);
      }

      return new w(var1, var3.toString());
   }
}
