package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import hackclient.rise.RenderUtil;
import hackclient.rise.Vector2d;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.aex;
import hackclient.rise.afq;
import hackclient.rise.afr;
import hackclient.rise.agm;
import hackclient.rise.agv;
import hackclient.rise.agw;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;
import net.minecraft.util.cp;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

public class AddSessionIDScreen extends bp implements aeh {
   private static final agm FONT_RENDERER = gc.ku.a(36, ge.kJ);
   private final adr[] menuButtons = new adr[4];
   private static agw sessionBox;
   private static bp reference;
   private afq animation;
   private static String statusMessage = "Enter Session- or Refresh-Token";
   private static final Runnable FOCUS_BOX = () -> sessionBox.J(true);
   private static final Runnable CANCEL = () -> aHu.a(new AccountManagerScreen(reference));
   private static final Runnable LOGIN = () -> new Thread(() -> {
         String var0 = sessionBox.aaw.trim();
         if (var0.isEmpty()) {
            statusMessage = "Nothing to log in with";
         } else {
            try {
               cp var1 = aex.bj(var0);
               statusMessage = "Logged in as " + var1.bX();
            } catch (Exception var7) {
               try {
                  statusMessage = "Refreshing Microsoft token …";
                  String var2 = refreshMicrosoftToken(var0);
                  statusMessage = "Authenticating with Xbox Live …";
                  String var3 = microsoftToMinecraft(var2);
                  tryMinecraftToken(var3);
               } catch (Exception var5) {
                  statusMessage = "Login failed: " + var5.getMessage();
                  var5.printStackTrace();
                  return;
               }
            } catch (Throwable var8) {
               statusMessage = "Login failed: " + var8.getMessage();
               var8.printStackTrace();
               return;
            }

            try {
               Thread.sleep(600L);
            } catch (InterruptedException var4) {
            }

            CANCEL.run();
         }
      }, "Session Login Thread").start();
   private static final Runnable PASTE_AND_LOGIN = () -> {
      try {
         Clipboard var0 = Toolkit.getDefaultToolkit().getSystemClipboard();
         String var1 = (String)var0.getData(DataFlavor.stringFlavor);
         if (var1 != null && !var1.trim().isEmpty()) {
            sessionBox.aaw = var1.trim();
            LOGIN.run();
         } else {
            statusMessage = "Clipboard is empty";
         }
      } catch (Exception var2) {
         statusMessage = "Paste failed";
         var2.printStackTrace();
      }
   };

   public AddSessionIDScreen() {
      reference = this;
   }

