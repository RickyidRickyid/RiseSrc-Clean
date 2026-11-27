package net.minecraft.util;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

class az implements Runnable {
   az(be var1, String var2, Proxy var3, Map var4, File var5, int var6) {
      this.dBC = var1;
      this.dBD = var2;
      this.dBE = var3;
      this.dBF = var4;
      this.dBG = var5;
      this.dBH = var6;
   }

   @Override
   public void run() {
      HttpURLConnection var1 = null;
      InputStream var2 = null;
      DataOutputStream var3 = null;
      if (this.dBC != null) {
         this.dBC.cx("Downloading Resource Pack");
         this.dBC.cA("Making Request...");
      }

      try {
         byte[] var4 = new byte[4096];
         URL var18 = new URL(this.dBD);
         var1 = (HttpURLConnection)var18.openConnection(this.dBE);
         float var6 = 0.0F;
         float var7 = (float)this.dBF.entrySet().size();

         for (Entry var9 : this.dBF.entrySet()) {
            var1.setRequestProperty((String)var9.getKey(), (String)var9.getValue());
            if (this.dBC != null) {
               this.dBC.bv((int)(++var6 / var7 * 100.0F));
            }
         }

         var2 = var1.getInputStream();
         var7 = (float)var1.getContentLength();
         int var20 = var1.getContentLength();
         if (this.dBC != null) {
            this.dBC.cA(String.format("Downloading file (%.2f MB)...", var7 / 1000.0F / 1000.0F));
         }

         if (this.dBG.exists()) {
            long var21 = this.dBG.length();
            if (var21 == (long)var20) {
               if (this.dBC != null) {
                  this.dBC.Ba();
               }

               return;
            }

            ay.dBB.warn("Deleting " + this.dBG + " as it does not match what we currently have (" + var20 + " vs our " + var21 + ").");
            FileUtils.deleteQuietly(this.dBG);
         } else if (this.dBG.getParentFile() != null) {
            this.dBG.getParentFile().mkdirs();
         }

         var3 = new DataOutputStream(new FileOutputStream(this.dBG));
         if (this.dBH > 0 && var7 > (float)this.dBH) {
            if (this.dBC != null) {
               this.dBC.Ba();
            }

            throw new IOException("Filesize is bigger than maximum allowed (file is " + var6 + ", limit is " + this.dBH + ")");
         }

         int var22 = 0;

         while (true) {
            if ((var22 = var2.read(var4)) < 0) {
               if (this.dBC == null) {
                  return;
               }

               this.dBC.Ba();
               return;
            }

            var6 += (float)var22;
            if (this.dBC != null) {
               this.dBC.bv((int)(var6 / var7 * 100.0F));
            }

            if (this.dBH > 0 && var6 > (float)this.dBH) {
               if (this.dBC != null) {
                  this.dBC.Ba();
               }

               throw new IOException("Filesize was bigger than maximum allowed (got >= " + var6 + ", limit was " + this.dBH + ")");
            }

            if (Thread.interrupted()) {
               ay.dBB.error("INTERRUPTED");
               if (this.dBC != null) {
                  this.dBC.Ba();
               }
               break;
            }

            var3.write(var4, 0, var22);
         }
      } catch (Throwable var16) {
         var16.printStackTrace();
         if (var1 != null) {
            InputStream var5 = var1.getErrorStream();

            try {
               ay.dBB.error(IOUtils.toString(var5));
            } catch (IOException var15) {
               var15.printStackTrace();
            }
         }

         if (this.dBC != null) {
            this.dBC.Ba();
            return;
         }

         return;
      } finally {
         IOUtils.closeQuietly(var2);
         IOUtils.closeQuietly(var3);
      }
   }
}
