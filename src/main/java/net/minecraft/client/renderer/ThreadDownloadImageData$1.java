package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;
import net.minecraft.client.d;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.src.a;
import org.apache.commons.io.FileUtils;

class ThreadDownloadImageData$1 extends Thread {
   ThreadDownloadImageData$1(ThreadDownloadImageData var1, String var2) {
      super(var2);
      this.bTe = var1;
   }

   @Override
   public void run() {
      HttpURLConnection var1 = null;
      ThreadDownloadImageData.bSU.debug("Downloading http texture from {} to {}", this.bTe.bSX, this.bTe.bSW);
      if (this.bTe.LZ()) {
         this.bTe.Ma();
      } else {
         try {
            var1 = (HttpURLConnection)new URL(this.bTe.bSX).openConnection(d.BL().Cb());
            var1.setRequestProperty(
               "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/117.0.0.0 Safari/537.36"
            );
            var1.setDoInput(true);
            var1.setDoOutput(false);
            var1.connect();
            if (var1.getResponseCode() / 100 == 2) {
               BufferedImage var2;
               if (this.bTe.bSW != null) {
                  FileUtils.copyInputStreamToFile(var1.getInputStream(), this.bTe.bSW);
                  var2 = ImageIO.read(this.bTe.bSW);
               } else {
                  var2 = TextureUtil.d(var1.getInputStream());
               }

               if (this.bTe.bSY != null) {
                  var2 = this.bTe.bSY.d(var2);
               }

               this.bTe.e(var2);
               return;
            }

            if (var1.getErrorStream() != null) {
               a.i(var1.getErrorStream());
            }

            return;
         } catch (Exception var6) {
            ThreadDownloadImageData.bSU.error("Couldn't download http texture: " + var6.getClass().getName() + ": " + var6.getMessage());
         } finally {
            if (var1 != null) {
               var1.disconnect();
            }

            this.bTe.Mb();
         }
      }
   }
}
