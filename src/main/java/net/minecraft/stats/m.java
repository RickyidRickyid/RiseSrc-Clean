package net.minecraft.stats;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.bc;
import net.minecraft.util.cx;

public class m {
   protected final Map<f, cx> dsQ = Maps.newConcurrentMap();

   public boolean d(a var1) {
      return this.c(var1) > 0;
   }

   public boolean e(a var1) {
      return var1.drK == null || this.d(var1.drK);
   }

   public int f(a var1) {
      if (this.d(var1)) {
         return 0;
      } else {
         int var2 = 0;

         for (a var3 = var1.drK; var3 != null && !this.d(var3); var2++) {
            var3 = var3.drK;
         }

         return var2;
      }
   }

   public void a(EntityPlayer var1, f var2, int var3) {
      if (!var2.aqa() || this.e((a)var2)) {
         this.b(var1, var2, this.c(var2) + var3);
      }
   }

   public void b(EntityPlayer var1, f var2, int var3) {
      cx var4 = this.dsQ.get(var2);
      if (var4 == null) {
         var4 = new cx();
         this.dsQ.put(var2, var4);
      }

      var4.hV(var3);
   }

   public int c(f var1) {
      cx var2 = this.dsQ.get(var1);
      return var2 == null ? 0 : var2.auz();
   }

   public <T extends bc> T d(f var1) {
      cx var2 = this.dsQ.get(var1);
      return var2 != null ? var2.auA() : null;
   }

   public <T extends bc> T a(f var1, T var2) {
      cx var3 = this.dsQ.get(var1);
      if (var3 == null) {
         var3 = new cx();
         this.dsQ.put(var1, var3);
      }

      var3.a(var2);
      return (T)var2;
   }
}
