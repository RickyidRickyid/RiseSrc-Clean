package net.optifine.render;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.VboRenderList;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.av;
import net.optifine.util.t;

public class i {
   private av dZw = null;
   private int cfq = OpenGlHelper.Lg();
   private int dBY = 4096;
   private int exC = 0;
   private int exD;
   private final t<h> exE = new t<>();
   private h exF = null;
   private IntBuffer exG = net.minecraft.src.a.cF(this.dBY);
   private IntBuffer exH = net.minecraft.src.a.cF(this.dBY);
   private int bTv = 7;
   private final int exI = DefaultVertexFormats.ceT.PF();

   public i(av var1) {
      this.dZw = var1;
      this.Pu();
      long var2 = this.jF(this.dBY);
      OpenGlHelper.a(OpenGlHelper.bQM, var2, OpenGlHelper.bQN);
      this.Pv();
   }

   public void a(ByteBuffer var1, h var2) {
      int var3 = var2.getPosition();
      int var4 = var2.getSize();
      int var5 = this.R((long)var1.limit());
      if (var5 <= 0) {
         if (var3 >= 0) {
            var2.setPosition(-1);
            var2.ip(0);
            this.exE.c(var2.aEU());
            this.exD -= var4;
         }
      } else {
         if (var5 > var4) {
            var2.setPosition(this.exC);
            var2.ip(var5);
            this.exC += var5;
            if (var3 >= 0) {
               this.exE.c(var2.aEU());
            }

            this.exE.b(var2.aEU());
         }

         var2.ip(var5);
         this.exD += var5 - var4;
         this.jD(var2.aET());
         long var6 = this.jF(var2.getPosition());
         this.Pu();
         OpenGlHelper.a(OpenGlHelper.bQM, var6, var1);
         this.Pv();
         if (this.exC > this.exD * 11 / 10) {
            this.jC(1);
         }
      }
   }

   private void jC(int var1) {
      if (!this.exE.isEmpty()) {
         h var2 = this.exF;
         if (var2 == null || !this.exE.f(var2.aEU())) {
            var2 = this.exE.aJS().aJV();
         }

         int var3 = var2.getPosition();
         h var4 = var2.aEV();
         if (var4 == null) {
            var3 = 0;
         } else {
            var3 = var4.aET();
         }

         int var5 = 0;

         while (var2 != null && var5 < var1) {
            var5++;
            if (var2.getPosition() == var3) {
               var3 += var2.getSize();
               var2 = var2.aEW();
            } else {
               int var6 = var2.getPosition() - var3;
               if (var2.getSize() <= var6) {
                  this.ak(var2.getPosition(), var3, var2.getSize());
                  var2.setPosition(var3);
                  var3 += var2.getSize();
                  var2 = var2.aEW();
               } else {
                  this.jD(this.exC + var2.getSize());
                  this.ak(var2.getPosition(), this.exC, var2.getSize());
                  var2.setPosition(this.exC);
                  this.exC = this.exC + var2.getSize();
                  h var7 = var2.aEW();
                  this.exE.c(var2.aEU());
                  this.exE.b(var2.aEU());
                  var2 = var7;
               }
            }
         }

         if (var2 == null) {
            this.exC = this.exE.aJT().aJV().aET();
         }

         this.exF = var2;
      }
   }

   private void aEX() {
      int var1 = 0;
      int var2 = 0;

      for (h var3 = this.exE.aJS().aJV(); var3 != null; var3 = var3.aEW()) {
         var1++;
         var2 += var3.getSize();
         if (var3.getPosition() < 0 || var3.getSize() <= 0 || var3.aET() > this.exC) {
            throw new RuntimeException("Invalid range: " + var3);
         }

         h var4 = var3.aEV();
         if (var4 != null && var3.getPosition() < var4.aET()) {
            throw new RuntimeException("Invalid range: " + var3);
         }

         h var5 = var3.aEW();
         if (var5 != null && var3.aET() > var5.getPosition()) {
            throw new RuntimeException("Invalid range: " + var3);
         }
      }

      if (var1 != this.exE.getSize()) {
         throw new RuntimeException("Invalid count: " + var1 + " <> " + this.exE.getSize());
      } else if (var2 != this.exD) {
         throw new RuntimeException("Invalid size: " + var2 + " <> " + this.exD);
      }
   }

