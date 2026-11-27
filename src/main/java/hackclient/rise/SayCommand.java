package hackclient.rise;

public final class SayCommand extends Command {
   public SayCommand() {
      super("command.say.description", "say", "chat");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length <= 1) {
         this.error(String.format(".%s <message>", var1[0]));
      } else {
         ChatUtil.i(String.join(" ", var1).substring(3).trim());
         ChatUtil.b("command.say.sent");
      }
   }
}
