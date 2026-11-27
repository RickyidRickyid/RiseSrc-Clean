package hackclient.rise;

import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import lombok.Generated;
import org.lwjgl.input.Keyboard;

public class agw {
   public String aaw = "";
   public boolean aCi;
   public int aMy;
   public Vector2d atb;
   public float width;
   public agm ls;
   public Color apU;
   public agv aMz;
   public String aMA;
   public boolean aMB;
   private int aMC;
   private int aMD = 32767;
   private String aME = uw();
   private double gW;
   private double aMF;
   private double aMG;
   private float aMH;
   private float aMI;
   public rip.vantage.commons.util.time.a aMJ = new rip.vantage.commons.util.time.a();

   public agw(Vector2d var1, agm var2, Color var3, agv var4, String var5, float var6, boolean var7) {
      this.atb = var1;
      this.ls = var2;
      this.apU = var3;
      this.aMz = var4;
      this.aMA = var5;
      this.width = var6;
      this.aMB = var7;
   }

   public agw(Vector2d var1, agm var2, Color var3, agv var4, String var5, float var6) {
      this(var1, var2, var3, var4, var5, var6, false);
   }

   public agw(Vector2d var1, agm var2, Color var3, agv var4, String var5, float var6, String var7) {
      this(var1, var2, var3, var4, var5, var6, false);
      this.aME = var7;
   }

   public void qu() {
      this.aMJ.aX();
      Keyboard.enableRepeatEvents(true);
      this.aMy = Math.max(0, Math.min(this.aMy, this.aaw.length()));
      this.aMI = (float)this.atb.y;
      boolean var1 = this.isEmpty();
      String var2 = var1 ? this.aMA : (this.aMB ? "*".repeat(this.aaw.length()) : this.aaw);
      String var3;
      if (var1) {
         this.aMC = 0;
         var3 = var2;
      } else {
         this.aMC = this.bV(var2);
         var3 = var2.substring(this.aMC);

         while ((float)this.ls.bQ(var3) > this.width && !var3.isEmpty()) {
            var3 = var3.substring(0, var3.length() - 1);
         }
      }

      float var4 = (float)this.ls.bQ(var3);
      double var5 = (double)System.currentTimeMillis();
      double var7 = Math.min(Math.abs(var5 - this.aMG), 500.0);
      this.aMG = var5;
      switch (agx.aMK[this.aMz.ordinal()]) {
         case 1:
            byte var9 = 20;

            for (int var10 = 0; (double)var10 < var7; var10++) {
               this.gW = (this.gW * 19.0 + (this.atb.x - (double)(var4 / 2.0F))) / 20.0;
            }
            break;
         case 2:
         default:
            this.gW = this.atb.x;
      }

      if (var1) {
         this.ls
            .a(
               var3,
               this.gW,
               this.atb.y,
               new Color(this.apU.getRed(), this.apU.getBlue(), this.apU.getGreen(), (int)((float)this.apU.getAlpha() * (this.aCi ? 0.3F : 0.2F))).hashCode()
            );
      } else {
         this.ls.a(var3, this.gW, this.atb.y, this.apU.hashCode());
      }

      if (this.aCi) {
         String var13 = this.c(var2, this.aMC, this.aMy);
         float var14 = (float)this.ls.bQ(var13);
         this.aMH = (float)(this.gW + (double)var14);

         for (int var12 = 0; (double)var12 < var7; var12++) {
            this.aMF = (this.aMF * 19.0 + (double)(var14 - 2.0F)) / 20.0;
         }

         (this.ls == net.minecraft.client.d.BL().fontRendererObj ? gc.ku.a(18, ge.kI) : this.ls)
            .a(
               "|",
               (double)((float)(this.gW + this.aMF + 1.0)),
               this.atb.y - 1.0,
               new Color(
                     this.apU.getRed(),
                     this.apU.getBlue(),
                     this.apU.getGreen(),
                     this.apU.getAlpha() == 0 ? 0 : (int)((Math.sin((double)System.currentTimeMillis() / 150.0) + 1.0) / 2.0 * 255.0)
                  )
                  .hashCode()
            );
      }
   }

   public float uu() {
      return this.aMH;
   }

   public float uv() {
      return this.aMI;
   }

   private int bV(String var1) {
      if ((float)this.ls.bQ(var1) <= this.width) {
         return 0;
      } else {
         int var2 = this.aMy;

         while (var2 > 0 && (float)this.ls.bQ(var1.substring(var2 - 1, this.aMy)) < this.width) {
            var2--;
         }

         return var2;
      }
   }

   private String c(String var1, int var2, int var3) {
      var2 = Math.max(0, Math.min(var2, var1.length()));
      var3 = Math.max(var2, Math.min(var3, var1.length()));
      return var1.substring(var2, var3);
   }

   public void d(int var1, int var2, int var3) {
      Vector2d var4 = this.oc();
      boolean var5 = agt.c(
         var4.x + (double)(this.aMz == agv.aMw ? -this.width / 2.0F : 0.0F), var4.y, (double)this.width, (double)this.ls.tZ(), (double)var1, (double)var2
      );
      this.aCi = var3 == 0 && var5;
      if (this.aCi) {
         this.aMy = this.aaw.length();
      }
   }

