package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.client.d;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.http.j;
import net.optifine.http.k;
import net.optifine.shaders.ak;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ThreadDownloadImageData extends SimpleTexture {
   static final Logger bSU = LogManager.getLogger();
   private static final AtomicInteger bSV = new AtomicInteger(0);
   final File bSW;
   final String bSX;
   final IImageBuffer bSY;
   private BufferedImage bSZ;
   private Thread bTa;
   private boolean bTb;
   public Boolean bTc = null;
   public boolean bTd = false;

   public ThreadDownloadImageData(File var1, String var2, ResourceLocation var3, IImageBuffer var4) {
      super(var3);
      this.bSW = var1;
      this.bSX = var2;
      this.bSY = var4;
   }

   private void LW() {
      if (!this.bTb && this.bSZ != null) {
         this.bTb = true;
         if (this.cbR != null) {
            this.Ov();
         }

         if (a.aps()) {
            ak.a(super.LX(), this.bSZ, false, false, a.Cd(), this.cbR, this.Ow());
         } else {
            TextureUtil.a(super.LX(), this.bSZ);
         }
      }
   }

   @Override
   public int LX() {
      this.LW();
      return super.LX();
   }

   public void e(BufferedImage var1) {
      this.bSZ = var1;
      if (this.bSY != null) {
         this.bSY.KU();
      }

      this.bTc = this.bSZ != null;
   }

   @Override
   public void b(IResourceManager var1) {
      if (this.bSZ == null && this.cbR != null) {
         super.b(var1);
      }

      if (this.bTa == null) {
         if (this.bSW != null && this.bSW.isFile()) {
            bSU.debug("Loading http texture from local cache ({})", this.bSW);

            try {
               this.bSZ = ImageIO.read(this.bSW);
               if (this.bSY != null) {
                  this.e(this.bSY.d(this.bSZ));
               }

               this.Mb();
            } catch (IOException var3) {
               bSU.error("Couldn't load skin " + this.bSW, (Throwable)var3);
               this.LY();
            }
         } else {
            this.LY();
         }
      }
   }

   protected void LY() {
      this.bTa = new ThreadDownloadImageData$1(this, "Texture Downloader #" + bSV.incrementAndGet());
      this.bTa.setDaemon(true);
      this.bTa.start();
   }

   boolean LZ() {
      if (!this.bTd) {
         return false;
      } else {
         Proxy var1 = d.BL().Cb();
         return (var1.type() == Type.DIRECT || var1.type() == Type.SOCKS) && this.bSX.startsWith("http://");
      }
   }

   void Ma() {
      try {
         j var1 = net.optifine.http.d.a(this.bSX, d.BL().Cb());
         k var2 = net.optifine.http.d.a(var1);
         if (var2.aDQ() / 100 == 2) {
            byte[] var3 = var2.aDO();
            ByteArrayInputStream var4 = new ByteArrayInputStream(var3);
            BufferedImage var5;
            if (this.bSW != null) {
               FileUtils.copyInputStreamToFile(var4, this.bSW);
               var5 = ImageIO.read(this.bSW);
            } else {
               var5 = TextureUtil.d(var4);
            }

            if (this.bSY != null) {
               var5 = this.bSY.d(var5);
            }

            this.e(var5);
            return;
         }
      } catch (Exception var9) {
         bSU.error("Couldn't download http texture: " + var9.getClass().getName() + ": " + var9.getMessage());
         return;
      } finally {
         this.Mb();
      }
   }

   void Mb() {
      this.bTc = this.bSZ != null;
      if (this.bSY instanceof net.optifine.player.a var1) {
         var1.hK();
      }
   }

   public IImageBuffer Mc() {
      return this.bSY;
   }
}
