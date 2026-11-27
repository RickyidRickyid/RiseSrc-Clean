package hackclient.rise;

public final class NameCommand extends Command {
   public NameCommand() {
      super("command.name.description", "name", "ign", "username", "nick", "nickname");
   }

   @Override
   public void execute(String[] var1) {
      String var2 = aiv.R();
      net.minecraft.client.gui.bp.setClipboardString(var2);
      ChatUtil.b("command.name.copied", var2);
   }
}
