package net.minecraft.client.audio;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import net.minecraft.client.d;

class SoundManager$2$1 extends URLConnection {
   SoundManager$2$1(SoundManager$2 var1, URL var2) {
      super(var2);
      this.bnj = var1;
   }

   @Override
   public void connect() {
   }

   @Override
   public InputStream getInputStream() {
      return d.BL().Cd().v(this.bnj.bni).getInputStream();
   }
}
