package hackclient.rise;

import org.lwjgl.input.Mouse;

public class ap extends am {
   int[] bF = new int[]{0, 1, 2, 3, 4, 5};
   boolean[] bG = new boolean[]{false, false, false, false, false, false};
   @EventLink(
      cH = 0
   )
   public final dk<ej> bH = var1 -> {
      for (int var5 : this.bF) {
         if (Mouse.isButtonDown(var5)) {
            if (!this.bG[var5]) {
               a.a.e().d(new Event_dy(var5));
            }

            this.bG[var5] = true;
         } else {
            this.bG[var5] = false;
         }
      }
   };
}
