package net.optifine.shaders.gui;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;
import net.optifine.aw;
import net.optifine.gui.n;
import net.optifine.gui.p;
import net.optifine.shaders.ah;
import net.optifine.shaders.ak;
import org.lwjgl.Sys;

public class f extends bp {
   protected bp eLG;
   protected String boM = "Shaders";
   private final n eLH = new n(this, new p());
   private int eLI = -1;
   private i eLJ;
   private boolean eLK = false;
   private static final float[] eLL = new float[]{0.5F, 0.70710677F, 1.0F, 1.4142135F, 2.0F};
   private static final String[] eLM = new String[]{"0.5x", "0.7x", "1x", "1.5x", "2x"};
   private static final float[] eLN = new float[]{0.0625F, 0.125F, 0.25F};
   private static final String[] eLO = new String[]{"0.5x", "1x", "2x"};
   public static final int eLP = 0;
   public static final int eLQ = 1;
   public static final int eLR = 2;
   public static final int eLS = 3;
   public static final int eLT = 4;

   public f(bp var1, net.minecraft.client.settings.a var2) {
      this.eLG = var1;
   }

   @Override
   public void initGui() {
      this.boM = I18n.b("of.options.shadersTitle");
      if (ah.eGb == null) {
         ah.aFJ();
      }

      byte var1 = 120;
      byte var2 = 20;
      int var3 = this.width - 120 - 10;
      byte var4 = 30;
      byte var5 = 20;
      int var6 = this.width - 120 - 20;
      this.eLJ = new i(this, var6, this.height, 30, this.height - 50, 16);
      this.eLJ.registerScrollButtons(7, 8);
      this.buttonList.add(new b(net.optifine.shaders.config.a.eIU, var3, 30, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eIV, var3, 50, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eIW, var3, 70, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eIX, var3, 90, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eIY, var3, 110, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eIZ, var3, 130, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eJb, var3, 150, 120, 20));
      this.buttonList.add(new b(net.optifine.shaders.config.a.eJc, var3, 170, 120, 20));
      int var7 = Math.min(150, var6 / 2 - 10);
      int var8 = var6 / 4 - var7 / 2;
      int var9 = this.height - 25;
      this.buttonList.add(new GuiButton(201, var8, var9, var7 - 22 + 1, 20, aw.cf("of.options.shaders.shadersFolder")));
      this.buttonList.add(new a(210, var8 + var7 - 22 - 1, var9));
      this.buttonList.add(new GuiButton(202, var6 / 4 * 3 - var7 / 2, this.height - 25, var7, 20, I18n.b("gui.done")));
      this.buttonList.add(new GuiButton(203, var3, this.height - 25, 120, 20, aw.cf("of.options.shaders.shaderOptions")));
      this.Go();
   }

