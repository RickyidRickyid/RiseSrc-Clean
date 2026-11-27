package net.minecraft.client.gui;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import hackclient.rise.RiseFontRenderer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.util.b;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class ay extends Gui {
   private final net.minecraft.client.d btO;
   private final RiseFontRenderer btP;
   private String btQ = null;

   public ay(net.minecraft.client.d var1) {
      this.btO = var1;
      this.btP = var1.fontRendererObj;
   }

   public void i(ScaledResolution var1) {
      this.btO.bkU.fb("debug");
      GlStateManager.KH();
      this.FO();
      this.j(var1);
      GlStateManager.KI();
      if (this.btO.aLB.clp) {
         this.FR();
      }

      this.btO.bkU.akh();
   }

   private boolean FN() {
      return this.btO.bki.acP() || this.btO.aLB.ckh;
   }

   protected void FO() {
      List var1 = this.FP();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         String var3 = (String)var1.get(var2);
         if (!Strings.isNullOrEmpty(var3)) {
            int var4 = RiseFontRenderer.aLi;
            int var5 = this.btP.bQ(var3);
            byte var6 = 2;
            int var7 = 2 + var4 * var2;
            drawRect(1, var7 - 1, 2 + var5 + 1, var7 + var4 - 1, -1873784752);
            this.btP.a(var3, 2.0, (double)var7, 14737632);
         }
      }
   }

   protected void j(ScaledResolution var1) {
      List var2 = this.FQ();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         String var4 = (String)var2.get(var3);
         if (!Strings.isNullOrEmpty(var4)) {
            int var5 = RiseFontRenderer.aLi;
            int var6 = this.btP.bQ(var4);
            int var7 = var1.getScaledWidth() - 2 - var6;
            int var8 = 2 + var5 * var3;
            drawRect(var7 - 1, var8 - 1, var7 + var6 + 1, var8 + var5 - 1, -1873784752);
            this.btP.a(var4, (double)var7, (double)var8, 14737632);
         }
      }
   }

   protected List<String> FP() {
      b var1 = new b(this.btO.Co().gW, this.btO.Co().Ve().dwY, this.btO.Co().gY);
      if (this.btO.blo != this.btQ) {
         StringBuffer var2 = new StringBuffer(this.btO.blo);
         int var3 = net.minecraft.src.a.apH();
         int var4 = this.btO.blo.indexOf(" fps ");
         if (var4 >= 0) {
            var2.insert(var4, "/" + var3);
         }

         if (net.minecraft.src.a.apU()) {
            var2.append(" sf");
         }

         if (net.minecraft.src.a.apq()) {
            var2.append(" fr");
         }

         if (net.minecraft.src.a.aoS()) {
            var2.append(" af");
         }

         if (net.minecraft.src.a.aoU()) {
            var2.append(" aa");
         }

         if (net.minecraft.src.a.apS()) {
            var2.append(" reg");
         }

         if (net.minecraft.src.a.aps()) {
            var2.append(" sh");
         }

         this.btO.blo = var2.toString();
         this.btQ = this.btO.blo;
      }

      StringBuilder var13 = new StringBuilder();
      TextureMap var14 = net.minecraft.src.a.Rn();
      var13.append(", A: ");
      if (net.optifine.bi.bd()) {
         var13.append(var14.Pn() + net.optifine.bm.Pn());
         var13.append("/");
      }

      var13.append(var14.Pm() + net.optifine.bm.Pm());
      String var15 = var13.toString();
      if (this.FN()) {
         return Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.btO.getVersion() + "/" + net.minecraft.client.b.AZ() + ")",
               this.btO.blo,
               this.btO.bke.Lw(),
               this.btO.bke.Lx(),
               "P: " + this.btO.bkl.Jg() + ". T: " + this.btO.bkd.awh() + var15,
               this.btO.bkd.awi(),
               "",
               String.format("Chunk-relative: %d %d %d", var1.xf() & 15, var1.xg() & 15, var1.xj() & 15)
            }
         );
      } else {
         Entity var5 = this.btO.Co();
         net.minecraft.util.ao var6 = var5.Vc();
         String var7 = "Invalid";
         switch (var6) {
            case dzI:
               var7 = "Towards negative Z";
               break;
            case dzJ:
               var7 = "Towards positive Z";
               break;
            case dzK:
               var7 = "Towards negative X";
               break;
            case dzL:
               var7 = "Towards positive X";
         }

         ArrayList var8 = Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.btO.getVersion() + "/" + net.minecraft.client.b.AZ() + ")",
               this.btO.blo,
               this.btO.bke.Lw(),
               this.btO.bke.Lx(),
               "P: " + this.btO.bkl.Jg() + ". T: " + this.btO.bkd.awh() + var15,
               this.btO.bkd.awi(),
               "",
               String.format("XYZ: %.3f / %.5f / %.3f", this.btO.Co().gW, this.btO.Co().Ve().dwY, this.btO.Co().gY),
               String.format("Block: %d %d %d", var1.xf(), var1.xg(), var1.xj()),
               String.format("Chunk: %d %d %d in %d %d %d", var1.xf() & 15, var1.xg() & 15, var1.xj() & 15, var1.xf() >> 4, var1.xg() >> 4, var1.xj() >> 4),
               String.format("Facing: %s (%s) (%.1f / %.1f)", var6, var7, net.minecraft.util.bt.bN(var5.pn), net.minecraft.util.bt.bN(var5.po))
            }
         );
         if (this.btO.bkd != null && this.btO.bkd.aJ(var1)) {
            net.minecraft.world.chunk.a var9 = this.btO.bkd.aK(var1);
            var8.add("Biome: " + var9.a(var1, this.btO.bkd.awb()).dKn);
            var8.add(
               "Light: " + var9.g(var1, 0) + " (" + var9.b(net.minecraft.world.g.dFp, var1) + " sky, " + var9.b(net.minecraft.world.g.dFq, var1) + " block)"
            );
            net.minecraft.world.e var10 = this.btO.bkd.bg(var1);
            if (this.btO.BR() && this.btO.BS() != null) {
               net.minecraft.entity.player.e var11 = this.btO.BS().amq().m(this.btO.bki.UX());
               if (var11 != null) {
                  net.minecraft.world.e var12 = this.btO.BS().ad(var11.bes, new b(var11));
                  if (var12 != null) {
                     var10 = var12;
                  }
               }
            }

            var8.add(String.format("Local Difficulty: %.2f (Day %d)", var10.avJ(), this.btO.bkd.getWorldTime() / 24000L));
         }

         if (this.btO.bkr != null && this.btO.bkr.JO()) {
            var8.add("Shader: " + this.btO.bkr.JT().Sh());
         }

         if (this.btO.bkA != null && this.btO.bkA.dCK == net.minecraft.util.cf.dCO && this.btO.bkA.dh() != null) {
            b var16 = this.btO.bkA.dh();
            var8.add(String.format("Looking at: %d %d %d", var16.xf(), var16.xg(), var16.xj()));
         }

         return var8;
      }
   }

   protected List<String> FQ() {
      long var1 = Runtime.getRuntime().maxMemory();
      long var3 = Runtime.getRuntime().totalMemory();
      long var5 = Runtime.getRuntime().freeMemory();
      long var7 = var3 - var5;
      ArrayList var9 = Lists.newArrayList(
         new String[]{
            String.format("Java: %s %dbit", System.getProperty("java.version"), this.btO.Ch() ? 64 : 32),
            String.format("Mem: % 2d%% %03d/%03dMB", var7 * 100L / var1, n(var7), n(var1)),
            String.format("Allocated: % 2d%% %03dMB", var3 * 100L / var1, n(var3)),
            "",
            String.format("CPU: %s", OpenGlHelper.Ll()),
            "",
            String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString(7936)),
            GL11.glGetString(7937),
            GL11.glGetString(7938)
         }
      );
      long var10 = net.optifine.util.ac.aKd();
      long var12 = net.optifine.util.ac.aKe();
      String var14 = "Native: " + n(var10) + "/" + n(var12) + "MB";
      var9.add(4, var14);
      if (net.optifine.reflect.g.erp.aEm()) {
         Object var15 = net.optifine.reflect.g.g(net.optifine.reflect.g.ers);
         var9.add("");
         var9.addAll((Collection)net.optifine.reflect.g.g(var15, net.optifine.reflect.g.erp, false));
      }

      if (this.FN()) {
         return var9;
      } else {
         if (this.btO.bkA != null && this.btO.bkA.dCK == net.minecraft.util.cf.dCO && this.btO.bkA.dh() != null) {
            b var20 = this.btO.bkA.dh();
            IBlockState var16 = this.btO.bkd.L(var20);
            if (this.btO.bkd.agZ() != net.minecraft.world.ap.dHY) {
               var16 = var16.dg().a(var16, this.btO.bkd, var20);
            }

            var9.add("");
            var9.add(String.valueOf(Block.aVt.y(var16.dg())));
            UnmodifiableIterator var17 = var16.AH().entrySet().iterator();

            while (var17.hasNext()) {
               Entry var18 = (Entry)var17.next();
               Object var19 = ((Comparable)var18.getValue()).toString();
               if (var18.getValue() == Boolean.TRUE) {
                  var19 = net.minecraft.util.an.dzl + var19;
               } else if (var18.getValue() == Boolean.FALSE) {
                  var19 = net.minecraft.util.an.dzn + var19;
               }

               var9.add(((IProperty)var18.getKey()).getName() + ": " + var19);
            }
         }

         return var9;
      }
   }

   private void FR() {
   }

   private int d(int var1, int var2, int var3, int var4) {
      return var1 < var3 ? this.f(-16711936, -256, (float)var1 / (float)var3) : this.f(-256, -65536, (float)(var1 - var3) / (float)(var4 - var3));
   }

   private int f(int var1, int var2, float var3) {
      int var4 = var1 >> 24 & 0xFF;
      int var5 = var1 >> 16 & 0xFF;
      int var6 = var1 >> 8 & 0xFF;
      int var7 = var1 & 0xFF;
      int var8 = var2 >> 24 & 0xFF;
      int var9 = var2 >> 16 & 0xFF;
      int var10 = var2 >> 8 & 0xFF;
      int var11 = var2 & 0xFF;
      int var12 = net.minecraft.util.bt.F((int)((float)var4 + (float)(var8 - var4) * var3), 0, 255);
      int var13 = net.minecraft.util.bt.F((int)((float)var5 + (float)(var9 - var5) * var3), 0, 255);
      int var14 = net.minecraft.util.bt.F((int)((float)var6 + (float)(var10 - var6) * var3), 0, 255);
      int var15 = net.minecraft.util.bt.F((int)((float)var7 + (float)(var11 - var7) * var3), 0, 255);
      return var12 << 24 | var13 << 16 | var14 << 8 | var15;
   }

   private static long n(long var0) {
      return var0 / 1024L / 1024L;
   }
}
