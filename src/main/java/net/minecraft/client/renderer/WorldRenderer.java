package net.minecraft.client.renderer;

import com.google.common.primitives.Floats;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.src.a;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.optifine.bi;
import net.optifine.render.g;
import net.optifine.shaders.z;
import net.optifine.util.ak;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL11;

public class WorldRenderer {
   private ByteBuffer bTn;
   public IntBuffer bTo;
   private ShortBuffer bTp;
   public FloatBuffer bTq;
   public int bTr;
   private VertexFormatElement bTs;
   private int bTt;
   private boolean bTu;
   public int bTv;
   private double bTw;
   private double bTx;
   private double bTy;
   private VertexFormat bTz;
   private boolean bTA;
   private av bTB = null;
   private boolean[] bTC = new boolean[256];
   private TextureAtlasSprite[] bTD = null;
   private TextureAtlasSprite[] bTE = null;
   private TextureAtlasSprite bTF = null;
   public z bTG;
   public g bSA = null;
   public BitSet bTH = null;
   public BitSet bMf = new BitSet();
   private boolean bTI = false;
   private ByteBuffer bTJ;

   public WorldRenderer(int var1) {
      this.bTn = GLAllocation.cE(var1 * 4);
      this.bTo = this.bTn.asIntBuffer();
      this.bTp = this.bTn.asShortBuffer();
      this.bTq = this.bTn.asFloatBuffer();
      z.d(this);
   }

   private void dk(int var1) {
      if (var1 > this.bTo.remaining()) {
         int var2 = this.bTn.capacity();
         int var3 = var2 % 2097152;
         int var4 = var3 + (((this.bTo.position() + var1) * 4 - var3) / 2097152 + 1) * 2097152;
         LogManager.getLogger().warn("Needed to grow BufferBuilder buffer: Old size " + var2 + " bytes, new size " + var4 + " bytes.");
         int var5 = this.bTo.position();
         ByteBuffer var6 = GLAllocation.cE(var4);
         this.bTn.position(0);
         var6.put(this.bTn);
         var6.rewind();
         this.bTn = var6;
         this.bTq = this.bTn.asFloatBuffer();
         this.bTo = this.bTn.asIntBuffer();
         this.bTo.position(var5);
         this.bTp = this.bTn.asShortBuffer();
         this.bTp.position(var5 << 1);
         if (this.bTD != null) {
            TextureAtlasSprite[] var7 = this.bTD;
            int var8 = this.Ms();
            this.bTD = new TextureAtlasSprite[var8];
            System.arraycopy(var7, 0, this.bTD, 0, Math.min(var7.length, this.bTD.length));
            this.bTE = null;
         }
      }
   }

   public void l(float var1, float var2, float var3) {
      int var4 = this.bTr / 4;
      float[] var5 = new float[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = a(
            this.bTq, (float)((double)var1 + this.bTw), (float)((double)var2 + this.bTx), (float)((double)var3 + this.bTy), this.bTz.PE(), var6 * this.bTz.PF()
         );
      }

      Integer[] var15 = new Integer[var4];

      for (int var7 = 0; var7 < var15.length; var7++) {
         var15[var7] = var7;
      }

      Arrays.sort(var15, (var1x, var2x) -> Floats.compare(var5[var2x], var5[var1x]));
      BitSet var16 = new BitSet();
      int var8 = this.bTz.PF();
      int[] var9 = new int[var8];

      for (int var17 = 0; (var17 = var16.nextClearBit(var17)) < var15.length; var17++) {
         int var11 = var15[var17];
         if (var11 != var17) {
            this.bTo.limit(var11 * var8 + var8);
            this.bTo.position(var11 * var8);
            this.bTo.get(var9);
            int var12 = var11;

            for (int var13 = var15[var11]; var12 != var17; var13 = var15[var13]) {
               this.bTo.limit(var13 * var8 + var8);
               this.bTo.position(var13 * var8);
               IntBuffer var14 = this.bTo.slice();
               this.bTo.limit(var12 * var8 + var8);
               this.bTo.position(var12 * var8);
               this.bTo.put(var14);
               var16.set(var12);
               var12 = var13;
            }

            this.bTo.limit(var17 * var8 + var8);
            this.bTo.position(var17 * var8);
            this.bTo.put(var9);
         }

         var16.set(var17);
      }

      this.bTo.limit(this.bTo.capacity());
      this.bTo.position(this.Mh());
      if (this.bTD != null) {
         TextureAtlasSprite[] var18 = new TextureAtlasSprite[this.bTr / 4];

         for (int var19 = 0; var19 < var15.length; var19++) {
            int var20 = var15[var19];
            var18[var19] = this.bTD[var20];
         }

         System.arraycopy(var18, 0, this.bTD, 0, var18.length);
      }
   }

