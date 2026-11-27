package net.optifine.entity.model;

public abstract class ap extends h {
   public ap(Class var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.ae var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bCE
            : (
               var2.equals("body")
                  ? var3.bCF
                  : (
                     var2.equals("leg1")
                        ? var3.bCN
                        : (var2.equals("leg2") ? var3.bCO : (var2.equals("leg3") ? var3.bCP : (var2.equals("leg4") ? var3.bCQ : null)))
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4"};
   }
}
