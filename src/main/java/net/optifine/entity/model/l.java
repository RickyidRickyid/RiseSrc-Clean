package net.optifine.entity.model;

public abstract class l extends h {
   public l(Class var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.f var3)) {
         return null;
      } else {
         return var2.equals("head")
            ? var3.bBY
            : (
               var2.equals("headwear")
                  ? var3.bBZ
                  : (
                     var2.equals("body")
                        ? var3.bCa
                        : (
                           var2.equals("left_arm")
                              ? var3.bCc
                              : (var2.equals("right_arm") ? var3.bCb : (var2.equals("left_leg") ? var3.bCe : (var2.equals("right_leg") ? var3.bCd : null)))
                        )
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"head", "headwear", "body", "left_arm", "right_arm", "left_leg", "right_leg"};
   }
}
