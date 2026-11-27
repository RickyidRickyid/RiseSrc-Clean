package net.minecraft.init;

import java.io.PrintStream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockFire;
import net.minecraft.item.Item;
import net.minecraft.stats.n;
import net.minecraft.util.bp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Bootstrap {
   private static final PrintStream cSi = System.out;
   private static boolean cSj = false;
   private static final Logger cSk = LogManager.getLogger();

   public static boolean qZ() {
      return cSj;
   }

   static void adL() {
      BlockDispenser.aXn.b(Items.cSA, new Bootstrap$1());
      BlockDispenser.aXn.b(Items.cUj, new Bootstrap$2());
      BlockDispenser.aXn.b(Items.cTX, new Bootstrap$3());
      BlockDispenser.aXn.b(Items.cVe, new Bootstrap$4());
      BlockDispenser.aXn.b(Items.cUT, new Bootstrap$5());
      BlockDispenser.aXn.b(Items.cVd, new Bootstrap$6());
      BlockDispenser.aXn.b(Items.cVv, new Bootstrap$7());
      BlockDispenser.aXn.b(Items.cVf, new Bootstrap$8());
      BlockDispenser.aXn.b(Items.cTY, new Bootstrap$9());
      Bootstrap$10 var0 = new Bootstrap$10();
      BlockDispenser.aXn.b(Items.cTS, var0);
      BlockDispenser.aXn.b(Items.cTR, var0);
      BlockDispenser.aXn.b(Items.cTQ, new Bootstrap$11());
      BlockDispenser.aXn.b(Items.cSx, new Bootstrap$12());
      BlockDispenser.aXn.b(Items.cUq, new Bootstrap$13());
      BlockDispenser.aXn.b(Item.I(Blocks.cPo), new Bootstrap$14());
      BlockDispenser.aXn.b(Items.cVr, new Bootstrap$15());
      BlockDispenser.aXn.b(Item.I(Blocks.cQm), new Bootstrap$16());
   }

   public static void a() {
      if (!cSj) {
         cSj = true;
         if (cSk.isDebugEnabled()) {
            adM();
         }

         Block.yB();
         BlockFire.init();
         Item.Og();
         n.init();
         adL();
      }
   }

   private static void adM() {
      System.setErr(new bp("STDERR", System.err));
      System.setOut(new bp("STDOUT", cSi));
   }

   public static void es(String var0) {
      cSi.println(var0);
   }
}
