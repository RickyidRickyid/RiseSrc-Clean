package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;

public final class bb extends am {
   private static boolean cI;
   private static boolean cJ;
   private static boolean cK;
   private static boolean cL;
   private static boolean cM;
   private static boolean cN;
   @EventLink(
      cH = 4
   )
   public final dk<Event_fj> cO = var0 -> {
      Packet var1 = var0.ds();
      if (var1 instanceof net.minecraft.network.play.client.l) {
         cI = true;
      } else if (var1 instanceof net.minecraft.network.play.client.m) {
         cK = true;
      } else if (var1 instanceof net.minecraft.network.play.client.c) {
         cJ = true;
      } else if (var1 instanceof net.minecraft.network.play.client.k) {
         cL = true;
      } else if (var1 instanceof net.minecraft.network.play.client.i) {
         cL = true;
         cN = true;
      } else if (var1 instanceof net.minecraft.network.play.client.r
         || var1 instanceof z && ((z)var1).agT() == aa.dfh
         || var1 instanceof net.minecraft.network.play.client.q) {
         cM = true;
      } else if (var1 instanceof net.minecraft.network.play.client.e) {
         aX();
      }
   };

   public static boolean aW() {
      return a(true, true, true, true, true, false);
   }

   public static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return a(var0, var1, var2, var3, var4, false);
   }

   public static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return cI && var0 || cJ && var1 || cK && var2 || cL && var3 || cM && var4 || cN && var5;
   }

   public static void aX() {
      cI = false;
      cK = false;
      cJ = false;
      cL = false;
      cM = false;
      cN = false;
   }
}
