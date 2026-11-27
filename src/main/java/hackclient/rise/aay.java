package hackclient.rise;

public final class aay extends aau {
   public aay() {
      super(aav.aAc, false);
   }

   @Override
   public boolean oI() {
      System.setProperty("http.ProxyHost", "");
      System.setProperty("https.ProxyHost", "");
      System.setProperty("http.ProxyPort", "");
      System.setProperty("https.ProxyPort", "");
      return false;
   }
}
