package net.optifine.reflect;

import java.lang.reflect.Field;

public class j {
   private f ewq = null;
   private boolean ewn = false;
   private Field ewr = null;

   public j(h var1, String var2) {
      this(new c(var1, var2));
   }

   public j(h var1, String var2, boolean var3) {
      this(new c(var1, var2), var3);
   }

   public j(h var1, Class var2) {
      this(var1, var2, 0);
   }

   public j(h var1, Class var2, int var3) {
      this(new d(var1, var2, var3));
   }

   public j(Field var1) {
      this(new b(var1));
   }

   public j(f var1) {
      this(var1, false);
   }

   public j(f var1, boolean var2) {
      this.ewq = var1;
      if (!var2) {
         this.aEq();
      }
   }

   public Field aEq() {
      if (this.ewn) {
         return this.ewr;
      } else {
         this.ewn = true;
         this.ewr = this.ewq.aEj();
         if (this.ewr != null) {
            this.ewr.setAccessible(true);
         }

         return this.ewr;
      }
   }

   public Object xq() {
      return g.a(null, this);
   }

   public void n(Object var1) {
      g.a(null, this, var1);
   }

   public void c(Object var1, Object var2) {
      g.a(var1, this, var2);
   }

   public boolean aEm() {
      return this.aEq() != null;
   }
}
