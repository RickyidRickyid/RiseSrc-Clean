package net.minecraft.client.resources;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import net.minecraft.util.ResourceLocation;

class FallbackResourceManager$InputStreamLeakedResourceLogger extends InputStream {
   private final InputStream cgk;
   private final String cgl;
   private boolean cgm = false;

   public FallbackResourceManager$InputStreamLeakedResourceLogger(InputStream var1, ResourceLocation var2, String var3) {
      this.cgk = var1;
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      new Exception().printStackTrace(new PrintStream(var4));
      this.cgl = "Leaked resource: '" + var2 + "' loaded from pack: '" + var3 + "'\n" + var4;
   }

   @Override
   public void close() {
      this.cgk.close();
      this.cgm = true;
   }

   @Override
   protected void finalize() {
      if (!this.cgm) {
         FallbackResourceManager.cgh.warn(this.cgl);
      }

      super.finalize();
   }

   @Override
   public int read() {
      return this.cgk.read();
   }
}
