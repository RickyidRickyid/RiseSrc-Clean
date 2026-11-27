package hackclient.rise;

public final class PanicCommand extends Command {
   public PanicCommand() {
      super("command.panic.description", "panic", "p", "myau");
   }

   @Override
   public void execute(String[] var1) {
      a.a.g().eh().stream().filter(var0 -> !var0.getModuleInfo().autoEnabled()).forEach(var0 -> var0.setEnabled(false));
   }
}
