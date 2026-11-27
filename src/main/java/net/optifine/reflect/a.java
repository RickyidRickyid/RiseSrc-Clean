package net.optifine.reflect;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;

public class a implements f {
   @Override
   public Field aEj() {
      Class<net.minecraft.client.d> var1 = net.minecraft.client.d.class;
      Field var2 = this.aEk();
      if (var2 == null) {
         net.minecraft.src.a.co("(Reflector) Field not present: " + var1.getName() + ".actionKeyF3 (field renderChunksMany not found)");
         return null;
      } else {
         Field var3 = n.a(net.minecraft.client.d.class, var2, boolean.class, 0);
         if (var3 == null) {
            net.minecraft.src.a.co("(Reflector) Field not present: " + var1.getName() + ".actionKeyF3");
            return null;
         } else {
            return var3;
         }
      }
   }

   private Field aEk() {
      net.minecraft.client.d var1 = net.minecraft.client.d.BL();
      boolean var2 = var1.blp;
      Field[] var3 = net.minecraft.client.d.class.getDeclaredFields();
      var1.blp = true;
      Field[] var4 = n.a(var1, var3, boolean.class, Boolean.TRUE);
      var1.blp = false;
      Field[] var5 = n.a(var1, var3, boolean.class, Boolean.FALSE);
      var1.blp = var2;
      HashSet var6 = new HashSet<>(Arrays.asList(var4));
      HashSet var7 = new HashSet<>(Arrays.asList(var5));
      HashSet var8 = new HashSet(var6);
      var8.retainAll(var7);
      Field[] var9 = var8.toArray(new Field[var8.size()]);
      return var9.length != 1 ? null : var9[0];
   }
}
