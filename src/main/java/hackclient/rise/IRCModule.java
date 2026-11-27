package hackclient.rise;

import org.apache.commons.lang3.StringUtils;

@gm(
   aliases = {"module.other.irc.name"},
   description = "module.other.irc.description",
   category = Category.RENDER,
   autoEnabled = true
)
public final class IRCModule extends gj {
   private static final String Xn = "[Rise] ";
   private static final String[] Xo = new String[]{".png", ".jpg", ".jpeg", ".gif", ".webp", ".bmp"};
   @EventLink
   public final dk<Event_dq> Xp = var0 -> {
      String var1 = var0.getMessage();
      if (var1.startsWith("#") && var1.length() > 1) {
         var0.cF();
         var1 = StringUtils.normalizeSpace(var1.substring(1));
         rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.b(var1).aKl());
      }
   };
   @EventLink
   public final dk<es> Xq = var1 -> {
      if (var1.de() instanceof rip.vantage.commons.packet.impl.server.community.b) {
         rip.vantage.commons.packet.impl.server.community.b var2 = (rip.vantage.commons.packet.impl.server.community.b)var1.de();
         rip.vantage.commons.util.vantage.a var10000 = rip.vantage.commons.util.vantage.a.values()[var2.aKw()];
         String var4 = var2.getMessage();
         String var5 = "§" + var2.getAuthor();
         String var6 = net.minecraft.util.an.dzi + var4;
         if (this.B(var4)) {
            ChatUtil.d(
               ChatUtil.getPrefix()
                  + net.minecraft.util.an.dzn
                  + "Discord attachment URL arrived truncated before the client. The bridge/backend must send the full link."
            );
         }

         String var7 = Math.random() > 0.9 ? net.minecraft.util.an.dzi + " Start your msg with # to chat" : "";
         ChatUtil.d("[Rise] " + var5 + net.minecraft.util.an.dzi + ": " + var6 + var7);
      }
   };

   private boolean B(String var1) {
      if (var1 == null) {
         return false;
      } else {
         String var2 = var1.toLowerCase();
         if (!var2.contains("discordapp.com/attachments/") && !var2.contains("discord.com/attachments/")) {
            return false;
         } else {
            for (String var6 : Xo) {
               if (var2.contains(var6)) {
                  return false;
               }
            }

            return true;
         }
      }
   }
}