   public WorldRenderer$State Mg() {
      this.bTo.rewind();
      int var1 = this.Mh();
      this.bTo.limit(var1);
      int[] var2 = new int[var1];
      this.bTo.get(var2);
      this.bTo.limit(this.bTo.capacity());
      this.bTo.position(var1);
      TextureAtlasSprite[] var3 = null;
      if (this.bTD != null) {
         int var4 = this.bTr / 4;
         var3 = new TextureAtlasSprite[var4];
         System.arraycopy(this.bTD, 0, var3, 0, var4);
      }

      return new WorldRenderer$State(this, var2, new VertexFormat(this.bTz), var3);
   }

   public int Mh() {
      return this.bTr * this.bTz.PE();
   }

   private static float a(FloatBuffer var0, float var1, float var2, float var3, int var4, int var5) {
      float var6 = var0.get(var5);
      float var7 = var0.get(var5 + 1);
      float var8 = var0.get(var5 + 2);
      float var9 = var0.get(var5 + var4);
      float var10 = var0.get(var5 + var4 + 1);
      float var11 = var0.get(var5 + var4 + 2);
      float var12 = var0.get(var5 + var4 * 2);
      float var13 = var0.get(var5 + var4 * 2 + 1);
      float var14 = var0.get(var5 + var4 * 2 + 2);
      float var15 = var0.get(var5 + var4 * 3);
      float var16 = var0.get(var5 + var4 * 3 + 1);
      float var17 = var0.get(var5 + var4 * 3 + 2);
      float var18 = (var6 + var9 + var12 + var15) * 0.25F - var1;
      float var19 = (var7 + var10 + var13 + var16) * 0.25F - var2;
      float var20 = (var8 + var11 + var14 + var17) * 0.25F - var3;
      return var18 * var18 + var19 * var19 + var20 * var20;
   }

   public void a(WorldRenderer$State var1) {
      this.bTo.clear();
      this.dk(var1.Mz().length);
      this.bTo.put(var1.Mz());
      this.bTr = var1.Mo();
      this.bTz = new VertexFormat(var1.Mn());
      if (var1.bTN != null) {
         if (this.bTD == null) {
            this.bTD = this.bTE;
         }

         if (this.bTD == null || this.bTD.length < this.Ms()) {
            this.bTD = new TextureAtlasSprite[this.Ms()];
         }

         TextureAtlasSprite[] var2 = var1.bTN;
         System.arraycopy(var2, 0, this.bTD, 0, var2.length);
      } else {
         if (this.bTD != null) {
            this.bTE = this.bTD;
         }

         this.bTD = null;
      }
   }

   public void aX() {
      this.bTr = 0;
      this.bTs = null;
      this.bTt = 0;
      this.bTF = null;
      if (bi.bd()) {
         if (this.bTH == null) {
            this.bTH = this.bMf;
         }

         this.bTH.clear();
      } else if (this.bTH != null) {
         this.bTH = null;
      }

      this.bTI = false;
   }

