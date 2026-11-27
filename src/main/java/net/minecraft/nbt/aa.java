package net.minecraft.nbt;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import net.minecraft.util.ct;

public final class aa {
   public static GameProfile x(n var0) {
      String var1 = null;
      String var2 = null;
      if (var0.C("Name", 8)) {
         var1 = var0.eN("Name");
      }

      if (var0.C("Id", 8)) {
         var2 = var0.eN("Id");
      }

      if (ct.cX(var1) && ct.cX(var2)) {
         return null;
      } else {
         UUID var3;
         try {
            var3 = UUID.fromString(var2);
         } catch (Throwable var12) {
            var3 = null;
         }

         GameProfile var4 = new GameProfile(var3, var1);
         if (var0.C("Properties", 10)) {
            n var5 = var0.eQ("Properties");

            for (String var7 : var5.afC()) {
               v var8 = var5.D(var7, 10);

               for (int var9 = 0; var9 < var8.afE(); var9++) {
                  n var10 = var8.gi(var9);
                  String var11 = var10.eN("Value");
                  if (var10.C("Signature", 8)) {
                     var4.getProperties().put(var7, new Property(var7, var11, var10.eN("Signature")));
                  } else {
                     var4.getProperties().put(var7, new Property(var7, var11));
                  }
               }
            }
         }

         return var4;
      }
   }

   public static n a(n var0, GameProfile var1) {
      if (!ct.cX(var1.getName())) {
         var0.R("Name", var1.getName());
      }

      if (var1.getId() != null) {
         var0.R("Id", var1.getId().toString());
      }

      if (!var1.getProperties().isEmpty()) {
         n var2 = new n();

         for (String var4 : var1.getProperties().keySet()) {
            v var5 = new v();

            for (Property var7 : var1.getProperties().get(var4)) {
               n var8 = new n();
               var8.R("Value", var7.getValue());
               if (var7.hasSignature()) {
                  var8.R("Signature", var7.getSignature());
               }

               var5.a(var8);
            }

            var2.b(var4, var5);
         }

         var0.b("Properties", var2);
      }

      return var0;
   }

   public static boolean a(g var0, g var1, boolean var2) {
      if (var0 == var1) {
         return true;
      } else if (var0 == null) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (!var0.getClass().equals(var1.getClass())) {
         return false;
      } else if (var0 instanceof n var9) {
         n var10 = (n)var1;

         for (String var12 : var9.afC()) {
            g var13 = var9.eE(var12);
            if (!a(var13, var10.eE(var12), var2)) {
               return false;
            }
         }

         return true;
      } else if (var0 instanceof v && var2) {
         v var3 = (v)var0;
         v var4 = (v)var1;
         if (var3.afE() == 0) {
            return var4.afE() == 0;
         } else {
            for (int var5 = 0; var5 < var3.afE(); var5++) {
               g var6 = var3.gn(var5);
               boolean var7 = false;

               for (int var8 = 0; var8 < var4.afE(); var8++) {
                  if (a(var6, var4.gn(var8), var2)) {
                     var7 = true;
                     break;
                  }
               }

               if (!var7) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return var0.equals(var1);
      }
   }
}
