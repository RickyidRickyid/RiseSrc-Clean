package net.minecraft.block.properties;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;

public class PropertyBool extends PropertyHelper<Boolean> {
   private final ImmutableSet<Boolean> biC = ImmutableSet.of(true, false);

   protected PropertyBool(String var1) {
      super(var1, Boolean.class);
   }

   @Override
   public Collection<Boolean> Ax() {
      return this.biC;
   }

   public static PropertyBool cv(String var0) {
      return new PropertyBool(var0);
   }

   public String d(Boolean var1) {
      return var1.toString();
   }
}
