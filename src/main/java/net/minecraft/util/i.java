package net.minecraft.util;

import com.google.common.base.Function;
import java.util.Arrays;
import java.util.List;

class i<T> implements Function<Object[], List<T>> {
   i() {
   }

   public List<T> d(Object[] var1) {
      return Arrays.asList((T[])var1);
   }
}
