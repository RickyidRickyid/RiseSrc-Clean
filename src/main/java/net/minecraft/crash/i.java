package net.minecraft.crash;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

public class i {
   private final a csI;
   private final String csJ;
   private final List<o> csK = Lists.newArrayList();
   private StackTraceElement[] csL = new StackTraceElement[0];

   public i(a var1, String var2) {
      this.csI = var1;
      this.csJ = var2;
   }

   public static String M(double var0, double var2, double var4) {
      return String.format("%.2f,%.2f,%.2f - %s", var0, var2, var4, Z(new net.minecraft.util.b(var0, var2, var4)));
   }

   public static String Z(net.minecraft.util.b var0) {
      int var1 = var0.xf();
      int var2 = var0.xg();
      int var3 = var0.xj();
      StringBuilder var4 = new StringBuilder();

      try {
         var4.append(String.format("World: (%d,%d,%d)", var1, var2, var3));
      } catch (Throwable var17) {
         var4.append("(Error finding world loc)");
      }

      var4.append(", ");

      try {
         int var5 = var1 >> 4;
         int var6 = var3 >> 4;
         int var7 = var1 & 15;
         int var8 = var2 >> 4;
         int var9 = var3 & 15;
         int var10 = var5 << 4;
         int var11 = var6 << 4;
         int var12 = (var5 + 1 << 4) - 1;
         int var13 = (var6 + 1 << 4) - 1;
         var4.append(
            String.format("Chunk: (at %d,%d,%d in %d,%d; contains blocks %d,0,%d to %d,255,%d)", var7, var8, var9, var5, var6, var10, var11, var12, var13)
         );
      } catch (Throwable var16) {
         var4.append("(Error finding chunk loc)");
      }

      var4.append(", ");

      try {
         int var18 = var1 >> 9;
         int var19 = var3 >> 9;
         int var20 = var18 << 5;
         int var21 = var19 << 5;
         int var22 = (var18 + 1 << 5) - 1;
         int var23 = (var19 + 1 << 5) - 1;
         int var24 = var18 << 9;
         int var25 = var19 << 9;
         int var26 = (var18 + 1 << 9) - 1;
         int var14 = (var19 + 1 << 9) - 1;
         var4.append(
            String.format(
               "Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,0,%d to %d,255,%d)",
               var18,
               var19,
               var20,
               var21,
               var22,
               var23,
               var24,
               var25,
               var26,
               var14
            )
         );
      } catch (Throwable var15) {
         var4.append("(Error finding world loc)");
      }

      return var4.toString();
   }

   public void a(String var1, Callable<String> var2) {
      try {
         this.b(var1, var2.call());
      } catch (Throwable var4) {
         this.a(var1, var4);
      }
   }

   public void b(String var1, Object var2) {
      this.csK.add(new o(var1, var2));
   }

   public void a(String var1, Throwable var2) {
      this.b(var1, var2);
   }

   public int ef(int var1) {
      StackTraceElement[] var2 = Thread.currentThread().getStackTrace();
      if (var2.length <= 0) {
         return 0;
      } else {
         this.csL = new StackTraceElement[var2.length - 3 - var1];
         System.arraycopy(var2, 3 + var1, this.csL, 0, this.csL.length);
         return this.csL.length;
      }
   }

   public boolean a(StackTraceElement var1, StackTraceElement var2) {
      if (this.csL.length != 0 && var1 != null) {
         StackTraceElement var3 = this.csL[0];

         try {
            if (var3 != null && var1 != null) {
               if (!O(var3.getClassName(), var1.getClassName())) {
                  return false;
               } else if (!O(var3.getFileName(), var1.getFileName())) {
                  return false;
               } else if (!O(var3.getMethodName(), var1.getMethodName())) {
                  return false;
               } else if (var2 == null != this.csL.length > 1) {
                  return false;
               } else if (var2 != null && !var2.equals(this.csL[1])) {
                  return false;
               } else {
                  this.csL[0] = var1;
                  return true;
               }
            } else {
               return false;
            }
         } catch (Exception var5) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean O(String var0, String var1) {
      if (var0 == null && var1 == null) {
         return true;
      } else {
         return var0 != null && var1 != null ? var0.equals(var1) : false;
      }
   }

   public void eg(int var1) {
      StackTraceElement[] var2 = new StackTraceElement[this.csL.length - var1];
      System.arraycopy(this.csL, 0, var2, 0, var2.length);
      this.csL = var2;
   }

   public void b(StringBuilder var1) {
      var1.append("-- ").append(this.csJ).append(" --\n");
      var1.append("Details:");

      for (o var3 : this.csK) {
         var1.append("\n\t");
         var1.append(var3.Ty());
         var1.append(": ");
         var1.append(var3.Tz());
      }

      if (this.csL != null && this.csL.length > 0) {
         var1.append("\nStacktrace:");

         for (StackTraceElement var5 : this.csL) {
            var1.append("\n\tat ");
            var1.append(var5.toString());
         }
      }
   }

   public StackTraceElement[] Tx() {
      return this.csL;
   }

   public static void a(i var0, net.minecraft.util.b var1, Block var2, int var3) {
      int var4 = Block.i(var2);
      var0.a("Block type", new j(var4, var2));
      var0.a("Block data value", new k(var3));
      var0.a("Block location", new l(var1));
   }

   public static void a(i var0, net.minecraft.util.b var1, IBlockState var2) {
      var0.a("Block", new m(var2));
      var0.a("Block location", new n(var1));
   }
}
