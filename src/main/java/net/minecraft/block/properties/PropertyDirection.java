package net.minecraft.block.properties;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import net.minecraft.util.ao;

public class PropertyDirection extends PropertyEnum<ao> {
   protected PropertyDirection(String var1, Collection<ao> var2) {
      super(var1, ao.class, var2);
   }

   public static PropertyDirection cw(String var0) {
      return a(var0, Predicates.alwaysTrue());
   }

   public static PropertyDirection a(String var0, Predicate<ao> var1) {
      return a(var0, Collections2.filter(Lists.newArrayList(ao.values()), var1));
   }

   public static PropertyDirection a(String var0, Collection<ao> var1) {
      return new PropertyDirection(var0, var1);
   }
}
