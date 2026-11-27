package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

@gm(
   aliases = {"module.other.autogroomer.name"},
   description = "Helps you groom people.",
   category = Category.PLAYER
)
public final class AutoGroomerModule extends gj {
   private final Random VX = new Random();
   private final char[] VY = new char[]{'⛍', '⛌', '⛗', '⛗', '⛟'};
   private final List<Integer> VZ = new ArrayList<>();
   private final List<String> Wa = Arrays.asList(
      "can I have some tittie pics?",
      "do you wanna be above or below?",
      "I am gonna be pounding you 24/7",
      "I am gonna send you something okay? no sharing :wink:",
      "I am fine below or above",
      "you are gonna be riding this dick all night",
      "oh I am creaming just looking at you",
      "I want to make you cum.",
      "my balls are gonna be dry tonight thanks to you",
      "I am gonna relieve you all night",
      "daddy is ready.",
      "you will be screaming my name tonight",
      "fly up here and you can have as much as you want",
      "lick it off like that, until I ram your mouth.",
      "daddy wants your mouth on all of this tonight",
      "I bet you like daddy pounding you so hard that your knees give out and drag your face forward as I literally pound you flat into the bed.",
      "I'm so hard rn",
      "I'm dripping",
      "Just wait until we get home",
      "I want to taste you",
      "I love how hard you can make me come",
      "Get your ass on that bed.",
      "Daddy's gonna eat that pussy tonight.",
      "Daddy's all bricked up now."
   );
   private final BooleanValue Wb = new BooleanValue("Chat Bypass", this, false);
   private final BooleanValue Wc = new BooleanValue("DM Messages", this, false);
   private final BooleanValue Wd = new BooleanValue("Spam", this, false);
   @EventLink
   private final dk<ej> We = var1 -> {
      if (!this.Wc.xq() && aHu.bki.aUE % 69 == 0) {
         String var9 = this.Wa.get(this.VX.nextInt(this.Wa.size()));
         if (this.Wb.xq()) {
            StringBuilder var10 = new StringBuilder(var9.length() * 2);

            for (int var11 = 0; var11 < var9.length(); var11++) {
               char var12 = var9.charAt(var11);
               char var13 = this.VY[this.VX.nextInt(this.VY.length)];
               var10.append(var12).append(var13);
            }

            var9 = var10.toString();
         }

         aHu.bki.sendChatMessage(var9);
      } else if (!this.Wd.xq() || aHu.bki.aUE % 20 == 0) {
         for (EntityPlayer var3 : aHu.bkd.dGo) {
            if (var3 != aHu.bki
               && !var3.isInvisible()
               && !a.a.x().a((Entity)var3)
               && var3.U((Entity)aHu.bki) < 64.0
               && (!this.VZ.contains(var3.getEntityId()) || this.Wd.xq())) {
               String var4 = this.Wa.get(this.VX.nextInt(this.Wa.size()));
               if (this.Wb.xq()) {
                  StringBuilder var5 = new StringBuilder(var4.length() * 2);

                  for (int var6 = 0; var6 < var4.length(); var6++) {
                     char var7 = var4.charAt(var6);
                     char var8 = this.VY[this.VX.nextInt(this.VY.length)];
                     var5.append(var7).append(var8);
                  }

                  var4 = var5.toString();
               }

               aHu.BG().u(new net.minecraft.network.play.client.b("/msg " + var3.yH() + " " + var4));
               this.VZ.add(var3.getEntityId());
            }
         }
      }
   };
   @EventLink
   private final dk<fh> Wf = var1 -> this.VZ.clear();

   @Override
   public void onDisable() {
      this.VZ.clear();
   }

   @Override
   public void onEnable() {
      this.VZ.clear();
   }
}
