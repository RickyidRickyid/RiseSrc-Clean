package net.optifine.entity.model.anim;

import net.minecraft.client.model.ag;

public enum f {
   ejQ("tx"),
   ejR("ty"),
   ejS("tz"),
   ejT("rx"),
   ejU("ry"),
   ejV("rz"),
   ejW("ox"),
   ejX("oy"),
   ejY("oz"),
   ejZ("sx"),
   eka("sy"),
   ekb("sz");

   private final String ekc;
   public static f[] ekd = values();

   private f(String var3) {
      this.ekc = var3;
   }

   public String getName() {
      return this.ekc;
   }

   public float d(ag var1) {
      switch (this) {
         case ejQ:
            return var1.bFa;
         case ejR:
            return var1.bFb;
         case ejS:
            return var1.bFc;
         case ejT:
            return var1.bFd;
         case ejU:
            return var1.bFe;
         case ejV:
            return var1.bFf;
         case ejW:
            return var1.bFp;
         case ejX:
            return var1.bFq;
         case ejY:
            return var1.bFr;
         case ejZ:
            return var1.bFu;
         case eka:
            return var1.bFv;
         case ekb:
            return var1.bFw;
         default:
            net.minecraft.src.a.warn("GetFloat not supported for: " + this);
            return 0.0F;
      }
   }

   public void a(ag var1, float var2) {
      switch (this) {
         case ejQ:
            var1.bFa = var2;
            return;
         case ejR:
            var1.bFb = var2;
            return;
         case ejS:
            var1.bFc = var2;
            return;
         case ejT:
            var1.bFd = var2;
            return;
         case ejU:
            var1.bFe = var2;
            return;
         case ejV:
            var1.bFf = var2;
            return;
         case ejW:
            var1.bFp = var2;
            return;
         case ejX:
            var1.bFq = var2;
            return;
         case ejY:
            var1.bFr = var2;
            return;
         case ejZ:
            var1.bFu = var2;
            return;
         case eka:
            var1.bFv = var2;
            return;
         case ekb:
            var1.bFw = var2;
            return;
         default:
            net.minecraft.src.a.warn("SetFloat not supported for: " + this);
      }
   }

   public static f ie(String var0) {
      for (int var1 = 0; var1 < ekd.length; var1++) {
         f var2 = ekd[var1];
         if (var2.getName().equals(var0)) {
            return var2;
         }
      }

      return null;
   }
}
