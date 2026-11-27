package hackclient.rise;

public final class ToggleCommand extends Command {
   public ToggleCommand() {
      super("command.toggle.description", "toggle", "t");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length != 2) {
         this.error(String.format(".%s <module>", var1[0]));
      } else {
         gj var2 = a.a.g().q(var1[1]);
         if (var2 == null) {
            ChatUtil.b(aho.cf("command.bind.invalidmodule"));
         } else {
            var2.toggle();
            ChatUtil.b(
               aho.cf("command.toggle.toggled"),
               var2.getAliases()[0] + " " + (var2.isEnabled() ? net.minecraft.util.an.dzl + "on" : net.minecraft.util.an.dzn + "off")
            );
         }
      }
   }
}
