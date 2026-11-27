package com.alan.clients.ui.menu.impl.account.impl;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import hackclient.rise.RenderUtil;
import hackclient.rise.Vector2d;
import hackclient.rise.adp;
import hackclient.rise.adr;
import hackclient.rise.adw;
import hackclient.rise.aeh;
import hackclient.rise.ael;
import hackclient.rise.afb;
import hackclient.rise.afc;
import hackclient.rise.afd;
import hackclient.rise.afe;
import hackclient.rise.aff;
import hackclient.rise.afg;
import hackclient.rise.afh;
import hackclient.rise.afi;
import hackclient.rise.afk;
import hackclient.rise.afl;
import hackclient.rise.afm;
import hackclient.rise.afn;
import hackclient.rise.afo;
import hackclient.rise.afq;
import hackclient.rise.agm;
import hackclient.rise.agv;
import hackclient.rise.agw;
import hackclient.rise.ajd;
import hackclient.rise.ajk;
import hackclient.rise.ajo;
import hackclient.rise.gc;
import hackclient.rise.ge;
import hackclient.rise.gh;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.bp;
import net.minecraft.util.ResourceLocation;
import rip.vantage.commons.packet.impl.client.community.e;
import rip.vantage.network.core.a;

public class AddLocaltsScreen extends bp implements adp, aeh {
   private static final String API_KEY_SETTINGS_URL = "https://localts.store/user/settings";
   private static final agm TITLE_FONT = gc.ku.a(36, ge.kJ);
   private static final agm INFO_FONT = gc.ku.a(16, ge.kI);
   private static final agm LABEL_FONT = gc.ku.a(14, ge.kJ);
   private static final agm TOOLTIP_FONT = gc.ku.a(12, ge.kI);
   private static final agm QUANTITY_FONT = gc.ku.a(18, ge.kI);
   private static final float CENTER_REF_HEIGHT = gc.ku.a(24, ge.kJ).tZ();
   private static final int PRODUCT_INDEX_NONE = -1;
   private static final int PRODUCTS_PER_PAGE = 4;
   private final adr[] menuButtons = new adr[4];
   private static volatile List<afg> products = Collections.emptyList();
   private static volatile int selectedProductIndex = -1;
   private static final Set<String> BUNDLED_PRODUCT_IMAGES = new HashSet<>(
      Arrays.asList(
         "6900ec1c8f13c00afab7c381",
         "6900ed898f13c00afab7c382",
         "6900eeb78f13c00afab7c383",
         "6900ef8e8f13c00afab7c384",
         "6900f0468f13c00afab7c385",
         "6900f0dd8f13c00afab7c386",
         "6900f1688f13c00afab7c387",
         "6900f29e8f13c00afab7c389",
         "6900f3538f13c00afab7c38a",
         "6904936dfa5bca3b23dfbc57",
         "69049723fa5bca3b23dfbc5b",
         "6904978cfa5bca3b23dfbc5c",
         "690497fdfa5bca3b23dfbc5d",
         "6936f0f50012d41ae47d5599",
         "69396133cf14434b3961e722",
         "6947421b5ed4b81132777692",
         "694768565ed4b811327781af",
         "6a245da8e2ec8410af11582c",
         "6a245e1fe2ec8410af11582d",
         "6a245f29e2ec8410af11582e",
         "6a246a3c62352652aae20bc6"
      )
   );
   private static agw apiKeyBox;
   private static agw quantityBox;
   private static bp reference;
   private afq animation;
   private static volatile String statusMessage = "Loading Localts products...";
   private static volatile Color statusColor = Color.WHITE;
   private static volatile boolean isPurchasing;
   private static volatile String localtsUsername = "";
   private static volatile int localtsCredits = -1;
   private static boolean productModalOpen;
   private static int productPage;
   private static final Runnable API_KEY_BOX_RUNNABLE = () -> {
      apiKeyBox.J(true);
      quantityBox.J(false);
   };
   private static final Runnable QUANTITY_BOX_RUNNABLE = () -> {
      quantityBox.J(true);
      apiKeyBox.J(false);
   };
   private static final Runnable CANCEL_RUNNABLE = () -> aHu.a(new AccountManagerScreen(reference));
   private static final Runnable OPEN_LATEST_ORDER_RUNNABLE = () -> new Thread(() -> {
         String var0 = apiKeyBox.aaw.trim();
         if (var0.isEmpty()) {
            statusMessage = "Enter your Localts API key first";
            statusColor = Color.RED;
         } else {
            statusMessage = "Looking for your latest packaged Localts order...";
            statusColor = Color.YELLOW;
            aff var1 = afd.b(var0, 0, 25);
            if (!var1.aIJ) {
               statusMessage = var1.aIP;
               statusColor = Color.RED;
            } else {
               for (JsonElement var3 : var1.aIK) {
                  if (var3.isJsonObject()) {
                     JsonObject var4 = var3.getAsJsonObject();
                     if (var4.has("id") && !var4.get("id").isJsonNull()) {
                        afe var5 = afd.z(var0, var4.get("id").getAsString());
                        if (var5.aID && "PACKAGED".equalsIgnoreCase(var5.aIF)) {
                           saveAndOpenOrder(var5);
                           return;
                        }
                     }
                  }
               }

               statusMessage = "No packaged Localts order is ready yet";
               statusColor = Color.YELLOW;
            }
         }
      }, "Localts latest order thread").start();
   private static final Runnable CYCLE_PRODUCT_RUNNABLE = () -> {
      if (products.isEmpty()) {
         refreshProducts(true);
      } else {
         selectedProductIndex = (selectedProductIndex + 1) % products.size();
         afl.bx(selectedProduct().aIQ);
      }
   };
   private static final Runnable CHECK_STATUS_RUNNABLE = () -> new Thread(() -> {
         String var0 = apiKeyBox.aaw.trim();
         if (var0.isEmpty()) {
            statusMessage = "Enter your Localts API key first";
            statusColor = Color.RED;
         } else {
            refreshAccountSummary(var0, true);
            afl.bw(var0);
            if (products.isEmpty()) {
               refreshProducts(false);
            }
         }
      }, "Localts status check thread").start();
   private static final Runnable CHECK_STOCK_RUNNABLE = () -> new Thread(() -> {
         statusMessage = "Refreshing Localts products...";
         statusColor = Color.YELLOW;
         refreshProducts(true);
         afg var0 = selectedProduct();
         if (var0 != null) {
            statusMessage = var0.aIR + " | Stock: " + var0.aIV + " | " + var0.aIU + " credits each";
            statusColor = var0.aIV > 0 ? Color.GREEN : Color.RED;
         }
      }, "Localts stock check thread").start();
   private static final Runnable PURCHASE_RUNNABLE = () -> {
      String var0 = apiKeyBox.aaw.trim();
      if (var0.isEmpty()) {
         statusMessage = "Enter your Localts API key first";
         statusColor = Color.RED;
      } else {
         int var1;
         try {
            var1 = Integer.parseInt(quantityBox.aaw.trim());
            if (var1 < 1) {
               throw new NumberFormatException();
            }
         } catch (NumberFormatException var3) {
            statusMessage = "Quantity must be a positive number";
            statusColor = Color.RED;
            return;
         }

         afg var2 = selectedProduct();
         if (var2 == null) {
            statusMessage = "Products are still loading; try again shortly";
            statusColor = Color.YELLOW;
         } else if (isPurchasing) {
            statusMessage = "A Localts purchase is already in progress";
            statusColor = Color.YELLOW;
         } else {
            afl.bw(var0);
            new Thread(() -> purchase(var0, var2, var1), "Localts purchase thread").start();
         }
      }
   };
   private static final Runnable BACKGROUND_RUNNABLE = () -> {
      ScaledResolution var0 = new ScaledResolution(aHu);
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   };

