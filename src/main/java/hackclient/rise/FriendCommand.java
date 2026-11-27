package hackclient.rise;

import net.minecraft.entity.player.EntityPlayer;

public final class FriendCommand extends Command {
   public FriendCommand() {
      super("command.friend.description", "friend", "setfriend", "f");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length != 3) {
         this.error(".f <add/remove> <player>");
      } else {
         String var2 = var1[1].toLowerCase();
         String var3 = var1[2];
         boolean var4 = false;

         label35:
         for (EntityPlayer var6 : aHu.bkd.dGo) {
            if (var6.yH().equalsIgnoreCase(var3)) {
               byte var8 = -1;
               label30:
               switch (var2.hashCode()) {
                  case -934610812:
                     if (!var2.equals("remove")) {
                        break label35;
                     }

                     var8 = 1;
                  default:
                     switch (var8) {
                        case 0:
                           break label30;
                        case 1:
                           bx.k(var6.yH());
                           ChatUtil.b(String.format("Removed %s from friends list", var3));
                           var4 = true;
                        default:
                           break label35;
                     }
                  case 96417:
                     if (!var2.equals("add")) {
                        break label35;
                     }

                     boolean var9 = false;
               }

               bx.j(var6.yH());
               ChatUtil.b(String.format("Added %s to friends list", var3));
               var4 = true;
               break;
            }
         }

         if (!var4) {
            ChatUtil.b("That user could not be found.");
         }
      }
   }
}
