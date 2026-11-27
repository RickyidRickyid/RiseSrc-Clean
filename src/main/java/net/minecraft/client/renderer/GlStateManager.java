package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.src.a;
import net.optifine.bi;
import net.optifine.render.e;
import net.optifine.render.f;
import net.optifine.shaders.ah;
import net.optifine.util.x;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class GlStateManager {
   private static final GlStateManager$AlphaState bNW = new GlStateManager$AlphaState();
   private static final GlStateManager$BooleanState bNX = new GlStateManager$BooleanState(2896);
   private static final GlStateManager$BooleanState[] bNY = new GlStateManager$BooleanState[8];
   private static final GlStateManager$ColorMaterialState bNZ = new GlStateManager$ColorMaterialState();
   private static final GlStateManager$BlendState bOa = new GlStateManager$BlendState();
   private static final GlStateManager$DepthState bOb = new GlStateManager$DepthState();
   private static final GlStateManager$FogState bOc = new GlStateManager$FogState();
   private static final GlStateManager$CullState bOd = new GlStateManager$CullState();
   private static final GlStateManager$PolygonOffsetState bOe = new GlStateManager$PolygonOffsetState();
   private static final GlStateManager$ColorLogicState bOf = new GlStateManager$ColorLogicState();
   private static final GlStateManager$TexGenState bOg = new GlStateManager$TexGenState();
   private static final GlStateManager$ClearState bOh = new GlStateManager$ClearState();
   private static final GlStateManager$BooleanState bOi = new GlStateManager$BooleanState(2977);
   private static int bOj = 0;
   private static final GlStateManager$TextureState[] bOk = new GlStateManager$TextureState[32];
   private static int bOl = 7425;
   private static final GlStateManager$BooleanState bOm = new GlStateManager$BooleanState(32826);
   private static final GlStateManager$ColorMask bOn = new GlStateManager$ColorMask();
   private static final GlStateManager$Color bOo = new GlStateManager$Color();
   public static boolean bOp = true;
   private static final x bOq = new x();
   private static final e bOr = new e();
   private static final x bOs = new x();
   private static final f bOt = new f();
   private static boolean bOu = false;
   public static boolean bOv = false;
   private static boolean bOw = false;

   public static void Ki() {
      GL11.glPushAttrib(8256);
   }

   public static void Kj() {
      GL11.glPopAttrib();
   }

   public static void Kk() {
      if (bOq.Jt()) {
         bOr.KR();
      } else {
         bNW.bOx.KR();
      }
   }

   public static void uf() {
      if (bOq.Jt()) {
         bOr.KS();
      } else {
         bNW.bOx.KS();
      }
   }

   public static void e(int var0, float var1) {
      if (bOq.Jt()) {
         bOr.j(var0, var1);
      } else if (var0 != bNW.bOy || var1 != bNW.bOz) {
         bNW.bOy = var0;
         bNW.bOz = var1;
         GL11.glAlphaFunc(var0, var1);
      }
   }

   public static void Kl() {
      bNX.KS();
   }

   public static void Km() {
      bNX.KR();
   }

   public static void cH(int var0) {
      bNY[var0].KS();
   }

   public static void cI(int var0) {
      bNY[var0].KR();
   }

   public static void Kn() {
      bNZ.bOQ.KS();
   }

   public static void Ko() {
      bNZ.bOQ.KR();
   }

   public static void Q(int var0, int var1) {
      if (var0 != bNZ.bOR || var1 != bNZ.bOS) {
         bNZ.bOR = var0;
         bNZ.bOS = var1;
         GL11.glColorMaterial(var0, var1);
      }
   }

   public static void Kp() {
      bOb.bOU.KR();
   }

   public static void Kq() {
      bOb.bOU.KS();
   }

   public static void cJ(int var0) {
      if (var0 != bOb.bOW) {
         bOb.bOW = var0;
         GL11.glDepthFunc(var0);
      }
   }

   public static void ao(boolean var0) {
      if (var0 != bOb.bOV) {
         bOb.bOV = var0;
         GL11.glDepthMask(var0);
      }
   }

   public static void ul() {
      if (bOs.Jt()) {
         bOt.KR();
      } else {
         if (bOv) {
            bOw = false;
         }

         bOa.bOA.KR();
      }
   }

   public static void uk() {
      if (bOs.Jt()) {
         bOt.KS();
      } else {
         if (bOv) {
            bOw = true;
         }

         bOa.bOA.KS();
      }
   }

   public static void R(int var0, int var1) {
      if (bOs.Jt()) {
         bOt.bK(var0, var1);
      } else {
         if (bOv) {
            OpenGlHelper.p(var0, var1, 1, 771);
            return;
         }

         if (var0 != bOa.bOB || var1 != bOa.bOC || var0 != bOa.bOD || var1 != bOa.bOE) {
            bOa.bOB = var0;
            bOa.bOC = var1;
            bOa.bOD = var0;
            bOa.bOE = var1;
            if (a.aps()) {
               ah.eEw.N(var0, var1, var0, var1);
            }

            GL11.glBlendFunc(var0, var1);
         }
      }
   }

   public static void h(int var0, int var1, int var2, int var3) {
      if (bOs.Jt()) {
         bOt.J(var0, var1, var2, var3);
      } else {
         if (bOv && var3 != 771) {
            OpenGlHelper.p(var0, var1, 1, 771);
            return;
         }

         if (var0 != bOa.bOB || var1 != bOa.bOC || var2 != bOa.bOD || var3 != bOa.bOE) {
            bOa.bOB = var0;
            bOa.bOC = var1;
            bOa.bOD = var2;
            bOa.bOE = var3;
            if (a.aps()) {
               ah.eEw.N(var0, var1, var2, var3);
            }

            OpenGlHelper.p(var0, var1, var2, var3);
         }
      }
   }

   public static void Kr() {
      bOc.bOX.KS();
   }

   public static void Ks() {
      bOc.bOX.KR();
   }

   public static void cK(int var0) {
      if (var0 != bOc.bOS) {
         bOc.bOS = var0;
         GL11.glFogi(2917, var0);
         if (a.aps()) {
            ah.jX(var0);
         }
      }
   }

   public static void at(float var0) {
      if (var0 < 0.0F) {
         var0 = 0.0F;
      }

      if (var0 != bOc.bOY) {
         bOc.bOY = var0;
         GL11.glFogf(2914, var0);
         if (a.aps()) {
            ah.at(var0);
         }
      }
   }

   public static void au(float var0) {
      if (var0 != bOc.bOZ) {
         bOc.bOZ = var0;
         GL11.glFogf(2915, var0);
      }
   }

   public static void av(float var0) {
      if (var0 != bOc.bPa) {
         bOc.bPa = var0;
         GL11.glFogf(2916, var0);
      }
   }

   public static void Kt() {
      bOd.bOT.KS();
   }

   public static void Ku() {
      bOd.bOT.KR();
   }

   public static void cL(int var0) {
      if (var0 != bOd.bOS) {
         bOd.bOS = var0;
         GL11.glCullFace(var0);
      }
   }

   public static void Kv() {
      bOe.bPb.KS();
   }

   public static void Kw() {
      bOe.bPb.KR();
   }

   public static void l(float var0, float var1) {
      if (var0 != bOe.bPd || var1 != bOe.bPe) {
         bOe.bPd = var0;
         bOe.bPe = var1;
         GL11.glPolygonOffset(var0, var1);
      }
   }

   public static void Kx() {
      bOf.bOK.KS();
   }

   public static void Ky() {
      bOf.bOK.KR();
   }

   public static void cM(int var0) {
      if (var0 != bOf.bOL) {
         bOf.bOL = var0;
         GL11.glLogicOp(var0);
      }
   }

   public static void a(GlStateManager$TexGen var0) {
      c(var0).bPn.KS();
   }

   public static void b(GlStateManager$TexGen var0) {
      c(var0).bPn.KR();
   }

   public static void a(GlStateManager$TexGen var0, int var1) {
      GlStateManager$TexGenCoord var2 = c(var0);
      if (var1 != var2.bPp) {
         var2.bPp = var1;
         GL11.glTexGeni(var2.bPo, 9472, var1);
      }
   }

   public static void a(GlStateManager$TexGen var0, int var1, FloatBuffer var2) {
      GL11.glTexGen(c(var0).bPo, var1, var2);
   }

   private static GlStateManager$TexGenCoord c(GlStateManager$TexGen var0) {
      switch (var0) {
         case bPi:
            return bOg.bPq;
         case bPj:
            return bOg.bPr;
         case bPk:
            return bOg.bPs;
         case bPl:
            return bOg.bPt;
         default:
            return bOg.bPq;
      }
   }

   public static void cN(int var0) {
      if (bOj != var0 - OpenGlHelper.bQg) {
         bOj = var0 - OpenGlHelper.bQg;
         OpenGlHelper.cN(var0);
      }
   }

   public static void Kz() {
      bOk[bOj].bPu.KS();
   }

   public static void KA() {
      bOk[bOj].bPu.KR();
   }

   public static int KB() {
      return GL11.glGenTextures();
   }

   public static void cO(int var0) {
      if (var0 != 0) {
         GL11.glDeleteTextures(var0);

         for (GlStateManager$TextureState var4 : bOk) {
            if (var4.bPv == var0) {
               var4.bPv = 0;
            }
         }
      }
   }

   public static void ap(int var0) {
      if (var0 != bOk[bOj].bPv) {
         bOk[bOj].bPv = var0;
         GL11.glBindTexture(3553, var0);
         if (bi.bd()) {
            bi.jp(var0);
         }
      }
   }

   public static void KC() {
      bOi.KS();
   }

   public static void KD() {
      bOi.KR();
   }

   public static void cP(int var0) {
      if (var0 != bOl) {
         bOl = var0;
         GL11.glShadeModel(var0);
      }
   }

   public static void KE() {
      bOm.KS();
   }

   public static void KF() {
      bOm.KR();
   }

   public static void i(int var0, int var1, int var2, int var3) {
      GL11.glViewport(var0, var1, var2, var3);
   }

   public static void a(boolean var0, boolean var1, boolean var2, boolean var3) {
      if (var0 != bOn.bOM || var1 != bOn.bON || var2 != bOn.bOO || var3 != bOn.bOP) {
         bOn.bOM = var0;
         bOn.bON = var1;
         bOn.bOO = var2;
         bOn.bOP = var3;
         GL11.glColorMask(var0, var1, var2, var3);
      }
   }

   public static void an(double var0) {
      if (var0 != bOh.bOH) {
         bOh.bOH = var0;
         GL11.glClearDepth(var0);
      }
   }

   public static void c(float var0, float var1, float var2, float var3) {
      if (var0 != bOh.bOI.aLs || var1 != bOh.bOI.aLu || var2 != bOh.bOI.aLt || var3 != bOh.bOI.arW) {
         bOh.bOI.aLs = var0;
         bOh.bOI.aLu = var1;
         bOh.bOI.aLt = var2;
         bOh.bOI.arW = var3;
         GL11.glClearColor(var0, var1, var2, var3);
      }
   }

   public static void cQ(int var0) {
      if (bOp) {
         GL11.glClear(var0);
      }
   }

   public static void cR(int var0) {
      GL11.glMatrixMode(var0);
   }

   public static void KG() {
      GL11.glLoadIdentity();
   }

   public static void KH() {
      GL11.glPushMatrix();
   }

   public static void KI() {
      GL11.glPopMatrix();
   }

   public static void a(int var0, FloatBuffer var1) {
      GL11.glGetFloat(var0, var1);
   }

   public static void e(double var0, double var2, double var4, double var6, double var8, double var10) {
      GL11.glOrtho(var0, var2, var4, var6, var8, var10);
   }

   public static void d(float var0, float var1, float var2, float var3) {
      GL11.glRotatef(var0, var1, var2, var3);
   }

   public static void i(float var0, float var1, float var2) {
      GL11.glScalef(var0, var1, var2);
   }

   public static void D(double var0, double var2, double var4) {
      GL11.glScaled(var0, var2, var4);
   }

   public static void j(float var0, float var1, float var2) {
      GL11.glTranslatef(var0, var1, var2);
   }

   public static void E(double var0, double var2, double var4) {
      GL11.glTranslated(var0, var2, var4);
   }

   public static void a(FloatBuffer var0) {
      GL11.glMultMatrix(var0);
   }

   public static void e(float var0, float var1, float var2, float var3) {
      if (bOv && !bOw && var3 < 1.0F) {
         e(var0, var1, var2, 1.0F);
      } else {
         if (var0 != bOo.aLs || var1 != bOo.aLu || var2 != bOo.aLt || var3 != bOo.arW) {
            bOo.aLs = var0;
            bOo.aLu = var1;
            bOo.aLt = var2;
            bOo.arW = var3;
            GL11.glColor4f(var0, var1, var2, var3);
         }
      }
   }

   public static void k(float var0, float var1, float var2) {
      e(var0, var1, var2, 1.0F);
   }

   public static void KJ() {
      bOo.aLs = bOo.aLu = bOo.aLt = bOo.arW = -1.0F;
   }

   public static void j(int var0, int var1, int var2, int var3) {
      GL11.glVertexPointer(var0, var1, var2, (long)var3);
   }

   public static void cS(int var0) {
      GL11.glDisableClientState(var0);
   }

   public static void cT(int var0) {
      GL11.glEnableClientState(var0);
   }

   public static void r(int var0, int var1, int var2) {
      GL11.glDrawArrays(var0, var1, var2);
      if (a.aps() && !bOu) {
         int var3 = ah.eFU.aFt();
         if (var3 > 1) {
            for (int var4 = 1; var4 < var3; var4++) {
               ah.eEx.km(var4);
               GL11.glDrawArrays(var0, var1, var2);
            }

            ah.eEx.km(0);
         }
      }
   }

   public static void cU(int var0) {
      GL11.glCallList(var0);
      if (a.aps() && !bOu) {
         int var1 = ah.eFU.aFt();
         if (var1 > 1) {
            for (int var2 = 1; var2 < var1; var2++) {
               ah.eEx.km(var2);
               GL11.glCallList(var0);
            }

            ah.eEx.km(0);
         }
      }
   }

   public static void a(IntBuffer var0) {
      GL11.glCallLists(var0);
      if (a.aps() && !bOu) {
         int var1 = ah.eFU.aFt();
         if (var1 > 1) {
            for (int var2 = 1; var2 < var1; var2++) {
               ah.eEx.km(var2);
               GL11.glCallLists(var0);
            }

            ah.eEx.km(0);
         }
      }
   }

   public static void KK() {
      GL11.glEndList();
      bOu = false;
   }

   public static int KL() {
      return GL11.glGetError();
   }

   public static void a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, IntBuffer var8) {
      GL11.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void s(int var0, int var1, int var2) {
      GL11.glTexParameteri(var0, var1, var2);
   }

   public static int t(int var0, int var1, int var2) {
      return GL11.glGetTexLevelParameteri(var0, var1, var2);
   }

   public static int KM() {
      return OpenGlHelper.bQg + bOj;
   }

   public static void KN() {
      GL11.glBindTexture(3553, bOk[bOj].bPv);
   }

   public static int KO() {
      return bOk[bOj].bPv;
   }

   public static void b(IntBuffer var0) {
      var0.rewind();

      while (var0.position() < var0.limit()) {
         int var1 = var0.get();
         cO(var1);
      }

      var0.rewind();
   }

   public static void a(e var0) {
      if (!bOq.Jt()) {
         b(bOr);
         c(var0);
         bOq.aJY();
      }
   }

   public static void KP() {
      if (bOq.aJZ()) {
         c(bOr);
      }
   }

   public static void b(e var0) {
      if (bOq.Jt()) {
         var0.d(bOr);
      } else {
         var0.a(bNW.bOx.bOG, bNW.bOy, bNW.bOz);
      }
   }

   public static void c(e var0) {
      if (bOq.Jt()) {
         bOr.d(var0);
      } else {
         bNW.bOx.ap(var0.isEnabled());
         e(var0.aEA(), var0.aEB());
      }
   }

   public static void a(f var0) {
      if (!bOs.Jt()) {
         b(bOt);
         c(var0);
         bOs.aJY();
      }
   }

   public static void KQ() {
      if (bOs.aJZ()) {
         c(bOt);
      }
   }

   public static void b(f var0) {
      if (bOs.Jt()) {
         var0.d(bOt);
      } else {
         var0.a(bOa.bOA.bOG, bOa.bOB, bOa.bOC, bOa.bOD, bOa.bOE);
      }
   }

   public static void c(f var0) {
      if (bOs.Jt()) {
         bOt.d(var0);
      } else {
         bOa.bOA.ap(var0.isEnabled());
         if (!var0.aEG()) {
            R(var0.aEC(), var0.aED());
         } else {
            h(var0.aEC(), var0.aED(), var0.aEE(), var0.aEF());
         }
      }
   }

   public static void a(int var0, IntBuffer var1, IntBuffer var2) {
      GL14.glMultiDrawArrays(var0, var1, var2);
      if (a.aps() && !bOu) {
         int var3 = ah.eFU.aFt();
         if (var3 > 1) {
            for (int var4 = 1; var4 < var3; var4++) {
               ah.eEx.km(var4);
               GL14.glMultiDrawArrays(var0, var1, var2);
            }

            ah.eEx.km(0);
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 8; var0++) {
         bNY[var0] = new GlStateManager$BooleanState(16384 + var0);
      }

      for (int var1 = 0; var1 < bOk.length; var1++) {
         bOk[var1] = new GlStateManager$TextureState();
      }
   }
}
