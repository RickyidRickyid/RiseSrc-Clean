package net.optifine.shaders.config;

import java.util.Properties;
import org.apache.commons.lang3.ArrayUtils;

public class f {
   private final int[] eJH = null;
   private int eJI = 0;
   private String eJJ = null;
   private String[] eJK = null;
   private String eJL = null;
   private String[] eJM = null;
   private int did = 0;

   public f(String var1, String[] var2, String var3, String[] var4, int var5) {
      this.eJJ = var1;
      this.eJK = var2;
      this.eJL = var3;
      this.eJM = var4;
      this.eJI = var5;
      if (var2.length != var4.length) {
         throw new IllegalArgumentException("Property and user values have different lengths: " + var2.length + " != " + var4.length);
      } else if (var5 >= 0 && var5 < var2.length) {
         this.did = var5;
      } else {
         throw new IllegalArgumentException("Invalid default value: " + var5);
      }
   }

   public boolean jg(String var1) {
      if (var1 == null) {
         this.did = this.eJI;
         return false;
      } else {
         this.did = ArrayUtils.indexOf(this.eJK, var1);
         if (this.did >= 0 && this.did < this.eJK.length) {
            return true;
         } else {
            this.did = this.eJI;
            return false;
         }
      }
   }

   public void aIe() {
      this.did++;
      if (this.did < 0 || this.did >= this.eJK.length) {
         this.did = 0;
      }
   }

   public void km(int var1) {
      this.did = var1;
      if (this.did < 0 || this.did >= this.eJK.length) {
         this.did = this.eJI;
      }
   }

   public int aIf() {
      return this.did;
   }

   public String aIg() {
      return this.eJM[this.did];
   }

   public String aIh() {
      return this.eJK[this.did];
   }

   public String aIi() {
      return this.eJL;
   }

   public String aIj() {
      return this.eJJ;
   }

   public void aIk() {
      this.did = this.eJI;
   }

   public boolean c(Properties var1) {
      this.aIk();
      if (var1 == null) {
         return false;
      } else {
         String var2 = var1.getProperty(this.eJJ);
         return var2 != null && this.jg(var2);
      }
   }

   public void d(Properties var1) {
      if (var1 != null) {
         var1.setProperty(this.aIj(), this.aIh());
      }
   }

   @Override
   public String toString() {
      return this.eJJ + "=" + this.aIh() + " [" + net.minecraft.src.a.c(this.eJK) + "], value: " + this.did;
   }
}