   private static float centeredTextY(double var0, double var2, agm var4) {
      return (float)(var0 + var2 / 2.0 - 4.0 * (double)var4.tZ() / (double)CENTER_REF_HEIGHT);
   }

   private static void purchase(String var0, afg var1, int var2) {
      isPurchasing = true;

      try {
         purchaseAndDeliver(var0, var1, var2);
      } finally {
         isPurchasing = false;
         refreshAccountSummary(var0, false);
      }
   }

   private static void purchaseAndDeliver(String var0, afg var1, int var2) {
      int var3 = var2;
      afn var4 = null;
      JsonArray var5 = new JsonArray();

      for (int var6 = 0; var6 < 2 && var3 > 0; var6++) {
         statusMessage = (var6 == 0 ? "Purchasing " : "Reordering ") + var3 + "x " + var1.aIR + "...";
         statusColor = Color.YELLOW;
         afi var8 = afd.c(var0, var1.aIQ, var3);
         if (!var8.aJa) {
            statusMessage = "Purchase failed: " + var8.aJc;
            statusColor = Color.RED;
            return;
         }

         statusMessage = "Order " + var8.aJb + " is being packaged...";
         afe var9 = waitForPackage(var0, var8.aJb);
         if (!var9.aID) {
            statusMessage = "Order created, but could not be retrieved: " + var9.aII;
            statusColor = Color.YELLOW;
            return;
         }

         if (!"PACKAGED".equalsIgnoreCase(var9.aIF)) {
            statusMessage = "Order " + var8.aJb + " is " + var9.aIF + ". Check Localts orders shortly.";
            statusColor = Color.YELLOW;
            return;
         }

         afn var10 = var4 == null ? afm.a(var9) : afm.a(var9, var4.aJo);
         if (var10 == null) {
            statusMessage = "Order packaged, but saving it locally failed";
            statusColor = Color.YELLOW;
            return;
         }

         if (var4 == null) {
            var4 = var10;
         }

         addDeliveredItems(var9.aIH, var5);
         if (var10.aJp > 0) {
            sendLocaltsDeliveryPacket(var1, var8.aJb, var3, var6 > 0);
         }

         var3 -= var10.aJp;
         if (var3 <= 0) {
            openDelivery(var4, var5);
            return;
         }

         if (var6 == 0) {
            statusMessage = "Order " + var8.aJb + " delivered " + var10.aJp + " of " + var2 + ". Reordering " + var3 + " missing item(s)...";
            statusColor = Color.YELLOW;
         }
      }

      openDelivery(var4, var5);
      statusMessage = "Only " + var5.size() + " of " + var2 + " item(s) were delivered. No further replacement was purchased.";
      statusColor = Color.RED;
   }

