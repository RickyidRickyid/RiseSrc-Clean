package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class BooleanModeValue extends ModeValue<aks<?>> {
   private final List<aks<?>> aVo = new ArrayList<>();

   public BooleanModeValue(String var1, gj var2) {
      super(var1, var2);
   }

   public BooleanModeValue(String var1, aks<?> var2) {
      super(var1, var2);
   }

   public BooleanModeValue(String var1, gj var2, BooleanSupplier var3) {
      super(var1, var2, var3);
   }

   public BooleanModeValue(String var1, aks<?> var2, BooleanSupplier var3) {
      super(var1, var2, var3);
   }

   public void c(aks<?> var1) {
      if (this.xs() == null || this.xs() instanceof gj && !((gj)this.xs()).isEnabled()) {
         this.n(var1);
      } else {
         this.xq().unregister();
         this.n(var1);
         this.xq().a();
      }
   }

   public BooleanModeValue add(aks<?>... var1) {
      if (var1 == null) {
         return this;
      } else {
         this.aVo.addAll(Arrays.asList(var1));
         return this;
      }
   }

   public BooleanModeValue cr(String var1) {
      this.n(this.aVo.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(this.aVo.get(0)));
      this.o(this.xq());
      this.aVo.forEach(var1x -> var1x.getValues().forEach(var2 -> var2.b(() -> var1x != this.xq())));
      return this;
   }

   public void cs(String var1) {
      this.n(this.aVo.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(this.aVo.get(0)));
   }

   @Override
   public List<Value<?>> xl() {
      ArrayList var1 = new ArrayList();

      for (aks var3 : this.xH()) {
         var1.addAll(var3.getValues());
      }

      return var1;
   }

   @Generated
   @Override
   public List<aks<?>> xH() {
      return this.aVo;
   }
}
