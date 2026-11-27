package net.optifine.player;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import net.optifine.http.m;

public class f implements m {
   private String epn = null;

   public f(String var1) {
      this.epn = var1;
   }

   @Override
   public void b(String var1, byte[] var2, Throwable var3) {
      if (var2 != null) {
         try {
            String var4 = new String(var2, StandardCharsets.US_ASCII);
            JsonParser var5 = new JsonParser();
            JsonElement var6 = var5.parse(var4);
            e var7 = new e(this.epn);
            d var8 = var7.h(var6);
            if (var8 != null) {
               var8.cO(true);
               g.a(this.epn, var8);
            }
         } catch (Exception var9) {
            net.minecraft.src.a.fQ("Error parsing configuration: " + var1 + ", " + var9.getClass().getName() + ": " + var9.getMessage());
         }
      }
   }
}
