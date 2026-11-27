package hackclient.rise;

import java.util.HashMap;
import lombok.Generated;

public enum ahn {
   aQg("en_US"),
   aQh("fr_FR"),
   aQi("es_ES"),
   aQj("sv_SE"),
   aQk("pl_PL"),
   aQl("ru_RU"),
   aQm("zh_ZH");

   private final String aQn;
   private final HashMap<String, String> aQo = new HashMap<>();
   private static final ahn[] aQp = vp();

   @Generated
   public String vn() {
      return this.aQn;
   }

   @Generated
   public HashMap<String, String> vo() {
      return this.aQo;
   }

   @Generated
   private ahn(String var3) {
      this.aQn = var3;
   }

   private static ahn[] vp() {
      return new ahn[]{aQg, aQh, aQi, aQj, aQk, aQl, aQm};
   }
}
