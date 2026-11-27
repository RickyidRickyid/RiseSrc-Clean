package hackclient.rise;

import java.awt.Color;
import lombok.Generated;

@gm(
   aliases = {"module.render.ambience.name"},
   description = "module.render.ambience.description",
   category = Category.RENDER
)
public final class AmbienceModule extends gj {
   private final NumberValue anM = new NumberValue("Time", this, 0, 0, 22999, 1);
   private final NumberValue anN = new NumberValue("Time Speed", this, 0, 0, 20, 1);
   private final BooleanModeValue anO = new wn(this, "Weather", this);
   public final ColorValue anP = new ColorValue(
      "Snow Color", this, Color.WHITE, () -> !this.anO.xq().getName().equals("Heavy Snow") && !this.anO.xq().getName().equals("Light Snow")
   );
   @EventLink
   public final dk<Event_fu> anQ = var1 -> aHu.bkd.o((long)this.anM.xq().intValue() + System.currentTimeMillis() * (long)this.anN.xq().intValue());
   @EventLink
   public final dk<ej> anR = var1 -> {
      if (aHu.bki.aUE % 20 == 0) {
         label50: {
            String var2 = this.anO.xq().getName();
            byte var3 = -1;
            label36:
            switch (var2.hashCode()) {
               case -1031953028:
                  if (!var2.equals("Heavy Snow")) {
                     return;
                  }

                  var3 = 3;
                  break;
               case 2539444:
                  if (!var2.equals("Rain")) {
                     return;
                  }

                  var3 = 4;
               default:
                  switch (var3) {
                     case 0:
                        break label50;
                     case 1:
                     case 2:
                     case 3:
                     case 4:
                        break label36;
                     default:
                        return;
                  }
               case 65193517:
                  if (!var2.equals("Clear")) {
                     return;
                  }

                  boolean var6 = false;
                  break label50;
               case 1476134117:
                  if (!var2.equals("Nether Particles")) {
                     return;
                  }

                  boolean var5 = true;
                  break;
               case 1725741709:
                  if (!var2.equals("Light Snow")) {
                     return;
                  }

                  var3 = 2;
            }

            aHu.bkd.cb(1.0F);
            aHu.bkd.awt().iS(0);
            aHu.bkd.awt().iR(Integer.MAX_VALUE);
            aHu.bkd.awt().iQ(Integer.MAX_VALUE);
            aHu.bkd.awt().cH(true);
            aHu.bkd.awt().cG(false);
            return;
         }

         aHu.bkd.cb(0.0F);
         aHu.bkd.awt().iS(Integer.MAX_VALUE);
         aHu.bkd.awt().iR(0);
         aHu.bkd.awt().iQ(0);
         aHu.bkd.awt().cH(false);
         aHu.bkd.awt().cG(false);
      }
   };
   @EventLink
   public final dk<Event_fi> anS = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.server.d) {
         var1.cF();
      } else if (var1.ds() instanceof net.minecraft.network.play.server.av && !this.anO.xq().getName().equals("Unchanged")) {
         net.minecraft.network.play.server.av var2 = (net.minecraft.network.play.server.av)var1.ds();
         if (var2.getGameState() == 1 || var2.getGameState() == 2) {
            var1.cF();
         }
      }
   };

   @Override
   public void onDisable() {
      aHu.bkd.cb(0.0F);
      aHu.bkd.awt().iS(Integer.MAX_VALUE);
      aHu.bkd.awt().iR(0);
      aHu.bkd.awt().iQ(0);
      aHu.bkd.awt().cH(false);
      aHu.bkd.awt().cG(false);
   }

   public float a(net.minecraft.util.b var1, net.minecraft.world.biome.j var2) {
      if (this.isEnabled()) {
         String var3 = this.anO.xq().getName();
         byte var4 = -1;
         switch (var3.hashCode()) {
            case -1031953028:
               if (var3.equals("Heavy Snow")) {
                  var4 = 2;
                  return 0.1F;
               }
               break;
            case 2539444:
               if (!var3.equals("Rain")) {
                  break;
               }

               var4 = 3;
            default:
               switch (var4) {
                  case 0:
                  case 1:
                  case 2:
                     return 0.1F;
                  case 3:
                     return 0.2F;
                  default:
                     return var2.bi(var1);
               }
            case 1476134117:
               if (var3.equals("Nether Particles")) {
                  boolean var6 = false;
                  return 0.1F;
               }
               break;
            case 1725741709:
               if (var3.equals("Light Snow")) {
                  boolean var5 = true;
                  return 0.1F;
               }
         }
      }

      return var2.bi(var1);
   }

   public boolean lq() {
      String var1 = this.anO.xq().getName();
      return this.isEnabled() && var1.equals("Light Snow") || var1.equals("Heavy Snow") || var1.equals("Nether Particles");
   }

   @Generated
   public NumberValue lr() {
      return this.anM;
   }

   @Generated
   public NumberValue km() {
      return this.anN;
   }

   @Generated
   public BooleanModeValue ls() {
      return this.anO;
   }

   @Generated
   public ColorValue lt() {
      return this.anP;
   }

   @Generated
   public dk<Event_fu> lu() {
      return this.anQ;
   }

   @Generated
   public dk<ej> lv() {
      return this.anR;
   }

   @Generated
   public dk<Event_fi> lw() {
      return this.anS;
   }
}
