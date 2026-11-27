package hackclient.rise;

public class aaz extends aau {
   public aaz() {
      super(aav.aAe, false);
   }

   @Override
   public boolean oI() {
      Thread var1 = a.a.f().oS();
      if (var1.isAlive() && !var1.isInterrupted()) {
         return false;
      } else {
         a.a.f().oN();
         return true;
      }
   }
}
