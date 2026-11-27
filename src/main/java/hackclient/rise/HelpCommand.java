package hackclient.rise;

import java.util.Arrays;
import org.apache.commons.lang3.StringUtils;

public final class HelpCommand extends Command {
   public HelpCommand() {
      super("command.help.description", "help", "?");
   }

   @Override
   public void execute(String[] var1) {
      a.a
         .i()
         .aQ()
         .forEach(
            var0 -> ChatUtil.b(
                  StringUtils.capitalize(var0.getExpressions()[0])
                     + " "
                     + Arrays.toString((Object[])var0.getExpressions())
                     + " §8» §7"
                     + aho.cf(var0.getDescription())
               )
         );
   }
}
