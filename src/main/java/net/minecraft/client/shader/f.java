package net.minecraft.client.shader;

import java.io.BufferedInputStream;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.BufferUtils;

public class f {
   private final g cqe;
   private final String cqf;
   private final int cqg;
   private int cqh = 0;

   private f(g var1, int var2, String var3) {
      this.cqe = var1;
      this.cqg = var2;
      this.cqf = var3;
   }

   public void c(h var1) {
      this.cqh++;
      OpenGlHelper.T(var1.Sw(), this.cqg);
   }

   public void a(h var1) {
      this.cqh--;
      if (this.cqh <= 0) {
         OpenGlHelper.cV(this.cqg);
         this.cqe.Sp().remove(this.cqf);
      }
   }

   public String Sl() {
      return this.cqf;
   }

   public static f a(IResourceManager var0, g var1, String var2) {
      f var3 = var1.Sp().get(var2);
      if (var3 == null) {
         ResourceLocation var4 = new ResourceLocation("shaders/program/" + var2 + var1.Sn());
         BufferedInputStream var5 = new BufferedInputStream(var0.v(var4).getInputStream());
         byte[] var6 = a(var5);
         ByteBuffer var7 = BufferUtils.createByteBuffer(var6.length);
         var7.put(var6);
         var7.position(0);
         int var8 = OpenGlHelper.cW(var1.So());
         OpenGlHelper.a(var8, var7);
         OpenGlHelper.cX(var8);
         if (OpenGlHelper.U(var8, OpenGlHelper.bQc) == 0) {
            String var9 = StringUtils.trim(OpenGlHelper.V(var8, 32768));
            net.minecraft.client.util.b var10 = new net.minecraft.client.util.b("Couldn't compile " + var1.Sm() + " program: " + var9);
            var10.dN(var4.aum());
            throw var10;
         }

         var3 = new f(var1, var8, var2);
         var1.Sp().put(var2, var3);
      }

      return var3;
   }

   protected static byte[] a(BufferedInputStream var0) {
      byte[] var1;
      try {
         var1 = IOUtils.toByteArray(var0);
      } finally {
         var0.close();
      }

      return var1;
   }
}