   public void b(char var1, int var2) {
      if (this.aCi && var2 != 28) {
         this.aMy = Math.max(0, Math.min(this.aMy, this.aaw.length()));
         String var3 = String.valueOf(var1);
         boolean var4 = Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157) || Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220);
         if (var2 != 208 && var2 != 200) {
            if (var4 && var2 == 47) {
               try {
                  String var8 = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                  int var6 = this.aaw.length();
                  this.r(var8, this.aMy);
                  this.aMy = this.aMy + (this.aaw.length() - var6);
               } catch (IOException | UnsupportedFlavorException var7) {
               }
            } else if (var4 && var2 == 46) {
               Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(this.aaw), null);
            } else if (var2 == 211 && !this.aaw.isEmpty()) {
               this.aq(this.aMy + 1);
            } else if (var2 == 14 && !this.aaw.isEmpty()) {
               this.aq(this.aMy);
               this.aMy--;
               if (var4) {
                  while (this.aMy > 0) {
                     this.aq(this.aMy);
                     this.aMy--;
                  }
               }
            } else if (var2 == 205) {
               this.aMy++;
               if (var4) {
                  this.aMy = this.aaw.length();
               }
            } else if (var2 == 203) {
               this.aMy--;
               if (var4) {
                  this.aMy = 0;
               }
            } else {
               if (this.m(var1)) {
                  int var5 = this.aaw.length();
                  this.r(var3, this.aMy);
                  if (this.aaw.length() > var5) {
                     this.aMy++;
                  }
               }

               this.aMy = Math.max(0, Math.min(this.aMy, this.aaw.length()));
            }
         }
      }
   }

   public int bW(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.aMy = Math.max(0, Math.min(this.aMy, this.aaw.length()));
         int var2 = this.aaw.length();
         this.r(var1, this.aMy);
         int var3 = this.aaw.length() - var2;
         if (var3 > 0) {
            this.aMy = Math.max(0, Math.min(this.aMy + var3, this.aaw.length()));
         }

         return var3;
      } else {
         return 0;
      }
   }

   private boolean m(char var1) {
      if (var1 == 0) {
         return false;
      } else if (var1 == '\n' || var1 == '\r' || var1 == '\t') {
         return false;
      } else {
         return this.aME != null && !this.aME.isEmpty() ? this.aME.indexOf(var1) >= 0 || this.aME.indexOf(Character.toLowerCase(var1)) >= 0 : true;
      }
   }

   private void r(String var1, int var2) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var3 = new StringBuilder(var1.length());

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            if (this.m(var5)) {
               var3.append(var5);
            }
         }

         if (var3.length() != 0) {
            if (this.aaw.length() + var3.length() <= this.aMD) {
               int var6 = Math.max(0, Math.min(var2, this.aaw.length()));
               StringBuilder var7 = new StringBuilder(this.aaw);
               var7.insert(var6, (CharSequence)var3);
               this.aaw = var7.toString();
            }
         }
      }
   }

   private void aq(int var1) {
      if (var1 > 0 && var1 <= this.aaw.length()) {
         this.aaw = new StringBuilder(this.aaw).deleteCharAt(var1 - 1).toString();
      }
   }

   public boolean isEmpty() {
      return this.aaw.trim().isEmpty();
   }

   private static String uw() {
      StringBuilder var0 = new StringBuilder(4096);

      for (char var1 = 0; var1 < '\uffff'; var1++) {
         if (net.minecraft.util.l.o(var1) || var1 == ' ') {
            var0.append(var1);
         }
      }

      return var0.toString();
   }

   @Generated
   public String getText() {
      return this.aaw;
   }

   @Generated
   public boolean ux() {
      return this.aCi;
   }

   @Generated
   public int uy() {
      return this.aMy;
   }

   @Generated
   public Vector2d oc() {
      return this.atb;
   }

   @Generated
   public float uh() {
      return this.width;
   }

   @Generated
   public agm ed() {
      return this.ls;
   }

   @Generated
   public Color oh() {
      return this.apU;
   }

   @Generated
   public agv uz() {
      return this.aMz;
   }

   @Generated
   public String uA() {
      return this.aMA;
   }

   @Generated
   public boolean uB() {
      return this.aMB;
   }

   @Generated
   public int uC() {
      return this.aMC;
   }

   @Generated
   public int uD() {
      return this.aMD;
   }

   @Generated
   public String uE() {
      return this.aME;
   }

   @Generated
   public double getPosX() {
      return this.gW;
   }

   @Generated
   public double uF() {
      return this.aMF;
   }

   @Generated
   public double uG() {
      return this.aMG;
   }

   @Generated
   public rip.vantage.commons.util.time.a uH() {
      return this.aMJ;
   }

   @Generated
   public void bX(String var1) {
      this.aaw = var1;
   }

   @Generated
   public void J(boolean var1) {
      this.aCi = var1;
   }

   @Generated
   public void ar(int var1) {
      this.aMy = var1;
   }

   @Generated
   public void i(Vector2d var1) {
      this.atb = var1;
   }

   @Generated
   public void z(float var1) {
      this.width = var1;
   }

   @Generated
   public void c(agm var1) {
      this.ls = var1;
   }

   @Generated
   public void b(Color var1) {
      this.apU = var1;
   }

   @Generated
   public void a(agv var1) {
      this.aMz = var1;
   }

   @Generated
   public void bY(String var1) {
      this.aMA = var1;
   }

   @Generated
   public void K(boolean var1) {
      this.aMB = var1;
   }

   @Generated
   public void as(int var1) {
      this.aMC = var1;
   }

   @Generated
   public void at(int var1) {
      this.aMD = var1;
   }

   @Generated
   public void bZ(String var1) {
      this.aME = var1;
   }

   @Generated
   public void setPosX(double var1) {
      this.gW = var1;
   }

   @Generated
   public void Y(double var1) {
      this.aMF = var1;
   }

   @Generated
   public void Z(double var1) {
      this.aMG = var1;
   }

   @Generated
   public void A(float var1) {
      this.aMH = var1;
   }

   @Generated
   public void B(float var1) {
      this.aMI = var1;
   }

   @Generated
   public void e(rip.vantage.commons.util.time.a var1) {
      this.aMJ = var1;
   }
}
