package hackclient.rise;

import net.minecraft.entity.EntityLivingBase;

public final class WTap_SilentMode extends aks<WTapModule_2> {
   private EntityLivingBase jF;
   @EventLink
   public final dk<ej> CA = var1x -> {
      if (this.jF != null && this.jF.cxN == 9) {
         var1x.setSprinting(false);
      }
   };
   @EventLink
   public final dk<Event_er> CB = var1x -> this.jF = var1x.dd();

   public WTap_SilentMode(String var1, WTapModule_2 var2) {
      super(var1, var2);
   }
}