   @Override
   public void initGui() {
      short var1 = 300;
      byte var2 = 24;
      byte var3 = 4;
      float var4 = (float)(var1 - var3) / 2.0F;
      Vector2d var5 = new Vector2d((double)((float)this.width / 2.0F - (float)var1 / 2.0F), (double)((float)this.height / 2.0F - 24.0F));
      sessionBox = new agw(var5.q((double)(var1 / 2), 8.0), gc.ku.a(24, ge.kJ), Color.WHITE, agv.aMw, "Session- / Refresh-Token", (float)var1);
      this.menuButtons[0] = new adw(var5.x, var5.y, (double)var1, (double)var2, FOCUS_BOX, "");
      this.menuButtons[1] = new adw(var5.x, var5.y + (double)var2 + (double)var3, (double)var4, (double)var2, LOGIN, "Login");
      this.menuButtons[2] = new adw(var5.x + (double)var4 + (double)var3, var5.y + (double)var2 + (double)var3, (double)var4, (double)var2, CANCEL, "Cancel");
      this.menuButtons[3] = new adw(var5.x, var5.y + (double)(2 * (var2 + var3)), (double)var1, (double)var2, PASTE_AND_LOGIN, "Paste and Log In");
      this.animation = new afq(afr.aJK, 600L);
      this.animation.T(-200.0);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.animation.S(0.0);
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(() -> {
         ScaledResolution var0 = new ScaledResolution(aHu);
         RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
      });

      for (adr var7 : this.menuButtons) {
         var7.c(var1, var2, var3);
      }

      this.b(gh.kX)
         .c(
            () -> {
               FONT_RENDERER.c(
                  statusMessage, (double)((float)this.width / 2.0F), (double)((float)this.height / 2.0F - 64.0F) + this.animation.tp(), Color.WHITE.getRGB()
               );
               sessionBox.qu();
            }
         );
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      sessionBox.d(var1, var2, var3);

      for (adr var7 : this.menuButtons) {
         if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
            var7.rX();
            break;
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (sessionBox.ux()) {
         sessionBox.b(var1, var2);
      }
   }

   private static void tryMinecraftToken(String var0) {
      String[] var1 = getProfile(var0);
      aHu.bkm = new cp(var1[0], var1[1], var0, "mojang");
      statusMessage = "Logged in as " + var1[0];
      System.out.println("Logged in as " + var1[0] + " (" + var1[1] + ")");
   }

   private static String refreshMicrosoftToken(String var0) {
      try {
      CloseableHttpClient var1 = HttpClients.createDefault();

      String var7;
      try {
         HttpPost var2 = new HttpPost("https://login.live.com/oauth20_token.srf");
         ArrayList var3 = new ArrayList();
         var3.add(new BasicNameValuePair("client_id", "00000000402B5328"));
         var3.add(new BasicNameValuePair("grant_type", "refresh_token"));
         var3.add(new BasicNameValuePair("refresh_token", var0));
         var3.add(new BasicNameValuePair("scope", "service::user.auth.xboxlive.com::MBI_SSL"));
         var2.setEntity(new UrlEncodedFormEntity(var3, StandardCharsets.UTF_8));
         CloseableHttpResponse var4 = var1.execute(var2);

         try {
            String var5 = EntityUtils.toString(var4.getEntity(), StandardCharsets.UTF_8);
            if (var4.getStatusLine().getStatusCode() != 200) {
               throw new IOException("Microsoft refresh failed (HTTP " + var4.getStatusLine().getStatusCode() + ")");
            }

            JsonObject var6 = JsonParser.parseString(var5).getAsJsonObject();
            var7 = var6.get("access_token").getAsString();
         } catch (Throwable var10) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var4 != null) {
            var4.close();
         }
      } catch (Throwable var11) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var8) {
               var11.addSuppressed(var8);
            }
         }

