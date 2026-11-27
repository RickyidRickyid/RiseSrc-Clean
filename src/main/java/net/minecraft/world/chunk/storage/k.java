package net.minecraft.world.chunk.storage;

import java.io.ByteArrayOutputStream;

class k extends ByteArrayOutputStream {
   private final int dNl;
   private final int dNm;

   public k(j var1, int var2, int var3) {
      super(8096);
      this.dNn = var1;
      this.dNl = var2;
      this.dNm = var3;
   }

   @Override
   public void close() {
      this.dNn.a(this.dNl, this.dNm, this.buf, this.count);
   }
}
