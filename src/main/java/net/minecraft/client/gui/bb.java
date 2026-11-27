package net.minecraft.client.gui;

import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;

public class bb extends bf {
   private final Predicate<String> btZ;

   public bb(int var1, String var2, boolean var3, Predicate<String> var4) {
      super(var1, var2, var3);
      this.btZ = (Predicate<String>)Objects.firstNonNull(var4, Predicates.alwaysTrue());
   }

   public Predicate<String> FZ() {
      return this.btZ;
   }
}
