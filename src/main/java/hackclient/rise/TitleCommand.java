package hackclient.rise;

public class TitleCommand extends Command {
   public TitleCommand() {
      super("command.title.description", "title");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length != 7) {
         this.error(".title <message> <fadeInTime> <displayTime> <fadeOutTime> <color> <group/user>");
      } else {
         rip.vantage.network.core.a.aLC()
            .aLL()
            .sendMessage(
               new rip.vantage.commons.packet.impl.client.community.h(
                     var1[1], Integer.parseInt(var1[2]), Integer.parseInt(var1[3]), Integer.parseInt(var1[4]), var1[5], var1[6]
                  )
                  .aKl()
            );
      }
   }
}
