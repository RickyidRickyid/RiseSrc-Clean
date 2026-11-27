package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.c;

public class cs extends net.optifine.gui.l {
   private final bp bxa;
   protected String boM = "Video Settings";
   private final net.minecraft.client.settings.a bxb;
   private static final c[] bxc = new c[]{c.cns, c.cnm, c.cnt, c.cnp, c.coc, c.cnn, c.cnu, c.cnE, c.cnk, c.cnM, c.cpb, c.cpa};
   private final net.optifine.gui.n bxd = new net.optifine.gui.n(this, new net.optifine.gui.q());

   public cs(bp var1, net.minecraft.client.settings.a var2) {
      this.bxa = var1;
      this.bxb = var2;
   }

   @Override
   public void initGui() {
      this.boM = I18n.b("options.videoTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < bxc.length; var1++) {
         c var2 = bxc[var1];
         if (var2 != null) {
            int var3 = this.width / 2 - 155 + var1 % 2 * 160;
            int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
            if (var2.RH()) {
               this.buttonList.add(new net.optifine.gui.g(var2.RJ(), var3, var4, var2));
            } else {
               this.buttonList.add(new net.optifine.gui.f(var2.RJ(), var3, var4, var2, this.bxb.c(var2)));
            }
         }
      }

      int var5 = this.height / 6 + 21 * (bxc.length / 2) - 12;
      int var9 = 0;
      var9 = this.width / 2 - 155 + 0;
      this.buttonList.add(new as(231, var9, var5, net.optifine.aw.cf("of.options.shaders")));
      var9 = this.width / 2 - 155 + 160;
      this.buttonList.add(new as(202, var9, var5, net.optifine.aw.cf("of.options.quality")));
      var5 += 21;
      var9 = this.width / 2 - 155 + 0;
      this.buttonList.add(new as(201, var9, var5, net.optifine.aw.cf("of.options.details")));
      var9 = this.width / 2 - 155 + 160;
      this.buttonList.add(new as(212, var9, var5, net.optifine.aw.cf("of.options.performance")));
      var5 += 21;
      var9 = this.width / 2 - 155 + 0;
      this.buttonList.add(new as(211, var9, var5, net.optifine.aw.cf("of.options.animations")));
      var9 = this.width / 2 - 155 + 160;
      this.buttonList.add(new as(222, var9, var5, net.optifine.aw.cf("of.options.other")));
      var5 += 21;
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      this.a(var1, 1);
   }

   @Override
   protected void a(GuiButton var1) {
      if (var1.id == c.cnu.ordinal()) {
         this.a(var1, -1);
      }
   }

   private void a(GuiButton var1, int var2) {
      if (var1.enabled) {
         int var3 = this.bxb.clw;
         if (var1.id < 200 && var1 instanceof as) {
            this.bxb.a(((as)var1).FM(), var2);
            var1.displayString = this.bxb.c(c.dZ(var1.id));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.bxa);
         }

         if (this.bxb.clw != var3) {
            ScaledResolution var4 = new ScaledResolution(aHu);
            int var5 = var4.getScaledWidth();
            int var6 = var4.getScaledHeight();
            this.setWorldAndResolution(aHu, var5, var6);
         }

         if (var1.id == 201) {
            aHu.aLB.Rw();
            net.optifine.gui.d var7 = new net.optifine.gui.d(this, this.bxb);
            aHu.a(var7);
         }

         if (var1.id == 202) {
            aHu.aLB.Rw();
            net.optifine.gui.j var8 = new net.optifine.gui.j(this, this.bxb);
            aHu.a(var8);
         }

         if (var1.id == 211) {
            aHu.aLB.Rw();
            net.optifine.gui.a var9 = new net.optifine.gui.a(this, this.bxb);
            aHu.a(var9);
         }

         if (var1.id == 212) {
            aHu.aLB.Rw();
            net.optifine.gui.i var10 = new net.optifine.gui.i(this, this.bxb);
            aHu.a(var10);
         }

         if (var1.id == 222) {
            aHu.aLB.Rw();
            net.optifine.gui.h var11 = new net.optifine.gui.h(this, this.bxb);
            aHu.a(var11);
         }

         if (var1.id == 231) {
            if (net.minecraft.src.a.aoU() || net.minecraft.src.a.aoV()) {
               net.minecraft.src.a.X(net.optifine.aw.cf("of.message.shaders.aa1"), net.optifine.aw.cf("of.message.shaders.aa2"));
               return;
            }

            if (net.minecraft.src.a.aoS()) {
               net.minecraft.src.a.X(net.optifine.aw.cf("of.message.shaders.af1"), net.optifine.aw.cf("of.message.shaders.af2"));
               return;
            }

            if (net.minecraft.src.a.apq()) {
               net.minecraft.src.a.X(net.optifine.aw.cf("of.message.shaders.fr1"), net.optifine.aw.cf("of.message.shaders.fr2"));
               return;
            }

            if (net.minecraft.src.a.apt().cjR) {
               net.minecraft.src.a.X(net.optifine.aw.cf("of.message.shaders.an1"), net.optifine.aw.cf("of.message.shaders.an2"));
               return;
            }

            aHu.aLB.Rw();
            net.optifine.shaders.gui.f var12 = new net.optifine.shaders.gui.f(this, this.bxb);
            aHu.a(var12);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.boM, this.width / 2, 15, 16777215);
      String var4 = net.minecraft.src.a.getVersion();
      String var5 = "HD_U";
      if ("HD_U".equals("HD")) {
         var4 = "OptiFine HD L5";
      }

      if ("HD_U".equals("HD_U")) {
         var4 = "OptiFine HD L5 Ultra";
      }

      if ("HD_U".equals("L")) {
         var4 = "OptiFine L5 Light";
      }

      this.drawString(this.fontRendererObj, var4, 2, this.height - 10, 8421504);
      String var6 = "Minecraft 1.8.9";
      int var7 = this.fontRendererObj.bQ("Minecraft 1.8.9");
      this.drawString(this.fontRendererObj, "Minecraft 1.8.9", this.width - var7 - 2, this.height - 10, 8421504);
      super.drawScreen(var1, var2, var3);
      this.bxd.b(var1, var2, this.buttonList);
   }

   public static int b(GuiButton var0) {
      return var0.width;
   }

   public static int c(GuiButton var0) {
      return var0.height;
   }

   public static void a(bp var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var0.drawGradientRect(var1, var2, var3, var4, var5, var6);
   }

   public static String a(f var0) {
      return var0.bov.getText();
   }
}
