package net.optifine.expr;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class d {
   private final q elc;

   public d(q var1) {
      this.elc = var1;
   }

   public o ih(String var1) {
      l var2 = this.ij(var1);
      if (!(var2 instanceof o)) {
         throw new u("Not a float expression: " + var2.aDc());
      } else {
         return (o)var2;
      }
   }

   public m ii(String var1) {
      l var2 = this.ij(var1);
      if (!(var2 instanceof m)) {
         throw new u("Not a boolean expression: " + var2.aDc());
      } else {
         return (m)var2;
      }
   }

   public l ij(String var1) {
      try {
         w[] var2 = x.il(var1);
         if (var2 == null) {
            return null;
         } else {
            ArrayDeque var3 = new ArrayDeque<>(Arrays.asList(var2));
            return this.a(var3);
         }
      } catch (IOException var4) {
         throw new u(var4.getMessage(), var4);
      }
   }

   private l a(Deque<w> var1) {
      if (var1.isEmpty()) {
         return null;
      } else {
         LinkedList var2 = new LinkedList();
         LinkedList var3 = new LinkedList();
         l var4 = this.b(var1);
         a(var4, "Missing expression");
         var2.add(var4);

         while (true) {
            w var5 = (w)var1.poll();
            if (var5 == null) {
               return this.c(var2, var3);
            }

            if (var5.aDr() != y.emF) {
               throw new u("Invalid operator: " + var5);
            }

            l var6 = this.b(var1);
            a(var6, "Missing expression");
            var3.add(var5);
            var2.add(var6);
         }
      }
   }

   private l c(List<l> var1, List<w> var2) {
      LinkedList var3 = new LinkedList();

      for (w var5 : var2) {
         k var6 = k.ik(var5.getText());
         a(var6, "Invalid operator: " + var5);
         var3.add(var6);
      }

      return this.d(var1, var3);
   }

   private l d(List<l> var1, List<k> var2) {
      if (var1.size() != var2.size() + 1) {
         throw new u("Invalid infix expression, expressions: " + var1.size() + ", operators: " + var2.size());
      } else if (var1.size() == 1) {
         return (l)var1.get(0);
      } else {
         int var3 = Integer.MAX_VALUE;
         int var4 = Integer.MIN_VALUE;

         for (k var6 : var2) {
            var3 = Math.min(var6.aDk(), var3);
            var4 = Math.max(var6.aDk(), var4);
         }

         if (var4 >= var3 && var4 - var3 <= 10) {
            for (int var7 = var4; var7 >= var3; var7--) {
               this.a(var1, var2, var7);
            }

            if (var1.size() == 1 && var2.size() == 0) {
               return (l)var1.get(0);
            } else {
               throw new u("Error merging operators, expressions: " + var1.size() + ", operators: " + var2.size());
            }
         } else {
            throw new u("Invalid infix precedence, min: " + var3 + ", max: " + var4);
         }
      }
   }

   private void a(List<l> var1, List<k> var2, int var3) {
      for (int var4 = 0; var4 < var2.size(); var4++) {
         k var5 = (k)var2.get(var4);
         if (var5.aDk() == var3) {
            var2.remove(var4);
            l var6 = (l)var1.remove(var4);
            l var7 = (l)var1.remove(var4);
            l var8 = a(var5, new l[]{var6, var7});
            var1.add(var4, var8);
            var4--;
         }
      }
   }

   private l b(Deque<w> var1) {
      w var2 = (w)var1.poll();
      a(var2, "Missing expression");
      switch (var2.aDr()) {
         case emE:
            return a(var2);
         case emD:
            k var3 = this.a(var2, var1);
            if (var3 != null) {
               return this.a(var3, var1);
            }

            return this.b(var2);
         case emH:
            return this.b(var2, var1);
         case emF:
            k var4 = k.ik(var2.getText());
            a(var4, "Invalid operator: " + var2);
            if (var4 == k.elq) {
               return this.b(var1);
            } else if (var4 == k.elr) {
               l var6 = this.b(var1);
               return a(k.elv, new l[]{var6});
            } else if (var4 == k.elX) {
               l var5 = this.b(var1);
               return a(k.elX, new l[]{var5});
            }
         default:
            throw new u("Invalid expression: " + var2);
      }
   }

   private static l a(w var0) {
      float var1 = net.minecraft.src.a.b(var0.getText(), Float.NaN);
      return new a(var1);
   }

   private k a(w var1, Deque<w> var2) {
      w var3 = (w)var2.peek();
      if (var1 != null && var3.aDr() == y.emH) {
         k var5 = k.ik(var3.getText());
         a(var5, "Unknown function: " + var3);
         return var5;
      } else {
         k var4 = k.ik(var3.getText());
         if (var4 == null) {
            return null;
         } else if (var4.a(new l[0]) > 0) {
            throw new u("Missing arguments: " + var4);
         } else {
            return var4;
         }
      }
   }

   private l a(k var1, Deque<w> var2) {
      if (var1.a(new l[0]) == 0) {
         w var3 = (w)var2.peek();
         if (var3 == null || var3.aDr() != y.emH) {
            return a(var1, new l[0]);
         }
      }

      w var6 = (w)var2.poll();
      Deque var4 = a(var2, y.emI, true);
      l[] var5 = this.c(var4);
      return a(var1, var5);
   }

   private l[] c(Deque<w> var1) {
      ArrayList var2 = new ArrayList();

      while (true) {
         Deque var3 = a(var1, y.emG, false);
         l var4 = this.a(var3);
         if (var4 == null) {
            return var2.toArray(new l[var2.size()]);
         }

         var2.add(var4);
      }
   }

   private static l a(k var0, l[] var1) {
      f[] var2 = var0.b(var1);
      if (var1.length != var2.length) {
         throw new u("Invalid number of arguments, function: \"" + var0.getName() + "\", count arguments: " + var1.length + ", should be: " + var2.length);
      } else {
         for (int var3 = 0; var3 < var1.length; var3++) {
            l var4 = var1[var3];
            f var5 = var4.aDc();
            f var6 = var2[var3];
            if (var5 != var6) {
               throw new u("Invalid argument type, function: \"" + var0.getName() + "\", index: " + var3 + ", type: " + var5 + ", should be: " + var6);
            }
         }

         if (var0.aDc() == f.ele) {
            return new h(var0, var1);
         } else if (var0.aDc() == f.elg) {
            return new g(var0, var1);
         } else if (var0.aDc() == f.elf) {
            return new j(var0, var1);
         } else {
            throw new u("Unknown function type: " + var0.aDc() + ", function: " + var0.getName());
         }
      }
   }

   private l b(w var1) {
      if (this.elc == null) {
         throw new u("Model variable not found: " + var1);
      } else {
         l var2 = this.elc.id(var1.getText());
         if (var2 == null) {
            throw new u("Model variable not found: " + var1);
         } else {
            return var2;
         }
      }
   }

   private l b(w var1, Deque<w> var2) {
      Deque var3 = a(var2, y.emI, true);
      return this.a(var3);
   }

   private static Deque<w> a(Deque<w> var0, y var1, boolean var2) {
      ArrayDeque var3 = new ArrayDeque();
      int var4 = 0;
      Iterator var5 = var0.iterator();

      while (var5.hasNext()) {
         w var6 = (w)var5.next();
         var5.remove();
         if (var4 == 0 && var6.aDr() == var1) {
            return var3;
         }

         var3.add(var6);
         if (var6.aDr() == y.emH) {
            var4++;
         }

         if (var6.aDr() == y.emI) {
            var4--;
         }
      }

      if (var2) {
         throw new u("Missing end token: " + var1);
      } else {
         return var3;
      }
   }

   private static void a(Object var0, String var1) {
      if (var0 == null) {
         throw new u(var1);
      }
   }
}
