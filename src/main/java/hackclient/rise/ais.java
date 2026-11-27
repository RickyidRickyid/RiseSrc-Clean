package hackclient.rise;

import com.google.common.collect.Multimap;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.entity.z;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ac;
import net.minecraft.item.af;
import net.minecraft.item.ai;
import net.minecraft.item.aj;
import net.minecraft.item.ak;
import net.minecraft.item.y;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ad;

public final class ais {
   private static final List<Item> aSb = Arrays.asList(
      Items.cUl, Items.cTR, Items.cTQ, Items.cSA, Items.cSz, Items.cTX, Items.cUj, Items.cUO, Items.cUc, Items.cVf, Items.cTY
   );

   public static boolean v(ItemStack var0) {
      Item var1 = var0.bP();
      if (var1 instanceof net.minecraft.item.by var2) {
         ;
      }

      if (var1 instanceof af) {
         Block var3 = ((af)var1).dg();
         if (var3 instanceof BlockTNT) {
            return true;
         }

         if (var3 instanceof BlockGlass
            || var3 instanceof BlockStainedGlass
            || var3.isFullBlock()
               && !(var3 instanceof ITileEntityProvider)
               && !(var3 instanceof BlockContainer)
               && !(var3 instanceof BlockTNT)
               && !(var3 instanceof BlockSlime)
               && !(var3 instanceof BlockFalling)) {
            return true;
         }
      }

      return var1 instanceof net.minecraft.item.cp
         || var1 instanceof net.minecraft.item.cq
         || var1 instanceof y
         || var1 instanceof net.minecraft.item.bg
         || var1 instanceof net.minecraft.item.by
         || aSb.contains(var1);
   }

   public static boolean a(ItemStack var0, net.minecraft.inventory.b var1) {
      Item var2 = var0.bP();
      if (var2 instanceof net.minecraft.item.cp) {
         return b(var0, var1);
      } else if (var2 instanceof net.minecraft.item.cq) {
         return b(var0, var1, d(var2));
      } else if (var2 instanceof af var6) {
         return var6.dg().isFullBlock();
      } else if (var2 instanceof ak || var2 instanceof aj || var2 instanceof net.minecraft.item.ax) {
         return true;
      } else if (var2 instanceof net.minecraft.item.by var5) {
         var var4 = var5.aH(var0);
         return var4 != null ? var4.stream().anyMatch(var0x -> !net.minecraft.potion.a.djJ[var0x.ajQ()].ajL()) : false;
      } else if (var2 instanceof y var3) {
         return a(var0, var1, var3.cYX);
      } else if (var2 instanceof net.minecraft.item.bg) {
         return true;
      } else {
         return var2 instanceof ai ? c(var0, var1) : var2 == Items.cSA;
      }
   }

   public static boolean a(ItemStack var0, net.minecraft.inventory.b var1, int var2) {
      ItemStack var3 = c(var1, var2);
      return var3 == null || var0 == var3 || y(var0) > y(var3);
   }

   public static boolean b(ItemStack var0, net.minecraft.inventory.b var1, int var2) {
      ItemStack var3 = b(var1, var2);
      return var3 == null || var0 == var3 || w(var0) > w(var3);
   }

   public static boolean b(ItemStack var0, net.minecraft.inventory.b var1) {
      ItemStack var2 = b(var1);
      return var2 == null || var0 == var2 || x(var0) > x(var2);
   }

   public static boolean c(ItemStack var0, net.minecraft.inventory.b var1) {
      ItemStack var2 = c(var1);
      return var2 == null || var0 == var2 || z(var0) > z(var2);
   }

   private static ItemStack b(net.minecraft.inventory.b var0, int var1) {
      return a(9, 45, var0, var1x -> {
         if (var1x.bP() != null && var1x.bP() instanceof net.minecraft.item.cq) {
            net.minecraft.item.cq var2 = (net.minecraft.item.cq)var1x.bP();
            return d(var2) == var1;
         } else {
            return false;
         }
      }, Comparator.comparingDouble(ais::w));
   }

   private static ItemStack b(net.minecraft.inventory.b var0) {
      return a(9, 45, var0, var0x -> var0x.bP() instanceof net.minecraft.item.cp, Comparator.comparingDouble(ais::x));
   }

   private static ItemStack c(net.minecraft.inventory.b var0, int var1) {
      return a(5, 45, var0, var1x -> {
         if (var1x.bP() != null && var1x.bP() instanceof y) {
            y var2 = (y)var1x.bP();
            return var2.cYX == var1;
         } else {
            return false;
         }
      }, Comparator.comparingDouble(ais::y));
   }

   private static ItemStack c(net.minecraft.inventory.b var0) {
      return a(9, 45, var0, var0x -> var0x.bP() instanceof ai, Comparator.comparingDouble(ais::z));
   }

