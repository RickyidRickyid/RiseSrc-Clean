package net.optifine.config;

import java.util.Arrays;
import java.util.regex.Pattern;
import net.minecraft.nbt.s;
import net.minecraft.nbt.t;
import net.minecraft.nbt.v;
import net.minecraft.nbt.w;
import net.minecraft.nbt.y;
import net.minecraft.nbt.z;
import net.optifine.util.aj;
import org.apache.commons.lang3.StringEscapeUtils;

public class l {
   private String[] eit = null;
   private String gK = null;
   private boolean eiu = false;
   private int blD = 0;
   private String csT = null;
   private int eiv = 0;
   private static final int eiw = 0;
   private static final int eix = 1;
   private static final int eiy = 2;
   private static final int eiz = 3;
   private static final int eiA = 4;
   private static final String eiB = "pattern:";
   private static final String eiC = "ipattern:";
   private static final String eiD = "regex:";
   private static final String eiE = "iregex:";
   private static final int eiF = 0;
   private static final int eiG = 1;
   private static final String eiH = "#";
   private static final Pattern eiI = Pattern.compile("^#[0-9a-f]{6}+$");

   public l(String var1, String var2) {
      String[] var3 = net.minecraft.src.a.V(var1, ".");
      this.eit = Arrays.copyOfRange(var3, 0, var3.length - 1);
      this.gK = var3[var3.length - 1];
      if (var2.startsWith("!")) {
         this.eiu = true;
         var2 = var2.substring(1);
      }

      if (var2.startsWith("pattern:")) {
         this.blD = 1;
         var2 = var2.substring("pattern:".length());
      } else if (var2.startsWith("ipattern:")) {
         this.blD = 2;
         var2 = var2.substring("ipattern:".length()).toLowerCase();
      } else if (var2.startsWith("regex:")) {
         this.blD = 3;
         var2 = var2.substring("regex:".length());
      } else if (var2.startsWith("iregex:")) {
         this.blD = 4;
         var2 = var2.substring("iregex:".length()).toLowerCase();
      } else {
         this.blD = 0;
      }

      var2 = StringEscapeUtils.unescapeJava(var2);
      if (this.blD == 0 && eiI.matcher(var2).matches()) {
         this.eiv = 1;
      }

      this.csT = var2;
   }

   public boolean Q(net.minecraft.nbt.n var1) {
      return this.eiu != this.R(var1);
   }

   public boolean R(net.minecraft.nbt.n var1) {
      if (var1 == null) {
         return false;
      } else {
         Object var2 = var1;

         for (int var3 = 0; var3 < this.eit.length; var3++) {
            String var4 = this.eit[var3];
            var2 = a((net.minecraft.nbt.g)var2, var4);
            if (var2 == null) {
               return false;
            }
         }

         if (this.gK.equals("*")) {
            return this.b((net.minecraft.nbt.g)var2);
         } else {
            var2 = a((net.minecraft.nbt.g)var2, this.gK);
            return var2 == null ? false : this.c((net.minecraft.nbt.g)var2);
         }
      }
   }

   private boolean b(net.minecraft.nbt.g var1) {
      if (var1 instanceof net.minecraft.nbt.n var2) {
         for (String var4 : var2.afC()) {
            net.minecraft.nbt.g var5 = var2.eE(var4);
            if (this.c(var5)) {
               return true;
            }
         }
      }

      if (var1 instanceof v var6) {
         int var7 = var6.afE();

         for (int var8 = 0; var8 < var7; var8++) {
            net.minecraft.nbt.g var9 = var6.gn(var8);
            if (this.c(var9)) {
               return true;
            }
         }
      }

      return false;
   }

   private static net.minecraft.nbt.g a(net.minecraft.nbt.g var0, String var1) {
      if (var0 instanceof net.minecraft.nbt.n var4) {
         return var4.eE(var1);
      } else if (var0 instanceof v var2) {
         if (var1.equals("count")) {
            return new t(var2.afE());
         } else {
            int var3 = net.minecraft.src.a.x(var1, -1);
            return var3 >= 0 && var3 < var2.afE() ? var2.gn(var3) : null;
         }
      } else {
         return null;
      }
   }

   public boolean c(net.minecraft.nbt.g var1) {
      if (var1 == null) {
         return false;
      } else {
         String var2 = a(var1, this.eiv);
         return this.hY(var2);
      }
   }

   public boolean hY(String var1) {
      if (var1 == null) {
         return false;
      } else {
         switch (this.blD) {
            case 0:
               return var1.equals(this.csT);
            case 1:
               return this.ah(var1, this.csT);
            case 2:
               return this.ah(var1.toLowerCase(), this.csT);
            case 3:
               return this.ai(var1, this.csT);
            case 4:
               return this.ai(var1.toLowerCase(), this.csT);
            default:
               throw new IllegalArgumentException("Unknown NbtTagValue type: " + this.blD);
         }
      }
   }

   private boolean ah(String var1, String var2) {
      return aj.a(var1, var2, '*', '?');
   }

   private boolean ai(String var1, String var2) {
      return var1.matches(var2);
   }

   private static String a(net.minecraft.nbt.g var0, int var1) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof z var8) {
         return var8.afu();
      } else if (var0 instanceof t var7) {
         return var1 == 1 ? "#" + aj.a(Integer.toHexString(var7.afw()), 6, '0') : Integer.toString(var7.afw());
      } else if (var0 instanceof net.minecraft.nbt.l var6) {
         return Byte.toString(var6.afy());
      } else if (var0 instanceof y var5) {
         return Short.toString(var5.afx());
      } else if (var0 instanceof w var4) {
         return Long.toString(var4.afv());
      } else if (var0 instanceof s var3) {
         return Float.toString(var3.afA());
      } else {
         return var0 instanceof net.minecraft.nbt.q var2 ? Double.toString(var2.afz()) : var0.toString();
      }
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();

      for (int var2 = 0; var2 < this.eit.length; var2++) {
         String var3 = this.eit[var2];
         if (var2 > 0) {
            var1.append(".");
         }

         var1.append(var3);
      }

      if (var1.length() > 0) {
         var1.append(".");
      }

      var1.append(this.gK);
      var1.append(" = ");
      var1.append(this.csT);
      return var1.toString();
   }
}
