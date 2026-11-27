package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class BoundsNumberValue extends Value<Number> {
   private final Number aVb;
   private final Number aVc;
   private final Number aVd;
   private Number aVe;
   private Number aVf;

   public BoundsNumberValue(String var1, gj var2, Number var3, Number var4, Number var5, Number var6, Number var7) {
      super(var1, var2, var3);
      this.aVd = var7;
      this.aVb = var5;
      this.aVc = var6;
      this.aVe = var4;
      this.aVf = var4;
   }

   public BoundsNumberValue(String var1, aks<?> var2, Number var3, Number var4, Number var5, Number var6, Number var7) {
      super(var1, var2, var3);
      this.aVd = var7;
      this.aVb = var5;
      this.aVc = var6;
      this.aVe = var4;
      this.aVf = var4;
   }

   public BoundsNumberValue(String var1, gj var2, Number var3, Number var4, Number var5, Number var6, Number var7, BooleanSupplier var8) {
      super(var1, var2, var3, var8);
      this.aVd = var7;
      this.aVb = var5;
      this.aVc = var6;
      this.aVe = var4;
      this.aVf = var4;
   }

   public BoundsNumberValue(String var1, aks<?> var2, Number var3, Number var4, Number var5, Number var6, Number var7, BooleanSupplier var8) {
      super(var1, var2, var3, var8);
      this.aVd = var7;
      this.aVb = var5;
      this.aVc = var6;
      this.aVe = var4;
      this.aVf = var4;
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public Number xx() {
      long var1 = this.xq().longValue();
      long var3 = this.xC().longValue();
      if (var1 == var3) {
         return var1;
      } else {
         if (var1 > var3) {
            long var5 = var1;
            var1 = var3;
            var3 = var5;
         }

         long var7 = (long)((double)var1 + (double)(var3 - var1) * Math.random() * Math.random());
         return new akw(this, var7);
      }
   }

   public aby xy() {
      return new aby(this);
   }

   @Generated
   public Number xz() {
      return this.aVb;
   }

   @Generated
   public Number xA() {
      return this.aVc;
   }

   @Generated
   public Number xB() {
      return this.aVd;
   }

   @Generated
   public Number xC() {
      return this.aVe;
   }

   @Generated
   public Number xD() {
      return this.aVf;
   }

   @Generated
   public void a(Number var1) {
      this.aVe = var1;
   }

   @Generated
   public void b(Number var1) {
      this.aVf = var1;
   }

   @Override
   public abw xn() {
      return this.xy();
   }
}
