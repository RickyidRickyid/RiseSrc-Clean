package net.optifine.shaders.config;

import java.util.ArrayList;
import net.optifine.aw;
import net.optifine.shaders.ag;
import net.optifine.shaders.ah;

public class p extends o {
   private aa[] eKR = null;
   private o[] eKS = null;
   private static final String eKT = "<profile>";
   private static final String eKU = "<custom>";

   public p(aa[] var1, o[] var2) {
      super("<profile>", "", a(var1, var2), a(var1), b(var1, var2, true), null);
      this.eKR = var1;
      this.eKS = var2;
   }

   @Override
   public void aIe() {
      super.aIe();
      if (this.Tz().equals("<custom>")) {
         super.aIe();
      }

      this.aIY();
   }

   public void aIX() {
      aa var1 = this.jz(this.Tz());
      if (var1 == null || !ag.a(var1, this.eKS, false)) {
         String var2 = a(this.eKR, this.eKS);
         this.js(var2);
      }
   }

   private void aIY() {
      aa var1 = this.jz(this.Tz());
      if (var1 != null) {
         String[] var2 = var1.aJc();

         for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            o var5 = this.jy(var4);
            if (var5 != null) {
               String var6 = var1.jN(var4);
               var5.js(var6);
            }
         }
      }
   }

   private o jy(String var1) {
      for (int var2 = 0; var2 < this.eKS.length; var2++) {
         o var3 = this.eKS[var2];
         if (var3.getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private aa jz(String var1) {
      for (int var2 = 0; var2 < this.eKR.length; var2++) {
         aa var3 = this.eKR[var2];
         if (var3.getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public String aIT() {
      return aw.cf("of.shaders.profile");
   }

   @Override
   public String ju(String var1) {
      return var1.equals("<custom>") ? aw.ae("of.general.custom", "<custom>") : ah.ak("profile." + var1, var1);
   }

   @Override
   public String jv(String var1) {
      return var1.equals("<custom>") ? "§c" : "§a";
   }

   @Override
   public String aIP() {
      String var1 = ah.ak("profile.comment", null);
      if (var1 != null) {
         return var1;
      } else {
         StringBuffer var2 = new StringBuffer();

         for (int var3 = 0; var3 < this.eKR.length; var3++) {
            String var4 = this.eKR[var3].getName();
            if (var4 != null) {
               String var5 = ah.ak("profile." + var4 + ".comment", null);
               if (var5 != null) {
                  var2.append(var5);
                  if (!var5.endsWith(". ")) {
                     var2.append(". ");
                  }
               }
            }
         }

         return var2.toString();
      }
   }

   private static String a(aa[] var0, o[] var1) {
      return b(var0, var1, false);
   }

   private static String b(aa[] var0, o[] var1, boolean var2) {
      aa var3 = ag.a(var0, var1, var2);
      return var3 == null ? "<custom>" : var3.getName();
   }

   private static String[] a(aa[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         aa var3 = var0[var2];
         var1.add(var3.getName());
      }

      var1.add("<custom>");
      return var1.toArray(new String[var1.size()]);
   }
}
