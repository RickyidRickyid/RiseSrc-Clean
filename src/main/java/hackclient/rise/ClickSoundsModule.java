package hackclient.rise;

import org.apache.commons.lang3.RandomUtils;

@gm(
   aliases = {"module.other.clicksounds.name"},
   description = "module.other.clicksounds.description",
   category = Category.RENDER
)
public final class ClickSoundsModule extends gj {
   private final BooleanModeValue WE = new BooleanModeValue("Sound", this)
      .add(new SubMode("Standard"))
      .add(new SubMode("Double"))
      .add(new SubMode("Alan"))
      .cr("Standard");
   private final NumberValue WF = new NumberValue("Volume", this, 0.5, 0.1, 2, 0.1);
   private final NumberValue WG = new NumberValue("Variation", this, 5, 0, 100, 1);
   @EventLink
   public final dk<Event_dr> WH = var1 -> {
      String var2;
      label22: {
         var2 = "rise.click.standard";
         String var3 = this.WE.xq().getName();
         byte var4 = -1;
         label21:
         switch (var3.hashCode()) {
            case 2043320:
               if (!var3.equals("Alan")) {
                  break label22;
               }

               var4 = 1;
            default:
               switch (var4) {
                  case 0:
                     break label21;
                  case 1:
                     var2 = "rise.click.alan";
                  default:
                     break label22;
               }
            case 2052876273:
               if (!var3.equals("Double")) {
                  break label22;
               }

               boolean var5 = false;
         }

         var2 = "rise.click.double";
      }

      akg.a(var2, this.WF.xq().floatValue(), RandomUtils.nextFloat(1.0F, 1.0F + this.WG.xq().floatValue() / 100.0F));
   };
}
