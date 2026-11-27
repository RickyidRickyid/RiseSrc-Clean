package hackclient.rise;

import java.awt.Color;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.x;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.render.chat.name"},
   description = "module.render.chat.description",
   category = Category.RENDER,
   autoEnabled = true,
   allowDisable = false
)
public final class ChatModule extends gj {
   private static final float atH = 4.0F;
   private final NumberValue atI = new NumberValue("Open Height", this, 130, 0, 200, 1);
   private final NumberValue atJ = new NumberValue("Width", this, 320, 40, 320, 1);
   private final NumberValue atK = new NumberValue("Max Closed Height", this, 130, 0, 500, 1);
   private final NumberValue atL = new NumberValue("Message disappearance speed", this, 5000, 0, 5000, 1);
   private final BooleanValue atM = new BooleanValue("Background", this, true);
   private final BooleanValue atN = new BooleanValue("Hide Player Source Messages", this, false);
   private final BooleanValue atO = new BooleanValue("Image Chat", this, true);
   private final yp atP = new yp();
   private final DragValue atQ = new DragValue("", this, new Vector2d(200.0, 200.0), false, true);
   private final afq atR = new afq(afr.aJQ, 500L);
   private final afq atS = new afq(afr.aJW, 400L);
   private final afq atT = new afq(afr.aJz, 400L);
   private final afq atU = new afq(afr.aJQ, 500L);
   private final agu atV = new agu();
   private final agm atW = aHu.fontRendererObj;
   private final agm atX = aHu.fontRendererObj;
   private static final String atY = ChatUtil.getPrefix();
   private static final String atZ = "[Rise] ";
   private static final ahg aua = new ahg();
   private final BooleanValue aub = new BooleanValue("Pinyin Chinese IME", this, false);
   private static final String auc = nd();
   private static final int aud = 100;
   private int aue = -1;
   private String auf = "";
   private agw aug = new agw(new Vector2d(0.0, 0.0), this.atX, Color.WHITE, agv.aMv, "", 1000.0F, auc);
   private int auh;
   private int aui;
   private float auj;
   public boolean aqk;
   public boolean agu;
   private rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   private aej<String> auk = new aej<>(20);
   private ArrayList<String> aul;
   private InterfaceModule aps;
   @EventLink
   public final dk<Event_dx> aum = var1 -> {
      char var2 = var1.cP();
      if (var2 == '.' || var2 == 12290) {
         if (var1.cQ() == null) {
            aHu.a(new CommandPalette(null));
            var1.cF();
            return;
         }

         if (var1.cQ() instanceof net.optifine.gui.c) {
            String var3 = this.nx().getText();
            if (var3 == null || var3.trim().isEmpty()) {
               aHu.a(new CommandPalette(aHu.bkp));
               var1.cF();
               return;
            }
         }
      }

      if (var2 == '/' || var2 == '.') {
         this.aug.J(true);
         this.aug.b(var2, var1.cO());
      }
   };
   @EventLink
   public final dk<Event_fi> aun = var1 -> {
      Packet var2 = var1.ds();
      if (var2 instanceof net.minecraft.network.play.server.bm) {
         this.aul = new ArrayList<>(Arrays.asList(((net.minecraft.network.play.server.bm)var2).aiD()));

         for (String var4 : this.aul) {
            ChatUtil.b(var4);
         }
      }
   };
   @EventLink
   public final dk<Event_dt> auo = var1 -> {
      int var2 = var1.cO();
      char var3 = var1.cP();
      boolean var4 = aHu.bkp instanceof net.optifine.gui.c;
      if (Character.getType(var3) == 18 || var3 >= '\uf700' && var3 <= '\uf8ff') {
         var3 = 0;
      }

      if (var4 && this.aub.xq() && ahh.isEnabled()) {
         this.aug.aCi = true;
         if (aua.a(this.aug, var3, var2)) {
            return;
         }
      }

      switch (var2) {
         case 15:
            if (this.aul == null) {
               String var9 = this.nx().getText();
               if (!var9.startsWith(".") && !var9.isEmpty()) {
                  net.minecraft.util.b var6 = null;
                  if (aHu.bkA != null && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
                     var6 = aHu.bkA.dh();
                  }

                  aHu.bki.bnB.u(new x(var9, var6));
               }

               this.aul = new ArrayList<>();
            } else if (!this.aul.isEmpty()) {
               String[] var10 = this.aug.getText().split(" ");
               int var11 = this.aul.indexOf(var10[var10.length - 1]);
               var10[var10.length - 1] = this.aul.get(this.aul.size() > var11 + 1 ? var11 + 1 : 0);
               this.aug.aaw = String.join(" ", var10);
               this.aug.aMy = this.aug.getText().length();
            }

            return;
         case 28:
            if (this.aug.getText().isEmpty()) {
               return;
            }

            String var8 = this.aug.getText();
            if (!var8.startsWith("#") && var8.length() > 100 && this.atP.Z(var8)) {
               ChatUtil.d(ChatUtil.getPrefix() + net.minecraft.util.an.dzn + "Vanilla chat only sends 100 characters. Long image URLs will be truncated.");
            }

            if (!var8.startsWith("#") && var8.length() > 100) {
               var8 = var8.substring(0, 100);
            }

            aHu.bki.sendChatMessage(var8);
            if (this.auk.isEmpty() || !var8.equals(this.auk.get(this.auk.size() - 1))) {
               this.auk.add(var8);
            }

            this.aug.aaw = "";
            this.aug.aMy = 0;
            this.aue = -1;
            this.auf = "";
            aHu.a((net.minecraft.client.gui.bp)null);
            return;
         case 200:
            if (this.auk.isEmpty()) {
               return;
            }

            if (this.aue == -1) {
               this.auf = this.aug.aaw;
               this.aue = 0;
            } else {
               this.aue = Math.min(this.aue + 1, this.auk.size() - 1);
            }

            int var7 = this.auk.size() - 1 - this.aue;
            this.aug.aaw = this.auk.get(var7);
            this.aug.aMy = this.aug.aaw.length();
            return;
         case 208:
            if (!this.auk.isEmpty() && this.aue != -1) {
               this.aue--;
               if (this.aue < 0) {
                  this.aug.aaw = this.auf;
                  this.aug.aMy = this.aug.aaw.length();
                  this.auf = "";
               } else {
                  int var5 = this.auk.size() - 1 - this.aue;
                  this.aug.aaw = this.auk.get(var5);
                  this.aug.aMy = this.aug.aaw.length();
               }

               return;
            }

            return;
         default:
            this.aug.aCi = var4;
            this.aug.b(var3, var2);
      }
   };
   @EventLink
   public final dk<ft> aup = var1 -> {
      this.mZ();
      this.nc();
   };