   public void a(int var1, VertexFormat var2) {
      this.bTA = true;
      this.aX();
      this.bTv = var1;
      this.bTz = var2;
      this.bTs = var2.dS(this.bTt);
      this.bTu = false;
      this.bTn.limit(this.bTn.capacity());
      if (a.aps()) {
         z.f(this);
      }

      if (a.Mq()) {
         if (this.bTB != null) {
            if (this.bTD == null) {
               this.bTD = this.bTE;
            }

            if (this.bTD == null || this.bTD.length < this.Ms()) {
               this.bTD = new TextureAtlasSprite[this.Ms()];
            }
         }
      } else {
         if (this.bTD != null) {
            this.bTE = this.bTD;
         }

         this.bTD = null;
      }
   }

   public WorldRenderer s(double var1, double var3) {
      if (this.bTF != null && this.bTD != null) {
         var1 = (double)this.bTF.aF((float)var1);
         var3 = (double)this.bTF.aG((float)var3);
         this.bTD[this.bTr / 4] = this.bTF;
      }

      int var5 = this.bTr * this.bTz.PF() + this.bTz.dT(this.bTt);
      switch (this.bTs.PH()) {
         case cfH:
            this.bTn.putFloat(var5, (float)var1);
            this.bTn.putFloat(var5 + 4, (float)var3);
            break;
         case cfM:
         case cfN:
            this.bTn.putInt(var5, (int)var1);
            this.bTn.putInt(var5 + 4, (int)var3);
            break;
         case cfK:
         case cfL:
            this.bTn.putShort(var5, (short)((int)var3));
            this.bTn.putShort(var5 + 2, (short)((int)var1));
            break;
         case cfI:
         case cfJ:
            this.bTn.put(var5, (byte)((int)var3));
            this.bTn.put(var5 + 1, (byte)((int)var1));
      }

      this.Mk();
      return this;
   }

   public WorldRenderer ac(int var1, int var2) {
      int var3 = this.bTr * this.bTz.PF() + this.bTz.dT(this.bTt);
      switch (this.bTs.PH()) {
         case cfH:
            this.bTn.putFloat(var3, (float)var1);
            this.bTn.putFloat(var3 + 4, (float)var2);
            break;
         case cfM:
         case cfN:
            this.bTn.putInt(var3, var1);
            this.bTn.putInt(var3 + 4, var2);
            break;
         case cfK:
         case cfL:
            this.bTn.putShort(var3, (short)var2);
            this.bTn.putShort(var3 + 2, (short)var1);
            break;
         case cfI:
         case cfJ:
            this.bTn.put(var3, (byte)var2);
            this.bTn.put(var3 + 1, (byte)var1);
      }

      this.Mk();
      return this;
   }

   public void q(int var1, int var2, int var3, int var4) {
      int var5 = (this.bTr - 4) * this.bTz.PE() + this.bTz.dR(1) / 4;
      int var6 = this.bTz.PF() >> 2;
      this.bTo.put(var5, var1);
      this.bTo.put(var5 + var6, var2);
      this.bTo.put(var5 + var6 * 2, var3);
      this.bTo.put(var5 + var6 * 3, var4);
   }

   public void G(double var1, double var3, double var5) {
      int var7 = this.bTz.PE();
      int var8 = (this.bTr - 4) * var7;

      for (int var9 = 0; var9 < 4; var9++) {
         int var10 = var8 + var9 * var7;
         int var11 = var10 + 1;
         int var12 = var11 + 1;
         this.bTo.put(var10, Float.floatToRawIntBits((float)(var1 + this.bTw) + Float.intBitsToFloat(this.bTo.get(var10))));
         this.bTo.put(var11, Float.floatToRawIntBits((float)(var3 + this.bTx) + Float.intBitsToFloat(this.bTo.get(var11))));
         this.bTo.put(var12, Float.floatToRawIntBits((float)(var5 + this.bTy) + Float.intBitsToFloat(this.bTo.get(var12))));
      }
   }