   private static void addDeliveredItems(JsonArray var0, JsonArray var1) {
      for (JsonElement var3 : var0) {
         if (var3.isJsonObject()) {
            JsonObject var4 = var3.getAsJsonObject();
            if (var4.has("content") && !var4.get("content").isJsonNull() && !var4.get("content").getAsString().trim().isEmpty()) {
               var1.add(var4);
            }
         }
      }
   }

   private static void sendLocaltsDeliveryPacket(afg var0, String var1, int var2, boolean var3) {
      try {
         a var4 = a.aLC();
         if (var4.aLL() == null || var4.bX() == null || var4.bX().trim().isEmpty()) {
            return;
         }

         long var5 = (long)var0.aIU * (long)var2;
         int var7 = var5 > 2147483647L ? Integer.MAX_VALUE : (int)Math.max(0L, var5);
         var4.aLL().sendMessage(new e(var4.bX(), var0.aIR, var7, var2, var1, var3).aKl());
      } catch (Exception var8) {
      }
   }

   private static afe waitForPackage(String var0, String var1) {
      afe var2 = afd.z(var0, var1);

      for (int var3 = 0; var3 < 60 && var2.aID && !"PACKAGED".equalsIgnoreCase(var2.aIF); var3++) {
         try {
            Thread.sleep(2000L);
         } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
            break;
         }

         var2 = afd.z(var0, var1);
      }

