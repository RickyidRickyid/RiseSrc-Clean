package hackclient.rise;

public final class InsultsCommand extends Command {
   public InsultsCommand() {
      super("command.insults.description", "insults", "killinsults", "insult");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length >= 3) {
         String var2 = var1[1].toLowerCase();
         String var3 = var1[2];
         if (var2.equals("create")) {
            this.sx().r().bO(var3);
            ChatUtil.b("command.insults.created", var3);
         } else if (var2.equals("delete")) {
            this.sx().r().bM(var3);
            ChatUtil.b("command.insults.removed", var3);
         }
      } else {
         ChatUtil.b("command.insults.help1");
         ChatUtil.b("command.insults.help2");
      }
   }
}
