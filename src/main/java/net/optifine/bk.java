package net.optifine;

import java.nio.ByteBuffer;
import java.util.Properties;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class bk {
   private String ehX = null;
   private String ehY = null;
   ResourceLocation ehZ = null;
   private int eia = -1;
   private int eib = 0;
   private int eic = 0;
   private int chV = 0;
   private int chW = 0;
   private bl[] eid = null;
   private int eie = 0;
   private boolean chY = false;
   private int eif = 0;
   private ByteBuffer eig = null;
   byte[] eih = null;
   private ByteBuffer eii = null;
   private boolean dj = true;
   private boolean apd = true;

   public bk(String var1, byte[] var2, String var3, ResourceLocation var4, int var5, int var6, int var7, int var8, Properties var9) {
      this.ehX = var1;
      this.ehY = var3;
      this.ehZ = var4;
      this.eib = var5;
      this.eic = var6;
      this.chV = var7;
      this.chW = var8;
      int var10 = var7 * var8 * 4;
      if (var2.length % var10 != 0) {
         net.minecraft.src.a.warn("Invalid animated texture length: " + var2.length + ", frameWidth: " + var7 + ", frameHeight: " + var8);
      }

      this.eih = var2;
      int var11 = var2.length / var10;
      if (var9.get("tile.0") != null) {
         for (int var12 = 0; var9.get("tile." + var12) != null; var12++) {
            var11 = var12 + 1;
         }
      }

      String var20 = (String)var9.get("duration");
      int var13 = Math.max(net.minecraft.src.a.x(var20, 1), 1);
      this.eid = new bl[var11];

      for (int var14 = 0; var14 < this.eid.length; var14++) {
         String var15 = (String)var9.get("tile." + var14);
         int var16 = net.minecraft.src.a.x(var15, var14);
         String var17 = (String)var9.get("duration." + var14);
         int var18 = Math.max(net.minecraft.src.a.x(var17, var13), 1);
         bl var19 = new bl(var16, var18);
         this.eid[var14] = var19;
      }

      this.chY = net.minecraft.src.a.p(var9.getProperty("interpolate"), false);
      this.eif = net.minecraft.src.a.x(var9.getProperty("skip"), 0);
      if (this.chY) {
         this.eig = GLAllocation.cE(var10);
      }
   }

   public boolean aCz() {
      bl var1 = this.aCA();
      if (var1 == null) {
         return false;
      } else {
         var1.tU++;
         if (var1.tU < var1.cKg) {
            return this.chY;
         } else {
            var1.tU = 0;
            this.eie++;
            if (this.eie >= this.eid.length) {
               this.eie = 0;
            }

            return true;
         }
      }
   }

   public bl aCA() {
      return this.jr(this.eie);
   }

   public bl jr(int var1) {
      if (this.eid.length <= 0) {
         return null;
      } else {
         if (var1 < 0 || var1 >= this.eid.length) {
            var1 = 0;
         }

         return this.eid[var1];
      }
   }

   public int OR() {
      return this.eid.length;
   }

   public void aCB() {
      if (this.apd) {
         if (this.eia < 0) {
            ITextureObject var1 = net.optifine.util.ak.k(this.ehZ);
            if (var1 == null) {
               this.apd = false;
               return;
            }

            this.eia = var1.LX();
         }

         if (this.eii == null) {
            this.eii = GLAllocation.cE(this.eih.length);
            this.eii.put(this.eih);
            this.eii.flip();
            this.eih = null;
         }

         this.dj = !bi.bd() || bi.jq(this.eia);
         if (this.aCz() && this.dj) {
            int var7 = this.chV * this.chW * 4;
            bl var2 = this.aCA();
            if (var2 != null) {
               int var3 = var7 * var2.Hq;
               if (var3 + var7 <= this.eii.limit()) {
                  if (!this.chY || var2.tU <= 0) {
                     this.eii.position(var3);
                     GlStateManager.ap(this.eia);
                     GL11.glTexSubImage2D(3553, 0, this.eib, this.eic, this.chV, this.chW, 6408, 5121, this.eii);
                  } else if (this.eif <= 1 || var2.tU % this.eif == 0) {
                     bl var4 = this.jr(this.eie + 1);
                     double var5 = 1.0 * (double)var2.tU / (double)var2.cKg;
                     this.a(var2, var4, var5);
                  }
               }
            }
         }
      }
   }

   private void a(bl var1, bl var2, double var3) {
      int var5 = this.chV * this.chW * 4;
      int var6 = var5 * var1.Hq;
      if (var6 + var5 <= this.eii.limit()) {
         int var7 = var5 * var2.Hq;
         if (var7 + var5 <= this.eii.limit()) {
            this.eig.clear();

            for (int var8 = 0; var8 < var5; var8++) {
               int var9 = this.eii.get(var6 + var8) & 255;
               int var10 = this.eii.get(var7 + var8) & 255;
               int var11 = this.b(var9, var10, var3);
               byte var12 = (byte)var11;
               this.eig.put(var12);
            }

            this.eig.flip();
            GlStateManager.ap(this.eia);
            GL11.glTexSubImage2D(3553, 0, this.eib, this.eic, this.chV, this.chW, 6408, 5121, this.eig);
         }
      }
   }

   private int b(int var1, int var2, double var3) {
      return (int)((double)var1 * (1.0 - var3) + (double)var2 * var3);
   }

   public String aCC() {
      return this.ehX;
   }

   public String aCD() {
      return this.ehY;
   }

   public ResourceLocation aCE() {
      return this.ehZ;
   }

   public boolean bd() {
      return this.dj;
   }
}