      return var2;
   }

   private static void saveAndOpenOrder(afe var0) {
      afn var1 = afm.a(var0);
      if (var1 == null) {
         statusMessage = "Order packaged, but saving it locally failed";
         statusColor = Color.YELLOW;
      } else {
         JsonArray var2 = new JsonArray();
         addDeliveredItems(var0.aIH, var2);
         openDelivery(var1, var2);
      }
   }

   private static void openDelivery(afn var0, JsonArray var1) {
      if (var0 != null) {
         afc var2 = afb.a(var1);
         String var3 = var2.aIx;

         try {
            if (Desktop.isDesktopSupported()) {
               Desktop.getDesktop().open(var0.aJo);
            }

            if (!var2.tb()) {
               statusMessage = "Order saved, but automatic login failed. Opened delivery folder.";
               statusColor = Color.YELLOW;
            } else {
               statusMessage = "Logged in as " + var3 + " | added " + var2.aIy + " account(s) to the alt manager";
               statusColor = Color.GREEN;
            }
         } catch (Exception var5) {
            statusMessage = !var2.tb()
               ? "Order saved, but automatic login failed: " + var0.aJo.getAbsolutePath()
               : "Logged in as " + var3 + " | added " + var2.aIy + " account(s). Order saved: " + var0.aJo.getAbsolutePath();
            statusColor = !var2.tb() ? Color.YELLOW : Color.GREEN;
         }
      }
   }

   private static String currentApiKey() {
      String var0 = apiKeyBox == null ? "" : apiKeyBox.aaw.trim();
      return var0.isEmpty() ? afl.te().trim() : var0;
   }

   private static void refreshProducts(boolean var0) {
      String var1 = currentApiKey();
      if (var1.isEmpty()) {
         products = Collections.emptyList();
         selectedProductIndex = -1;
         productPage = 0;
         if (var0) {
            statusMessage = "Enter your Localts API key to load products";
            statusColor = Color.YELLOW;
         }
      } else {
         afh var2 = afd.bu(var1);
         if (!var2.aIX) {
            if (var0) {
               statusMessage = var2.aIZ;
               statusColor = Color.RED;
            }
         } else {
            ArrayList var3 = new ArrayList();

            for (afg var5 : var2.aIY) {
               if (var5.aIV > 0 && (isNfa(var5) || isCookie(var5))) {
                  var3.add(var5);
               }
            }

            Collections.sort(var3, new AddLocaltsScreen$1());
            products = var3;
            String var6 = afl.tf();
            selectedProductIndex = -1;

            for (int var7 = 0; var7 < products.size(); var7++) {
               if (products.get(var7).aIQ.equals(var6)) {
                  selectedProductIndex = var7;
                  break;
               }
            }

            if (!products.isEmpty() && selectedProductIndex == -1) {
               selectedProductIndex = 0;
            }

            productPage = selectedProductIndex < 0 ? 0 : selectedProductIndex / 4;
            if (var0) {
               statusMessage = products.isEmpty()
                  ? "No in-stock NFA or Cookie products are currently available"
                  : "Loaded " + products.size() + " in-stock NFA/Cookie product(s)";
               statusColor = products.isEmpty() ? Color.YELLOW : Color.GREEN;
            }
         }
      }
   }

   private static afg selectedProduct() {
      return selectedProductIndex >= 0 && selectedProductIndex < products.size() ? products.get(selectedProductIndex) : null;
   }

   private static void refreshAccountSummary(String var0, boolean var1) {
      afk var2 = afd.bv(var0);
      if (var2.aJg) {
         localtsUsername = var2.aJh;
         localtsCredits = var2.aJi;
         if (var1) {
            statusMessage = "Localts: " + var2.aJh + " | Credits: " + var2.aJi;
            statusColor = Color.GREEN;
         }
      } else if (var1) {
         statusMessage = var2.aJj;
         statusColor = Color.RED;
      }
   }

   static int productPriority(afg var0) {
      if (isCookie(var0)) {
         return 0;
      } else {
         return isNfa(var0) ? 1 : 2;
      }
   }

   private static boolean isNfa(afg var0) {
      String var1 = (var0.aIR + " " + var0.aIS + " " + var0.aIT).toLowerCase();
      return var1.contains("nfa") || var1.contains("non-full") || var1.contains("refresh token");
   }

   private static boolean isCookie(afg var0) {
      return (var0.aIR + " " + var0.aIS + " " + var0.aIT).toLowerCase().contains("cookie");
   }

   public AddLocaltsScreen() {
      reference = this;
      afl.init();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      ajk.aTW.a(ajo.aUd, var3, null);
      this.b(gh.kW).c(BACKGROUND_RUNNABLE);
      this.b(gh.kX).c(() -> {
         this.drawStorefront(var1, var2);
         apiKeyBox.qu();
      });

      for (adr var7 : this.menuButtons) {
         var7.c(var1, var2, var3);
      }

      if (productModalOpen) {
         this.b(gh.kX).c(() -> this.drawProductModal(var1, var2));
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (var3 == 0 && this.isHelpHovered(var1, var2)) {
         openApiDocs();
      } else if (productModalOpen) {
         this.handleModalClick(var1, var2, var3);
      } else {
         apiKeyBox.d(var1, var2, var3);
         if (!this.isPrimaryClick(var3) || !this.selectProductAt(var1, var2)) {
            if (this.isPrimaryClick(var3) && ael.a((double)(this.panelX() + 12), (double)(this.cardsY() + 230), 30.0, 18.0, var1, var2)) {
               productPage = Math.max(0, productPage - 1);
            } else if (this.isPrimaryClick(var3)
               && ael.a((double)(this.panelX() + this.panelWidth() - 42), (double)(this.cardsY() + 230), 30.0, 18.0, var1, var2)) {
               productPage = Math.min(this.maxProductPage(), productPage + 1);
            } else {
               for (adr var7 : this.menuButtons) {
                  if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
                     var7.rX();
                     break;
                  }
               }
            }
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         this.closeWithEscape();
      } else {
         if (apiKeyBox.ux()) {
            apiKeyBox.b(var1, var2);
         } else if (productModalOpen && quantityBox.ux()) {
            quantityBox.b(var1, var2);
         }
      }
   }

   private void closeWithEscape() {
      productModalOpen = false;
      quantityBox.J(false);
      apiKeyBox.J(false);
      aHu.a(new AccountManagerScreen(reference));
   }

   @Override
   public void initGui() {
      String var1 = afl.te();
      apiKeyBox = new agw(
         new Vector2d((double)(this.width / 2), (double)(this.panelY() + 91)),
         gc.ku.a(16, ge.kI),
         Color.WHITE,
         agv.aMw,
         var1.isEmpty() ? "API Key" : var1,
         330.0F
      );
      if (!var1.isEmpty()) {
         apiKeyBox.bX(var1);
      }

      quantityBox = new agw(new Vector2d((double)(this.width / 2), (double)(this.height / 2)), QUANTITY_FONT, Color.WHITE, agv.aMw, "1", 42.0F);
      quantityBox.bX("1");
      float var2 = (float)(this.panelWidth() - 42) / 4.0F;
      float var3 = (float)(this.cardsY() + 278);
      this.menuButtons[0] = new adw((double)(this.panelX() + 12), (double)var3, (double)var2, 22.0, CHECK_STATUS_RUNNABLE, "Balance");
      this.menuButtons[1] = new adw((double)((float)(this.panelX() + 18) + var2), (double)var3, (double)var2, 22.0, CHECK_STOCK_RUNNABLE, "Refresh");
      this.menuButtons[2] = new adw(
         (double)((float)(this.panelX() + 24) + var2 * 2.0F), (double)var3, (double)var2, 22.0, OPEN_LATEST_ORDER_RUNNABLE, "Open Latest"
      );
      this.menuButtons[3] = new adw((double)((float)(this.panelX() + 30) + var2 * 3.0F), (double)var3, (double)var2, 22.0, CANCEL_RUNNABLE, "Close");
      statusMessage = "Loading Localts products...";
      statusColor = Color.WHITE;
      isPurchasing = false;
      productModalOpen = false;
      productPage = 0;
      new Thread(() -> refreshProducts(true), "Localts product load thread").start();
      if (!var1.isEmpty()) {
         new Thread(() -> refreshAccountSummary(var1, false), "Localts account load thread").start();
      }
   }

   private boolean isHelpHovered(int var1, int var2) {
      return ael.a((double)(this.apiHelpX() - 12.0F), (double)(this.apiHelpY() - 12.0F), 24.0, 24.0, var1, var2);
   }

   private float apiHelpX() {
      return (float)this.width / 2.0F + (float)LABEL_FONT.bQ("Localts API Key") / 2.0F + 12.0F;
   }

   private float apiHelpY() {
      return (float)(this.panelY() + 70) + LABEL_FONT.tZ() / 2.0F;
   }

   private boolean isPrimaryClick(int var1) {
      return var1 == 0 || var1 == 1;
   }

   private int panelWidth() {
      return Math.min(700, Math.max(440, this.width - 32));
   }

   private int panelHeight() {
      return Math.min(450, Math.max(425, this.height - 38));
   }

   private int panelX() {
      return this.width / 2 - this.panelWidth() / 2;
   }

   private int panelY() {
      return this.height / 2 - this.panelHeight() / 2;
   }

   private int cardsY() {
      return this.panelY() + 128;
   }

   private int cardWidth() {
      return (this.panelWidth() - 34) / 4;
   }

   private int maxProductPage() {
      return Math.max(0, (products.size() - 1) / 4);
   }

   private int cardsOnPage() {
      return Math.max(0, Math.min(4, products.size() - productPage * 4));
   }

   private int cardX(int var1) {
      int var2 = this.cardsOnPage();
      int var3 = var2 * this.cardWidth() + Math.max(0, var2 - 1) * 2;
      int var4 = this.panelX() + (this.panelWidth() - var3) / 2;
      return var4 + var1 * (this.cardWidth() + 2);
   }

   private void drawStorefront(int var1, int var2) {
      int var3 = this.panelX();
      int var4 = this.panelY();
      int var5 = this.panelWidth();
      int var6 = this.panelHeight();
      RenderUtil.c((double)var3, (double)var4, (double)var5, (double)var6, 12.0, new Color(19, 23, 34, 242));
      RenderUtil.c((double)(var3 + 1), (double)(var4 + 1), (double)(var5 - 2), 112.0, 11.0, new Color(36, 43, 63, 245));
      TITLE_FONT.a("Localts Marketplace", (double)(var3 + 18), (double)(var4 + 16), Color.WHITE.getRGB());
      INFO_FONT.a(
         "Choose an account type, view its preview, then buy inside Rise.", (double)(var3 + 19), (double)(var4 + 49), new Color(176, 187, 212).getRGB()
      );
      if (localtsUsername.isEmpty()) {
         INFO_FONT.d("5% off in Rise", (double)(var3 + var5 - 18), (double)(var4 + 18), new Color(118, 221, 178).getRGB());
         TOOLTIP_FONT.d("In stock: NFA • Cookies", (double)(var3 + var5 - 18), (double)(var4 + 38), new Color(176, 187, 212).getRGB());
      } else {
         LABEL_FONT.d(localtsUsername, (double)(var3 + var5 - 18), (double)(var4 + 15), Color.WHITE.getRGB());
         INFO_FONT.d(
            localtsCredits < 0 ? "Checking credits..." : localtsCredits + " credits",
            (double)(var3 + var5 - 18),
            (double)(var4 + 36),
            new Color(118, 221, 178).getRGB()
         );
         TOOLTIP_FONT.d("5% off in Rise", (double)(var3 + var5 - 18), (double)(var4 + 53), new Color(176, 187, 212).getRGB());
      }

      LABEL_FONT.c("Localts API Key", (double)(this.width / 2), (double)(var4 + 70), new Color(176, 187, 212).getRGB());
      RenderUtil.c((double)(this.width / 2 - 176), (double)(var4 + 84), 352.0, 22.0, 7.0, new Color(9, 12, 20, 150));
      apiKeyBox.i(new Vector2d((double)(this.width / 2), (double)centeredTextY((double)(var4 + 84), 22.0, INFO_FONT)));
      float var7 = this.apiHelpX();
      float var8 = this.apiHelpY();
      RenderUtil.c((double)var7, (double)var8, 7.0, this.isHelpHovered(var1, var2) ? new Color(109, 160, 255) : new Color(92, 107, 141));
      TOOLTIP_FONT.c("?", (double)var7, (double)centeredTextY((double)var8, 0.0, TOOLTIP_FONT), Color.WHITE.getRGB());
      if (products.isEmpty()) {
         INFO_FONT.c("Loading Localts products...", (double)(this.width / 2), (double)(this.cardsY() + 85), new Color(176, 187, 212).getRGB());
      } else {
         for (int var9 = 0; var9 < 4; var9++) {
            int var10 = productPage * 4 + var9;
            if (var10 >= products.size()) {
               break;
            }

            this.drawProductCard(products.get(var10), var10, var9, var1, var2);
         }
      }

      int var14 = this.cardsY() + 230;
      float var15 = centeredTextY((double)var14, 18.0, INFO_FONT);
      RenderUtil.c((double)(var3 + 12), (double)var14, 30.0, 18.0, 6.0, new Color(49, 58, 84, 225));
      INFO_FONT.c("‹", (double)(var3 + 27), (double)var15, Color.WHITE.getRGB());
      RenderUtil.c((double)(var3 + var5 - 42), (double)var14, 30.0, 18.0, 6.0, new Color(49, 58, 84, 225));
      INFO_FONT.c("›", (double)(var3 + var5 - 27), (double)var15, Color.WHITE.getRGB());
      INFO_FONT.c(productPage + 1 + " / " + (this.maxProductPage() + 1), (double)(this.width / 2), (double)var15, new Color(176, 187, 212).getRGB());
      INFO_FONT.c(statusMessage, (double)(this.width / 2), (double)(this.cardsY() + 256), statusColor.getRGB());
      if (this.isHelpHovered(var1, var2)) {
         float var11 = 198.0F;
         float var12 = Math.max((float)(var3 + 12), Math.min(this.apiHelpX() - var11 / 2.0F, (float)(var3 + var5 - 12) - var11));
         float var13 = (float)(var4 + 109);
         RenderUtil.c((double)var12, (double)var13, (double)var11, 32.0, 6.0, new Color(9, 12, 20, 250));
         TOOLTIP_FONT.c("Opens Localts Settings to", (double)(var12 + var11 / 2.0F), (double)(var13 + 7.0F), Color.WHITE.getRGB());
         TOOLTIP_FONT.c("create or manage your API key", (double)(var12 + var11 / 2.0F), (double)(var13 + 19.0F), new Color(176, 187, 212).getRGB());
      }
   }

   private void drawProductCard(afg var1, int var2, int var3, int var4, int var5) {
      int var6 = this.cardX(var3);
      int var7 = this.cardsY();
      boolean var8 = var2 == selectedProductIndex;
      boolean var9 = ael.a((double)var6, (double)var7, (double)this.cardWidth(), 220.0, var4, var5);
      Color var10 = var8 ? new Color(50, 76, 111, 245) : (var9 ? new Color(44, 52, 77, 245) : new Color(31, 37, 55, 245));
      RenderUtil.c((double)var6, (double)var7, (double)this.cardWidth(), 220.0, 9.0, var10);
      int var11 = Math.min(this.cardWidth() - 10, 108);
      int var12 = var6 + this.cardWidth() / 2 - var11 / 2;
      RenderUtil.c((double)var12, (double)(var7 + 5), (double)var11, (double)var11, 6.0, new Color(13, 16, 27, 230));
      ResourceLocation var13 = this.productImage(var1);
      if (var13 != null) {
         RenderUtil.a(var13, (float)var12, (float)(var7 + 5), (float)var11, (float)var11, Color.WHITE);
      } else {
         INFO_FONT.c(this.productTag(var1), (double)(var6 + this.cardWidth() / 2), (double)(var7 + 47), new Color(145, 164, 210).getRGB());
      }

      LABEL_FONT.a(shorten(var1.aIR, 22), (double)(var6 + 8), (double)(var7 + 122), Color.WHITE.getRGB());
      TOOLTIP_FONT.a(shorten(var1.aIS.isEmpty() ? var1.aIT : var1.aIS, 34), (double)(var6 + 8), (double)(var7 + 139), new Color(175, 185, 208).getRGB());
      this.drawTag((float)(var6 + 8), (float)(var7 + 158), this.productTag(var1), this.productTagColor(var1));
      INFO_FONT.a(var1.aIU + " credits", (double)(var6 + 8), (double)(var7 + 186), new Color(118, 221, 178).getRGB());
      INFO_FONT.d(
         var1.aIV + " stock",
         (double)(var6 + this.cardWidth() - 8),
         (double)(var7 + 186),
         var1.aIV > 0 ? new Color(176, 187, 212).getRGB() : new Color(235, 125, 125).getRGB()
      );
      TOOLTIP_FONT.c("Click to view", (double)(var6 + this.cardWidth() / 2), (double)(var7 + 204), new Color(175, 185, 208).getRGB());
   }

   private void drawTag(float var1, float var2, String var3, Color var4) {
      float var5 = (float)(TOOLTIP_FONT.bQ(var3) + 20);
      RenderUtil.c((double)var1, (double)var2, (double)var5, 15.0, 7.0, ajd.d(var4, 55));
      TOOLTIP_FONT.a(var3, (double)(var1 + 10.0F), (double)centeredTextY((double)var2, 15.0, TOOLTIP_FONT), var4.getRGB());
   }

   private String productTag(afg var1) {
      return isCookie(var1) ? "COOKIE" : (isNfa(var1) ? "NFA" : "MINECRAFT");
   }

   private Color productTagColor(afg var1) {
      return isCookie(var1) ? new Color(244, 184, 94) : (isNfa(var1) ? new Color(132, 166, 255) : new Color(154, 225, 175));
   }

   private ResourceLocation productImage(afg var1) {
      return BUNDLED_PRODUCT_IMAGES.contains(var1.aIQ) ? new ResourceLocation("rise/images/localts_products/" + var1.aIQ + ".png") : null;
   }

   private boolean selectProductAt(int var1, int var2) {
      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = productPage * 4 + var3;
         if (var4 >= products.size()) {
            break;
         }

         int var5 = this.cardX(var3);
         if (ael.a((double)var5, (double)this.cardsY(), (double)this.cardWidth(), 220.0, var1, var2)) {
            selectedProductIndex = var4;
            afl.bx(products.get(var4).aIQ);
            productModalOpen = true;
            apiKeyBox.J(false);
            quantityBox.J(false);
            return true;
         }
      }

      return false;
   }

   private void drawProductModal(int var1, int var2) {
      afg var3 = selectedProduct();
      if (var3 != null) {
         RenderUtil.d(0.0, 0.0, (double)this.width, (double)this.height, new Color(0, 0, 0, 150));
         int var4 = Math.min(570, this.width - 30);
         int var5 = Math.min(350, this.height - 30);
         int var6 = this.width / 2 - var4 / 2;
         int var7 = this.height / 2 - var5 / 2;
         RenderUtil.c((double)var6, (double)var7, (double)var4, (double)var5, 12.0, new Color(28, 34, 50, 252));
         RenderUtil.c((double)(var6 + 14), (double)(var7 + 14), 166.0, 166.0, 8.0, new Color(13, 16, 27, 235));
         ResourceLocation var8 = this.productImage(var3);
         if (var8 != null) {
            RenderUtil.a(var8, (float)(var6 + 14), (float)(var7 + 14), 166.0F, 166.0F, Color.WHITE);
         } else {
            INFO_FONT.c(this.productTag(var3), (double)(var6 + 97), (double)(var7 + 83), new Color(145, 164, 210).getRGB());
         }

         TITLE_FONT.a(shorten(var3.aIR, 28), (double)(var6 + 198), (double)(var7 + 21), Color.WHITE.getRGB());
         this.drawTag((float)(var6 + 200), (float)(var7 + 63), this.productTag(var3), this.productTagColor(var3));
         INFO_FONT.a(
            var3.aIV + " in stock  •  Instant delivery",
            (double)(var6 + 198),
            (double)(var7 + 92),
            var3.aIV > 0 ? new Color(118, 221, 178).getRGB() : new Color(235, 125, 125).getRGB()
         );
         this.drawWrapped(
            var3.aIS.isEmpty() ? "Delivered automatically by Localts after purchase." : var3.aIS,
            (float)(var6 + 198),
            (float)(var7 + 120),
            (float)(var4 - 218),
            4,
            new Color(185, 195, 216).getRGB()
         );
         RenderUtil.c((double)(var6 + 14), (double)(var7 + 199), (double)(var4 - 28), 1.0, 0.0, new Color(67, 78, 108, 180));
         int var9 = var6 + var4 / 2 - 54;
         int var10 = var7 + 213;
         LABEL_FONT.d("Quantity", (double)(var9 - 16), (double)centeredTextY((double)var10, 25.0, LABEL_FONT), new Color(176, 187, 212).getRGB());
         RenderUtil.c((double)(var9 + 31), (double)var10, 54.0, 25.0, 6.0, new Color(13, 16, 27, 220));
         quantityBox.i(new Vector2d((double)(var9 + 58), (double)centeredTextY((double)var10, 25.0, QUANTITY_FONT)));
         quantityBox.qu();
         RenderUtil.c((double)(var9 + 90), (double)var10, 26.0, 25.0, 6.0, new Color(49, 58, 84, 225));
         INFO_FONT.c("+", (double)(var9 + 103), (double)centeredTextY((double)var10, 25.0, INFO_FONT), Color.WHITE.getRGB());
         RenderUtil.c((double)var9, (double)var10, 26.0, 25.0, 6.0, new Color(49, 58, 84, 225));
         INFO_FONT.c("−", (double)(var9 + 13), (double)centeredTextY((double)var10, 25.0, INFO_FONT), Color.WHITE.getRGB());
         INFO_FONT.c("Total: " + this.purchaseTotal(var3) + " credits", (double)(var6 + var4 / 2), (double)(var7 + 251), new Color(118, 221, 178).getRGB());
         RenderUtil.c(
            (double)(var6 + 14), (double)(var7 + var5 - 54), (double)(var4 - 28), 36.0, 7.0, var3.aIV > 0 ? new Color(62, 120, 98) : new Color(77, 59, 68)
         );
         INFO_FONT.c(
            var3.aIV > 0 ? "Purchase " + this.purchaseTotal(var3) + " credits" : "Out of stock",
            (double)(this.width / 2),
            (double)centeredTextY((double)(var7 + var5 - 54), 36.0, INFO_FONT),
            Color.WHITE.getRGB()
         );
         INFO_FONT.c("×", (double)(var6 + var4 - 22), (double)centeredTextY((double)(var7 + 8), 28.0, INFO_FONT), Color.WHITE.getRGB());
         TOOLTIP_FONT.c("Click outside or × to close", (double)(var6 + var4 / 2), (double)(var7 + var5 - 74), new Color(146, 159, 190).getRGB());
      }
   }

   private void handleModalClick(int var1, int var2, int var3) {
      int var4 = Math.min(570, this.width - 30);
      int var5 = Math.min(350, this.height - 30);
      int var6 = this.width / 2 - var4 / 2;
      int var7 = this.height / 2 - var5 / 2;
      if (this.isPrimaryClick(var3)) {
         if (ael.a((double)var6, (double)var7, (double)var4, (double)var5, var1, var2)
            && !ael.a((double)(var6 + var4 - 36), (double)(var7 + 8), 28.0, 28.0, var1, var2)) {
            int var8 = var6 + var4 / 2 - 54;
            if (ael.a((double)var8, (double)(var7 + 213), 26.0, 25.0, var1, var2)) {
               this.setQuantity(Math.max(1, this.quantity() - 1));
            }

            if (ael.a((double)(var8 + 90), (double)(var7 + 213), 26.0, 25.0, var1, var2)) {
               this.setQuantity(this.quantity() + 1);
            }

            quantityBox.d(var1, var2, var3);
            if (ael.a((double)(var6 + 14), (double)(var7 + var5 - 54), (double)(var4 - 28), 36.0, var1, var2)) {
               afg var9 = selectedProduct();
               if (var9 != null && var9.aIV > 0) {
                  productModalOpen = false;
                  quantityBox.J(false);
                  PURCHASE_RUNNABLE.run();
               }
            }
         } else {
            productModalOpen = false;
            quantityBox.J(false);
         }
      }
   }

   private int quantity() {
      try {
         return Math.max(1, Integer.parseInt(quantityBox.aaw.trim()));
      } catch (Exception var2) {
         return 1;
      }
   }

   private void setQuantity(int var1) {
      quantityBox.bX(String.valueOf(var1));
      quantityBox.ar(quantityBox.aaw.length());
   }

   private int purchaseTotal(afg var1) {
      long var2 = (long)var1.aIU * (long)this.quantity();
      return var2 > 2147483647L ? Integer.MAX_VALUE : (int)var2;
   }

   private void drawWrapped(String var1, float var2, float var3, float var4, int var5, int var6) {
      String[] var7 = var1.replace('\n', ' ').split("\\s+");
      String var8 = "";
      int var9 = 0;

      for (String var13 : var7) {
         String var14 = var8.isEmpty() ? var13 : var8 + " " + var13;
         if ((float)INFO_FONT.bQ(var14) > var4 && !var8.isEmpty()) {
            INFO_FONT.a(var8, (double)var2, (double)(var3 + (float)(var9 * 15)), var6);
            var8 = var13;
            if (++var9 >= var5) {
               return;
            }
         } else {
            var8 = var14;
         }
      }

      if (!var8.isEmpty() && var9 < var5) {
         INFO_FONT.a(var8, (double)var2, (double)(var3 + (float)(var9 * 15)), var6);
      }
   }

   private static void openApiDocs() {
      afo.A("api_settings", "https://localts.store/user/settings");

      try {
         if (!Desktop.isDesktopSupported() || !Desktop.getDesktop().isSupported(Action.BROWSE)) {
            throw new IOException("Browser opening is unavailable");
         }

         Desktop.getDesktop().browse(new URI("https://localts.store/user/settings"));
         statusMessage = "Opened Localts API-key settings in your browser";
         statusColor = Color.GREEN;
      } catch (Exception var1) {
         statusMessage = "Could not open Localts settings: https://localts.store/user/settings";
         statusColor = Color.YELLOW;
      }
   }

   private static String shorten(String var0, int var1) {
      return var0.length() <= var1 ? var0 : var0.substring(0, var1 - 3) + "...";
   }
}
