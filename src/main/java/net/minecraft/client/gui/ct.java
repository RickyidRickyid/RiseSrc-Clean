package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Random;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.MusicTicker$MusicType;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ct extends bp {
   private static final Logger bxe = LogManager.getLogger();
   private static final ResourceLocation bxf = new ResourceLocation("textures/gui/title/minecraft.png");
   private static final ResourceLocation bxg = new ResourceLocation("textures/misc/vignette.png");
   private int bxh;
   private List<String> bxi;
   private int bxj;
   private final float bxk = 0.5F;

   @Override
   public void updateScreen() {
      MusicTicker var1 = aHu.BD();
      SoundHandler var2 = aHu.Cj();
      if (this.bxh == 0) {
         var1.Da();
         var1.a(MusicTicker$MusicType.blQ);
         var2.Do();
      }

      var2.jR();
      this.bxh++;
      float var3 = (float)(this.bxj + this.height + this.height + 24) / 0.5F;
      if ((float)this.bxh > var3) {
         this.GY();
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         this.GY();
      }
   }

   private void GY() {
      aHu.bki.bnB.u(new net.minecraft.network.play.client.z(net.minecraft.network.play.client.aa.dff));
      aHu.a(null);
   }

   @Override
   public boolean doesGuiPauseGame() {
      return true;
   }

   @Override
   public void initGui() {
      if (this.bxi == null) {
         this.bxi = Lists.newArrayList();

         try {
            String var1 = "";
            String var2 = "" + net.minecraft.util.an.dzq + net.minecraft.util.an.dzs + net.minecraft.util.an.dzl + net.minecraft.util.an.dzm;
            short var3 = 274;
            InputStream var4 = aHu.Cd().v(new ResourceLocation("texts/end.txt")).getInputStream();
            BufferedReader var5 = new BufferedReader(new InputStreamReader(var4, Charsets.UTF_8));
            Random var6 = new Random(8124371L);

            while ((var1 = var5.readLine()) != null) {
               var1 = var1.replaceAll("PLAYERNAME", aHu.BX().bX());

               while (var1.contains(var2)) {
                  int var9 = var1.indexOf(var2);
                  Object var7 = var1.substring(0, var9);
                  String var8 = var1.substring(var9 + var2.length());
                  var1 = var7 + net.minecraft.util.an.dzq + net.minecraft.util.an.dzs + "XXXXXXXX".substring(0, var6.nextInt(4) + 3) + var8;
               }

               this.bxi.addAll(aHu.fontRendererObj.m(var1, 274));
               this.bxi.add("");
            }

            var4.close();

            for (int var18 = 0; var18 < 8; var18++) {
               this.bxi.add("");
            }

            var4 = aHu.Cd().v(new ResourceLocation("texts/credits.txt")).getInputStream();
            var5 = new BufferedReader(new InputStreamReader(var4, Charsets.UTF_8));

            while ((var1 = var5.readLine()) != null) {
               var1 = var1.replaceAll("PLAYERNAME", aHu.BX().bX());
               var1 = var1.replaceAll("\t", "    ");
               this.bxi.addAll(aHu.fontRendererObj.m(var1, 274));
               this.bxi.add("");
            }

            var4.close();
            this.bxj = this.bxi.size() * 12;
         } catch (Exception var10) {
            bxe.error("Couldn't load credits", (Throwable)var10);
         }
      }
   }

   private void g(int var1, int var2, float var3) {
      Tessellator var4 = Tessellator.LU();
      WorldRenderer var5 = var4.LV();
      aHu.Cc().a(Gui.optionsBackground);
      var5.a(7, DefaultVertexFormats.cfg);
      int var6 = this.width;
      float var7 = 0.0F - ((float)this.bxh + var3) * 0.5F * 0.5F;
      float var8 = (float)this.height - ((float)this.bxh + var3) * 0.5F * 0.5F;
      float var9 = 0.015625F;
      float var10 = ((float)this.bxh + var3 - 0.0F) * 0.02F;
      float var11 = (float)(this.bxj + this.height + this.height + 24) / 0.5F;
      float var12 = (var11 - 20.0F - ((float)this.bxh + var3)) * 0.005F;
      if (var12 < var10) {
         var10 = var12;
      }

      if (var10 > 1.0F) {
         var10 = 1.0F;
      }

      var10 *= var10;
      var10 = var10 * 96.0F / 255.0F;
      var5.H(0.0, (double)this.height, (double)zLevel).s(0.0, (double)(var7 * 0.015625F)).g(var10, var10, var10, 1.0F).Mj();
      var5.H((double)var6, (double)this.height, (double)zLevel)
         .s((double)((float)var6 * 0.015625F), (double)(var7 * 0.015625F))
         .g(var10, var10, var10, 1.0F)
         .Mj();
      var5.H((double)var6, 0.0, (double)zLevel).s((double)((float)var6 * 0.015625F), (double)(var8 * 0.015625F)).g(var10, var10, var10, 1.0F).Mj();
      var5.H(0.0, 0.0, (double)zLevel).s(0.0, (double)(var8 * 0.015625F)).g(var10, var10, var10, 1.0F).Mj();
      var4.qu();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.g(var1, var2, var3);
      Tessellator var4 = Tessellator.LU();
      WorldRenderer var5 = var4.LV();
      short var6 = 274;
      int var7 = this.width / 2 - 137;
      int var8 = this.height + 50;
      float var9 = -((float)this.bxh + var3) * 0.5F;
      GlStateManager.KH();
      GlStateManager.j(0.0F, var9, 0.0F);
      aHu.Cc().a(bxf);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.drawTexturedModalRect((float)var7, var8, 0, 0, 155, 44);
      this.drawTexturedModalRect((float)(var7 + 155), var8, 0, 45, 155, 44);
      int var10 = var8 + 200;

      for (int var11 = 0; var11 < this.bxi.size(); var11++) {
         if (var11 == this.bxi.size() - 1) {
            float var12 = (float)var10 + var9 - (float)(this.height / 2 - 6);
            if (var12 < 0.0F) {
               GlStateManager.j(0.0F, -var12, 0.0F);
            }
         }

         if ((float)var10 + var9 + 12.0F + 8.0F > 0.0F && (float)var10 + var9 < (float)this.height) {
            String var14 = this.bxi.get(var11);
            if (var14.startsWith("[C]")) {
               this.fontRendererObj
                  .b(var14.substring(3), (double)((float)(var7 + (274 - this.fontRendererObj.bQ(var14.substring(3))) / 2)), (double)((float)var10), 16777215);
            } else {
               this.fontRendererObj.aLj.setSeed((long)var11 * 4238972211L + (long)(this.bxh / 4));
               this.fontRendererObj.b(var14, (double)((float)var7), (double)((float)var10), 16777215);
            }
         }

         var10 += 12;
      }

      GlStateManager.KI();
      aHu.Cc().a(bxg);
      GlStateManager.uk();
      GlStateManager.R(0, 769);
      int var13 = this.width;
      int var15 = this.height;
      var5.a(7, DefaultVertexFormats.cfg);
      var5.H(0.0, (double)var15, (double)zLevel).s(0.0, 1.0).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var5.H((double)var13, (double)var15, (double)zLevel).s(1.0, 1.0).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var5.H((double)var13, 0.0, (double)zLevel).s(1.0, 0.0).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var5.H(0.0, 0.0, (double)zLevel).s(0.0, 0.0).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var4.qu();
      GlStateManager.ul();
      super.drawScreen(var1, var2, var3);
   }
}
