package net.minecraft.client.renderer.chunk;

import java.util.Set;
import net.minecraft.util.ao;

public class SetVisibility {
   private static final int bXm = ao.values().length;
   private long bXn;

   public void a(Set<ao> var1) {
      for (ao var3 : var1) {
         for (ao var5 : var1) {
            this.a(var3, var5, true);
         }
      }
   }

   public void a(ao var1, ao var2, boolean var3) {
      this.j(var1.ordinal() + var2.ordinal() * bXm, var3);
      this.j(var2.ordinal() + var1.ordinal() * bXm, var3);
   }

   public void ar(boolean var1) {
      if (var1) {
         this.bXn = -1L;
      } else {
         this.bXn = 0L;
      }
   }

   public boolean b(ao var1, ao var2) {
      return this.dv(var1.ordinal() + var2.ordinal() * bXm);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(' ');

      for (ao var5 : ao.values()) {
         var1.append(' ').append(var5.toString().toUpperCase().charAt(0));
      }

      var1.append('\n');

      for (ao var14 : ao.values()) {
         var1.append(var14.toString().toUpperCase().charAt(0));

         for (ao var9 : ao.values()) {
            if (var14 == var9) {
               var1.append("  ");
            } else {
               boolean var10 = this.b(var14, var9);
               var1.append(' ').append((char)(var10 ? 'Y' : 'n'));
            }
         }

         var1.append('\n');
      }

      return var1.toString();
   }

   private boolean dv(int var1) {
      return (this.bXn & (long)(1 << var1)) != 0L;
   }

   private void j(int var1, boolean var2) {
      if (var2) {
         this.dw(var1);
      } else {
         this.dx(var1);
      }
   }

   private void dw(int var1) {
      this.bXn |= (long)(1 << var1);
   }

   private void dx(int var1) {
      this.bXn &= (long)(~(1 << var1));
   }
}
