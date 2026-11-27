package hackclient.rise;

import java.awt.Color;
import lombok.Generated;

public enum aeg {
   aHi(new Color(255, 50, 50)),
   aHj(new Color(255, 128, 50)),
   aHk(new Color(255, 255, 50)),
   aHl(new Color(128, 255, 50)),
   aHm(new Color(50, 128, 50)),
   aHn(new Color(50, 200, 255)),
   aHo(new Color(50, 100, 200)),
   aHp(new Color(128, 50, 255)),
   aHq(new Color(255, 128, 255)),
   aHr(new Color(100, 100, 110));

   private final Color aHs;
   private static final aeg[] aHt = sw();

   @Generated
   public Color oh() {
      return this.aHs;
   }

   @Generated
   private aeg(Color var3) {
      this.aHs = var3;
   }

   private static aeg[] sw() {
      return new aeg[]{aHi, aHj, aHk, aHl, aHm, aHn, aHo, aHp, aHq, aHr};
   }
}
