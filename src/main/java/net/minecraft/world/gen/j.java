package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;

public class j {
   private final List<k> dQF = Lists.newArrayList();
   private final Map<String, Map<String, String>> dQG = Maps.newHashMap();
   private int dQH;

   public int ayV() {
      return this.dQH;
   }

   public void iw(int var1) {
      this.dQH = var1;
   }

   public Map<String, Map<String, String>> ayW() {
      return this.dQG;
   }

   public List<k> ayX() {
      return this.dQF;
   }

   public void ayY() {
      int var1 = 0;

      for (k var3 : this.dQF) {
         var3.ix(var1);
         var1 += var3.aza();
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(3);
      var1.append(";");

      for (int var2 = 0; var2 < this.dQF.size(); var2++) {
         if (var2 > 0) {
            var1.append(",");
         }

         var1.append(this.dQF.get(var2).toString());
      }

      var1.append(";");
      var1.append(this.dQH);
      if (!this.dQG.isEmpty()) {
         var1.append(";");
         int var9 = 0;

         for (Entry var4 : this.dQG.entrySet()) {
            if (var9++ > 0) {
               var1.append(",");
            }

            var1.append(((String)var4.getKey()).toLowerCase());
            Map var5 = (Map)var4.getValue();
            if (!var5.isEmpty()) {
               var1.append("(");
               int var6 = 0;

               for (Entry var8 : var5.entrySet()) {
                  if (var6++ > 0) {
                     var1.append(" ");
                  }

                  var1.append((String)var8.getKey());
                  var1.append("=");
                  var1.append((String)var8.getValue());
               }

               var1.append(")");
            }
         }
      } else {
         var1.append(";");
      }

      return var1.toString();
   }

   private static k b(int var0, String var1, int var2) {
      String[] var3 = var0 >= 3 ? var1.split("\\*", 2) : var1.split("x", 2);
      int var4 = 1;
      int var5 = 0;
      if (var3.length == 2) {
         try {
            var4 = Integer.parseInt(var3[0]);
            if (var2 + var4 >= 256) {
               var4 = 256 - var2;
            }

            if (var4 < 0) {
               var4 = 0;
            }
         } catch (Throwable var8) {
            return null;
         }
      }

      Object var6 = null;

      try {
         String var7 = var3[var3.length - 1];
         if (var0 < 3) {
            var3 = var7.split(":", 2);
            if (var3.length > 1) {
               var5 = Integer.parseInt(var3[1]);
            }

            var6 = Block.aK(Integer.parseInt(var3[0]));
         } else {
            var3 = var7.split(":", 3);
            var6 = var3.length > 1 ? Block.ct(var3[0] + ":" + var3[1]) : null;
            if (var6 != null) {
               var5 = var3.length > 2 ? Integer.parseInt(var3[2]) : 0;
            } else {
               var6 = Block.ct(var3[0]);
               if (var6 != null) {
                  var5 = var3.length > 1 ? Integer.parseInt(var3[1]) : 0;
               }
            }

            if (var6 == null) {
               return null;
            }
         }

         if (var6 == Blocks.cOs) {
            var5 = 0;
         }

         if (var5 < 0 || var5 > 15) {
            var5 = 0;
         }
      } catch (Throwable var9) {
         return null;
      }

      k var13 = new k(var0, var4, (Block)var6, var5);
      var13.ix(var2);
      return var13;
   }

   private static List<k> f(int var0, String var1) {
      if (var1 != null && var1.length() >= 1) {
         ArrayList var2 = Lists.newArrayList();
         String[] var3 = var1.split(",");
         int var4 = 0;

         for (String var8 : var3) {
            k var9 = b(var0, var8, var4);
            if (var9 == null) {
               return null;
            }

            var2.add(var9);
            var4 += var9.aza();
         }

         return var2;
      } else {
         return null;
      }
   }

   public static j gL(String var0) {
      if (var0 == null) {
         return ayZ();
      } else {
         String[] var1 = var0.split(";", -1);
         int var2 = var1.length == 1 ? 0 : bt.w(var1[0], 0);
         if (var2 >= 0 && var2 <= 3) {
            j var3 = new j();
            int var4 = var1.length == 1 ? 0 : 1;
            List var5 = f(var2, var1[var4++]);
            if (var5 != null && !var5.isEmpty()) {
               var3.ayX().addAll(var5);
               var3.ayY();
               int var6 = net.minecraft.world.biome.j.dJw.dKE;
               if (var2 > 0 && var1.length > var4) {
                  var6 = bt.w(var1[var4++], var6);
               }

               var3.iw(var6);
               if (var2 > 0 && var1.length > var4) {
                  String[] var7 = var1[var4++].toLowerCase().split(",");

                  for (String var11 : var7) {
                     String[] var12 = var11.split("\\(", 2);
                     HashMap var13 = Maps.newHashMap();
                     if (var12[0].length() > 0) {
                        var3.ayW().put(var12[0], var13);
                        if (var12.length > 1 && var12[1].endsWith(")") && var12[1].length() > 1) {
                           String[] var14 = var12[1].substring(0, var12[1].length() - 1).split(" ");

                           for (int var15 = 0; var15 < var14.length; var15++) {
                              String[] var16 = var14[var15].split("=", 2);
                              if (var16.length == 2) {
                                 var13.put(var16[0], var16[1]);
                              }
                           }
                        }
                     }
                  }
               } else {
                  var3.ayW().put("village", Maps.newHashMap());
               }

               return var3;
            } else {
               return ayZ();
            }
         } else {
            return ayZ();
         }
      }
   }

   public static j ayZ() {
      j var0 = new j();
      var0.iw(net.minecraft.world.biome.j.dJw.dKE);
      var0.ayX().add(new k(1, Blocks.cOz));
      var0.ayX().add(new k(2, Blocks.cOv));
      var0.ayX().add(new k(1, Blocks.cOu));
      var0.ayY();
      var0.ayW().put("village", Maps.newHashMap());
      return var0;
   }
}
