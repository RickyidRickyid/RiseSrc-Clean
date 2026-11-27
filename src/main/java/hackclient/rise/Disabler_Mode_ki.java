package hackclient.rise;

public class Disabler_Mode_ki extends aks<DisablerModule> {
   private final BooleanModeValue yK = new BooleanModeValue("Direction", this)
      .add(new SubMode("Up"))
      .add(new SubMode("Down"))
      .add(new SubMode("Horizontal"))
      .cr("Up");
   private final NumberValue yL = new NumberValue("Delay", this, 20, 2, 100, 1);
   private final BooleanValue yM = new BooleanValue("Math Ground", this, false);
   private final BooleanValue yN = new BooleanValue("Ground State", this, false);
   @EventLink
   public final dk<ej> yO = var1x -> {
      if (aHu.bki.aUE % this.yL.xq().intValue() == 0) {
         double var2x;
         double var4;
         double var6;
         label36: {
            label35: {
               var2x = var1x.getPosX();
               var4 = var1x.getPosY();
               var6 = var1x.getPosZ();
               String var8 = this.yK.xq().getName();
               byte var9 = -1;
               label34:
               switch (var8.hashCode()) {
                  case -913872828:
                     if (!var8.equals("Horizontal")) {
                        break label36;
                     }

                     var9 = 2;
                  default:
                     switch (var9) {
                        case 0:
                           break label35;
                        case 1:
                           break label34;
                        case 2:
                           var2x += ahr.l(1024.0, 2048.0);
                           var6 -= ahr.l(1024.0, 2048.0);
                        default:
                           break label36;
                     }
                  case 2747:
                     if (!var8.equals("Up")) {
                        break label36;
                     }

                     boolean var11 = false;
                     break label35;
                  case 2136258:
                     if (!var8.equals("Down")) {
                        break label36;
                     }

                     boolean var10 = true;
               }

               var4 -= ahr.l(1024.0, 2048.0);
               break label36;
            }

            var4 += ahr.l(1024.0, 2048.0);
         }

         if (this.yM.xq()) {
            var4 = ait.roundToGround(var4);
         }

         ahu.m(new net.minecraft.network.play.client.f(var2x, var4, var6, this.yN.xq()));
      }
   };

   public Disabler_Mode_ki(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