   private static ItemStack a(int var0, int var1, net.minecraft.inventory.b var2, Predicate<ItemStack> var3, Comparator<ItemStack> var4) {
      return IntStream.range(var0, var1)
         .mapToObj(var1x -> var2.fM(var1x).lN())
         .filter(var1x -> var1x != null && var3.test(var1x))
         .max(var4.thenComparingDouble(var0x -> (double)(var0x.aef() - var0x.aeR())))
         .orElse(null);
   }

   private static float w(ItemStack var0) {
      net.minecraft.item.cq var1 = (net.minecraft.item.cq)var0.bP();
      float var2 = var1.aeK().aet();
      if (var2 > 1.0F) {
         int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctK.ctU, var0);
         if (var3 > 0) {
            var2 += (float)(var3 * var3 + 1);
         }
      }

      return var2;
   }

   private static double x(ItemStack var0) {
      if (var0.bP() instanceof net.minecraft.item.cp var9) {
         int var11 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, var0);
         int var12 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctI.ctU, var0);
         return (double)var9.aeu() + (double)var11 * 1.25 + (double)var12 * 2.5;
      } else {
         Multimap var1 = var0.afi();
         if (!var1.isEmpty()) {
            for (Entry var3 : (Iterable<Entry>)(Object)(var1.entries())) {
               if (((String)var3.getKey()).equals(net.minecraft.entity.aj.czJ.Ye())) {
                  net.minecraft.entity.ai.attributes.a var4 = (net.minecraft.entity.ai.attributes.a)var3.getValue();
                  double var5 = var4.Yc() + (double)net.minecraft.enchantment.l.a(var0, z.czm);
                  double var7;
                  if (var4.Yb() != 1 && var4.Yb() != 2) {
                     var7 = var5;
                  } else {
                     var7 = var5 * 100.0;
                  }

                  if (var5 > 0.0) {
                     return var7;
                  }

                  if (var5 < 0.0) {
                     return var7 * -1.0;
                  }
               }
            }
         }

         return 0.0;
      }
   }

   private static double y(ItemStack var0) {
      y var1 = (y)var0.bP();
      float var2 = -1.0F;
      int var3 = 25 - var1.cYY;
      float var4 = var2 * (float)var3;
      var2 = var4 / 25.0F;
      int var5 = Math.min(20, net.minecraft.enchantment.l.a(new ItemStack[]{var0}, ad.dyB));
      if (var5 > 0) {
         int var6 = 25 - var5;
         float var7 = var2 * (float)var6;
         var2 = var7 / 25.0F;
      }

      return (double)var2;
   }

   private static int z(ItemStack var0) {
      return net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctO.ctU, var0);
   }

   public static int d(Item var0) {
      if (var0 instanceof net.minecraft.item.bw) {
         return 0;
      } else if (var0 instanceof ac) {
         return 1;
      } else {
         return var0 instanceof net.minecraft.item.cn ? 2 : 0;
      }
   }

   public static ItemStack F(String var0, String var1) {
      String var2 = String.format("{\"textures\":{\"SKIN\":{\"url\":\"%s\"}}}", var1);
      String var3 = Base64.getEncoder().encodeToString(var2.getBytes());
      return ci(String.format("skull 1 3 {SkullOwner:{Id:\"%s\",Name:\"%s\",Properties:{textures:[{Value:\"%s\"}]}}}", UUID.randomUUID(), var0, var3));
   }

   public static ItemStack ci(String var0) {
      try {
         var0 = var0.replace('&', '§');
         int var2 = 1;
         int var3 = 0;
         String[] var1 = var0.split(" ");
         ResourceLocation var4 = new ResourceLocation(var1[0]);
         Item var5 = Item.cYy.w(var4);
         if (var1.length >= 2 && var1[1].matches("\\d+")) {
            var2 = Integer.parseInt(var1[1]);
         }

         if (var1.length >= 3 && var1[2].matches("\\d+")) {
            var3 = Integer.parseInt(var1[2]);
         }

         ItemStack var6 = new ItemStack(var5, var2, var3);
         if (var1.length >= 4) {
            StringBuilder var7 = new StringBuilder();

            for (int var8 = 3; var8 < var1.length; var8++) {
               var7.append(" ").append(var1[var8]);
            }

            var6.u(net.minecraft.nbt.b.eC(var7.toString()));
         }

         return var6;
      } catch (Exception var9) {
         var9.printStackTrace();
         return new ItemStack(Blocks.cRN);
      }
   }

   public String G(String var1, String var2) {
      String var3 = String.format("{\"textures\":{\"SKIN\":{\"url\":\"%s\"}}}", var2);
      String var4 = Base64.getEncoder().encodeToString(var3.getBytes());
      return String.format("SkullOwner:{Id:\"%s\",Name:\"%s\",Properties:{textures:[{Value:\"%s\"}]}}", UUID.randomUUID(), var1, var4);
   }
}
