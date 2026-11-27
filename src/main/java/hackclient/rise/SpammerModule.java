package hackclient.rise;

@gm(
   aliases = {"module.other.spammer.name"},
   description = "module.other.spammer.description",
   category = Category.PLAYER
)
public final class SpammerModule extends gj {
   private final StringValue Ys = new StringValue("Message", this, "Buy Rise at riseclient.com!");
   private final NumberValue Yt = new NumberValue("Delay", this, 3000, 0, 20000, 1);
   private final rip.vantage.commons.util.time.a Yu = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<ej> Yv = var1 -> {
      if (ahm.cj("loyisa.cn") && this.Ys.xq().startsWith("/")) {
         ChatUtil.b("Upon a request from Loyisa we have blacklisted Loyisa's Test Server from Spammer.");
         this.toggle();
      } else {
         if (this.Yu.T(this.Yt.xq().longValue())) {
            if (this.Ys.xq().startsWith("#")) {
               ChatUtil.b("Spammer message cannot contain #. You're not spamming IRC Skid.");
               return;
            }

            aHu.bki.sendChatMessage(this.Ys.xq());
            this.Yu.aX();
         }
      }
   };
}
