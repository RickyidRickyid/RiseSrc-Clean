package net.optifine.shaders.config;

import java.util.Arrays;
import java.util.List;
import net.optifine.shaders.ah;
import net.optifine.util.aj;

public abstract class o {
   private String gK = null;
   private String description = null;
   private String csT = null;
   private String[] eKM = null;
   private String eJn = null;
   private String[] eKN = null;
   private boolean enabled = true;
   private boolean visible = true;
   public static final String eKO = "§a";
   public static final String eKP = "§c";
   public static final String eKQ = "§9";

   public o(String var1, String var2, String var3, String[] var4, String var5, String var6) {
      this.gK = var1;
      this.description = var2;
      this.csT = var3;
      this.eKM = var4;
      this.eJn = var5;
      if (var6 != null) {
         this.eKN = new String[]{var6};
      }
   }

   public String getName() {
      return this.gK;
   }

   public String getDescription() {
      return this.description;
   }

   public String aIP() {
      String var1 = net.minecraft.src.a.fU(this.description);
      var1 = aj.ax(var1, "//");
      return ah.ak("option." + this.getName() + ".comment", var1);
   }

   public void jr(String var1) {
      this.description = var1;
   }

   public String Tz() {
      return this.csT;
   }

   public boolean js(String var1) {
      int var2 = b(var1, this.eKM);
      if (var2 < 0) {
         return false;
      } else {
         this.csT = var1;
         return true;
      }
   }

   public String aIb() {
      return this.eJn;
   }

   public void aIk() {
      this.csT = this.eJn;
   }

   public void aIe() {
      int var1 = b(this.csT, this.eKM);
      if (var1 >= 0) {
         var1 = (var1 + 1) % this.eKM.length;
         this.csT = this.eKM[var1];
      }
   }

   public void aIQ() {
      int var1 = b(this.csT, this.eKM);
      if (var1 >= 0) {
         var1 = (var1 - 1 + this.eKM.length) % this.eKM.length;
         this.csT = this.eKM[var1];
      }
   }

   private static int b(String var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var3.equals(var0)) {
            return var2;
         }
      }

      return -1;
   }

   public String[] aIR() {
      return this.eKN;
   }

   public void o(String[] var1) {
      List var2 = Arrays.asList(this.eKN);

      for (int var3 = 0; var3 < var1.length; var3++) {
         String var4 = var1[var3];
         if (!var2.contains(var4)) {
            this.eKN = (String[])net.minecraft.src.a.a((Object[])this.eKN, (Object)var4);
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public boolean aIS() {
      return !net.minecraft.src.a.a(this.csT, this.eJn);
   }

   public boolean xr() {
      return this.visible;
   }

   public void N(boolean var1) {
      this.visible = var1;
   }

   public boolean jt(String var1) {
      return b(var1, this.eKM) >= 0;
   }

   public String aIT() {
      return ah.ak("option." + this.gK, this.gK);
   }

   public String ju(String var1) {
      return ah.ak("value." + this.gK + "." + var1, var1);
   }

   public String jv(String var1) {
      return "";
   }

   public boolean jw(String var1) {
      return false;
   }

   public boolean aIU() {
      return false;
   }

   public boolean jx(String var1) {
      return false;
   }

   public String aIH() {
      return null;
   }

   public String[] aIV() {
      return (String[])this.eKM.clone();
   }

   public float aIW() {
      if (this.eKM.length <= 1) {
         return 0.0F;
      } else {
         int var1 = b(this.csT, this.eKM);
         return var1 < 0 ? 0.0F : 1.0F * (float)var1 / ((float)this.eKM.length - 1.0F);
      }
   }

   public void ck(float var1) {
      if (this.eKM.length > 1) {
         var1 = net.minecraft.src.a.F(var1, 0.0F, 1.0F);
         int var2 = Math.round(var1 * (float)(this.eKM.length - 1));
         this.csT = this.eKM[var2];
      }
   }

   @Override
   public String toString() {
      return this.gK + ", value: " + this.csT + ", valueDefault: " + this.eJn + ", paths: " + net.minecraft.src.a.c(this.eKN);
   }
}
