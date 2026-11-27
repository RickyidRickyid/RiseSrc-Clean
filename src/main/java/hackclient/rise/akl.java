package hackclient.rise;

public enum akl {
   aUK("Windows"),
   aUL("MacOS"),
   aUM("Linux");

   private final String aUN;
   private static final akl[] aUO = xe();

   private akl(String var3) {
      this.aUN = var3;
   }

   public String xd() {
      return this.aUN;
   }

   private static akl[] xe() {
      return new akl[]{aUK, aUL, aUM};
   }
}
