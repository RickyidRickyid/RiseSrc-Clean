package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class CurveValue extends Value<Supplier<Double>> {
   public CurveValue(String var1, gj var2) {
      super(var1, var2, null);
   }

   public CurveValue(String var1, aks<?> var2) {
      super(var1, var2, null);
   }

   public CurveValue(String var1, gj var2, BooleanSupplier var3) {
      super(var1, var2, null, var3);
   }

   public CurveValue(String var1, aks<?> var2, BooleanSupplier var3) {
      super(var1, var2, null, var3);
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public aca xF() {
      return new aca(this);
   }

   @Override
   public abw xn() {
      return this.xF();
   }
}
