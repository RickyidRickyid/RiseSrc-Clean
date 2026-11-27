package hackclient.rise;

import java.awt.Color;
import java.util.List;
import java.util.function.BooleanSupplier;

public class ColorValue extends Value<Color> {
   public ColorValue(String var1, gj var2, Color var3) {
      super(var1, var2, var3);
   }

   public ColorValue(String var1, aks<?> var2, Color var3) {
      super(var1, var2, var3);
   }

   public ColorValue(String var1, gj var2, Color var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
   }

   public ColorValue(String var1, aks<?> var2, Color var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public abz xE() {
      return new abz(this);
   }

   @Override
   public abw xn() {
      return this.xE();
   }
}
