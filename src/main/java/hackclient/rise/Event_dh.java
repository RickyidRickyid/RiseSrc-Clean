package hackclient.rise;

public class Event_dh implements Event {
   private boolean iI;

   public boolean isCancelled() {
      return this.iI;
   }

   public void setCancelled(boolean var1) {
      this.iI = var1;
   }

   public void cF() {
      this.iI = true;
   }
}
