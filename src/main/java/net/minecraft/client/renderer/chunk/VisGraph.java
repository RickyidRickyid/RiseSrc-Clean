package net.minecraft.client.renderer.chunk;

import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.bl;

public class VisGraph {
   private static final int bXo = (int)Math.pow(16.0, 0.0);
   private static final int bXp = (int)Math.pow(16.0, 1.0);
   private static final int bXq = (int)Math.pow(16.0, 2.0);
   private final BitSet bXr = new BitSet(4096);
   private static final int[] bXs = new int[1352];
   private int bXt = 4096;

   public void W(b var1) {
      this.bXr.set(X(var1), true);
      this.bXt--;
   }

   private static int X(b var0) {
      return w(var0.xf() & 15, var0.xg() & 15, var0.xj() & 15);
   }

   private static int w(int var0, int var1, int var2) {
      return var0 << 0 | var1 << 8 | var2 << 4;
   }

   public SetVisibility NT() {
      SetVisibility var1 = new SetVisibility();
      if (4096 - this.bXt < 256) {
         var1.ar(true);
      } else if (this.bXt == 0) {
         var1.ar(false);
      } else {
         for (int var5 : bXs) {
            if (!this.bXr.get(var5)) {
               var1.a(this.dy(var5));
            }
         }
      }

      return var1;
   }

   public Set<ao> Y(b var1) {
      return this.dy(X(var1));
   }

   private Set<ao> dy(int var1) {
      EnumSet var2 = EnumSet.noneOf(ao.class);
      ArrayDeque var3 = new ArrayDeque(384);
      var3.add(bl.hK(var1));
      this.bXr.set(var1, true);

      while (!var3.isEmpty()) {
         int var4 = (Integer)var3.poll();
         this.a(var4, var2);

         for (ao var8 : ao.dzT) {
            int var9 = this.a(var4, var8);
            if (var9 >= 0 && !this.bXr.get(var9)) {
               this.bXr.set(var9, true);
               var3.add(bl.hK(var9));
            }
         }
      }

      return var2;
   }

   private void a(int var1, Set<ao> var2) {
      int var3 = var1 >> 0 & 15;
      if (var3 == 0) {
         var2.add(ao.dzK);
      } else if (var3 == 15) {
         var2.add(ao.dzL);
      }

      int var4 = var1 >> 8 & 15;
      if (var4 == 0) {
         var2.add(ao.dzG);
      } else if (var4 == 15) {
         var2.add(ao.dzH);
      }

      int var5 = var1 >> 4 & 15;
      if (var5 == 0) {
         var2.add(ao.dzI);
      } else if (var5 == 15) {
         var2.add(ao.dzJ);
      }
   }

   private int a(int var1, ao var2) {
      switch (var2) {
         case dzG:
            if ((var1 >> 8 & 15) == 0) {
               return -1;
            }

            return var1 - bXq;
         case dzH:
            if ((var1 >> 8 & 15) == 15) {
               return -1;
            }

            return var1 + bXq;
         case dzI:
            if ((var1 >> 4 & 15) == 0) {
               return -1;
            }

            return var1 - bXp;
         case dzJ:
            if ((var1 >> 4 & 15) == 15) {
               return -1;
            }

            return var1 + bXp;
         case dzK:
            if ((var1 >> 0 & 15) == 0) {
               return -1;
            }

            return var1 - bXo;
         case dzL:
            if ((var1 >> 0 & 15) == 15) {
               return -1;
            }

            return var1 + bXo;
         default:
            return -1;
      }
   }

   static {
      boolean var0 = false;
      byte var1 = 15;
      int var2 = 0;

      for (int var3 = 0; var3 < 16; var3++) {
         for (int var4 = 0; var4 < 16; var4++) {
            for (int var5 = 0; var5 < 16; var5++) {
               if (var3 == 0 || var3 == 15 || var4 == 0 || var4 == 15 || var5 == 0 || var5 == 15) {
                  bXs[var2++] = w(var3, var4, var5);
               }
            }
         }
      }
   }
}
