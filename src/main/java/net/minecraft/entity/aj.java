package net.minecraft.entity;

import java.util.Collection;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.c;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aj {
   private static final Logger czE = LogManager.getLogger();
   public static final net.minecraft.entity.ai.attributes.d czF = new net.minecraft.entity.ai.attributes.g(null, "generic.maxHealth", 20.0, 0.0, 1024.0)
      .ej("Max Health")
      .aO(true);
   public static final net.minecraft.entity.ai.attributes.d czG = new net.minecraft.entity.ai.attributes.g(null, "generic.followRange", 32.0, 0.0, 2048.0)
      .ej("Follow Range");
   public static final net.minecraft.entity.ai.attributes.d czH = new net.minecraft.entity.ai.attributes.g(null, "generic.knockbackResistance", 0.0, 0.0, 1.0)
      .ej("Knockback Resistance");
   public static final net.minecraft.entity.ai.attributes.d czI = new net.minecraft.entity.ai.attributes.g(null, "generic.movementSpeed", 0.7F, 0.0, 1024.0)
      .ej("Movement Speed")
      .aO(true);
   public static final net.minecraft.entity.ai.attributes.d czJ = new net.minecraft.entity.ai.attributes.g(null, "generic.attackDamage", 2.0, 0.0, 2048.0);

   public static net.minecraft.nbt.v a(c var0) {
      net.minecraft.nbt.v var1 = new net.minecraft.nbt.v();

      for (net.minecraft.entity.ai.attributes.e var3 : var0.Yi()) {
         var1.a(a(var3));
      }

      return var1;
   }

   private static net.minecraft.nbt.n a(net.minecraft.entity.ai.attributes.e var0) {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      net.minecraft.entity.ai.attributes.d var2 = var0.Yj();
      var1.R("Name", var2.Ye());
      var1.b("Base", var0.Yk());
      Collection var3 = var0.Yl();
      if (var3 != null && !var3.isEmpty()) {
         net.minecraft.nbt.v var4 = new net.minecraft.nbt.v();

         for (net.minecraft.entity.ai.attributes.a var6 : var3) {
            if (var6.Yd()) {
               var4.a(a(var6));
            }
         }

         var1.b("Modifiers", var4);
      }

      return var1;
   }

   private static net.minecraft.nbt.n a(net.minecraft.entity.ai.attributes.a var0) {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      var1.R("Name", var0.getName());
      var1.b("Amount", var0.Yc());
      var1.B("Operation", var0.Yb());
      var1.d("UUIDMost", var0.Ya().getMostSignificantBits());
      var1.d("UUIDLeast", var0.Ya().getLeastSignificantBits());
      return var1;
   }

   public static void a(c var0, net.minecraft.nbt.v var1) {
      for (int var2 = 0; var2 < var1.afE(); var2++) {
         net.minecraft.nbt.n var3 = var1.gi(var2);
         net.minecraft.entity.ai.attributes.e var4 = var0.ei(var3.eN("Name"));
         if (var4 != null) {
            a(var4, var3);
         } else {
            czE.warn("Ignoring unknown attribute '" + var3.eN("Name") + "'");
         }
      }
   }

   private static void a(net.minecraft.entity.ai.attributes.e var0, net.minecraft.nbt.n var1) {
      var0.as(var1.eM("Base"));
      if (var1.C("Modifiers", 9)) {
         net.minecraft.nbt.v var2 = var1.D("Modifiers", 10);

         for (int var3 = 0; var3 < var2.afE(); var3++) {
            net.minecraft.entity.ai.attributes.a var4 = m(var2.gi(var3));
            if (var4 != null) {
               net.minecraft.entity.ai.attributes.a var5 = var0.h(var4.Ya());
               if (var5 != null) {
                  var0.d(var5);
               }

               var0.c(var4);
            }
         }
      }
   }

   public static net.minecraft.entity.ai.attributes.a m(net.minecraft.nbt.n var0) {
      UUID var1 = new UUID(var0.eK("UUIDMost"), var0.eK("UUIDLeast"));

      try {
         return new net.minecraft.entity.ai.attributes.a(var1, var0.eN("Name"), var0.eM("Amount"), var0.eJ("Operation"));
      } catch (Exception var3) {
         czE.warn("Unable to create attribute: " + var3.getMessage());
         return null;
      }
   }
}
