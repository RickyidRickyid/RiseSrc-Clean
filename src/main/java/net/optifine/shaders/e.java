package net.optifine.shaders;

import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class e implements l {
   private int exU = -1;
   private final ResourceLocation exW;
   private int exX = 0;
   private ITextureObject exV;
   public static final int exY = 0;
   public static final int exZ = 1;
   public static final int eya = 2;

   public e(int var1, ResourceLocation var2, int var3) {
      this.exU = var1;
      this.exW = var2;
      this.exX = var3;
   }

   public ITextureObject aFc() {
      if (this.exV == null) {
         TextureManager var1 = net.minecraft.client.d.BL().Cc();
         this.exV = var1.k(this.exW);
         if (this.exV == null) {
            this.exV = new SimpleTexture(this.exW);
            var1.a(this.exW, this.exV);
            this.exV = var1.k(this.exW);
         }
      }

      return this.exV;
   }

   @Override
   public int aFd() {
      ITextureObject var1 = this.aFc();
      if (this.exX != 0 && var1 instanceof AbstractTexture var2) {
         r var3 = var2.cbG;
         if (var3 != null) {
            if (this.exX == 1) {
               return var3.eyM;
            }

            if (this.exX == 2) {
               return var3.eyN;
            }
         }
      }

      return var1.LX();
   }

   @Override
   public int aFb() {
      return this.exU;
   }

   @Override
   public void aFe() {
   }

   @Override
   public int aFf() {
      return 3553;
   }

   @Override
   public String toString() {
      return "textureUnit: " + this.exU + ", location: " + this.exW + ", glTextureId: " + (this.exV != null ? this.exV.LX() : "");
   }
}
