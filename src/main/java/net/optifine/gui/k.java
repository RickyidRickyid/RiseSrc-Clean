package net.optifine.gui;

import com.mojang.authlib.exceptions.InvalidCredentialsException;
import hackclient.rise.RiseFontRenderer;
import java.math.BigInteger;
import java.net.URI;
import java.util.Random;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;
import net.optifine.aw;

public class k extends l {
   private final bp enp;
   private String aDm;
   private String jc;
   private long enq;
   private String enr;
   private b ens;
   private final RiseFontRenderer ent = net.minecraft.src.a.BL().fontRendererObj;

   public k(bp var1) {
      this.enp = var1;
   }

   @Override
   public void initGui() {
      int var1 = 0;
      this.aDm = I18n.b("of.options.capeOF.title");
      var1 += 2;
      this.buttonList.add(new b(210, this.width / 2 - 155, this.height / 6 + 24 * (var1 >> 1), 150, 20, I18n.b("of.options.capeOF.openEditor")));
      this.buttonList.add(new b(220, this.width / 2 - 155 + 160, this.height / 6 + 24 * (var1 >> 1), 150, 20, I18n.b("of.options.capeOF.reloadCape")));
      var1 += 6;
      this.ens = new b(230, this.width / 2 - 100, this.height / 6 + 24 * (var1 >> 1), 200, 20, I18n.b("of.options.capeOF.copyEditorLink"));
      this.ens.visible = this.enr != null;
      this.buttonList.add(this.ens);
      var1 += 4;
      this.buttonList.add(new b(200, this.width / 2 - 100, this.height / 6 + 24 * (var1 >> 1), I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 200) {
            aHu.a(this.enp);
         }

         if (var1.id == 210) {
            try {
               String var2 = aHu.BX().agw().getName();
               String var3 = aHu.BX().agw().getId().toString().replace("-", "");
               String var4 = aHu.BX().auq();
               Random var5 = new Random();
               Random var6 = new Random((long)System.identityHashCode(new Object()));
               BigInteger var7 = new BigInteger(128, var5);
               BigInteger var8 = new BigInteger(128, var6);
               BigInteger var9 = var7.xor(var8);
               String var10 = var9.toString(16);
               aHu.Cm().joinServer(aHu.BX().agw(), var4, var10);
               String var11 = "https://optifine.net/capeChange?u=" + var3 + "&n=" + var2 + "&s=" + var10;
               boolean var12 = net.minecraft.src.a.a(new URI(var11));
               if (var12) {
                  this.e(aw.cf("of.message.capeOF.openEditor"), 10000L);
               } else {
                  this.e(aw.cf("of.message.capeOF.openEditorError"), 10000L);
                  this.in(var11);
               }
            } catch (InvalidCredentialsException var13) {
               net.minecraft.src.a.X(I18n.b("of.message.capeOF.error1"), I18n.b("of.message.capeOF.error2", var13.getMessage()));
               net.minecraft.src.a.warn("Mojang authentication failed");
               net.minecraft.src.a.warn(var13.getClass().getName() + ": " + var13.getMessage());
            } catch (Exception var14) {
               net.minecraft.src.a.warn("Error opening OptiFine cape link");
               net.minecraft.src.a.warn(var14.getClass().getName() + ": " + var14.getMessage());
            }
         }

         if (var1.id == 220) {
            this.e(aw.cf("of.message.capeOF.reloadCape"), 15000L);
            if (aHu.bki != null) {
               long var15 = 15000L;
               long var16 = System.currentTimeMillis() + 15000L;
               aHu.bki.m(var16);
            }
         }

         if (var1.id == 230 && this.enr != null) {
            setClipboardString(this.enr);
         }
      }
   }

   private void e(String var1, long var2) {
      this.jc = var1;
      this.enq = System.currentTimeMillis() + var2;
      this.in(null);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.ent, this.aDm, this.width / 2, 20, 16777215);
      if (this.jc != null) {
         this.drawCenteredString(this.ent, this.jc, this.width / 2, this.height / 6 + 60, 16777215);
         if (System.currentTimeMillis() > this.enq) {
            this.jc = null;
            this.in(null);
         }
      }

      super.drawScreen(var1, var2, var3);
   }

   public void in(String var1) {
      this.enr = var1;
      this.ens.visible = var1 != null;
   }
}
