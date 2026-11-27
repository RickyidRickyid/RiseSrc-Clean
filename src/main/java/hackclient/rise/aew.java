package hackclient.rise;

public enum aew {
   aIc("Cracked"),
   aId("Microsoft"),
   aIe("Rave");

   private final String aIf;
   private static final aew[] aIg = sU();

   private aew(String var3) {
      this.aIf = var3;
   }

   public static aew bi(String var0) {
      for (aew var4 : values()) {
         if (var4.getName().equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return null;
   }

   public String getName() {
      return this.aIf;
   }

   private static aew[] sU() {
      return new aew[]{aIc, aId, aIe};
   }
}
