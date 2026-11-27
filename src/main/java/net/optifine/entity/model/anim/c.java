package net.optifine.entity.model.anim;

import net.minecraft.client.model.ag;
import net.optifine.expr.l;

public class c implements a {
   private final net.optifine.entity.model.h ejG;
   private final net.minecraft.client.model.d ejH;
   private final net.optifine.entity.model.f[] ejI;
   private ag ejJ;
   private ag ejK;
   private final b ejL;

   public c(net.optifine.entity.model.h var1, net.minecraft.client.model.d var2, net.optifine.entity.model.f[] var3) {
      this.ejG = var1;
      this.ejH = var2;
      this.ejI = var3;
      Class var4 = var1.Ob();
      if (net.minecraft.tileentity.d.class.isAssignableFrom(var4)) {
         this.ejL = new k();
      } else {
         this.ejL = new j();
      }
   }

   @Override
   public l id(String var1) {
      e var2 = this.ib(var1);
      return (l)(var2 != null ? var2 : this.ejL.ic(var1));
   }

   @Override
   public ag ia(String var1) {
      if (var1 == null) {
         return null;
      } else if (var1.indexOf(":") >= 0) {
         String[] var7 = net.minecraft.src.a.V(var1, ":");
         ag var8 = this.ia(var7[0]);

         for (int var9 = 1; var9 < var7.length; var9++) {
            String var10 = var7[var9];
            ag var11 = var8.dc(var10);
            if (var11 == null) {
               return null;
            }

            var8 = var11;
         }

         return var8;
      } else if (this.ejJ != null && var1.equals("this")) {
         return this.ejJ;
      } else if (this.ejK != null && var1.equals("part")) {
         return this.ejK;
      } else {
         ag var2 = this.ejG.a(this.ejH, var1);
         if (var2 != null) {
            return var2;
         } else {
            for (int var3 = 0; var3 < this.ejI.length; var3++) {
               net.optifine.entity.model.f var4 = this.ejI[var3];
               ag var5 = var4.aCV();
               if (var1.equals(var5.tH())) {
                  return var5;
               }

               ag var6 = var5.dc(var1);
               if (var6 != null) {
                  return var6;
               }
            }

            return null;
         }
      }
   }

   @Override
   public e ib(String var1) {
      String[] var2 = net.minecraft.src.a.V(var1, ".");
      if (var2.length != 2) {
         return null;
      } else {
         String var3 = var2[0];
         String var4 = var2[1];
         ag var5 = this.ia(var3);
         if (var5 == null) {
            return null;
         } else {
            f var6 = f.ie(var4);
            return var6 == null ? null : new e(var1, var5, var6);
         }
      }
   }

   public void b(ag var1) {
      this.ejK = var1;
   }

   public void c(ag var1) {
      this.ejJ = var1;
   }
}
