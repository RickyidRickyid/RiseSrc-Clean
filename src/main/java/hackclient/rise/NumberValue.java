package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class NumberValue extends Value<Number> {
   private final Number aVp;
   private final Number aVq;
   private final Number aVr;

   public NumberValue(String var1, gj var2, Number var3, Number var4, Number var5, Number var6) {
      super(var1, var2, var3);
      this.aVr = var6;
      this.aVp = var4;
      this.aVq = var5;
   }

   public NumberValue(String var1, aks<?> var2, Number var3, Number var4, Number var5, Number var6) {
      super(var1, var2, var3);
      this.aVr = var6;
      this.aVp = var4;
      this.aVq = var5;
   }

   public NumberValue(String var1, gj var2, Number var3, Number var4, Number var5, Number var6, BooleanSupplier var7) {
      super(var1, var2, var3, var7);
      this.aVr = var6;
      this.aVp = var4;
      this.aVq = var5;
   }

   public NumberValue(String var1, aks<?> var2, Number var3, Number var4, Number var5, Number var6, BooleanSupplier var7) {
      super(var1, var2, var3, var7);
      this.aVr = var6;
      this.aVp = var4;
      this.aVq = var5;
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public acd xI() {
      return new acd(this);
   }

   @Generated
   public Number xz() {
      return this.aVp;
   }

   @Generated
   public Number xA() {
      return this.aVq;
   }

   @Generated
   public Number xB() {
      return this.aVr;
   }

   @Override
   public abw xn() {
      return this.xI();
   }
}
