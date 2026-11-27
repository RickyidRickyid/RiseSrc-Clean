package net.minecraft.client.gui;

import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import hackclient.rise.RiseFontRenderer;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dd implements aj {
   private static final Logger bxR = LogManager.getLogger();
   private static final ThreadPoolExecutor bxS = new ScheduledThreadPoolExecutor(
      5, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build()
   );
   private static final ResourceLocation bxT = new ResourceLocation("textures/misc/unknown_server.png");
   private static final ResourceLocation bxU = new ResourceLocation("textures/gui/server_selection.png");
   final aq bxV;
   private final net.minecraft.client.d bxW;
   final net.minecraft.client.multiplayer.f bxX;
   private final ResourceLocation bxY;
   private String bxZ;
   private DynamicTexture bya;
   private long byb;

   protected dd(aq var1, net.minecraft.client.multiplayer.f var2) {
      this.bxV = var1;
      this.bxX = var2;
      this.bxW = net.minecraft.client.d.BL();
      this.bxY = new ResourceLocation("servers/" + var2.bHf + "/icon");
      this.bya = (DynamicTexture)this.bxW.Cc().k(this.bxY);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (!this.bxX.bHl) {
         this.bxX.bHl = true;
         this.bxX.bHi = -2L;
         this.bxX.bHh = "";
         this.bxX.bHg = "";
         bxS.submit(new de(this));
      }

      boolean var9 = this.bxX.bHj > 47;
      boolean var10 = this.bxX.bHj < 47;
      boolean var11 = var9 || var10;
      this.bxW.fontRendererObj.a(this.bxX.fc, (double)(var2 + 32 + 3), (double)(var3 + 1), 16777215);
      List var12 = this.bxW.fontRendererObj.m(this.bxX.bHh, var4 - 32 - 2);

      for (int var13 = 0; var13 < Math.min(var12.size(), 2); var13++) {
         this.bxW.fontRendererObj.a((String)var12.get(var13), (double)(var2 + 32 + 3), (double)(var3 + 12 + RiseFontRenderer.aLi * var13), 8421504);
      }

      String var23 = var11 ? net.minecraft.util.an.dzf + this.bxX.bHk : this.bxX.bHg;
      int var14 = this.bxW.fontRendererObj.bQ(var23);
      this.bxW.fontRendererObj.a(var23, (double)(var2 + var4 - var14 - 15 - 2), (double)(var3 + 1), 8421504);
      byte var15 = 0;
      String var16 = null;
      int var17;
      String var18;
      if (var11) {
         var17 = 5;
         var18 = var9 ? "Client out of date!" : "Server out of date!";
         var16 = this.bxX.bHm;
      } else if (this.bxX.bHl && this.bxX.bHi != -2L) {
         if (this.bxX.bHi < 0L) {
            var17 = 5;
         } else if (this.bxX.bHi < 150L) {
            var17 = 0;
         } else if (this.bxX.bHi < 300L) {
            var17 = 1;
         } else if (this.bxX.bHi < 600L) {
            var17 = 2;
         } else if (this.bxX.bHi < 1000L) {
            var17 = 3;
         } else {
            var17 = 4;
         }

         if (this.bxX.bHi < 0L) {
            var18 = "(no connection)";
         } else {
            var18 = this.bxX.bHi + "ms";
            var16 = this.bxX.bHm;
         }
      } else {
         var15 = 1;
         var17 = (int)(net.minecraft.client.d.BV() / 100L + (long)var1 * 2L & 7L);
         if (var17 > 4) {
            var17 = 8 - var17;
         }

         var18 = "Pinging...";
      }

      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.bxW.Cc().a(Gui.icons);
      Gui.drawModalRectWithCustomSizedTexture(
         (float)(var2 + var4 - 15), (float)var3, (float)(var15 * 10), (float)(176 + var17 * 8), 10.0F, 8.0F, 256.0F, 256.0F
      );
      if (this.bxX.Ir() != null && !this.bxX.Ir().equals(this.bxZ)) {
         this.bxZ = this.bxX.Ir();
         this.Hg();
         this.bxV.FC().Iw();
      }

      if (this.bya != null) {
         this.b(var2, var3, this.bxY);
      } else {
         this.b(var2, var3, bxT);
      }

      int var19 = var6 - var2;
      int var20 = var7 - var3;
      if (var19 >= var4 - 15 && var19 <= var4 - 5 && var20 >= 0 && var20 <= 8) {
         this.bxV.cQ(var18);
      } else if (var19 >= var4 - var14 - 15 - 2 && var19 <= var4 - 15 - 2 && var20 >= 0 && var20 <= 8) {
         this.bxV.cQ(var16);
      }

      if (this.bxW.aLB.ckm || var8) {
         this.bxW.Cc().a(bxU);
         Gui.drawRect(var2, var3, var2 + 32, var3 + 32, -1601138544);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         int var21 = var6 - var2;
         int var22 = var7 - var3;
         if (this.Hf()) {
            if (var21 < 32 && var21 > 16) {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 0.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 0.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         }

         if (this.bxV.a(this, var1)) {
            if (var21 < 16 && var22 < 16) {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 96.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 96.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         }

         if (this.bxV.b(this, var1)) {
            if (var21 < 16 && var22 > 16) {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 64.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 64.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         }
      }
   }

   protected void b(int var1, int var2, ResourceLocation var3) {
      this.bxW.Cc().a(var3);
      GlStateManager.uk();
      Gui.drawModalRectWithCustomSizedTexture((float)var1, (float)var2, 0.0F, 0.0F, 32.0F, 32.0F, 32.0F, 32.0F);
      GlStateManager.ul();
   }

   private boolean Hf() {
      return true;
   }

   private void Hg() {
      if (this.bxX.Ir() == null) {
         this.bxW.Cc().l(this.bxY);
         this.bya = null;
      } else {
         ByteBuf var1 = Unpooled.copiedBuffer(this.bxX.Ir(), Charsets.UTF_8);
         ByteBuf var2 = Base64.decode(var1);

         BufferedImage var3;
         label63: {
            try {
               var3 = TextureUtil.d(new ByteBufInputStream(var2));
               Validate.validState(var3.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
               Validate.validState(var3.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
               break label63;
            } catch (Throwable var8) {
               bxR.error("Invalid icon for server " + this.bxX.fc + " (" + this.bxX.bHf + ")", var8);
               this.bxX.df(null);
            } finally {
               var1.release();
               var2.release();
            }

            return;
         }

         if (this.bya == null) {
            this.bya = new DynamicTexture(var3.getWidth(), var3.getHeight());
            this.bxW.Cc().a(this.bxY, this.bya);
         }

         var3.getRGB(0, 0, var3.getWidth(), var3.getHeight(), this.bya.Oy(), 0, var3.getWidth());
         this.bya.Ox();
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var5 <= 32) {
         if (var5 < 32 && var5 > 16 && this.Hf()) {
            this.bxV.bC(var1);
            this.bxV.FA();
            return true;
         }

         if (var5 < 16 && var6 < 16 && this.bxV.a(this, var1)) {
            this.bxV.a(this, var1, bp.isShiftKeyDown());
            return true;
         }

         if (var5 < 16 && var6 > 16 && this.bxV.b(this, var1)) {
            this.bxV.b(this, var1, bp.isShiftKeyDown());
            return true;
         }
      }

      this.bxV.bC(var1);
      if (net.minecraft.client.d.BV() - this.byb < 250L) {
         this.bxV.FA();
      }

      this.byb = net.minecraft.client.d.BV();
      return false;
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   public net.minecraft.client.multiplayer.f Hh() {
      return this.bxX;
   }
}
