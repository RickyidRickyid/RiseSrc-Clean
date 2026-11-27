package net.minecraft.client.gui;

import hackclient.rise.Event_fc;
import hackclient.rise.RiseFontRenderer;
import hackclient.rise.aeb;
import hackclient.rise.aex;
import hackclient.rise.aey;
import hackclient.rise.afp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.multiplayer.b;
import net.minecraft.client.resources.I18n;

public class q extends bp {
   private final String bpZ;
   private final net.minecraft.util.ba bqa;
   private List<String> bqb;
   private final bp bqc;
   private int bqd;
   private volatile String bqe;

   public q(bp var1, String var2, net.minecraft.util.ba var3) {
      this.bqc = var1;
      this.bpZ = I18n.b(var2);
      this.bqa = var3;
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         aHu.a(null);
         if (aHu.bkp == null) {
            aHu.Bw();
         }
      }
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      this.bqb = this.fontRendererObj.m(this.bqa.getFormattedText(), this.width - 50);
      this.bqd = this.bqb.size() * RiseFontRenderer.aLi;
      byte var1 = 3;
      int var2 = this.height / 2 + this.bqd / 2 + RiseFontRenderer.aLi;
      byte var3 = 100;
      byte var4 = -107;
      short var5 = 200;
      int var6 = 100 + var1 + -107 + var1 + 200;
      int var7 = this.width / 2 - var6 / 2;
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + this.bqd / 2 + RiseFontRenderer.aLi, 100 - var1, 20, "Leave"));
      this.buttonList.add(new GuiButton(1, this.width / 2 + var1, this.height / 2 + this.bqd / 2 + RiseFontRenderer.aLi, 100 - var1, 20, "Reconnect"));
      this.buttonList.add(new GuiButton(2, var7 + 100 + var1 + -107 + var1, var2 + 35, 200, 20, "Reconnect with token in clipboard"));
      this.buttonList.add(new GuiButton(3, var7 + 100 + var1 + -107 + var1, var2 + 35 + 23, 200, 20, "Reconnect with random cracked"));
      hackclient.rise.a.a.e().d(new Event_fc(this.bqb));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 0) {
         aHu.a(this.bqc);
      }

      if (var1.id == 1) {
         aHu.a(new b(new aq(new aeb()), aHu, new net.minecraft.client.multiplayer.f("", hackclient.rise.bi.dx, false)));
      }

      if (var1.id == 2) {
         this.bqe = "Reading clipboard…";
         new Thread(() -> {
            try {
               String var1x = bp.getClipboardString();
               String var2 = var1x == null ? "" : var1x.trim();
               if (var2.isEmpty()) {
                  this.bqe = "Clipboard is empty";
                  return;
               }

               this.bqe = "Logging in…";
               aex.bj(var2);
               this.bqe = "Reconnecting…";
               aHu.f(() -> aHu.a(new b(new aq(new aeb()), aHu, new net.minecraft.client.multiplayer.f("", hackclient.rise.bi.dx, false))));
            } catch (Exception var3) {
               this.bqe = "Token login failed";
               var3.printStackTrace();
            }
         }, "Reconnect (Clipboard Token)").start();
      }

      if (var1.id == 3) {
         this.bqe = "Picking username…";
         new Thread(() -> {
            try {
               String[] var1x = afp.tg();
               if (var1x == null || var1x.length == 0) {
                  this.bqe = "Name list unavailable";
                  return;
               }

               ArrayList var2 = new ArrayList();
               Arrays.stream(var1x).map(var0 -> var0 == null ? "" : var0.trim()).filter(q::cM).forEach(var2::add);
               if (var2.isEmpty()) {
                  this.bqe = "No valid names in list";
                  return;
               }

               String var3 = (String)var2.get((int)(Math.random() * (double)var2.size()));
               this.bqe = "Logging in as " + var3 + "…";
               new aey(var3).sO();
               this.bqe = "Reconnecting…";
               aHu.f(() -> aHu.a(new b(new aq(new aeb()), aHu, new net.minecraft.client.multiplayer.f("", hackclient.rise.bi.dx, false))));
            } catch (Exception var4) {
               this.bqe = "Cracked login failed";
               var4.printStackTrace();
            }
         }, "Reconnect (Random Cracked Account)").start();
      }
   }

   private static boolean cM(String var0) {
      if (var0 == null) {
         return false;
      } else if (var0.length() >= 3 && var0.length() <= 16) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            if (!Character.isLetterOrDigit(var2) && var2 != '_') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.bpZ, this.width / 2, this.height / 2 - this.bqd / 2 - RiseFontRenderer.aLi * 2, 11184810);
      int var4 = this.height / 2 - this.bqd / 2;
      if (this.bqb != null) {
         for (String var6 : this.bqb) {
            this.drawCenteredString(this.fontRendererObj, var6, this.width / 2, var4, 16777215);
            var4 += RiseFontRenderer.aLi;
         }
      }

      if (this.bqe != null && !this.bqe.isEmpty()) {
         this.drawCenteredString(this.fontRendererObj, this.bqe, this.width / 2, this.height / 2 + this.bqd / 2 + RiseFontRenderer.aLi + 24, 16777215);
      }

      super.drawScreen(var1, var2, var3);
   }
}
