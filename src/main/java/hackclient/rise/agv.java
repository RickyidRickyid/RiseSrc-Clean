package hackclient.rise;

public enum agv {
   aMv,
   aMw;

   private static final agv[] aMx = ut();

   private static agv[] ut() {
      return new agv[]{aMv, aMw};
   }
}
