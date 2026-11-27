package hackclient.rise;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class agf {
   public static final File aKV = new File(agb.aKM, "alts");
   private final List<aev> aKW = new ArrayList<>();

   public void init() {
      if (!aKV.exists()) {
         aKV.mkdir();
      }

      afm.init();
      afl.init();
   }

   public agd tS() {
      return new agd(this.tt(), agc.aKN);
   }

   public boolean tT() {
      return this.tS().tN();
   }

   public boolean update() {
      return this.tS().tO();
   }

   private File tt() {
      return new File(aKV, "alts.json");
   }

   public List<aev> tU() {
      return this.aKW;
   }
}
