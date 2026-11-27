package net.minecraft.block.properties;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import net.minecraft.util.bg;

public class PropertyEnum<T extends Enum<T> & bg> extends PropertyHelper<T> {
   private final ImmutableSet<T> biD;
   private final Map<String, T> biE = Maps.newHashMap();

   protected PropertyEnum(String var1, Class<T> var2, Collection<T> var3) {
      super(var1, var2);
      this.biD = ImmutableSet.copyOf(var3);

      for (Enum var5 : var3) {
         String var6 = ((bg)var5).getName();
         if (this.biE.containsKey(var6)) {
            throw new IllegalArgumentException("Multiple values have the same name '" + var6 + "'");
         }

         this.biE.put(var6, (T)var5);
      }
   }

   @Override
   public Collection<T> Ax() {
      return this.biD;
   }

   public String a(T var1) {
      return ((bg)var1).getName();
   }

   public static <T extends Enum<T> & bg> PropertyEnum<T> c(String var0, Class<T> var1) {
      return a(var0, var1, Predicates.alwaysTrue());
   }

   public static <T extends Enum<T> & bg> PropertyEnum<T> a(String var0, Class<T> var1, Predicate<T> var2) {
      return a(var0, var1, Collections2.filter(Lists.newArrayList((Enum[])var1.getEnumConstants()), var2));
   }

   public static <T extends Enum<T> & bg> PropertyEnum<T> a(String var0, Class<T> var1, T... var2) {
      return a(var0, var1, Lists.newArrayList(var2));
   }

   public static <T extends Enum<T> & bg> PropertyEnum<T> a(String var0, Class<T> var1, Collection<T> var2) {
      return new PropertyEnum<>(var0, var1, var2);
   }
}