         throw var11;
      }

      if (var1 != null) {
         var1.close();
      }

      return var7;
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static String microsoftToMinecraft(String var0) {
      try {
      CloseableHttpClient var1 = HttpClients.createDefault();

      String var29;
      try {
         String var2 = null;
         IOException var3 = null;
         String[] var4 = new String[]{"d=" + var0, var0};
         int var5 = var4.length;
         int var6 = 0;

         label102: {
            CloseableHttpResponse var9;
            while (true) {
               if (var6 >= var5) {
                  break label102;
               }

               String var7 = var4[var6];
               HttpPost var8 = new HttpPost("https://user.auth.xboxlive.com/user/authenticate");
               var8.setHeader("Content-Type", "application/json");
               var8.setHeader("Accept", "application/json");
               var8.setEntity(
                  json(
                     "{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":\""
                        + var7
                        + "\"},\"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}"
                  )
               );
               var9 = var1.execute(var8);

               try {
                  String var10 = EntityUtils.toString(var9.getEntity(), StandardCharsets.UTF_8);
                  if (var9.getStatusLine().getStatusCode() == 200) {
                     JsonObject var11 = JsonParser.parseString(var10).getAsJsonObject();
                     var2 = var11.get("Token").getAsString();
                     break;
                  }

                  var3 = new IOException("user/authenticate HTTP " + var9.getStatusLine().getStatusCode());
               } catch (Throwable var16) {
                  if (var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                     }
                  }

                  throw var16;
               }

               if (var9 != null) {
                  var9.close();
               }

               var6++;
            }

            if (var9 != null) {
               var9.close();
            }
         }

         if (var2 == null) {
            throw var3;
         }

         HttpPost var20 = new HttpPost("https://xsts.auth.xboxlive.com/xsts/authorize");
         var20.setHeader("Content-Type", "application/json");
         var20.setHeader("Accept", "application/json");
         var20.setEntity(
            json(
               "{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[\""
                  + var2
                  + "\"]},\"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}"
            )
         );
         CloseableHttpResponse var22 = var1.execute(var20);
         JsonObject var21;

         try {
            String var24 = EntityUtils.toString(var22.getEntity(), StandardCharsets.UTF_8);
            if (var22.getStatusLine().getStatusCode() != 200) {
               throw new IOException("xsts/authorize HTTP " + var22.getStatusLine().getStatusCode() + " : " + var24);
            }

            var21 = JsonParser.parseString(var24).getAsJsonObject();
         } catch (Throwable var17) {
            if (var22 != null) {
               try {
                  var22.close();
               } catch (Throwable var14) {
                  var17.addSuppressed(var14);
               }
            }

            throw var17;
         }

         if (var22 != null) {
            var22.close();
         }

         String var23 = var21.getAsJsonObject("DisplayClaims").getAsJsonArray("xui").get(0).getAsJsonObject().get("uhs").getAsString();
         String var25 = var21.get("Token").getAsString();
         HttpPost var26 = new HttpPost("https://api.minecraftservices.com/authentication/login_with_xbox");
         var26.setHeader("Content-Type", "application/json");
         var26.setEntity(json("{\"identityToken\":\"XBL3.0 x=" + var23 + ";" + var25 + "\"}"));
         CloseableHttpResponse var27 = var1.execute(var26);

         try {
            String var28 = EntityUtils.toString(var27.getEntity(), StandardCharsets.UTF_8);
            if (var27.getStatusLine().getStatusCode() != 200) {
               throw new IOException("login_with_xbox HTTP " + var27.getStatusLine().getStatusCode() + " : " + var28);
            }

            var29 = JsonParser.parseString(var28).getAsJsonObject().get("access_token").getAsString();
         } catch (Throwable var18) {
            if (var27 != null) {
               try {
                  var27.close();
               } catch (Throwable var13) {
                  var18.addSuppressed(var13);
               }
            }

            throw var18;
         }

         if (var27 != null) {
            var27.close();
         }
      } catch (Throwable var19) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var12) {
               var19.addSuppressed(var12);
            }
         }

         throw var19;
      }

      if (var1 != null) {
         var1.close();
      }

      return var29;
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static StringEntity json(String var0) {
      return new StringEntity(var0, StandardCharsets.UTF_8);
   }

   private static String[] getProfile(String var0) {
      try {
      CloseableHttpClient var1 = HttpClients.createDefault();

      String[] var6;
      try {
         HttpGet var2 = new HttpGet("https://api.minecraftservices.com/minecraft/profile");
         var2.setHeader("Authorization", "Bearer " + var0);
         CloseableHttpResponse var3 = var1.execute(var2);

         try {
            String var4 = EntityUtils.toString(var3.getEntity(), StandardCharsets.UTF_8);
            if (var3.getStatusLine().getStatusCode() != 200) {
               throw new IOException("Invalid/expired Minecraft token (HTTP " + var3.getStatusLine().getStatusCode() + ")");
            }

            JsonObject var5 = JsonParser.parseString(var4).getAsJsonObject();
            var6 = new String[]{var5.get("name").getAsString(), var5.get("id").getAsString()};
         } catch (Throwable var9) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var3 != null) {
            var3.close();
         }
      } catch (Throwable var10) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var7) {
               var10.addSuppressed(var7);
            }
         }

         throw var10;
      }

      if (var1 != null) {
         var1.close();
      }

      return var6;
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
