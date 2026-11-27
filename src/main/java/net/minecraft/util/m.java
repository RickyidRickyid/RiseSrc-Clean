package net.minecraft.util;

import java.util.List;
import net.minecraft.entity.Entity;

public class m {
   public static ba a(net.minecraft.command.aw var0, ba var1, Entity var2) {
      Object var3 = null;
      if (var1 instanceof n var4) {
         String var5 = var4.getName();
         if (net.minecraft.command.az.dX(var5)) {
            List var6 = net.minecraft.command.az.c(var0, var5, Entity.class);
            if (var6.size() != 1) {
               throw new net.minecraft.command.as();
            }

            var5 = ((Entity)var6.get(0)).yH();
         }

         var3 = var2 != null && var5.equals("*") ? new n(var2.yH(), var4.arU()) : new n(var5, var4.arU());
         ((n)var3).cs(var4.arV());
      } else if (var1 instanceof o) {
         String var8 = ((o)var1).arY();
         var3 = net.minecraft.command.az.k(var0, var8);
         if (var3 == null) {
            var3 = new s("");
         }
      } else if (var1 instanceof s) {
         var3 = new s(((s)var1).asd());
      } else {
         if (!(var1 instanceof t)) {
            return var1;
         }

         Object[] var9 = ((t)var1).asg();

         for (int var11 = 0; var11 < var9.length; var11++) {
            Object var13 = var9[var11];
            if (var13 instanceof ba) {
               var9[var11] = a(var0, (ba)var13, var2);
            }
         }

         var3 = new t(((t)var1).Ty(), var9);
      }

      v var10 = var1.asb();
      if (var10 != null) {
         ((ba)var3).a(var10.ass());
      }

      for (ba var14 : var1.asa()) {
         ((ba)var3).n(a(var0, var14, var2));
      }

      return (ba)var3;
   }
}
