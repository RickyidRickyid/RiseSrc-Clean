package hackclient.rise;

import com.alan.clients.util.account.auth.MicrosoftLogin;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;

public final class aex {
   private static final String aIh = "https://api.minecraftservices.com/minecraft/profile";

   private aex() {
   }

   public static net.minecraft.util.cp bj(String var0) {
      try {
      if (var0 == null) {
         throw new IOException("Empty token");
      } else {
         String var1 = var0.trim();
         if (var1.isEmpty()) {
            throw new IOException("Empty token");
         } else {
            if (var1.matches("^\\d+$")) {
               try {
                  int var2 = Integer.parseInt(var1);
                  String var3 = afw.am(var2);
                  if (var3 == null || var3.trim().isEmpty()) {
                     throw new IOException("Invalid ref id");
                  }

                  var1 = var3.trim();
               } catch (NumberFormatException var9) {
                  throw new IOException("Invalid ref id", var9);
               }
            }

            try {
               String var10 = akr.I("https://api.minecraftservices.com/minecraft/profile", var1);
               if (var10 != null && !var10.trim().isEmpty()) {
                  JsonObject var12;
                  try {
                     var12 = JsonParser.parseString(var10).getAsJsonObject();
                  } catch (Exception var7) {
                     throw new IOException("Invalid/expired token", var7);
                  }

                  if (var12.has("name") && var12.has("id")) {
                     String var13 = var12.get("name").getAsString();
                     String var5 = var12.get("id").getAsString();
                     net.minecraft.util.cp var6 = new net.minecraft.util.cp(var13, var5, var1, "mojang");
                     net.minecraft.client.d.BL().a(var6);
                     return var6;
                  } else {
                     throw new IOException("Invalid/expired token");
                  }
               } else {
                  throw new IOException("Invalid/expired token");
               }
            } catch (IOException var8) {
               com.alan.clients.util.account.auth.d var11 = MicrosoftLogin.login(var1);
               if (var11 != null && var11.sW() && var11.aFx != null && var11.aHZ != null) {
                  net.minecraft.util.cp var4 = new net.minecraft.util.cp(var11.aFx, var11.aHZ, var11.aIl, "mojang");
                  net.minecraft.client.d.BL().a(var4);
                  return var4;
               } else {
                  throw var8;
               }
            }
         }
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
