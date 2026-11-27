package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import lombok.Generated;

public abstract class Value<T> {
   private final String aUT;
   public BooleanSupplier aUU;
   public BooleanSupplier aUV;
   private T aUW;
   private boolean visible;
   private ahl aUXX;
   private Consumer<T> aUY;
   private T aUZ;

   public Value(String var1, gj var2, T var3) {
      this.aUT = var1;
      this.aUU = null;
      this.aUXX = var2;
      this.aUZ = (T)var3;
      this.n((T)var3);
      var2.getValues().add(this);
   }

   public Value(String var1, aks<?> var2, T var3) {
      this.aUT = var1;
      this.aUU = null;
      this.aUZ = (T)var3;
      this.aUXX = var2;
      this.n((T)var3);
      var2.getValues().add(this);
   }

   public Value(String var1, gj var2, T var3, BooleanSupplier var4) {
      this.aUT = var1;
      this.aUU = var4;
      this.aUXX = var2;
      this.aUZ = (T)var3;
      this.n((T)var3);
      var2.getValues().add(this);
   }

   public Value(String var1, aks<?> var2, T var3, BooleanSupplier var4) {
      this.aUT = var1;
      this.aUU = var4;
      this.aUZ = (T)var3;
      this.n((T)var3);
      var2.getValues().add(this);
   }

   public void m(Object var1) {
      if (this.aUY != null) {
         this.aUY.accept((T)var1);
      }

      this.aUW = (T)var1;
   }

   public void n(T var1) {
      if (this.aUY != null) {
         this.aUY.accept((T)var1);
      }

      this.aUW = (T)var1;
   }

   public abstract List<Value<?>> xl();

   public void o(T var1) {
      this.aUZ = (T)var1;
   }

   public abw xn() {
      return null;
   }

   @Override
   public String toString() {
      return this.getName();
   }

   @Generated
   public String getName() {
      return this.aUT;
   }

   @Generated
   public BooleanSupplier xo() {
      return this.aUU;
   }

   @Generated
   public BooleanSupplier xp() {
      return this.aUV;
   }

   @Generated
   public T xq() {
      return this.aUW;
   }

   @Generated
   public boolean xr() {
      return this.visible;
   }

   @Generated
   public ahl xs() {
      return this.aUXX;
   }

   @Generated
   public Consumer<T> xt() {
      return this.aUY;
   }

   @Generated
   public T xu() {
      return this.aUZ;
   }

   @Generated
   public void a(BooleanSupplier var1) {
      this.aUU = var1;
   }

   @Generated
   public void b(BooleanSupplier var1) {
      this.aUV = var1;
   }

   @Generated
   public void N(boolean var1) {
      this.visible = var1;
   }

   @Generated
   public void a(ahl var1) {
      this.aUXX = var1;
   }

   @Generated
   public void c(Consumer<T> var1) {
      this.aUY = var1;
   }
}
