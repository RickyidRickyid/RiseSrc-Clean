package hackclient.rise;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.commons.lang3.RandomUtils;

@gm(
   aliases = {"module.other.insults.name"},
   description = "module.other.insults.description",
   category = Category.PLAYER
)
public final class InsultsModule extends gj {
   public final BooleanModeValue Xr = new BooleanModeValue("Mode", this)
      .add(new SubMode("Default"))
      .add(new SubMode("Watchdog"))
      .add(new SubMode("WhatsApp"))
      .add(new SubMode("CSGO"))
      .add(new SubMode("NerdyAss"))
      .cr("Default");
   public final Map<String, List<String>> Xs = new HashMap<>();
   private final StringValue Xt = new StringValue("Prefix", this, "");
   private final NumberValue Xu = new NumberValue("Delay", this, 0, 0, 50, 1);
   private final BooleanValue Xv = new BooleanValue("Randomizer", this, false);
   private final String[] Xw = new String[]{
      "Wow! My combo is Rise'n!",
      "Why would someone as bad as you not use Rise 6.0?",
      "Here's your ticket to spectator from Rise 6.0!",
      "I see you're a pay to lose player, huh?",
      "Do you need some PvP advice? Well Rise 6.0 is all you need.",
      "Hey! Wise up, don't waste another day without Rise.",
      "You didn't even stand a chance against Rise.",
      "We regret to inform you that your free trial of life has unfortunately expired.",
      "RISE against other cheaters by getting Rise!",
      "You can pay for that loss by getting Rise.",
      "Remember to use hand sanitizer to get rid of bacteria like you!",
      "Hey, try not to drown in your own salt.",
      "Having problems with forgetting to left click? Rise 6.0 can fix it!",
      "Come on, is that all you have against Rise 6.0?",
      "Rise up today by getting Rise 6.0!",
      "Get Rise, you need it.",
      "how about you rise up to heaven by ending it",
      "Did you know Watchdog has banned 6346 players in the last 7 days."
   };
   private final String[] Xx = new String[]{"Add me on WhatsApp "};
   private final String Xy = "LOL %s GOT SNIPED BY NERDYASS ON YOUTUBE";
   private final String[] Xz = new String[]{
      "Missed %s due to correction",
      "Missed %s due to spread",
      "Missed %s due to prediction error",
      "Missed %s due to invalid backtrack",
      "Missed %s due to ?",
      "Shot at head, and missed head, but hit anyways because of spread (lol)",
      "Missed %s due to resolver"
   };
   private EntityPlayer XA;
   private int hV;
   @EventLink
   public final dk<ej> XB = var1 -> {
      if (this.XA != null && !aHu.bkd.dGo.contains(this.XA)) {
         if ((double)this.hV >= (double)this.Xu.xq().intValue() + Math.random() * 2.0 && !bb.aW()) {
            String var2;
            label65: {
               label64: {
                  label63: {
                     label62: {
                        var2 = "";
                        String var3 = this.Xr.xq().getName();
                        byte var4 = -1;
                        label61:
                        switch (var3.hashCode()) {
                           case -1085510111:
                              if (!var3.equals("Default")) {
                                 break label65;
                              }

                              boolean var10 = false;
                              break label64;
                           case 2078040:
                              if (!var3.equals("CSGO")) {
                                 break label65;
                              }

                              var4 = 3;
                              break;
                           case 609795629:
                              if (!var3.equals("Watchdog")) {
                                 break label65;
                              }

                              boolean var8 = true;
                              break label63;
                           case 1303557393:
                              if (!var3.equals("NerdyAss")) {
                                 break label65;
                              }

                              var4 = 4;
                           default:
                              switch (var4) {
                                 case 0:
                                    break label64;
                                 case 1:
                                    break label63;
                                 case 2:
                                    break label62;
                                 case 3:
                                    break label61;
                                 case 4:
                                    var2 = "LOL %s GOT SNIPED BY NERDYASS ON YOUTUBE";
                                 default:
                                    break label65;
                              }
                           case 1999394194:
                              if (!var3.equals("WhatsApp")) {
                                 break label65;
                              }

                              var4 = 2;
                              break label62;
                        }

                        var2 = this.Xz[RandomUtils.nextInt(0, this.Xz.length)];
                        break label65;
                     }

                     var2 = this.Xx[RandomUtils.nextInt(0, this.Xx.length)];
                     break label65;
                  }

                  var2 = "[STAFF] [WATCHDOG] %s reeled in.";
                  break label65;
               }

               var2 = this.Xw[RandomUtils.nextInt(0, this.Xw.length)];
            }

            var2 = String.format(var2, aiv.g(this.XA));
            if (!this.Xt.xq().isEmpty()) {
               var2 = this.Xt.xq() + " " + var2;
            }

            String var6 = new Random().ints(97, 123).limit(10L).collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
            if (this.Xv.xq()) {
               aHu.bki.sendChatMessage(var2 + " " + var6);
            } else {
               aHu.bki.sendChatMessage(var2);
            }

            this.XA = null;
         }

         this.hV++;
      }
   };
   @EventLink
   public final dk<Event_er> XC = var1 -> {
      EntityLivingBase var2 = var1.dd();
      if (var2 instanceof EntityPlayer) {
         this.XA = (EntityPlayer)var2;
         this.hV = 0;
      }
   };
   @EventLink
   public final dk<fh> XD = var1 -> {
      this.XA = null;
      this.hV = 0;
   };
}
