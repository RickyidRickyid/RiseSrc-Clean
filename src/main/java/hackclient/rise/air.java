package hackclient.rise;

public enum air {
   aRT,
   aRU,
   aRV,
   aRW,
   aRX,
   aRY,
   aRZ;

   private static final air[] aSa = vW();

   private static air[] vW() {
      return new air[]{aRT, aRU, aRV, aRW, aRX, aRY, aRZ};
   }
}
