package net.optifine.reflect;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.p;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bo;
import net.minecraft.item.y;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class l {
   public static Object eww = g.a(g.erc);
   public static Object ewx = g.a(g.erb);
   public static Object ewy = g.a(g.erd);

   public static void c(ResourceLocation var0, String var1) {
      if (!g.erk.aEm()) {
         Object var2 = g.g(g.erh);
         g.g(var2, g.erk, var0, var1);
      }
   }

   public static void O(ResourceLocation var0) {
      if (!g.erl.aEm()) {
         Object var1 = g.g(g.erh);
         g.g(var1, g.erl, var0);
      }
   }

   public static void f(String var0, Object var1) {
      Map var2 = (Map)g.a(g.etu);
      if (var2 != null) {
         var2.put(var0, var1);
      }
   }

   public static boolean b(RenderGlobal var0, float var1, int var2) {
      return g.esC.aEm() && g.b(g.esC, var0, var1, var2);
   }

   public static InputStream iz(String var0) {
      if (!g.evI.aEm()) {
         return null;
      } else {
         Object var1 = g.a(g.evI);
         if (var1 == null) {
            return null;
         } else {
            if (var0.startsWith("/")) {
               var0 = var0.substring(1);
            }

            byte[] var2 = (byte[])g.g(var1, g.evJ, var0);
            return var2 == null ? null : new ByteArrayInputStream(var2);
         }
      }
   }

   public static boolean K(IBlockState var0) {
      Block var1 = var0.dg();
      return !g.erF.aEm() ? var1.xW() : g.b(var1, g.erF, var0);
   }

   public static boolean bc(ItemStack var0) {
      return !g.esN.aEm() ? var0.aeQ() : g.b(var0.bP(), g.esN, var0);
   }

   public static boolean a(y var0, ItemStack var1) {
      int var2 = var0.az(var1);
      return var2 != -1;
   }

   public static net.minecraft.world.storage.f a(bo var0, ItemStack var1, World var2) {
      return g.esj.aEm() ? ((bo)var1.bP()).a(var1, var2) : var0.a(var1, var2);
   }

   public static String[] aEt() {
      if (!g.etA.aEm()) {
         return new String[0];
      } else {
         Object var0 = g.g(g.etC);
         List var1 = (List)g.g(var0, g.etB);
         if (var1 == null) {
            return new String[0];
         } else {
            ArrayList var2 = new ArrayList();

            for (Object var4 : var1) {
               if (g.etI.F(var4)) {
                  String var5 = g.f(var4, g.etJ);
                  if (var5 != null) {
                     var2.add(var5);
                  }
               }
            }

            return var2.toArray(new String[var2.size()]);
         }
      }
   }

   public static boolean a(p var0, World var1, float var2, float var3, float var4) {
      Object var5 = g.g(g.erU, var0, var1, var2, var3, var4);
      return var5 == eww || var5 == ewy && var0.Vn() && var0.VT();
   }

   public static boolean a(p var0, World var1, float var2, int var3, float var4) {
      return g.erV.aEm() && g.b(g.erV, var0, var1, var2, var3, var4);
   }
}