   public ChatModule() {
      this.nb();
   }

   public void mZ() {
      this.nb();
      this.sj();
      if (this.aps == null) {
         this.aps = this.e(InterfaceModule.class);
      }

      boolean var1 = this.aps.my().xq().getName().equals("Rise");
      this.agu = aHu.bkp instanceof net.optifine.gui.c;
      this.auj = this.atW.tZ();
      var var2 = new ArrayList<>(aHu.bky.Fk().btx);
      int var3 = this.p(var2);
      float var4 = Math.min((float)(this.agu ? this.atI : this.atK).xq().intValue(), this.auj * (float)var3 + (float)(var3 == 0 ? 0 : 7));
      this.atU
         .S((double)Math.min(var4, this.auj * (this.agu ? var4 : (float)this.aui) + (float)(this.auj * (this.agu ? var4 : (float)this.aui) == 0.0F ? 0 : 7)));
      this.atQ.aKs = new Vector2d(this.atJ.xq().doubleValue(), this.atU.tp());
      this.atQ.atb = new Vector2d((double)this.sj().qO(), (double)(aHu.ka.getScaledHeight() - 10 - 20) - this.atQ.aKs.y);
      Vector2d var5 = new Vector2d(this.atQ.atb.x + 5.0, this.atQ.atb.y + this.atQ.aKs.y - 1.5);
      Vector2d var6 = new Vector2d(var5.getX(), var5.getY());
      double var7 = Math.min(this.atQ.aKs.y / 5.0, 6.0);
      if (this.atM.xq()) {
         if (var1) {
            double var9 = this.aps != null ? this.aps.mp() : var7;
            this.b(gh.kX, 1).c(() -> RenderUtil.c(this.atQ.atb.x, this.atQ.atb.y, this.atQ.aKs.x, this.atQ.aKs.y, var9, aef.su()));
            this.b(gh.kV).c(() -> RenderUtil.c(this.atQ.atb.x + 1.0, this.atQ.atb.y + 1.0, this.atQ.aKs.x - 2.0, this.atQ.aKs.y - 2.0, var9, this.sj().so()));
            this.b(gh.kW).c(() -> RenderUtil.c(this.atQ.atb.x, this.atQ.atb.y, this.atQ.aKs.x, this.atQ.aKs.y, var9, Color.BLACK));
         } else {
            this.b(gh.kX, 1).c(() -> RenderUtil.d(this.atQ.atb.x, this.atQ.atb.y, this.atQ.aKs.x, this.atQ.aKs.y, new Color(0, 0, 0, 130)));
         }
      }

      this.b(gh.kX, 1).c(() -> {
         GL11.glEnable(3089);
         RenderUtil.g(this.atQ.atb.x, this.atQ.atb.y, this.atQ.aKs.x, this.atQ.aKs.y);
         this.atR.S(0.0);
         var5.setY(var5.getY() + this.atR.tp() - this.atV.un());
         this.atV.F(this.agu);
         this.atV.I(true);
         this.atV.X((double)(-this.auj * (float)var3) + this.atQ.aKs.y - 6.0);
         if (!this.agu) {
            this.atV.W(0.0);
         }

         if (var2.size() > 150) {
            var var5x = aHu.bky.Fk().btx;

            while (var5x.size() > 100) {
               var5x.remove(var5x.size() - 1);
            }
         }

         label166:
         if (this.auh < var3) {
            if (this.atN.xq()) {
               aHu.bky.Fk().btx.removeIf(var0 -> var0.Ey().getFormattedText().contains(":"));
               if (this.auh >= aHu.bky.Fk().btx.size()) {
                  break label166;
               }
            }

            this.atR.V(this.atR.tp() + (double)((float)(var3 - this.auh) * this.auj));
            this.atR.S(this.atR.tp());
            this.aui = this.aui + (var3 - this.auh);
            this.aui = (int)Math.max(Math.min((float)this.atK.xq().intValue() / this.auj, (float)this.aui), 0.0F);
         }

         this.auh = var3;
         if (this.bN.T((long)this.atL.xq().intValue()) || this.aui == 0) {
            this.bN.aX();
            this.aui = Math.max(0, this.aui - 1);
         }

         net.minecraft.util.ba var33 = null;

         for (net.minecraft.client.gui.a var7x : var2) {
            var5.setX(var6.getX());
            yo var8 = this.a(var7x);
            float var9x = this.a(var8);
            float var10 = var9x > 0.0F ? 4.0F : 0.0F;
            float var11 = this.auj + var10 + var9x;
            var5.setY(var5.getY() - (double)var11);
            float var12 = (float)(var5.getY() + (double)var9x + (double)var10);
            float var13 = (float)var5.getY();
            double var14 = this.atQ.atb.y - (double)this.auj + (double)(this.agu ? 0 : 6);
            double var16 = this.atQ.atb.y + this.atQ.aKs.y;
            if (!(var5.y + (double)var11 < var14) && !(var5.y > var16)) {
               for (net.minecraft.util.ba var19 : var7x.Ey()) {
                  String var20 = var19.arV();
                  net.minecraft.util.an var21 = var19.asb().ash() == null ? net.minecraft.util.an.dzx : var19.asb().ash();
                  float var22 = (float)var5.getX();
                  if (var20.startsWith(atY) || var20.startsWith("[Rise] ")) {
                     String var24 = var20.startsWith(atY) ? atY : "[Rise] ";
                     this.a(this.atW, var24, var22, var12);
                     float var25 = (float)this.atW.bQ(var24);
                     if (this.agu && ael.e((double)var22, (double)var12, (double)var25, (double)this.auj)) {
                        var33 = var19;
                     }

                     var5.x += (double)var25;
                     var20 = var20.substring(var24.length());
                     var22 = (float)var5.getX();
                  }

                  String var39 = var20.toLowerCase();
                  String[] var40 = new String[]{"billionaire2", "billionaire", rip.vantage.network.core.a.aLC().bX()};
                  int var26 = -1;
                  String var27 = null;

                  for (String var31 : var40) {
                     int var32 = var39.indexOf(var31);
                     if (var32 != -1) {
                        var26 = var32;
                        var27 = var31;
                        break;
                     }
                  }

                  if (var26 != -1 && var27 != null) {
                     String var42 = var20.substring(0, var26);
                     String var43 = var20.substring(var26, var26 + var27.length());
                     String var44 = var20.substring(var26 + var27.length());
                     if (!var42.isEmpty()) {
                        this.atW.b(var21 + var42, (double)var22, (double)var12, 16777215);
                        float var45 = (float)this.atW.bQ(var42);
                        if (this.agu && ael.e((double)var22, (double)var12, (double)var45, (double)this.auj)) {
                           var33 = var19;
                        }

                        var5.x += (double)var45;
                        var22 = (float)var5.getX();
                     }

                     this.a(this.atW, var43, var22, var12);
                     float var46 = (float)this.atW.bQ(var43);
                     if (this.agu && ael.e((double)var22, (double)var12, (double)var46, (double)this.auj)) {
                        var33 = var19;
                     }

                     var5.x += (double)var46;
                     var22 = (float)var5.getX();
                     if (!var44.isEmpty()) {
                        this.atW.b(var21 + var44, (double)var22, (double)var12, 16777215);
                        float var47 = (float)this.atW.bQ(var44);
                        if (this.agu && ael.e((double)var22, (double)var12, (double)var47, (double)this.auj)) {
                           var33 = var19;
                        }

                        var5.x += (double)var47;
                     }
                  } else {
                     float var41 = (float)this.atW.b(var21 + var20, (double)var22, (double)var12, 16777215) - var22;
                     if (this.agu && ael.e((double)var22, (double)var12, (double)var41, (double)this.auj)) {
                        var33 = var19;
                     }

                     var5.x += (double)var41;
                  }
               }

               int var35 = var8 == null ? -1 : var8.nT();
               if (var8 != null && var9x > 0.0F && var35 >= 0) {
                  int var36 = var8.q(this.na());
                  int var37 = var8.r(this.na());
                  RenderUtil.d(var6.getX(), (double)var13, (double)var36, (double)var37, new Color(30, 30, 30, 200));
                  RenderUtil.a(var35, (float)var6.getX(), var13, (float)var36, (float)var37, Color.WHITE);
               }
            }
         }

         if (var33 != null) {
            Vector2d var34 = ael.sE();
            aHu.bkp.handleComponentHover(var33, (int)var34.getX(), (int)var34.getY());
            if (!this.aqk && Mouse.isButtonDown(0)) {
               aHu.bkp.handleComponentClick(var33);
            }

            this.aqk = Mouse.isButtonDown(0);
         }

         if (this.atM.xq()) {
            this.atV.a(new Vector2d(this.atQ.atb.x + this.atQ.aKs.x - 5.0, this.atQ.atb.y + 5.0), this.atQ.aKs.y - 10.0);
         }

         GL11.glDisable(3089);
      });
   }

