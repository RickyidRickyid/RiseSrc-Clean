package net.minecraft.util;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.apache.logging.log4j.Logger;

public class cy {
   public static cz auB() {
      String var0 = System.getProperty("os.name").toLowerCase();
      return var0.contains("win")
         ? cz.dDS
         : (
            var0.contains("mac")
               ? cz.dDT
               : (
                  var0.contains("solaris")
                     ? cz.dDR
                     : (var0.contains("sunos") ? cz.dDR : (var0.contains("linux") ? cz.dDQ : (var0.contains("unix") ? cz.dDQ : cz.dDU)))
               )
         );
   }

   public static <V> V a(FutureTask<V> var0, Logger var1) {
      try {
         var0.run();
         return (V)var0.get();
      } catch (ExecutionException var4) {
         var1.fatal("Error executing task", (Throwable)var4);
         if (var4.getCause() instanceof OutOfMemoryError) {
            OutOfMemoryError var3 = (OutOfMemoryError)var4.getCause();
            throw var3;
         }
      } catch (InterruptedException var5) {
         var1.fatal("Error executing task", (Throwable)var5);
      }

      return null;
   }
}
