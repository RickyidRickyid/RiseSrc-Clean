package hackclient.rise;

public class ay extends am {
   private int cC;
   @EventLink
   public final dk<fh> cD = var1 -> this.cC++;
   @EventLink
   public final dk<ChatInputEvent> cE = var1 -> this.cC = 0;

   public boolean aV() {
      return this.cC > 0;
   }
}
