package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public abstract class aks<T> implements aeh, ahk, ahl {
   private final String aUQ;
   private final T aUR;
   private final List<Value<?>> aUS = new ArrayList<>();

   public void a() {
      a.a.e().b(this);
      this.onEnable();
   }

   public void unregister() {
      a.a.e().c(this);
      this.onDisable();
   }

   @Override
   public void toggle() {
   }

   @Override
   public void onEnable() {
   }

   @Override
   public void onDisable() {
   }

   @Generated
   public String getName() {
      return this.aUQ;
   }

   @Generated
   public T xk() {
      return this.aUR;
   }

   @Generated
   public List<Value<?>> getValues() {
      return this.aUS;
   }

   @Generated
   public aks(String var1, T var2) {
      this.aUQ = var1;
      this.aUR = (T)var2;
   }
}