   private void jD(int var1) {
      if (this.dBY < var1) {
         this.jE(var1);
      }
   }

   private void ak(int var1, int var2, int var3) {
      long var4 = this.jF(var1);
      long var6 = this.jF(var2);
      long var8 = this.jF(var3);
      OpenGlHelper.Y(OpenGlHelper.bQS, this.cfq);
      OpenGlHelper.Y(OpenGlHelper.bQT, this.cfq);
      OpenGlHelper.a(OpenGlHelper.bQS, OpenGlHelper.bQT, var4, var6, var8);
      net.minecraft.src.a.fR("Copy VBO range");
      OpenGlHelper.Y(OpenGlHelper.bQS, 0);
      OpenGlHelper.Y(OpenGlHelper.bQT, 0);
   }

   private void jE(int var1) {
      int var2 = this.dBY * 6 / 4;

      while (var2 < var1) {
         var2 = var2 * 6 / 4;
      }

      long var3 = this.jF(this.dBY);
      long var5 = this.jF(var2);
      int var7 = OpenGlHelper.Lg();
      OpenGlHelper.Y(OpenGlHelper.bQM, var7);
      OpenGlHelper.a(OpenGlHelper.bQM, var5, OpenGlHelper.bQN);
      net.minecraft.src.a.fR("Expand VBO");
      OpenGlHelper.Y(OpenGlHelper.bQM, 0);
      OpenGlHelper.Y(OpenGlHelper.bQS, this.cfq);
      OpenGlHelper.Y(OpenGlHelper.bQT, var7);
      OpenGlHelper.a(OpenGlHelper.bQS, OpenGlHelper.bQT, 0L, 0L, var3);
      net.minecraft.src.a.fR("Copy VBO: " + var5);
      OpenGlHelper.Y(OpenGlHelper.bQS, 0);
      OpenGlHelper.Y(OpenGlHelper.bQT, 0);
      OpenGlHelper.db(this.cfq);
      this.exG = net.minecraft.src.a.cF(var2);
      this.exH = net.minecraft.src.a.cF(var2);
      this.cfq = var7;
      this.dBY = var2;
   }

   public void Pu() {
      OpenGlHelper.Y(OpenGlHelper.bQM, this.cfq);
   }

   public void a(int var1, h var2) {
      if (this.bTv != var1) {
         if (this.exG.position() > 0) {
            throw new IllegalArgumentException("Mixed region draw modes: " + this.bTv + " != " + var1);
         }

         this.bTv = var1;
      }

      this.exG.put(var2.getPosition());
      this.exH.put(var2.getSize());
   }

   public void a(VboRenderList var1) {
      this.Pu();
      var1.Md();
      this.exG.flip();
      this.exH.flip();
      GlStateManager.a(this.bTv, this.exG, this.exH);
      this.exG.limit(this.exG.capacity());
      this.exH.limit(this.exH.capacity());
      if (this.exC > this.exD * 11 / 10) {
         this.jC(1);
      }
   }

   public void Pv() {
      OpenGlHelper.Y(OpenGlHelper.bQM, 0);
   }

   public void Pw() {
      if (this.cfq >= 0) {
         OpenGlHelper.db(this.cfq);
         this.cfq = -1;
      }
   }

   private long jF(int var1) {
      return (long)var1 * (long)this.exI;
   }

   private int R(long var1) {
      return (int)(var1 / (long)this.exI);
   }

   public int aEY() {
      return this.exC;
   }
}
