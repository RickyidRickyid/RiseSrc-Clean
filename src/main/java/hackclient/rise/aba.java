package hackclient.rise;

public final class aba extends aau {
   public aba() {
      super(aav.aAc, false);
      System.setSecurityManager(null);
   }

   @Override
   public boolean oI() {
      if (System.getSecurityManager() != null) {
         a.a.f().oN();
         return true;
      } else {
         return false;
      }
   }
}