   public void Go() {
      boolean var1 = net.minecraft.src.a.aps();

      for (GuiButton var3 : this.buttonList) {
         if (var3.id != 201 && var3.id != 202 && var3.id != 210 && var3.id != net.optifine.shaders.config.a.eIU.ordinal()) {
            var3.enabled = var1;
         }
      }
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.eLJ.handleMouseInput();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1 instanceof b var2) {
            switch (var2.aJe()) {
               case eIU:
                  ah.aHo();
                  ah.aGj();
                  break;
               case eIV:
                  ah.eGu = !ah.eGu;
                  ah.aGj();
                  aHu.BM();
                  break;
               case eIW:
                  ah.eGv = !ah.eGv;
                  ah.aGj();
                  aHu.BM();
                  break;
               case eIX:
                  float var3 = ah.eGl;
                  float[] var4 = eLL;
                  String[] var5 = eLM;
                  int var6 = a(var3, var4);
                  if (isShiftKeyDown()) {
                     if (--var6 < 0) {
                        var6 = var4.length - 1;
                     }
                  } else if (++var6 >= var4.length) {
                     var6 = 0;
                  }

                  ah.eGl = var4[var6];
                  ah.aGj();
                  ah.aGk();
                  break;
               case eIY:
                  float var7 = ah.eGm;
                  float[] var8 = eLL;
                  String[] var9 = eLM;
                  int var10 = a(var7, var8);
                  if (isShiftKeyDown()) {
                     if (--var10 < 0) {
                        var10 = var8.length - 1;
                     }
                  } else if (++var10 >= var8.length) {
                     var10 = 0;
                  }

                  ah.eGm = var8[var10];
                  ah.aGj();
                  ah.aGl();
                  break;
               case eIZ:
                  float var11 = ah.eGk;
                  float[] var12 = eLN;
                  String[] var13 = eLO;
                  int var14 = a(var11, var12);
                  if (isShiftKeyDown()) {
                     if (--var14 < 0) {
                        var14 = var12.length - 1;
                     }
                  } else if (++var14 >= var12.length) {
                     var14 = 0;
                  }

                  ah.eGk = var12[var14];
                  ah.aGj();
                  break;
               case eJb:
                  ah.eGx.aIe();
                  ah.aGj();
                  break;
               case eJc:
                  ah.eGw.aIe();
                  ah.aFU();
                  ah.aGj();
                  aHu.BM();
                  break;
               case eJe:
                  ah.eGi = !ah.eGi;
                  break;
               case eJa:
                  ah.eGj = !ah.eGj;
                  break;
               case eJg:
                  ah.eGn = (ah.eGn + 1) % 3;
                  ah.eGo = ah.eGp = ah.eGn;
                  var1.displayString = "Tex Min: " + ah.eGB[ah.eGn];
                  ak.aHX();
                  break;
               case eJk:
                  ah.eGr = (ah.eGr + 1) % 2;
                  var1.displayString = "Tex_n Mag: " + ah.eGC[ah.eGr];
                  ak.aHX();
                  break;
               case eJl:
                  ah.eGs = (ah.eGs + 1) % 2;
                  var1.displayString = "Tex_s Mag: " + ah.eGC[ah.eGs];
                  ak.aHX();
                  break;
               case eJf:
                  ah.eGt = !ah.eGt;
                  var1.displayString = "ShadowClipFrustrum: " + cT(ah.eGt);
                  ak.aHX();
            }

            var2.aJf();
         } else {
            switch (var1.id) {
               case 201:
                  switch (aJl()) {
                     case 1:
                        String var19 = String.format("cmd.exe /C start \"Open file\" \"%s\"", ah.eGM.getAbsolutePath());

                        try {
                           Runtime.getRuntime().exec(var19);
                           return;
                        } catch (IOException var18) {
                           var18.printStackTrace();
                           break;
                        }
                     case 2:
                        try {
                           Runtime.getRuntime().exec(new String[]{"/usr/bin/open", ah.eGM.getAbsolutePath()});
                           return;
                        } catch (IOException var17) {
                           var17.printStackTrace();
                        }
                  }

                  boolean var20 = false;

                  try {
                     Class var22 = Class.forName("java.awt.Desktop");
                     Object var24 = var22.getMethod("getDesktop").invoke(null);
                     var22.getMethod("browse", URI.class).invoke(var24, new File(aHu.bkD, "shaderpacks").toURI());
                  } catch (Throwable var16) {
                     var16.printStackTrace();
                     var20 = true;
                  }

                  if (var20) {
                     net.minecraft.src.a.fQ("Opening via system class!");
                     Sys.openURL("file://" + ah.eGM.getAbsolutePath());
                  }
                  break;
               case 202:
                  ah.aFK();
                  this.eLK = true;
                  aHu.a(this.eLG);
                  break;
               case 203:
                  e var21 = new e(this, net.minecraft.src.a.apt());
                  net.minecraft.src.a.BL().a(var21);
                  break;
               case 210:
                  try {
                     Class var23 = Class.forName("java.awt.Desktop");
                     Object var25 = var23.getMethod("getDesktop").invoke(null);
                     var23.getMethod("browse", URI.class).invoke(var25, new URI("http://optifine.net/shaderPacks"));
                  } catch (Throwable var15) {
                     var15.printStackTrace();
                  }
               case 204:
               case 205:
               case 206:
               case 207:
               case 208:
               case 209:
               default:
                  this.eLJ.actionPerformed(var1);
            }
         }
      }
   }

   @Override
   public void onGuiClosed() {
      super.onGuiClosed();
      if (!this.eLK) {
         ah.aFK();
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.eLJ.drawScreen(var1, var2, var3);
      if (this.eLI <= 0) {
         this.eLJ.aJm();
         this.eLI += 20;
      }

      this.drawCenteredString(this.fontRendererObj, this.boM + " ", this.width / 2, 15, 16777215);
      String var4 = "OpenGL: " + ah.eBh + ", " + ah.eBi + ", " + ah.eBj;
      int var5 = this.fontRendererObj.bQ(var4);
      if (var5 < this.width - 5) {
         this.drawCenteredString(this.fontRendererObj, var4, this.width / 2, this.height - 40, 8421504);
      } else {
         this.drawString(this.fontRendererObj, var4, 5, this.height - 40, 8421504);
      }

      super.drawScreen(var1, var2, var3);
      this.eLH.b(var1, var2, this.buttonList);
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      this.eLI--;
   }

   public net.minecraft.client.d aJk() {
      return aHu;
   }

   public void drawCenteredString(String var1, int var2, int var3, int var4) {
      this.drawCenteredString(this.fontRendererObj, var1, var2, var3, var4);
   }

   public static String cT(boolean var0) {
      String var1 = aw.aCn();
      String var2 = aw.aCo();
      return var0 ? var1 : var2;
   }

   public static String kn(int var0) {
      return var0 == 2 ? "FXAA 2x" : (var0 == 4 ? "FXAA 4x" : aw.aCo());
   }

   public static String a(float var0, float[] var1, String[] var2) {
      int var3 = a(var0, var1);
      return var2[var3];
   }

   public static int a(float var0, float[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         float var3 = var1[var2];
         if (var3 >= var0) {
            return var2;
         }
      }

      return var1.length - 1;
   }

   public static String cl(float var0) {
      return a(var0, eLL, eLM);
   }

   public static String cm(float var0) {
      return a(var0, eLN, eLO);
   }

   public static int aJl() {
      String var0 = System.getProperty("os.name").toLowerCase();
      return var0.contains("win")
         ? 1
         : (
            var0.contains("mac")
               ? 2
               : (var0.contains("solaris") ? 3 : (var0.contains("sunos") ? 3 : (var0.contains("linux") ? 4 : (var0.contains("unix") ? 4 : 0))))
         );
   }
}
