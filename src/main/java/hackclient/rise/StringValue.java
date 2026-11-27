package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;

public class StringValue extends Value<String> {
   public StringValue(String var1, gj var2, String var3) {
      super(var1, var2, var3);
   }

   public StringValue(String var1, aks<?> var2, String var3) {
      super(var1, var2, var3);
   }

   public StringValue(String var1, gj var2, String var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
   }

   public StringValue(String var1, aks<?> var2, String var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public acf xJ() {
      return new acf(this);
   }

   @Override
   public abw xn() {
      return this.xJ();
   }
}
