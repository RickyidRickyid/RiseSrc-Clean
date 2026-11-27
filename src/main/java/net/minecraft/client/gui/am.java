package net.minecraft.client.gui;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import hackclient.rise.aeh;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.c;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.demo.b;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class am extends bp implements aeh, cv {
   private static final AtomicInteger bsr = new AtomicInteger(0);
   private static final Logger bss = LogManager.getLogger();
   private static final Random bst = new Random();
   private final float bsu;
   private String bsv;
   private GuiButton bsw;
   private int bsx;
   private DynamicTexture bsy;
   private final boolean bsz = true;
   private final Object bsA = new Object();
   private String bsB;
   private String bsC;
   private String bsD;
   private static final ResourceLocation bsE = new ResourceLocation("texts/splashes.txt");
   private static final ResourceLocation bsF = new ResourceLocation("textures/gui/title/minecraft.png");
   private static final ResourceLocation[] bsG = new ResourceLocation[]{
      new ResourceLocation("textures/gui/title/background/panorama_0.png"),
      new ResourceLocation("textures/gui/title/background/panorama_1.png"),
      new ResourceLocation("textures/gui/title/background/panorama_2.png"),
      new ResourceLocation("textures/gui/title/background/panorama_3.png"),
      new ResourceLocation("textures/gui/title/background/panorama_4.png"),
      new ResourceLocation("textures/gui/title/background/panorama_5.png")
   };
   public static final String bsH = "Please click " + net.minecraft.util.an.dzv + "here" + net.minecraft.util.an.dzx + " for more information.";
   private int bsI;
   private int bsJ;
   private int bsK;
   private int bsL;
   private int bsM;
   private int bsN;
   private ResourceLocation bsO;
   private final boolean bsP;
   private bp bsQ;
   private GuiButton bsR;
   private bp bsS;

   public am() {
      this.bsC = bsH;
      this.bsP = false;
      this.bsv = "missingno";
      BufferedReader var1 = null;

      try {
         ArrayList var2 = Lists.newArrayList();
         var1 = new BufferedReader(new InputStreamReader(net.minecraft.client.d.BL().Cd().v(bsE).getInputStream(), Charsets.UTF_8));

         String var3;
         while ((var3 = var1.readLine()) != null) {
            var3 = var3.trim();
            if (!var3.isEmpty()) {
               var2.add(var3);
            }
         }

         if (!var2.isEmpty()) {
            do {
               this.bsv = (String)var2.get(bst.nextInt(var2.size()));
            } while (this.bsv.hashCode() == 125780783);
         }
      } catch (IOException var12) {
      } finally {
         if (var1 != null) {
            try {
               var1.close();
            } catch (IOException var11) {
            }
         }
      }

      this.bsu = bst.nextFloat();
      this.bsB = "";
      if (!GLContext.getCapabilities().OpenGL20 && !OpenGlHelper.Ld()) {
         this.bsB = I18n.b("title.oldgl1");
         this.bsC = I18n.b("title.oldgl2");
         this.bsD = "https://help.mojang.com/customer/portal/articles/325948?ref=game";
      }
   }

   private boolean Fw() {
      return net.minecraft.client.d.BL().aLB.b(c.cnP) && this.bsQ != null;
   }

   @Override
   public void updateScreen() {
      this.bsx++;
      if (this.Fw()) {
         this.bsQ.updateScreen();
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   protected void keyTyped(char var1, int var2) {
   }

   @Override
   public void initGui() {
      this.bsy = new DynamicTexture(256, 256);
      this.bsO = aHu.Cc().a("background", this.bsy);
      Calendar var1 = Calendar.getInstance();
      var1.setTime(new Date());
      if (var1.get(2) + 1 == 12 && var1.get(5) == 24) {
         this.bsv = "Merry X-mas!";
      } else if (var1.get(2) + 1 == 1 && var1.get(5) == 1) {
         this.bsv = "Happy new year!";
      } else if (var1.get(2) + 1 == 10 && var1.get(5) == 31) {
         this.bsv = "OOoooOOOoooo! Spooky!";
      }

      byte var2 = 24;
      int var3 = this.height / 4 + 48;
      if (aHu.BF()) {
         this.x(var3, 24);
      } else {
         this.w(var3, 24);
      }

      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, var3 + 72 + 12, 98, 20, I18n.b("menu.options")));
      this.buttonList.add(new GuiButton(4, this.width / 2 + 2, var3 + 72 + 12, 98, 20, I18n.b("menu.quit")));
      this.buttonList.add(new d(5, this.width / 2 - 124, var3 + 72 + 12));
      synchronized (this.bsA) {
         this.bsJ = this.fontRendererObj.bQ(this.bsB);
         this.bsI = this.fontRendererObj.bQ(this.bsC);
         int var5 = Math.max(this.bsJ, this.bsI);
         this.bsK = (this.width - var5) / 2;
         this.bsL = this.buttonList.get(0).yPosition - 24;
         this.bsM = this.bsK + var5;
         this.bsN = this.bsL + 24;
      }

      aHu.S(false);
      if (this.Fw()) {
         this.bsQ.func_183500_a(this.width, this.height);
         this.bsQ.initGui();
      }
   }

   private void w(int var1, int var2) {
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, var1, I18n.b("menu.singleplayer")));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, var1 + var2 * 1, I18n.b("menu.multiplayer")));
      if (net.optifine.reflect.g.etj.aEm()) {
         this.buttonList.add(new GuiButton(14, this.width / 2 + 2, var1 + var2 * 2, 98, 20, "Login"));
         this.buttonList.add(this.bsR = new GuiButton(6, this.width / 2 - 100, var1 + var2 * 2, 98, 20, I18n.b("fml.menu.mods")));
      } else {
         this.buttonList.add(new GuiButton(14, this.width / 2 - 100, var1 + var2 * 2, "Login"));
      }
   }

   private void x(int var1, int var2) {
      this.buttonList.add(new GuiButton(11, this.width / 2 - 100, var1, I18n.b("menu.playdemo")));
      this.buttonList.add(this.bsw = new GuiButton(12, this.width / 2 - 100, var1 + var2 * 1, I18n.b("menu.resetdemo")));
      net.minecraft.world.storage.c var3 = aHu.Bn();
      net.minecraft.world.storage.o var4 = var3.gM("Demo_World");
      if (var4 == null) {
         this.bsw.enabled = false;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         aHu.a(new au(this, aHu.aLB));
      }

      if (var1.id == 5) {
         aHu.a(new af(this, aHu.aLB, aHu.Cf()));
      }

      if (var1.id == 1) {
         aHu.a(new ce(this));
      }

      if (var1.id == 2) {
         aHu.a(new aq(this));
      }

      if (var1.id == 4) {
         aHu.Bv();
      }

      if (var1.id == 6 && net.optifine.reflect.g.etj.aEm()) {
         aHu.a((bp)net.optifine.reflect.g.b(net.optifine.reflect.g.etj, this));
      }

      if (var1.id == 11) {
         aHu.a("Demo_World", "Demo_World", b.dNu);
      }

      if (var1.id == 12) {
         net.minecraft.world.storage.c var2 = aHu.Bn();
         net.minecraft.world.storage.o var3 = var2.gM("Demo_World");
         if (var3 != null) {
            cu var4 = ce.a(this, var3.alZ(), 12);
            aHu.a(var4);
         }
      }
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var1 && var2 == 12) {
         net.minecraft.world.storage.c var6 = aHu.Bn();
         var6.ayH();
         var6.gO("Demo_World");
         aHu.a(this);
      } else if (var2 == 13) {
         if (var1) {
            try {
               Class var3 = Class.forName("java.awt.Desktop");
               Object var4 = var3.getMethod("getDesktop").invoke(null);
               var3.getMethod("browse", URI.class).invoke(var4, new URI(this.bsD));
            } catch (Throwable var5) {
               bss.error("Couldn't open link", var5);
            }
         }

         aHu.a(this);
      }
   }

   private void d(int var1, int var2, float var3) {
      Tessellator var4 = Tessellator.LU();
      WorldRenderer var5 = var4.LV();
      GlStateManager.cR(5889);
      GlStateManager.KH();
      GlStateManager.KG();
      Project.gluPerspective(120.0F, 1.0F, 0.05F, 10.0F);
      GlStateManager.cR(5888);
      GlStateManager.KH();
      GlStateManager.KG();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.d(180.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(90.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.uk();
      GlStateManager.Kk();
      GlStateManager.Ku();
      GlStateManager.ao(false);
      GlStateManager.h(770, 771, 1, 0);
      byte var6 = 8;
      int var7 = 64;
      net.optifine.ak var8 = net.optifine.aj.aBE();
      if (var8 != null) {
         var7 = var8.aBH();
      }

      for (int var9 = 0; var9 < var7; var9++) {
         GlStateManager.KH();
         float var10 = ((float)(var9 % 8) / 8.0F - 0.5F) / 64.0F;
         float var11 = ((float)(var9 / 8) / 8.0F - 0.5F) / 64.0F;
         float var12 = 0.0F;
         GlStateManager.j(var10, var11, 0.0F);
         GlStateManager.d(net.minecraft.util.bt.bx(((float)this.bsx + var3) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(-((float)this.bsx + var3) * 0.1F, 0.0F, 1.0F, 0.0F);

         for (int var13 = 0; var13 < 6; var13++) {
            GlStateManager.KH();
            if (var13 == 1) {
               GlStateManager.d(90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 2) {
               GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 3) {
               GlStateManager.d(-90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 4) {
               GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var13 == 5) {
               GlStateManager.d(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            ResourceLocation[] var14 = bsG;
            if (var8 != null) {
               var14 = var8.aBG();
            }

            aHu.Cc().a(var14[var13]);
            var5.a(7, DefaultVertexFormats.cfg);
            int var15 = 255 / (var9 + 1);
            float var16 = 0.0F;
            var5.H(-1.0, -1.0, 1.0).s(0.0, 0.0).s(255, 255, 255, var15).Mj();
            var5.H(1.0, -1.0, 1.0).s(1.0, 0.0).s(255, 255, 255, var15).Mj();
            var5.H(1.0, 1.0, 1.0).s(1.0, 1.0).s(255, 255, 255, var15).Mj();
            var5.H(-1.0, 1.0, 1.0).s(0.0, 1.0).s(255, 255, 255, var15).Mj();
            var4.qu();
            GlStateManager.KI();
         }

         GlStateManager.KI();
         GlStateManager.a(true, true, true, false);
      }

      var5.I(0.0, 0.0, 0.0);
      GlStateManager.a(true, true, true, true);
      GlStateManager.cR(5889);
      GlStateManager.KI();
      GlStateManager.cR(5888);
      GlStateManager.KI();
      GlStateManager.ao(true);
      GlStateManager.Kt();
      GlStateManager.Kq();
   }

   private void S(float var1) {
      aHu.Cc().a(this.bsO);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, 256, 256);
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.a(true, true, true, false);
      Tessellator var2 = Tessellator.LU();
      WorldRenderer var3 = var2.LV();
      var3.a(7, DefaultVertexFormats.cfg);
      GlStateManager.Kk();
      byte var4 = 3;
      int var5 = 3;
      net.optifine.ak var6 = net.optifine.aj.aBE();
      if (var6 != null) {
         var5 = var6.aBI();
      }

      for (int var7 = 0; var7 < var5; var7++) {
         float var8 = 1.0F / (float)(var7 + 1);
         int var9 = this.width;
         int var10 = this.height;
         float var11 = (float)(var7 - 1) / 256.0F;
         var3.H((double)var9, (double)var10, (double)zLevel).s((double)(0.0F + var11), 1.0).g(1.0F, 1.0F, 1.0F, var8).Mj();
         var3.H((double)var9, 0.0, (double)zLevel).s((double)(1.0F + var11), 1.0).g(1.0F, 1.0F, 1.0F, var8).Mj();
         var3.H(0.0, 0.0, (double)zLevel).s((double)(1.0F + var11), 0.0).g(1.0F, 1.0F, 1.0F, var8).Mj();
         var3.H(0.0, (double)var10, (double)zLevel).s((double)(0.0F + var11), 0.0).g(1.0F, 1.0F, 1.0F, var8).Mj();
      }

      var2.qu();
      GlStateManager.uf();
      GlStateManager.a(true, true, true, true);
   }

   private void e(int var1, int var2, float var3) {
      aHu.Bi().Sa();
      GlStateManager.i(0, 0, 256, 256);
      this.d(var1, var2, var3);
      this.S(var3);
      int var4 = 3;
      net.optifine.ak var5 = net.optifine.aj.aBE();
      if (var5 != null) {
         var4 = var5.aBJ();
      }

      for (int var6 = 0; var6 < var4; var6++) {
         this.S(var3);
         this.S(var3);
      }

      aHu.Bi().aA(true);
      GlStateManager.i(0, 0, aHu.bjX, aHu.bjY);
      float var13 = this.width > this.height ? 120.0F / (float)this.width : 120.0F / (float)this.height;
      float var7 = (float)this.height * var13 / 256.0F;
      float var8 = (float)this.width * var13 / 256.0F;
      int var9 = this.width;
      int var10 = this.height;
      Tessellator var11 = Tessellator.LU();
      WorldRenderer var12 = var11.LV();
      var12.a(7, DefaultVertexFormats.cfg);
      var12.H(0.0, (double)var10, (double)zLevel).s((double)(0.5F - var7), (double)(0.5F + var8)).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var12.H((double)var9, (double)var10, (double)zLevel).s((double)(0.5F - var7), (double)(0.5F - var8)).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var12.H((double)var9, 0.0, (double)zLevel).s((double)(0.5F + var7), (double)(0.5F - var8)).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var12.H(0.0, 0.0, (double)zLevel).s((double)(0.5F + var7), (double)(0.5F + var8)).g(1.0F, 1.0F, 1.0F, 1.0F).Mj();
      var11.qu();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      GlStateManager.Kk();
      this.e(var1, var2, var3);
      GlStateManager.uf();
      short var4 = 274;
      int var5 = this.width / 2 - 137;
      byte var6 = 30;
      int var7 = -2130706433;
      int var8 = 16777215;
      int var9 = 0;
      int var10 = Integer.MIN_VALUE;
      net.optifine.ak var11 = net.optifine.aj.aBE();
      if (var11 != null) {
         var7 = var11.aBK();
         var8 = var11.aBL();
         var9 = var11.aBM();
         var10 = var11.aBN();
      }

      if (var7 != 0 || var8 != 0) {
         this.drawGradientRect(0, 0, this.width, this.height, var7, var8);
      }

      if (var9 != 0 || var10 != 0) {
         this.drawGradientRect(0, 0, this.width, this.height, var9, var10);
      }

      aHu.Cc().a(bsF);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      if ((double)this.bsu < 1.0E-4) {
         this.drawTexturedModalRect((float)(var5 + 0), 30, 0, 0, 99, 44);
         this.drawTexturedModalRect((float)(var5 + 99), 30, 129, 0, 27, 44);
         this.drawTexturedModalRect((float)(var5 + 99 + 26), 30, 126, 0, 3, 44);
         this.drawTexturedModalRect((float)(var5 + 99 + 26 + 3), 30, 99, 0, 26, 44);
         this.drawTexturedModalRect((float)(var5 + 155), 30, 0, 45, 155, 44);
      } else {
         this.drawTexturedModalRect((float)(var5 + 0), 30, 0, 0, 155, 44);
         this.drawTexturedModalRect((float)(var5 + 155), 30, 0, 45, 155, 44);
      }

      GlStateManager.KH();
      GlStateManager.j((float)(this.width / 2 + 90), 70.0F, 0.0F);
      GlStateManager.d(-20.0F, 0.0F, 0.0F, 1.0F);
      float var12 = 1.8F
         - net.minecraft.util.bt.bz(net.minecraft.util.bt.bx((float)(net.minecraft.client.d.BV() % 1000L) / 1000.0F * (float) Math.PI * 2.0F) * 0.1F);
      var12 = var12 * 100.0F / (float)(this.fontRendererObj.bQ(this.bsv) + 32);
      GlStateManager.i(var12, var12, var12);
      this.drawCenteredString(this.fontRendererObj, this.bsv, 0, -8, -256);
      GlStateManager.KI();
      String var13 = "Minecraft 1.8.9";
      if (aHu.BF()) {
         var13 = var13 + " Demo";
      }

      if (net.optifine.reflect.g.erp.aEm()) {
         Object var14 = net.optifine.reflect.g.g(net.optifine.reflect.g.ers);
         List var15 = Lists.reverse((List)net.optifine.reflect.g.g(var14, net.optifine.reflect.g.erp, true));

         for (int var16 = 0; var16 < var15.size(); var16++) {
            String var17 = (String)var15.get(var16);
            if (!Strings.isNullOrEmpty(var17)) {
               this.drawString(this.fontRendererObj, var17, 2, this.height - (10 + var16 * (RiseFontRenderer.aLi + 1)), 16777215);
            }
         }

         if (net.optifine.reflect.g.esD.aEm()) {
            net.optifine.reflect.g.g(net.optifine.reflect.g.esD, this, this.fontRendererObj, this.width, this.height);
         }
      } else {
         this.drawString(this.fontRendererObj, var13, 2, this.height - 10, -1);
      }

      String var19 = "Copyright Mojang AB. Do not distribute!";
      this.drawString(
         this.fontRendererObj,
         "Copyright Mojang AB. Do not distribute!",
         this.width - this.fontRendererObj.bQ("Copyright Mojang AB. Do not distribute!") - 2,
         this.height - 10,
         -1
      );
      if (this.bsB != null && this.bsB.length() > 0) {
         drawRect(this.bsK - 2, this.bsL - 2, this.bsM + 2, this.bsN - 1, 1428160512);
         this.drawString(this.fontRendererObj, this.bsB, this.bsK, this.bsL, -1);
         this.drawString(this.fontRendererObj, this.bsC, (this.width - this.bsI) / 2, this.buttonList.get(0).yPosition - 12, -1);
      }

      ajk.aTW.a(ajo.aUd, var3, null);
      super.drawScreen(var1, var2, var3);
      if (this.Fw()) {
         this.bsQ.drawScreen(var1, var2, var3);
      }

      if (this.bsS != null) {
         this.bsS.drawScreen(var1, var2, var3);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      synchronized (this.bsA) {
         if (this.bsB.length() > 0 && var1 >= this.bsK && var1 <= this.bsM && var2 >= this.bsL && var2 <= this.bsN) {
            i var5 = new i(this, this.bsD, 13, true);
            var5.EM();
            aHu.a(var5);
         }
      }

      if (this.Fw()) {
         this.bsQ.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void onGuiClosed() {
      if (this.bsQ != null) {
         this.bsQ.onGuiClosed();
      }
   }
}
