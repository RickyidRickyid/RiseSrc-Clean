package net.optifine.shaders.uniform;

public enum r {
   eNZ,
   eOa,
   eOb,
   eOc,
   eOd,
   eOe;

   public n ka(String var1) {
      switch (this) {
         case eNZ:
            return new h(var1);
         case eOa:
            return new h(var1);
         case eOb:
            return new g(var1);
         case eOc:
            return new i(var1);
         case eOd:
            return new k(var1);
         case eOe:
            return new l(var1);
         default:
            throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   public void a(net.optifine.expr.l var1, n var2) {
      switch (this) {
         case eNZ:
            this.a((net.optifine.expr.m)var1, (h)var2);
            return;
         case eOa:
            this.a((net.optifine.expr.o)var1, (h)var2);
            return;
         case eOb:
            this.a((net.optifine.expr.o)var1, (g)var2);
            return;
         case eOc:
            this.a((net.optifine.expr.p)var1, (i)var2);
            return;
         case eOd:
            this.a((net.optifine.expr.p)var1, (k)var2);
            return;
         case eOe:
            this.a((net.optifine.expr.p)var1, (l)var2);
            return;
         default:
            throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   private void a(net.optifine.expr.m var1, h var2) {
      boolean var3 = var1.aDf();
      int var4 = var3 ? 1 : 0;
      var2.km(var4);
   }

   private void a(net.optifine.expr.o var1, h var2) {
      int var3 = (int)var1.aDd();
      var2.km(var3);
   }

   private void a(net.optifine.expr.o var1, g var2) {
      float var3 = var1.aDd();
      var2.cf(var3);
   }

   private void a(net.optifine.expr.p var1, i var2) {
      float[] var3 = var1.aDi();
      if (var3.length != 2) {
         throw new RuntimeException("Value length is not 2, length: " + var3.length);
      } else {
         var2.E(var3[0], var3[1]);
      }
   }

   private void a(net.optifine.expr.p var1, k var2) {
      float[] var3 = var1.aDi();
      if (var3.length != 3) {
         throw new RuntimeException("Value length is not 3, length: " + var3.length);
      } else {
         var2.O(var3[0], var3[1], var3[2]);
      }
   }

   private void a(net.optifine.expr.p var1, l var2) {
      float[] var3 = var1.aDi();
      if (var3.length != 4) {
         throw new RuntimeException("Value length is not 4, length: " + var3.length);
      } else {
         var2.p(var3[0], var3[1], var3[2], var3[3]);
      }
   }

   public boolean a(net.optifine.expr.f var1) {
      switch (this) {
         case eNZ:
            return var1 == net.optifine.expr.f.elg;
         case eOa:
            return var1 == net.optifine.expr.f.ele;
         case eOb:
            return var1 == net.optifine.expr.f.ele;
         case eOc:
         case eOd:
         case eOe:
            return var1 == net.optifine.expr.f.elf;
         default:
            throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   public static r kb(String var0) {
      r[] var1 = values();

      for (int var2 = 0; var2 < var1.length; var2++) {
         r var3 = var1[var2];
         if (var3.name().toLowerCase().equals(var0)) {
            return var3;
         }
      }

      return null;
   }
}