   private int p(List<net.minecraft.client.gui.a> var1) {
      int var2 = var1.size();

      for (net.minecraft.client.gui.a var4 : var1) {
         float var5 = this.a(this.a(var4));
         if (var5 > 0.0F) {
            var2 += Math.max(1, (int)Math.ceil((double)(var5 / this.auj)));
         }
      }

      return var2;
   }

   private float a(yo var1) {
      if (this.atO.xq() && var1 != null && !var1.nO() && var1.isLoaded()) {
         this.atP.c(var1);
         return (float)var1.r(this.na());
      } else {
         return 0.0F;
      }
   }

   private float na() {
      return Math.max(1.0F, (float)this.atJ.xq().doubleValue() - 10.0F);
   }

   private yo a(net.minecraft.client.gui.a var1) {
      if (this.atO.xq() && var1 != null && var1.EC()) {
         net.minecraft.util.ba var2 = var1.EB() == null ? var1.Ey() : var1.EB();
         String var3 = this.atP.aa(var2.asc());
         if (var3 == null) {
            return null;
         } else {
            yo var4 = this.atP.ad(var3);
            if (var4 == null) {
               this.atP.b(new yo(var3, var1.Ez(), var1.EA()));
               var4 = this.atP.ad(var3);
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   private void nb() {
      if (aHu != null && aHu.bky != null) {
         if (!(aHu.bky.Fk() instanceof yv)) {
            net.minecraft.client.gui.ar var1 = aHu.bky.Fk();
            yv var2 = new yv(aHu);
            if (var1 != null) {
               var2.FF().addAll(var1.FF());
               var2.FL().addAll(var1.FL());
               var2.btx.addAll(var1.btx);
               var2.bty = var1.bty;
               var2.btz = var1.btz;
            }

            aHu.bky.bqY = var2;
            System.out.println("[ChatImage] Installed RiseGuiNewChat hook");
         }
      }
   }

   public void nc() {
      this.sj();
      if (this.aps == null) {
         this.aps = this.e(InterfaceModule.class);
      }

      boolean var1 = this.aps.my().xq().getName().equals("Rise");
      if (!this.aub.xq()) {
         aua.aX();
         ahh.L(false);
         ahh.setEnabled(false);
      } else {
         ahh.L(true);
      }

      if (!this.agu) {
         aua.aX();
      }

      if (var1) {
         this.atS.h(!this.agu ? 300L : 850L);
         this.atS.a(!this.agu ? afr.aJP : afr.aJW);
      } else {
         this.atS.h(0L);
         this.atS.a(!this.agu ? afr.aJP : afr.aJW);
      }

      this.atS.S(!this.agu ? 0.0 : 1.0);
      this.atT.S(this.agu ? 255.0 : 0.0);
      double var2 = this.atS.tp() > 1.0 ? 1.0 + (this.atS.tp() - 1.0) * 0.4 : this.atS.tp();
      this.aug.bY("");
      if (!(this.atS.tp() <= 0.0)) {
         Vector2d var4 = new Vector2d((double)this.sj().qO(), (double)((float)aHu.ka.getScaledHeight() - this.sj().qO() - gc.ku.a(20, ge.kI).tZ() - 3.0F));
         Vector2d var5 = new Vector2d(this.atQ.aKs.x, (double)this.atX.tZ() + 7.5);
         Runnable var6 = () -> {
            GlStateManager.KH();
            GlStateManager.E((var4.x + var5.x / 2.0) * (1.0 - var2), (var4.y + var5.y / 2.0) * (1.0 - var2), 0.0);
            GlStateManager.D(var2, var2, 0.0);
         };
         if (var1) {
            double var7 = this.aps != null ? this.aps.mp() : 6.0;
            this.b(gh.kX, 1).c(() -> {
               var6.run();
               RenderUtil.c(var4.x, var4.y, var5.x, var5.y, var7, ajd.d(aef.su(), Math.min((int)this.atT.tp(), aef.su().getAlpha())));
               GlStateManager.KI();
            });
            this.b(gh.kV).c(() -> {
               var6.run();
               RenderUtil.c(var4.x, var4.y, var5.x, var5.y, var7, this.sj().so());
               GlStateManager.KI();
            });
            this.b(gh.kW).c(() -> {
               var6.run();
               RenderUtil.c(var4.x, var4.y, var5.x, var5.y, var7, Color.BLACK);
               GlStateManager.KI();
            });
         } else {
            this.b(gh.kX, 1).c(() -> {
               var6.run();
               RenderUtil.d(var4.x, var4.y, var5.x, var5.y, new Color(0, 0, 0, Math.min((int)this.atT.tp(), 130)));
               GlStateManager.KI();
            });
         }

         this.aug.b(ajd.d(Color.WHITE, (int)this.atT.tp()));
         this.aug.c(this.atX);
         this.aug.i(new Vector2d((double)(this.sj().qO() + 5.0F), (double)((float)aHu.ka.getScaledHeight() - this.atX.tZ() - this.sj().qO())));
         this.b(gh.kX, 1).c(() -> {
            var6.run();
            this.aug.qu();
            if (this.agu && this.aub.xq()) {
               int var3 = Math.min(255, Math.max(0, (int)this.atT.tp()));
               String var4x = aho.cf(ahh.isEnabled() ? "ui.chat.pinyin_ime.hint.on" : "ui.chat.pinyin_ime.hint.off");
               float var5x = (float)var4.x + 6.0F;
               float var6x = (float)var4.y - this.atX.tZ() - 2.0F;
               var var7x = new ArrayList(3);
               var7x.add(var4x);
               if (ahh.isEnabled()) {
                  var7x.add(aho.cf("ui.chat.pinyin_ime.hint.help"));

                  try {
                     File var8 = net.minecraft.client.d.BL().bkD;
                     File var9 = var8 == null ? null : new File(var8, "Rise");
                     File var10 = var9 == null ? null : new File(var9, "pinyin_dict.properties");
                     File var11 = var9 == null ? null : new File(var9, "pinyin_dict.tsv");
                     File var12 = var9 == null ? null : new File(var9, "pinyin_dict.txt");
                     boolean var13 = var10 != null && var10.isFile();
                     var13 |= var11 != null && var11.isFile();
                     var13 |= var12 != null && var12.isFile();
                     if (!var13 && var9 != null && var9.isDirectory()) {
                        File[] var14 = var9.listFiles((var0, var1xx) -> var1xx != null && var1xx.toLowerCase(Locale.ROOT).endsWith(".dict.yaml"));
                        var13 = var14 != null && var14.length > 0;
                     }

                     boolean var49 = !var13;
                     if (var49) {
                        var7x.add(aho.cf("ui.chat.pinyin_ime.dict.help"));
                     }
                  } catch (Throwable var33) {
                  }
               }

               double var39 = 4.0;
               double var41 = 2.0;
               double var44 = (double)this.atX.tZ();
               double var50 = 0.0;

               for (String var17 : (Iterable<String>)(Object)(var7x)) {
                  if (var17 != null && !var17.isEmpty()) {
                     var50 = Math.max(var50, (double)this.atX.bQ(var17));
                  }
               }

               int var53 = Math.max(1, var7x.size());
               double var56 = var50 + 8.0;
               double var19 = (double)var53 * var44 + 4.0 + (double)(var53 - 1);
               double var21 = (double)var5x - 4.0;
               double var23 = (double)var6x - (double)(var53 - 1) * (var44 + 1.0);
               double var25 = var23 - 2.0;
               this.b(gh.kW).c(() -> {
                  var6.run();
                  RenderUtil.c(var21, var25, var56, var19, 6.0, Color.BLACK);
                  GlStateManager.KI();
               });
               this.b(gh.kV).c(() -> {
                  var6.run();
                  RenderUtil.c(var21, var25, var56, var19, 6.0, this.sj().so());
                  GlStateManager.KI();
               });
               RenderUtil.c(var21, var25, var56, var19, 6.0, ajd.d(aef.su(), Math.min(var3, aef.su().getAlpha())));

               for (int var29 = 0; var29 < var53; var29++) {
                  String var30 = (String)var7x.get(var29);
                  if (var30 != null && !var30.isEmpty()) {
                     float var31 = (float)((double)var6x - (double)var29 * (var44 + 1.0));
                     int var32 = var29 == 0 ? 180 : (var29 == 1 ? 140 : 120);
                     this.atX.b(var30, (double)var5x, (double)var31, ajd.d(Color.WHITE, Math.min(var3, var32)).hashCode());
                  }
               }
            }

            if (this.agu && this.aub.xq() && ahh.isEnabled() && aua.uL()) {
               String var34 = aua.uX();
               var var35 = aua.uY();
               if (var34 != null && !var34.isEmpty()) {
                  int var36 = Math.min(255, Math.max(0, (int)this.atT.tp()));
                  float var37 = this.aug.uu();
                  float var38 = this.aug.uv();
                  this.atX.b(var34, (double)var37, (double)var38, ajd.d(new Color(220, 220, 220), var36).hashCode());
                  double var40 = (double)this.atX.bQ(var34);
                  RenderUtil.d((double)var37, (double)(var38 + this.atX.tZ() + 1.0F), var40, 1.0, ajd.d(Color.WHITE, Math.min(var36, 180)));
                  if (var35 != null && !var35.isEmpty()) {
                     float var42 = (float)this.aug.oc().x;
                     float var43 = var38 - this.atX.tZ() - 3.0F;
                     StringBuilder var45 = new StringBuilder();
                     int var48 = Math.min(9, var35.size());
                     int var51 = aua.uW();

                     for (int var15 = 0; var15 < var48; var15++) {
                        if (var15 > 0) {
                           var45.append("  ");
                        }

                        String var54 = var15 + 1 + "." + (String)var35.get(var15);
                        if (var15 == var51) {
                           var45.append('[').append(var54).append(']');
                        } else {
                           var45.append(var54);
                        }
                     }

                     var45.append(aua.vc());
                     String var52 = var45.toString();
                     double var55 = (double)(this.atX.bQ(var52) + 6);
                     double var18 = (double)(this.atX.tZ() + 4.0F);
                     RenderUtil.d((double)(var42 - 2.0F), (double)(var43 - 2.0F), var55, var18, ajd.d(new Color(0, 0, 0), Math.min(var36, 140)));
                     this.atX.b(var52, (double)(var42 + 1.0F), (double)var43, ajd.d(Color.WHITE, var36).hashCode());
                  }
               }
            }

            GlStateManager.KI();
            if (!this.agu) {
               this.aug.aaw = "";
            }
         });
         if (!this.agu) {
            this.aug.aaw = "";
            this.aul = null;
         }
      }
   }

   private void a(agm var1, String var2, float var3, float var4) {
      String var5 = net.minecraft.util.an.gg(var2);
      Color var6 = this.sj().sk();
      Color var7 = this.sj().sl();
      long var8 = System.currentTimeMillis();
      double var10 = 0.005;
      float var12 = var3;
      int var13 = var5.length();

      for (int var14 = 0; var14 < var13; var14++) {
         char var15 = var5.charAt(var14);
         double var16 = (double)var14 / (double)var13 * Math.PI * 2.0;
         float var18 = (float)((Math.sin((double)var8 * var10 + var16) + 1.0) * 0.5);
         int var19 = (int)((float)var6.getRed() + (float)(var7.getRed() - var6.getRed()) * var18);
         int var20 = (int)((float)var6.getGreen() + (float)(var7.getGreen() - var6.getGreen()) * var18);
         int var21 = (int)((float)var6.getBlue() + (float)(var7.getBlue() - var6.getBlue()) * var18);
         int var22 = (int)((float)var6.getAlpha() + (float)(var7.getAlpha() - var6.getAlpha()) * var18);
         var1.b(String.valueOf(var15), (double)var12, (double)var4, new Color(var19, var20, var21, var22).getRGB());
         var12 += (float)var1.bQ(String.valueOf(var15));
      }
   }

   private static String nd() {
      StringBuilder var0 = new StringBuilder(4096);

      for (char var1 = 0; var1 < '\uffff'; var1++) {
         if (net.minecraft.util.l.o(var1) || var1 == ' ') {
            var0.append(var1);
         }
      }

      return var0.toString();
   }

   @Generated
   public NumberValue ne() {
      return this.atI;
   }

   @Generated
   public NumberValue nf() {
      return this.atJ;
   }

   @Generated
   public NumberValue ng() {
      return this.atK;
   }

   @Generated
   public NumberValue nh() {
      return this.atL;
   }

   @Generated
   public BooleanValue ni() {
      return this.atM;
   }

   @Generated
   public BooleanValue nj() {
      return this.atN;
   }

   @Generated
   public BooleanValue nk() {
      return this.atO;
   }

   @Generated
   public yp nl() {
      return this.atP;
   }

   @Generated
   public DragValue nm() {
      return this.atQ;
   }

   @Generated
   public afq nn() {
      return this.atR;
   }

   @Generated
   public afq no() {
      return this.atS;
   }

   @Generated
   public afq np() {
      return this.atT;
   }

   @Generated
   public afq nq() {
      return this.atU;
   }

   @Generated
   public agu nr() {
      return this.atV;
   }

   @Generated
   public agm ns() {
      return this.atW;
   }

   @Generated
   public agm nt() {
      return this.atX;
   }

   @Generated
   public BooleanValue nu() {
      return this.aub;
   }

   @Generated
   public int nv() {
      return this.aue;
   }

   @Generated
   public String nw() {
      return this.auf;
   }

   @Generated
   public agw nx() {
      return this.aug;
   }

   @Generated
   public int ny() {
      return this.auh;
   }

   @Generated
   public int nz() {
      return this.aui;
   }

   @Generated
   public float nA() {
      return this.auj;
   }

   @Generated
   public boolean nB() {
      return this.aqk;
   }

   @Generated
   public boolean kH() {
      return this.agu;
   }

   @Generated
   public rip.vantage.commons.util.time.a nC() {
      return this.bN;
   }

   @Generated
   public aej<String> nD() {
      return this.auk;
   }

   @Generated
   public ArrayList<String> nE() {
      return this.aul;
   }

   @Generated
   public InterfaceModule nF() {
      return this.aps;
   }

   @Generated
   public dk<Event_dx> nG() {
      return this.aum;
   }

   @Generated
   public dk<Event_fi> nH() {
      return this.aun;
   }

   @Generated
   public dk<Event_dt> nI() {
      return this.auo;
   }

   @Generated
   public dk<ft> mI() {
      return this.aup;
   }
}
