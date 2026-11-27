package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class BooleanValue extends Value<Boolean> {
   private final aks<?> aVa;

   public BooleanValue(String var1, gj var2, Boolean var3) {
      super(var1, var2, var3);
      this.aVa = null;
   }

   public BooleanValue(String var1, aks<?> var2, Boolean var3) {
      super(var1, var2, var3);
      this.aVa = null;
   }

   public BooleanValue(String var1, gj var2, Boolean var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
      this.aVa = null;
   }

   public BooleanValue(String var1, aks<?> var2, Boolean var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
      this.aVa = null;
   }

   public BooleanValue(String var1, gj var2, Boolean var3, aks<?> var4) {
      super(var1, var2, var3);
      this.aVa = var4;
      this.xw().getValues().forEach(var1x -> var1x.a(() -> !this.xq()));
   }

   public BooleanValue(String var1, aks<?> var2, Boolean var3, aks<?> var4) {
      super(var1, var2, var3);
      this.aVa = var4;
   }

   public BooleanValue(String var1, gj var2, Boolean var3, BooleanSupplier var4, aks<?> var5) {
      super(var1, var2, var3, var4);
      this.aVa = var5;
   }

   public BooleanValue(String var1, aks<?> var2, Boolean var3, BooleanSupplier var4, aks<?> var5) {
      super(var1, var2, var3, var4);
      this.aVa = var5;
   }

   public void c(Boolean var1) {
      super.n(var1);
      if (this.aVa != null && this.xs() != null && ((gj)this.xs()).isEnabled()) {
         if (this.xq()) {
            this.aVa.a();
         } else {
            this.aVa.unregister();
         }
      }
   }

   @Override
   public List<Value<?>> xl() {
      return this.xw() == null ? null : this.xw().getValues();
   }

   @Override
   public void m(Object var1) {
      if (this.aVa != null && this.xs() != null) {
         this.aVa.onDisable();
         this.aVa.unregister();
      }

      super.m(var1);
      if (this.aVa != null && this.xs() != null && ((gj)this.xs()).isEnabled() && this.xq()) {
         if (this.xq()) {
            this.aVa.a();
            this.aVa.onEnable();
         } else {
            this.aVa.onDisable();
         }
      }
   }

   public abx xv() {
      return new abx(this);
   }

   @Generated
   public aks<?> xw() {
      return this.aVa;
   }

   @Override
   public abw xn() {
      return this.xv();
   }

   @Override
   public void n(Boolean var1) {
      this.c(var1);
   }
}
