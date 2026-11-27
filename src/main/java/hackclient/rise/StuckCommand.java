package hackclient.rise;

public final class StuckCommand extends Command {
   public StuckCommand() {
      super("command.stuck.description", "stuck");
   }

   @Override
   public void execute(String[] var1) {
      ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, -1.0, aHu.bki.gY, false));
      ChatUtil.b("command.stuck.sent");
   }
}
