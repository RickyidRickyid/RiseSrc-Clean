package net.minecraft.util;

import java.util.Random;

public class ae {
   private static final ae dyQ = new ae();
   private final Random dyR = new Random();
   private final String[] dyS = "the elder scrolls klaatu berata niktu xyzzy bless curse light darkness fire air earth water hot dry cold wet ignite snuff embiggen twist shorten stretch fiddle destroy imbue galvanize enchant free limited range of towards inside sphere cube self other ball mental physical grow shrink demon elemental spirit animal creature beast humanoid undead fresh stale "
      .split(" ");

   public static ae atd() {
      return dyQ;
   }

   public String ate() {
      int var1 = this.dyR.nextInt(2) + 3;
      String var2 = "";

      for (int var3 = 0; var3 < var1; var3++) {
         if (var3 > 0) {
            var2 = var2 + " ";
         }

         var2 = var2 + this.dyS[this.dyR.nextInt(this.dyS.length)];
      }

      return var2;
   }

   public void y(long var1) {
      this.dyR.setSeed(var1);
   }
}
