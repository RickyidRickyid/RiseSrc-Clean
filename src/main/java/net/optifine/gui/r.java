package net.optifine.gui;

import hackclient.rise.RiseFontRenderer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.optifine.aw;
import net.optifine.util.aj;

public class r extends q {
   @Override
   public String[] b(GuiButton var1, int var2) {
      if (!(var1 instanceof net.optifine.shaders.gui.d var3)) {
         return null;
      } else {
         net.optifine.shaders.config.o var4 = var3.aJg();
         return this.a(var4, var2);
      }
   }

   private String[] a(net.optifine.shaders.config.o var1, int var2) {
      String var3 = var1.aIT();
      String var4 = net.minecraft.src.a.fU(var1.aIP()).trim();
      String[] var5 = this.ip(var4);
      net.minecraft.client.settings.a var6 = net.minecraft.src.a.apt();
      String var7 = null;
      if (!var3.equals(var1.getName()) && var6.ckj) {
         var7 = "§8" + aw.cf("of.general.id") + ": " + var1.getName();
      }

      String var8 = null;
      if (var1.aIR() != null && var6.ckj) {
         var8 = "§8" + aw.cf("of.general.from") + ": " + net.minecraft.src.a.c(var1.aIR());
      }

      String var9 = null;
      if (var1.aIb() != null && var6.ckj) {
         String var10 = var1.isEnabled() ? var1.ju(var1.aIb()) : aw.cf("of.general.ambiguous");
         var9 = "§8" + aw.aCr() + ": " + var10;
      }

      ArrayList var12 = new ArrayList();
      var12.add(var3);
      var12.addAll(Arrays.asList(var5));
      if (var7 != null) {
         var12.add(var7);
      }

      if (var8 != null) {
         var12.add(var8);
      }

      if (var9 != null) {
         var12.add(var9);
      }

      return this.a(var2, var12);
   }

   private String[] ip(String var1) {
      if (var1.length() <= 0) {
         return new String[0];
      } else {
         var1 = aj.ax(var1, "//");
         String[] var2 = var1.split("\\. ");

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = "- " + var2[var3].trim();
            var2[var3] = aj.ay(var2[var3], ".");
         }

         return var2;
      }
   }

   private String[] a(int var1, List<String> var2) {
      RiseFontRenderer var3 = net.minecraft.src.a.BL().fontRendererObj;
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var2.size(); var5++) {
         String var6 = (String)var2.get(var5);
         if (var6 != null && !var6.isEmpty()) {
            var4.addAll(var3.m(var6, var1));
         }
      }

      return var4.toArray(new String[var4.size()]);
   }
}
