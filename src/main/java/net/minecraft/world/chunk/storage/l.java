package net.minecraft.world.chunk.storage;

import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class l {
   private static final Map<File, j> dNo = Maps.newHashMap();

   public static synchronized j a(File var0, int var1, int var2) {
      File var3 = new File(var0, "region");
      File var4 = new File(var3, "r." + (var1 >> 5) + "." + (var2 >> 5) + ".mca");
      j var5 = dNo.get(var4);
      if (var5 != null) {
         return var5;
      } else {
         if (!var3.exists()) {
            var3.mkdirs();
         }

         if (dNo.size() >= 256) {
            ayP();
         }

         j var6 = new j(var4);
         dNo.put(var4, var6);
         return var6;
      }
   }

   public static synchronized void ayP() {
      for (j var1 : dNo.values()) {
         try {
            if (var1 != null) {
               var1.close();
            }
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }

      dNo.clear();
   }

   public static DataInputStream b(File var0, int var1, int var2) {
      j var3 = a(var0, var1, var2);
      return var3.bb(var1 & 31, var2 & 31);
   }

   public static DataOutputStream c(File var0, int var1, int var2) {
      j var3 = a(var0, var1, var2);
      return var3.bc(var1 & 31, var2 & 31);
   }
}
