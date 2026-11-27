package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import com.alan.clients.util.account.auth.MicrosoftLogin;
import com.alan.clients.util.account.auth.e;
import com.alan.clients.util.account.auth.f;
import com.google.gson.Gson;
import hackclient.rise.RenderUtil;
import hackclient.rise.Vector2d;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.aez;
import hackclient.rise.afm;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agm;
import hackclient.rise.agv;
import hackclient.rise.agw;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.akr;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Scanner;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;

public class AddCookieScreen extends bp implements aeh {
   private static final long RECENT_LOCALTS_ORDER_WINDOW = 600000L;
   private static final agm FONT_RENDERER = gc.ku.a(36, ge.kJ);
   private final adr[] menuButtons = new adr[4];
   private static agw usernameBox;
   private static bp reference;
   private static String text_to_render = "Select file";
   private static String[] cookie_string;
   private afq animation;
   private static final Gson gson = new Gson();
   private static final Runnable TEXT_BOX_RUNNABLE = () -> usernameBox.J(true);
   private static final Runnable CANCEL_RUNNABLE = () -> aHu.a(new AccountManagerScreen(reference));
   private static final Runnable SELECT_FILE_RUNNABLE = () -> new Thread(() -> {
         FileDialog var0 = new FileDialog((Frame)null, "Select Cookie File");
         var0.setMode(0);
         File var1 = afm.g(600000L);
         if (var1 != null) {
            var0.setDirectory(var1.getAbsolutePath());
         }

         var0.setVisible(true);
         if (var0.getFile() != null && var0.getDirectory() != null) {
            var0.dispose();
            String var2 = new File(var0.getDirectory() + var0.getFile()).getAbsolutePath();

            try {
               StringBuilder var3 = new StringBuilder();
               Scanner var4 = new Scanner(new FileReader(var2));

               while (var4.hasNextLine()) {
                  var3.append(var4.nextLine()).append("\n");
               }

               var4.close();
               usernameBox.bX(var0.getFile());
               text_to_render = "Selected file!";
               cookie_string = var3.toString().split("\n");
            } catch (IOException var5) {
               text_to_render = "Error (read)";
            }
         } else {
            var0.dispose();
         }
      }, "Select Cookie File").start();
   private static final Runnable LOGIN_RUNNABLE = () -> new Thread(
            () -> {
               try {
                  if (cookie_string.length != 0) {
                     StringBuilder var0 = new StringBuilder();
                     ArrayList var1 = new ArrayList();

                     for (String var5 : cookie_string) {
                        String[] var6 = var5.split("\t");
                        if (var6.length < 7) {
                           System.out.println("[DEBUG] Skipping malformed cookie line");
                        } else {
                           String var7 = var6[0].startsWith(".") ? var6[0].substring(1) : var6[0];
                           if ((var7.equals("live.com") || var7.endsWith(".live.com")) && !var1.contains(var6[5])) {
                              var0.append(var6[5]).append("=").append(var6[6]).append("; ");
                              var1.add(var6[5]);
                           }
                        }
                     }

                     var0 = new StringBuilder(var0.substring(0, var0.length() - 2));
                     HttpsURLConnection var17 = (HttpsURLConnection)new URL(
                           "https://sisu.xboxlive.com/connect/XboxLive/?state=login&cobrandId=8058f65d-ce06-4c30-9559-473c9275a65d&tid=896928775&ru=https%3A%2F%2Fwww.minecraft.net%2Fen-us%2Flogin&aid=1142970254"
                        )
                        .openConnection();
                     var17.setRequestMethod("GET");
                     var17.setRequestProperty(
                        "Accept",
                        "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7"
                     );
                     var17.setRequestProperty("Accept-Encoding", "niggas");
                     var17.setRequestProperty("Accept-Language", "en-US;q=0.8");
                     var17.setRequestProperty(
                        "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36"
                     );
                     var17.setInstanceFollowRedirects(false);
                     var17.connect();
                     String var21 = var17.getHeaderField("Location").replaceAll(" ", "%20");
                     var17 = (HttpsURLConnection)new URL(var21).openConnection();
                     var17.setRequestMethod("GET");
                     var17.setRequestProperty(
                        "Accept",
                        "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7"
                     );
                     var17.setRequestProperty("Accept-Encoding", "niggas");
                     var17.setRequestProperty("Accept-Language", "fr-FR,fr;q=0.9,en-US;q=0.8,en;q=0.7");
                     var17.setRequestProperty("Cookie", var0.toString());
                     var17.setRequestProperty(
                        "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36"
                     );
                     var17.setInstanceFollowRedirects(false);
                     var17.connect();
                     String var22 = var17.getHeaderField("Location");
                     var17 = (HttpsURLConnection)new URL(var22).openConnection();
                     var17.setRequestMethod("GET");
                     var17.setRequestProperty(
                        "Accept",
                        "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7"
                     );
                     var17.setRequestProperty("Accept-Encoding", "niggas");
                     var17.setRequestProperty("Accept-Language", "fr-FR,fr;q=0.9,en-US;q=0.8,en;q=0.7");
                     var17.setRequestProperty("Cookie", var0.toString());
                     var17.setRequestProperty(
                        "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36"
                     );
                     var17.setInstanceFollowRedirects(false);
                     var17.connect();
                     String var23 = var17.getHeaderField("Location");
                     if (isSisuOAuthCallback(var23)) {
                        var17 = (HttpsURLConnection)new URL(var23).openConnection();
                        var17.setRequestMethod("GET");
                        var17.setRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                        var17.setRequestProperty("Accept-Language", "en-US,en;q=0.8");
                        var17.setRequestProperty(
                           "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36"
                        );
                        var17.setInstanceFollowRedirects(false);
                        var17.connect();
                        var23 = var17.getHeaderField("Location");
                     }

                     if (var23 == null || !var23.contains("accessToken=")) {
                        text_to_render = "Invalid Account";
                        return;
                     }

                     String var24 = var23.split("accessToken=")[1];
                     String var25 = new String(Base64.getDecoder().decode(var24), StandardCharsets.UTF_8).split("\"rp://api.minecraftservices.com/\",")[1];
                     String var8 = var25.split("\"Token\":\"")[1].split("\"")[0];
                     String var9 = var25.split(Pattern.quote("{\"DisplayClaims\":{\"xui\":[{\"uhs\":\""))[1].split("\"")[0];
                     String var10 = "XBL3.0 x=" + var9 + ";" + var8;
                     e var11 = (e)gson.fromJson(
                        akr.a(
                           "https://api.minecraftservices.com/authentication/login_with_xbox",
                           "{\"identityToken\":\"" + var10 + "\",\"ensureLegacyEnabled\":true}",
                           true
                        ),
                        e.class
                     );
                     if (var11 == null) {
                        text_to_render = "Error (Invalid Acc)";
                        return;
                     }

                     f var12 = (f)gson.fromJson(akr.I("https://api.minecraftservices.com/minecraft/profile", var11.aIi), f.class);
                     if (var12 == null) {
                        text_to_render = "Error (Invalid Acc)";
                        return;
                     }

                     String var13 = MicrosoftLogin.extractRefreshTokenFromCookies(var0.toString());
                     aez var14 = new aez(var12.gK, var12.aIn, var11.aIi, var13);
                     System.out.println("Name: " + var12.gK + ", UUID: " + var12.aIn);
                     var14.sO();
                     System.out.println("[DEBUG] Proceeding to CANCEL_RUNNABLE");
                     AccountManagerScreen.addAccount(var14);
                     CANCEL_RUNNABLE.run();
                  }
               } catch (Exception var15) {
                  System.out.println("[DEBUG] Exception during login: " + var15.getMessage());
                  text_to_render = "Invalid Account";
               }
            },
            "Login To Cookie"
         )
         .start();
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };

   private static boolean isSisuOAuthCallback(String var0) {
      if (var0 == null) {
         return false;
      } else {
         try {
            URI var1 = URI.create(var0);
            String var2 = var1.getRawQuery();
            return "https".equalsIgnoreCase(var1.getScheme())
               && "sisu.xboxlive.com".equalsIgnoreCase(var1.getHost())
               && "/connect/oauth/XboxLive".equalsIgnoreCase(var1.getPath())
               && var2 != null
               && var2.contains("code=")
               && var2.contains("state=");
         } catch (IllegalArgumentException var3) {
            return false;
         }
      }
   }

   public AddCookieScreen() {
      reference = this;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.animation.S(0.0);
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);
      this.b(gh.kX).c(() -> {
         FONT_RENDERER.c(text_to_render, (double)(this.width / 2), (double)(this.height / 2 - 64) + this.animation.tp(), Color.WHITE.getRGB());
         usernameBox.qu();
      });

      for (adr var7 : this.menuButtons) {
         var7.c(var1, var2, var3);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      usernameBox.d(var1, var2, var3);

      for (adr var7 : this.menuButtons) {
         if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
            var7.rX();
            break;
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (usernameBox.ux()) {
         usernameBox.b(var1, var2);
      }
   }

   public static String parseNetscapeCookie(String var0) {
      StringBuilder var1 = new StringBuilder();
      Arrays.stream(var0.split("\n"))
         .filter(var0x -> var0x.contains("live.com"))
         .map(var0x -> var0x.split("\t"))
         .filter(var0x -> var0x.length > 6)
         .forEach(var1x -> var1.append(String.format("%s=%s; ", var1x[5], var1x[6])));
      return var1.toString().isEmpty() ? null : var1.substring(0, var1.length() - 1);
   }

   @Override
   public void initGui() {
      short var1 = 200;
      byte var2 = 24;
      byte var3 = 4;
      float var4 = (float)(var1 - var3 * 2) / 3.0F;
      Vector2d var5 = new Vector2d((double)(this.width / 2 - var1 / 2), (double)(this.height / 2 - 24));
      usernameBox = new agw(var5.q((double)(var1 / 2), 8.0), gc.ku.a(24, ge.kJ), Color.WHITE, agv.aMw, "Username", (float)var1);
      this.menuButtons[0] = new adw(var5.x, var5.y, (double)var1, (double)var2, TEXT_BOX_RUNNABLE, "");
      this.menuButtons[1] = new adw(var5.x, var5.y + (double)var2 + (double)var3, (double)var1, (double)var2, SELECT_FILE_RUNNABLE, "Select File");
      this.menuButtons[2] = new adw(var5.x, var5.y + (double)((var2 + var3) * 2), (double)(var1 / 2) * 1.5, (double)var2, LOGIN_RUNNABLE, "Login & Add");
      this.menuButtons[3] = new adw(
         var5.x + (double)(var1 / 2) * 1.5 + (double)var3,
         var5.y + (double)((var2 + var3) * 2),
         (double)(var1 / 2) * 0.5 - (double)var3,
         (double)var2,
         CANCEL_RUNNABLE,
         "Cancel"
      );
      this.animation = new afq(afr.aJK, 600L);
      this.animation.T(-200.0);
   }
}
