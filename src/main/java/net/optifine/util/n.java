package net.optifine.util;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.server.integrated.IntegratedServer;

public class n {
   public static net.minecraft.world.ai amW() {
      net.minecraft.client.d var0 = net.minecraft.src.a.BL();
      net.minecraft.client.multiplayer.j var1 = var0.bkd;
      if (var1 == null) {
         return null;
      } else if (!var0.BR()) {
         return null;
      } else {
         IntegratedServer var2 = var0.BS();
         if (var2 == null) {
            return null;
         } else {
            net.minecraft.world.ac var3 = var1.dGB;
            if (var3 == null) {
               return null;
            } else {
               int var4 = var3.getDimensionId();

               try {
                  return var2.ha(var4);
               } catch (NullPointerException var6) {
                  return null;
               }
            }
         }
      }
   }

   public static Entity o(UUID var0) {
      net.minecraft.world.ai var1 = amW();
      return var1 == null ? null : var1.j(var0);
   }

   public static net.minecraft.tileentity.d K(net.minecraft.util.b var0) {
      net.minecraft.world.ai var1 = amW();
      if (var1 == null) {
         return null;
      } else {
         net.minecraft.world.chunk.a var2 = var1.awr().J(var0.xf() >> 4, var0.xj() >> 4);
         return var2 == null ? null : var2.a(var0, net.minecraft.world.chunk.e.dMx);
      }
   }
}