   public int dl(int var1) {
      return ((this.bTr - var1) * this.bTz.PF() + this.bTz.PC()) / 4;
   }

   public static int r(int var0, int var1, int var2, int var3) {
      int var4 = bt.F(var3, 0, 255) << 24;
      var4 |= bt.F(var0, 0, 255) << 16;
      var4 |= bt.F(var1, 0, 255) << 8;
      return var4 | bt.F(var2, 0, 255);
   }

   public void a(float var1, float var2, float var3, int var4) {
      int var5 = this.dl(var4);
      int var6 = -1;
      if (!this.bTu) {
         var6 = this.bTo.get(var5);
         if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            int var7 = (int)((float)(var6 & 0xFF) * var1);
            int var8 = (int)((float)(var6 >> 8 & 0xFF) * var2);
            int var9 = (int)((float)(var6 >> 16 & 0xFF) * var3);
            var6 &= -16777216;
            var6 = var6 | var9 << 16 | var8 << 8 | var7;
         } else {
            int var13 = (int)((float)(var6 >> 24 & 0xFF) * var1);
            int var14 = (int)((float)(var6 >> 16 & 0xFF) * var2);
            int var15 = (int)((float)(var6 >> 8 & 0xFF) * var3);
            var6 &= 255;
            var6 = var6 | var13 << 24 | var14 << 16 | var15 << 8;
         }
      }

