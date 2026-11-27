package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class ModeValue<T> extends Value<T> {
   private final List<T> aVn = new ArrayList<>();

   public ModeValue(String var1, gj var2) {
      super(var1, var2, null);
   }

   public ModeValue(String var1, aks<?> var2) {
      super(var1, var2, null);
   }

   public ModeValue(String var1, gj var2, BooleanSupplier var3) {
      super(var1, var2, null, var3);
   }

   public ModeValue(String var1, aks<?> var2, BooleanSupplier var3) {
      super(var1, var2, null, var3);
   }

   public ModeValue<T> add(T... var1) {
      if (var1 == null) {
         return this;
      } else {
         this.aVn.addAll(Arrays.asList((T[])var1));
         return this;
      }
   }

   public ModeValue<T> aJ(int var1) {
      this.n(this.aVn.get(var1));
      return this;
   }

   public ModeValue<T> p(T var1) {
      this.n((T)var1);
      return this;
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public acb xG() {
      return new acb(this);
   }

   @Generated
   public List<T> xH() {
      return this.aVn;
   }

   @Override
   public abw xn() {
      return this.xG();
   }
}
