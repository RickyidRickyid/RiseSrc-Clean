package rip.vantage.commons.packet.impl.client.protection;

import java.awt.geom.Dimension2D;
import org.apache.batik.swing.JSVGCanvas;

public class b {
   private final String eSS;

   public b(String var1) {
      this.eSS = var1;
   }

   public Dimension2D aKt() {
      if (this.eSS == null) {
         return null;
      } else {
         JSVGCanvas var1 = new JSVGCanvas();
         var1.loadSVGDocument(this.eSS);
         return var1.getSVGDocumentSize();
      }
   }

   @Override
   public String toString() {
      Dimension2D var1 = this.aKt();
      return "[" + var1.getWidth() + ", " + var1.getHeight() + "]";
   }
}
