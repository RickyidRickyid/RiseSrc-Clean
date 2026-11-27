package net.minecraft.util;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;

public enum ap implements Predicate<ao>, bg {
   dzX("x", ar.dAj),
   dzY("y", ar.dAk),
   dzZ("z", ar.dAj);

   private static final Map<String, ap> dAa = Maps.newHashMap();
   private final String dAb;
   private final ar dAc;

   private ap(String var3, ar var4) {
      this.dAb = var3;
      this.dAc = var4;
   }

   public static ap gj(String var0) {
      return var0 == null ? null : dAa.get(var0.toLowerCase());
   }

   public String atw() {
      return this.dAb;
   }

   public boolean atA() {
      return this.dAc == ar.dAk;
   }

   public boolean atB() {
      return this.dAc == ar.dAj;
   }

   @Override
   public String toString() {
      return this.dAb;
   }

   public boolean b(ao var1) {
      return var1 != null && var1.atx() == this;
   }

   public ar atC() {
      return this.dAc;
   }

   @Override
   public String getName() {
      return this.dAb;
   }

   static {
      for (ap var3 : values()) {
         dAa.put(var3.atw().toLowerCase(), var3);
      }
   }
}
