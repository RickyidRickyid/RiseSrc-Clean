package net.optifine.shaders;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class f implements l {
   private final net.optifine.texture.d eyb;
   private final int eyc;
   private int efj;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public f(
      net.optifine.texture.d var1,
      net.optifine.texture.a var2,
      int var3,
      int var4,
      int var5,
      net.optifine.texture.b var6,
      net.optifine.texture.c var7,
      ByteBuffer var8,
      int var9
   ) {
      this.eyb = var1;
      this.eyc = var9;
      this.efj = GL11.glGenTextures();
      GL11.glBindTexture(this.aFf(), this.efj);
      switch (var1) {
         case ePD:
            GL11.glTexImage1D(3552, 0, var2.getId(), var3, 0, var6.getId(), var7.getId(), var8);
            GL11.glTexParameteri(3552, 10242, 33071);
            GL11.glTexParameteri(3552, 10240, 9729);
            GL11.glTexParameteri(3552, 10241, 9729);
            break;
         case ePE:
            GL11.glTexImage2D(3553, 0, var2.getId(), var3, var4, 0, var6.getId(), var7.getId(), var8);
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glTexParameteri(3553, 10241, 9729);
            break;
         case ePF:
            GL12.glTexImage3D(32879, 0, var2.getId(), var3, var4, var5, 0, var6.getId(), var7.getId(), var8);
            GL11.glTexParameteri(32879, 10242, 33071);
            GL11.glTexParameteri(32879, 10243, 33071);
            GL11.glTexParameteri(32879, 32882, 33071);
            GL11.glTexParameteri(32879, 10240, 9729);
            GL11.glTexParameteri(32879, 10241, 9729);
            break;
         case ePG:
            GL11.glTexImage2D(34037, 0, var2.getId(), var3, var4, 0, var6.getId(), var7.getId(), var8);
            GL11.glTexParameteri(34037, 10242, 33071);
            GL11.glTexParameteri(34037, 10243, 33071);
            GL11.glTexParameteri(34037, 10240, 9729);
            GL11.glTexParameteri(34037, 10241, 9729);
      }

      GL11.glBindTexture(this.aFf(), 0);
   }

   @Override
   public int aFf() {
      return this.eyb.getId();
   }

   @Override
   public int aFd() {
      return this.efj;
   }

   @Override
   public int aFb() {
      return this.eyc;
   }

   @Override
   public void aFe() {
      if (this.efj > 0) {
         GL11.glDeleteTextures(this.efj);
         this.efj = 0;
      }
   }
}