      this.bTo.put(var5, var6);
   }

   private void ad(int var1, int var2) {
      int var3 = this.dl(var2);
      int var4 = var1 >> 16 & 0xFF;
      int var5 = var1 >> 8 & 0xFF;
      int var6 = var1 & 0xFF;
      int var7 = var1 >> 24 & 0xFF;
      this.b(var3, var4, var5, var6, var7);
   }

   public void b(float var1, float var2, float var3, int var4) {
      int var5 = this.dl(var4);
      int var6 = bt.F((int)(var1 * 255.0F), 0, 255);
      int var7 = bt.F((int)(var2 * 255.0F), 0, 255);
      int var8 = bt.F((int)(var3 * 255.0F), 0, 255);
      this.b(var5, var6, var7, var8, 255);
   }

   public void b(int var1, int var2, int var3, int var4, int var5) {
      if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
         this.bTo.put(var1, var5 << 24 | var4 << 16 | var3 << 8 | var2);
      } else {
         this.bTo.put(var1, var2 << 24 | var3 << 16 | var4 << 8 | var5);
      }
   }

   public void Mi() {
      this.bTu = true;
   }

   public WorldRenderer g(float var1, float var2, float var3, float var4) {
      return this.s((int)(var1 * 255.0F), (int)(var2 * 255.0F), (int)(var3 * 255.0F), (int)(var4 * 255.0F));
   }

   public WorldRenderer s(int var1, int var2, int var3, int var4) {
      if (!this.bTu) {
         int var5 = this.bTr * this.bTz.PF() + this.bTz.dT(this.bTt);
         switch (this.bTs.PH()) {
            case cfH:
               this.bTn.putFloat(var5, (float)var1 / 255.0F);
               this.bTn.putFloat(var5 + 4, (float)var2 / 255.0F);
               this.bTn.putFloat(var5 + 8, (float)var3 / 255.0F);
               this.bTn.putFloat(var5 + 12, (float)var4 / 255.0F);
               break;
            case cfM:
            case cfN:
               this.bTn.putFloat(var5, (float)var1);
               this.bTn.putFloat(var5 + 4, (float)var2);
               this.bTn.putFloat(var5 + 8, (float)var3);
               this.bTn.putFloat(var5 + 12, (float)var4);
               break;
            case cfK:
            case cfL:
               this.bTn.putShort(var5, (short)var1);
               this.bTn.putShort(var5 + 2, (short)var2);
               this.bTn.putShort(var5 + 4, (short)var3);
               this.bTn.putShort(var5 + 6, (short)var4);
               break;
            case cfI:
            case cfJ:
               if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                  this.bTn.put(var5, (byte)var1);
                  this.bTn.put(var5 + 1, (byte)var2);
                  this.bTn.put(var5 + 2, (byte)var3);
                  this.bTn.put(var5 + 3, (byte)var4);
               } else {
                  this.bTn.put(var5, (byte)var4);
                  this.bTn.put(var5 + 1, (byte)var3);
                  this.bTn.put(var5 + 2, (byte)var2);
                  this.bTn.put(var5 + 3, (byte)var1);
               }
         }

         this.Mk();
      }

      return this;
   }

   public void c(int[] var1) {
      if (a.aps()) {
         z.a(this, var1);
      }

      this.dk(var1.length);
      this.bTo.position(this.Mh());
      this.bTo.put(var1);
      this.bTr = this.bTr + var1.length / this.bTz.PE();
      if (a.aps()) {
         z.i(this);
      }
   }

   public void Mj() {
      this.bTr++;
      this.dk(this.bTz.PE());
      this.bTt = 0;
      this.bTs = this.bTz.dS(this.bTt);
      if (a.aps()) {
         z.h(this);
      }
   }

   public WorldRenderer H(double var1, double var3, double var5) {
      if (a.aps()) {
         z.g(this);
      }

      int var7 = this.bTr * this.bTz.PF() + this.bTz.dT(this.bTt);
      switch (this.bTs.PH()) {
         case cfH:
            this.bTn.putFloat(var7, (float)(var1 + this.bTw));
            this.bTn.putFloat(var7 + 4, (float)(var3 + this.bTx));
            this.bTn.putFloat(var7 + 8, (float)(var5 + this.bTy));
            break;
         case cfM:
         case cfN:
            this.bTn.putInt(var7, Float.floatToRawIntBits((float)(var1 + this.bTw)));
            this.bTn.putInt(var7 + 4, Float.floatToRawIntBits((float)(var3 + this.bTx)));
            this.bTn.putInt(var7 + 8, Float.floatToRawIntBits((float)(var5 + this.bTy)));
            break;
         case cfK:
         case cfL:
            this.bTn.putShort(var7, (short)((int)(var1 + this.bTw)));
            this.bTn.putShort(var7 + 2, (short)((int)(var3 + this.bTx)));
            this.bTn.putShort(var7 + 4, (short)((int)(var5 + this.bTy)));
            break;
         case cfI:
         case cfJ:
            this.bTn.put(var7, (byte)((int)(var1 + this.bTw)));
            this.bTn.put(var7 + 1, (byte)((int)(var3 + this.bTx)));
            this.bTn.put(var7 + 2, (byte)((int)(var5 + this.bTy)));
      }

      this.Mk();
      return this;
   }

   public void m(float var1, float var2, float var3) {
      int var4 = (byte)((int)(var1 * 127.0F)) & 255;
      int var5 = (byte)((int)(var2 * 127.0F)) & 255;
      int var6 = (byte)((int)(var3 * 127.0F)) & 255;
      int var7 = var4 | var5 << 8 | var6 << 16;
      int var8 = this.bTz.PF() >> 2;
      int var9 = (this.bTr - 4) * var8 + this.bTz.PA() / 4;
      this.bTo.put(var9, var7);
      this.bTo.put(var9 + var8, var7);
      this.bTo.put(var9 + var8 * 2, var7);
      this.bTo.put(var9 + var8 * 3, var7);
   }

   private void Mk() {
      this.bTt++;
      this.bTt = this.bTt % this.bTz.PG();
      this.bTs = this.bTz.dS(this.bTt);
      if (this.bTs.PI() == VertexFormatElement$EnumUsage.cfY) {
         this.Mk();
      }
   }

   public WorldRenderer n(float var1, float var2, float var3) {
      int var4 = this.bTr * this.bTz.PF() + this.bTz.dT(this.bTt);
      switch (this.bTs.PH()) {
         case cfH:
            this.bTn.putFloat(var4, var1);
            this.bTn.putFloat(var4 + 4, var2);
            this.bTn.putFloat(var4 + 8, var3);
            break;
         case cfM:
         case cfN:
            this.bTn.putInt(var4, (int)var1);
            this.bTn.putInt(var4 + 4, (int)var2);
            this.bTn.putInt(var4 + 8, (int)var3);
            break;
         case cfK:
         case cfL:
            this.bTn.putShort(var4, (short)((int)(var1 * 32767.0F) & 65535));
            this.bTn.putShort(var4 + 2, (short)((int)(var2 * 32767.0F) & 65535));
            this.bTn.putShort(var4 + 4, (short)((int)(var3 * 32767.0F) & 65535));
            break;
         case cfI:
         case cfJ:
            this.bTn.put(var4, (byte)((int)(var1 * 127.0F) & 0xFF));
            this.bTn.put(var4 + 1, (byte)((int)(var2 * 127.0F) & 0xFF));
            this.bTn.put(var4 + 2, (byte)((int)(var3 * 127.0F) & 0xFF));
      }

      this.Mk();
      return this;
   }

   public void I(double var1, double var3, double var5) {
      this.bTw = var1;
      this.bTx = var3;
      this.bTy = var5;
   }

   public void Ml() {
      if (!this.bTA) {
         throw new IllegalStateException("Not building!");
      } else {
         this.bTA = false;
         this.bTn.position(0);
         this.bTn.limit(this.Mh() * 4);
      }
   }

   public ByteBuffer Mm() {
      return this.bTI ? this.bTJ : this.bTn;
   }

   public VertexFormat Mn() {
      return this.bTz;
   }

   public int Mo() {
      return this.bTI ? this.bTr / 4 * 6 : this.bTr;
   }

   public int Mp() {
      return this.bTI ? 4 : this.bTv;
   }

   public void dm(int var1) {
      for (int var2 = 0; var2 < 4; var2++) {
         this.ad(var1, var2 + 1);
      }
   }

   public void o(float var1, float var2, float var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         this.b(var1, var2, var3, var4 + 1);
      }
   }

   public void b(TextureAtlasSprite var1) {
      if (this.bTH != null && var1 != null && var1.OW() >= 0) {
         this.bTH.set(var1.OW());
      }

      if (this.bTD != null) {
         int var2 = this.bTr / 4;
         this.bTD[var2 - 1] = var1;
      }
   }

   public void c(TextureAtlasSprite var1) {
      if (this.bTH != null && var1 != null && var1.OW() >= 0) {
         this.bTH.set(var1.OW());
      }

      if (this.bTD != null) {
         this.bTF = var1;
      }
   }

   public boolean Mq() {
      return this.bTD != null;
   }

   public void Mr() {
      if (this.bTD != null) {
         int var1 = a.BL().Cg().Pj();
         if (this.bTC.length <= var1) {
            this.bTC = new boolean[var1 + 1];
         }

         Arrays.fill(this.bTC, false);
         int var2 = -1;
         int var3 = this.bTr / 4;

         for (int var4 = 0; var4 < var3; var4++) {
            TextureAtlasSprite var5 = this.bTD[var4];
            if (var5 != null) {
               int var6 = var5.OV();
               if (!this.bTC[var6]) {
                  if (var5 == ak.eRY) {
                     if (var2 < 0) {
                        var2 = var4;
                     }
                  } else {
                     var4 = this.a(var5, var4) - 1;
                     if (this.bTB != av.dBo) {
                        this.bTC[var6] = true;
                     }
                  }
               }
            }
         }

         if (var2 >= 0) {
            this.a(ak.eRY, var2);
         }
      }
   }

   private int a(TextureAtlasSprite var1, int var2) {
      GL11.glBindTexture(3553, var1.ccE);
      int var3 = -1;
      int var4 = -1;
      int var5 = this.bTr / 4;

      for (int var6 = var2; var6 < var5; var6++) {
         TextureAtlasSprite var7 = this.bTD[var6];
         if (var7 == var1) {
            if (var4 < 0) {
               var4 = var6;
            }
         } else if (var4 >= 0) {
            this.ae(var4, var6);
            if (this.bTB == av.dBo) {
               return var6;
            }

            var4 = -1;
            if (var3 < 0) {
               var3 = var6;
            }
         }
      }

      if (var4 >= 0) {
         this.ae(var4, var5);
      }

      if (var3 < 0) {
         var3 = var5;
      }

      return var3;
   }

   private void ae(int var1, int var2) {
      int var3 = var2 - var1;
      if (var3 > 0) {
         int var4 = var1 * 4;
         int var5 = var3 * 4;
         GL11.glDrawArrays(this.bTv, var4, var5);
      }
   }

   public void d(av var1) {
      this.bTB = var1;
      if (var1 == null) {
         if (this.bTD != null) {
            this.bTE = this.bTD;
         }

         this.bTD = null;
         this.bTF = null;
      }
   }

   private int Ms() {
      return this.bTo.capacity() * 4 / (this.bTz.PE() * 4);
   }

   public g b(IBlockState var1, b var2) {
      if (this.bSA == null) {
         this.bSA = new g(var1, var2);
      } else {
         this.bSA.c(var1, var2);
      }

      return this.bSA;
   }

   public boolean Mt() {
      return this.bTA;
   }

   public double Mu() {
      return this.bTw;
   }

   public double Mv() {
      return this.bTx;
   }

   public double Mw() {
      return this.bTy;
   }

   public av ya() {
      return this.bTB;
   }

   public void c(float var1, float var2, float var3, float var4, int var5) {
      int var6 = this.dl(var5);
      int var7 = -1;
      if (!this.bTu) {
         var7 = this.bTo.get(var6);
         if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            int var8 = (int)((float)(var7 & 0xFF) * var1);
            int var9 = (int)((float)(var7 >> 8 & 0xFF) * var2);
            int var10 = (int)((float)(var7 >> 16 & 0xFF) * var3);
            int var11 = (int)((float)(var7 >> 24 & 0xFF) * var4);
            var7 = var11 << 24 | var10 << 16 | var9 << 8 | var8;
         } else {
            int var13 = (int)((float)(var7 >> 24 & 0xFF) * var1);
            int var14 = (int)((float)(var7 >> 16 & 0xFF) * var2);
            int var15 = (int)((float)(var7 >> 8 & 0xFF) * var3);
            int var16 = (int)((float)(var7 & 0xFF) * var4);
            var7 = var13 << 24 | var14 << 16 | var15 << 8 | var16;
         }
      }

      this.bTo.put(var6, var7);
   }

   public void Mx() {
      if (this.bTv == 7) {
         if (this.bTJ == null) {
            this.bTJ = GLAllocation.cE(this.bTn.capacity() * 2);
         }

         if (this.bTJ.capacity() < this.bTn.capacity() * 2) {
            this.bTJ = GLAllocation.cE(this.bTn.capacity() * 2);
         }

         int var1 = this.bTz.PF();
         int var2 = this.bTn.limit();
         this.bTn.rewind();
         this.bTJ.clear();

         for (int var3 = 0; var3 < this.bTr; var3 += 4) {
            this.bTn.limit((var3 + 3) * var1);
            this.bTn.position(var3 * var1);
            this.bTJ.put(this.bTn);
            this.bTn.limit((var3 + 1) * var1);
            this.bTn.position(var3 * var1);
            this.bTJ.put(this.bTn);
            this.bTn.limit((var3 + 2 + 2) * var1);
            this.bTn.position((var3 + 2) * var1);
            this.bTJ.put(this.bTn);
         }

         this.bTn.limit(var2);
         this.bTn.rewind();
         this.bTJ.flip();
         this.bTI = true;
      }
   }

   public boolean My() {
      return this.bTu;
   }
}
