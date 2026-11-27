package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.d;
import net.minecraft.client.settings.c;
import net.minecraft.src.a;
import org.lwjgl.opengl.ARBCopyBuffer;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.ARBMultitexture;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexBufferObject;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.EXTBlendFuncSeparate;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GLContext;
import oshi.SystemInfo;
import oshi.hardware.Processor;

public class OpenGlHelper {
   public static boolean bPM;
   public static boolean bPN;
   public static int bPO;
   public static int bPP;
   public static int bPQ;
   public static int bPR;
   public static int bPS;
   public static int bPT;
   public static int bPU;
   public static int bPV;
   public static int bPW;
   private static int bPX;
   public static boolean bPY;
   private static boolean bPZ;
   private static boolean bQa;
   public static int bQb;
   public static int bQc;
   public static int bQd;
   public static int bQe;
   private static boolean bQf;
   public static int bQg;
   public static int bQh;
   public static int bQi;
   private static boolean bQj;
   public static int bQk;
   public static int bQl;
   public static int bQm;
   public static int bQn;
   public static int bQo;
   public static int bQp;
   public static int bQq;
   public static int bQr;
   public static int bQs;
   public static int bQt;
   public static int bQu;
   public static int bQv;
   public static int bQw;
   public static int bQx;
   public static int bQy;
   public static int bQz;
   public static int bQA;
   public static int bQB;
   public static int bQC;
   private static boolean bQD;
   public static boolean bQE;
   public static boolean bQF;
   public static boolean bQG;
   private static String bQH = "";
   private static String bQI;
   public static boolean bQJ;
   public static boolean bQK;
   private static boolean bQL;
   public static int bQM;
   public static int bQN;
   public static float bQO = 0.0F;
   public static float bQP = 0.0F;
   public static boolean bQQ;
   public static boolean bQR;
   public static int bQS;
   public static int bQT;
   public static final int bQU = 7;
   public static final int bQV = 4;

   public static void Lc() {
      a.anz();
      ContextCapabilities var0 = GLContext.getCapabilities();
      bQf = var0.GL_ARB_multitexture && !var0.OpenGL13;
      bQj = var0.GL_ARB_texture_env_combine && !var0.OpenGL13;
      bQQ = var0.OpenGL31;
      if (bQQ) {
         bQS = 36662;
         bQT = 36663;
      } else {
         bQS = 36662;
         bQT = 36663;
      }

      boolean var1 = bQQ || var0.GL_ARB_copy_buffer;
      boolean var2 = var0.OpenGL14;
      bQR = var1 && var2;
      if (!bQR) {
         ArrayList var3 = new ArrayList();
         if (!var1) {
            var3.add("OpenGL 1.3, ARB_copy_buffer");
         }

         if (!var2) {
            var3.add("OpenGL 1.4");
         }

         String var4 = "VboRegions not supported, missing: " + a.J(var3);
         a.fQ(var4);
         bQH = bQH + var4 + "\n";
      }

      if (bQf) {
         bQH = bQH + "Using ARB_multitexture.\n";
         bQg = 33984;
         bQh = 33985;
         bQi = 33986;
      } else {
         bQH = bQH + "Using GL 1.3 multitexturing.\n";
         bQg = 33984;
         bQh = 33985;
         bQi = 33986;
      }

      if (bQj) {
         bQH = bQH + "Using ARB_texture_env_combine.\n";
         bQk = 34160;
         bQl = 34165;
         bQm = 34167;
         bQn = 34166;
         bQo = 34168;
         bQp = 34161;
         bQq = 34176;
         bQr = 34177;
         bQs = 34178;
         bQt = 34192;
         bQu = 34193;
         bQv = 34194;
         bQw = 34162;
         bQx = 34184;
         bQy = 34185;
         bQz = 34186;
         bQA = 34200;
         bQB = 34201;
         bQC = 34202;
      } else {
         bQH = bQH + "Using GL 1.3 texture combiners.\n";
         bQk = 34160;
         bQl = 34165;
         bQm = 34167;
         bQn = 34166;
         bQo = 34168;
         bQp = 34161;
         bQq = 34176;
         bQr = 34177;
         bQs = 34178;
         bQt = 34192;
         bQu = 34193;
         bQv = 34194;
         bQw = 34162;
         bQx = 34184;
         bQy = 34185;
         bQz = 34186;
         bQA = 34200;
         bQB = 34201;
         bQC = 34202;
      }

      bQE = var0.GL_EXT_blend_func_separate && !var0.OpenGL14;
      bQD = var0.OpenGL14 || var0.GL_EXT_blend_func_separate;
      bPY = bQD && (var0.GL_ARB_framebuffer_object || var0.GL_EXT_framebuffer_object || var0.OpenGL30);
      if (bPY) {
         bQH = bQH + "Using framebuffer objects because ";
         if (var0.OpenGL30) {
            bQH = bQH + "OpenGL 3.0 is supported and separate blending is supported.\n";
            bPX = 0;
            bPO = 36160;
            bPP = 36161;
            bPQ = 36064;
            bPR = 36096;
            bPS = 36053;
            bPT = 36054;
            bPU = 36055;
            bPV = 36059;
            bPW = 36060;
         } else if (var0.GL_ARB_framebuffer_object) {
            bQH = bQH + "ARB_framebuffer_object is supported and separate blending is supported.\n";
            bPX = 1;
            bPO = 36160;
            bPP = 36161;
            bPQ = 36064;
            bPR = 36096;
            bPS = 36053;
            bPU = 36055;
            bPT = 36054;
            bPV = 36059;
            bPW = 36060;
         } else if (var0.GL_EXT_framebuffer_object) {
            bQH = bQH + "EXT_framebuffer_object is supported.\n";
            bPX = 2;
            bPO = 36160;
            bPP = 36161;
            bPQ = 36064;
            bPR = 36096;
            bPS = 36053;
            bPU = 36055;
            bPT = 36054;
            bPV = 36059;
            bPW = 36060;
         }
      } else {
         bQH = bQH + "Not using framebuffer objects because ";
         bQH = bQH + "OpenGL 1.4 is " + (var0.OpenGL14 ? "" : "not ") + "supported, ";
         bQH = bQH + "EXT_blend_func_separate is " + (var0.GL_EXT_blend_func_separate ? "" : "not ") + "supported, ";
         bQH = bQH + "OpenGL 3.0 is " + (var0.OpenGL30 ? "" : "not ") + "supported, ";
         bQH = bQH + "ARB_framebuffer_object is " + (var0.GL_ARB_framebuffer_object ? "" : "not ") + "supported, and ";
         bQH = bQH + "EXT_framebuffer_object is " + (var0.GL_EXT_framebuffer_object ? "" : "not ") + "supported.\n";
      }

      bQF = var0.OpenGL21;
      bPZ = bQF || var0.GL_ARB_vertex_shader && var0.GL_ARB_fragment_shader && var0.GL_ARB_shader_objects;
      bQH = bQH + "Shaders are " + (bPZ ? "" : "not ") + "available because ";
      if (bPZ) {
         if (var0.OpenGL21) {
            bQH = bQH + "OpenGL 2.1 is supported.\n";
            bQa = false;
            bQb = 35714;
            bQc = 35713;
            bQd = 35633;
            bQe = 35632;
         } else {
            bQH = bQH + "ARB_shader_objects, ARB_vertex_shader, and ARB_fragment_shader are supported.\n";
            bQa = true;
            bQb = 35714;
            bQc = 35713;
            bQd = 35633;
            bQe = 35632;
         }
      } else {
         bQH = bQH + "OpenGL 2.1 is " + (var0.OpenGL21 ? "" : "not ") + "supported, ";
         bQH = bQH + "ARB_shader_objects is " + (var0.GL_ARB_shader_objects ? "" : "not ") + "supported, ";
         bQH = bQH + "ARB_vertex_shader is " + (var0.GL_ARB_vertex_shader ? "" : "not ") + "supported, and ";
         bQH = bQH + "ARB_fragment_shader is " + (var0.GL_ARB_fragment_shader ? "" : "not ") + "supported.\n";
      }

      bQG = bPY && bPZ;
      String var6 = GL11.glGetString(7936).toLowerCase();
      bPM = var6.contains("nvidia");
      bQL = !var0.OpenGL15 && var0.GL_ARB_vertex_buffer_object;
      bQJ = var0.OpenGL15 || bQL;
      bQH = bQH + "VBOs are " + (bQJ ? "" : "not ") + "available because ";
      if (bQJ) {
         if (bQL) {
            bQH = bQH + "ARB_vertex_buffer_object is supported.\n";
            bQN = 35044;
            bQM = 34962;
         } else {
            bQH = bQH + "OpenGL 1.5 is supported.\n";
            bQN = 35044;
            bQM = 34962;
         }
      }

      bPN = var6.contains("ati");
      if (bPN) {
         if (bQJ) {
            bQK = true;
         } else {
            c.cnm.aH(16.0F);
         }
      }

      try {
         Processor[] var7 = new SystemInfo().getHardware().getProcessors();
         bQI = String.format("%dx %s", var7.length, var7[0]).replaceAll("\\s+", " ");
      } catch (Throwable var5) {
      }
   }

   public static boolean Ld() {
      return bQG;
   }

   public static String Le() {
      return bQH;
   }

   public static int S(int var0, int var1) {
      return bQa ? ARBShaderObjects.glGetObjectParameteriARB(var0, var1) : GL20.glGetProgrami(var0, var1);
   }

   public static void T(int var0, int var1) {
      if (bQa) {
         ARBShaderObjects.glAttachObjectARB(var0, var1);
      } else {
         GL20.glAttachShader(var0, var1);
      }
   }

   public static void cV(int var0) {
      if (bQa) {
         ARBShaderObjects.glDeleteObjectARB(var0);
      } else {
         GL20.glDeleteShader(var0);
      }
   }

   public static int cW(int var0) {
      return bQa ? ARBShaderObjects.glCreateShaderObjectARB(var0) : GL20.glCreateShader(var0);
   }

   public static void a(int var0, ByteBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glShaderSourceARB(var0, var1);
      } else {
         GL20.glShaderSource(var0, var1);
      }
   }

   public static void cX(int var0) {
      if (bQa) {
         ARBShaderObjects.glCompileShaderARB(var0);
      } else {
         GL20.glCompileShader(var0);
      }
   }

   public static int U(int var0, int var1) {
      return bQa ? ARBShaderObjects.glGetObjectParameteriARB(var0, var1) : GL20.glGetShaderi(var0, var1);
   }

   public static String V(int var0, int var1) {
      return bQa ? ARBShaderObjects.glGetInfoLogARB(var0, var1) : GL20.glGetShaderInfoLog(var0, var1);
   }

   public static String W(int var0, int var1) {
      return bQa ? ARBShaderObjects.glGetInfoLogARB(var0, var1) : GL20.glGetProgramInfoLog(var0, var1);
   }

   public static void cY(int var0) {
      if (bQa) {
         ARBShaderObjects.glUseProgramObjectARB(var0);
      } else {
         GL20.glUseProgram(var0);
      }
   }

   public static int Lf() {
      return bQa ? ARBShaderObjects.glCreateProgramObjectARB() : GL20.glCreateProgram();
   }

   public static void cZ(int var0) {
      if (bQa) {
         ARBShaderObjects.glDeleteObjectARB(var0);
      } else {
         GL20.glDeleteProgram(var0);
      }
   }

   public static void da(int var0) {
      if (bQa) {
         ARBShaderObjects.glLinkProgramARB(var0);
      } else {
         GL20.glLinkProgram(var0);
      }
   }

   public static int a(int var0, CharSequence var1) {
      return bQa ? ARBShaderObjects.glGetUniformLocationARB(var0, var1) : GL20.glGetUniformLocation(var0, var1);
   }

   public static void a(int var0, IntBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform1ARB(var0, var1);
      } else {
         GL20.glUniform1(var0, var1);
      }
   }

   public static void X(int var0, int var1) {
      if (bQa) {
         ARBShaderObjects.glUniform1iARB(var0, var1);
      } else {
         GL20.glUniform1i(var0, var1);
      }
   }

   public static void b(int var0, FloatBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform1ARB(var0, var1);
      } else {
         GL20.glUniform1(var0, var1);
      }
   }

   public static void b(int var0, IntBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform2ARB(var0, var1);
      } else {
         GL20.glUniform2(var0, var1);
      }
   }

   public static void c(int var0, FloatBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform2ARB(var0, var1);
      } else {
         GL20.glUniform2(var0, var1);
      }
   }

   public static void c(int var0, IntBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform3ARB(var0, var1);
      } else {
         GL20.glUniform3(var0, var1);
      }
   }

   public static void d(int var0, FloatBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform3ARB(var0, var1);
      } else {
         GL20.glUniform3(var0, var1);
      }
   }

   public static void d(int var0, IntBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform4ARB(var0, var1);
      } else {
         GL20.glUniform4(var0, var1);
      }
   }

   public static void e(int var0, FloatBuffer var1) {
      if (bQa) {
         ARBShaderObjects.glUniform4ARB(var0, var1);
      } else {
         GL20.glUniform4(var0, var1);
      }
   }

   public static void a(int var0, boolean var1, FloatBuffer var2) {
      if (bQa) {
         ARBShaderObjects.glUniformMatrix2ARB(var0, var1, var2);
      } else {
         GL20.glUniformMatrix2(var0, var1, var2);
      }
   }

   public static void b(int var0, boolean var1, FloatBuffer var2) {
      if (bQa) {
         ARBShaderObjects.glUniformMatrix3ARB(var0, var1, var2);
      } else {
         GL20.glUniformMatrix3(var0, var1, var2);
      }
   }

   public static void c(int var0, boolean var1, FloatBuffer var2) {
      if (bQa) {
         ARBShaderObjects.glUniformMatrix4ARB(var0, var1, var2);
      } else {
         GL20.glUniformMatrix4(var0, var1, var2);
      }
   }

   public static int b(int var0, CharSequence var1) {
      return bQa ? ARBVertexShader.glGetAttribLocationARB(var0, var1) : GL20.glGetAttribLocation(var0, var1);
   }

   public static int Lg() {
      return bQL ? ARBVertexBufferObject.glGenBuffersARB() : GL15.glGenBuffers();
   }

   public static void Y(int var0, int var1) {
      if (bQL) {
         ARBVertexBufferObject.glBindBufferARB(var0, var1);
      } else {
         GL15.glBindBuffer(var0, var1);
      }
   }

   public static void a(int var0, ByteBuffer var1, int var2) {
      if (bQL) {
         ARBVertexBufferObject.glBufferDataARB(var0, var1, var2);
      } else {
         GL15.glBufferData(var0, var1, var2);
      }
   }

   public static void db(int var0) {
      if (bQL) {
         ARBVertexBufferObject.glDeleteBuffersARB(var0);
      } else {
         GL15.glDeleteBuffers(var0);
      }
   }

   public static boolean Lh() {
      return !a.Mq() && (!a.apS() || bQR) && bQJ && d.BL().aLB.ckf;
   }

   public static void Z(int var0, int var1) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glBindFramebuffer(var0, var1);
               break;
            case 1:
               ARBFramebufferObject.glBindFramebuffer(var0, var1);
               break;
            case 2:
               EXTFramebufferObject.glBindFramebufferEXT(var0, var1);
         }
      }
   }

   public static void aa(int var0, int var1) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glBindRenderbuffer(var0, var1);
               break;
            case 1:
               ARBFramebufferObject.glBindRenderbuffer(var0, var1);
               break;
            case 2:
               EXTFramebufferObject.glBindRenderbufferEXT(var0, var1);
         }
      }
   }

   public static void dc(int var0) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glDeleteRenderbuffers(var0);
               break;
            case 1:
               ARBFramebufferObject.glDeleteRenderbuffers(var0);
               break;
            case 2:
               EXTFramebufferObject.glDeleteRenderbuffersEXT(var0);
         }
      }
   }

   public static void dd(int var0) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glDeleteFramebuffers(var0);
               break;
            case 1:
               ARBFramebufferObject.glDeleteFramebuffers(var0);
               break;
            case 2:
               EXTFramebufferObject.glDeleteFramebuffersEXT(var0);
         }
      }
   }

   public static int Li() {
      if (!bPY) {
         return -1;
      } else {
         switch (bPX) {
            case 0:
               return GL30.glGenFramebuffers();
            case 1:
               return ARBFramebufferObject.glGenFramebuffers();
            case 2:
               return EXTFramebufferObject.glGenFramebuffersEXT();
            default:
               return -1;
         }
      }
   }

   public static int Lj() {
      if (!bPY) {
         return -1;
      } else {
         switch (bPX) {
            case 0:
               return GL30.glGenRenderbuffers();
            case 1:
               return ARBFramebufferObject.glGenRenderbuffers();
            case 2:
               return EXTFramebufferObject.glGenRenderbuffersEXT();
            default:
               return -1;
         }
      }
   }

   public static void n(int var0, int var1, int var2, int var3) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glRenderbufferStorage(var0, var1, var2, var3);
               break;
            case 1:
               ARBFramebufferObject.glRenderbufferStorage(var0, var1, var2, var3);
               break;
            case 2:
               EXTFramebufferObject.glRenderbufferStorageEXT(var0, var1, var2, var3);
         }
      }
   }

   public static void o(int var0, int var1, int var2, int var3) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glFramebufferRenderbuffer(var0, var1, var2, var3);
               break;
            case 1:
               ARBFramebufferObject.glFramebufferRenderbuffer(var0, var1, var2, var3);
               break;
            case 2:
               EXTFramebufferObject.glFramebufferRenderbufferEXT(var0, var1, var2, var3);
         }
      }
   }

   public static int de(int var0) {
      if (!bPY) {
         return -1;
      } else {
         switch (bPX) {
            case 0:
               return GL30.glCheckFramebufferStatus(var0);
            case 1:
               return ARBFramebufferObject.glCheckFramebufferStatus(var0);
            case 2:
               return EXTFramebufferObject.glCheckFramebufferStatusEXT(var0);
            default:
               return -1;
         }
      }
   }

   public static void a(int var0, int var1, int var2, int var3, int var4) {
      if (bPY) {
         switch (bPX) {
            case 0:
               GL30.glFramebufferTexture2D(var0, var1, var2, var3, var4);
               break;
            case 1:
               ARBFramebufferObject.glFramebufferTexture2D(var0, var1, var2, var3, var4);
               break;
            case 2:
               EXTFramebufferObject.glFramebufferTexture2DEXT(var0, var1, var2, var3, var4);
         }
      }
   }

   public static void cN(int var0) {
      if (bQf) {
         ARBMultitexture.glActiveTextureARB(var0);
      } else {
         GL13.glActiveTexture(var0);
      }
   }

   public static void df(int var0) {
      if (bQf) {
         ARBMultitexture.glClientActiveTextureARB(var0);
      } else {
         GL13.glClientActiveTexture(var0);
      }
   }

   public static void a(int var0, float var1, float var2) {
      if (bQf) {
         ARBMultitexture.glMultiTexCoord2fARB(var0, var1, var2);
      } else {
         GL13.glMultiTexCoord2f(var0, var1, var2);
      }

      if (var0 == bQh) {
         bQO = var1;
         bQP = var2;
      }
   }

   public static void p(int var0, int var1, int var2, int var3) {
      if (bQD) {
         if (bQE) {
            EXTBlendFuncSeparate.glBlendFuncSeparateEXT(var0, var1, var2, var3);
         } else {
            GL14.glBlendFuncSeparate(var0, var1, var2, var3);
         }
      } else {
         GL11.glBlendFunc(var0, var1);
      }
   }

   public static boolean Lk() {
      return !a.aoU() && bPY && d.BL().aLB.cjS;
   }

   public static void a(int var0, long var1, int var3) {
      if (bQL) {
         ARBVertexBufferObject.glBufferDataARB(var0, var1, var3);
      } else {
         GL15.glBufferData(var0, var1, var3);
      }
   }

   public static void a(int var0, long var1, ByteBuffer var3) {
      if (bQL) {
         ARBVertexBufferObject.glBufferSubDataARB(var0, var1, var3);
      } else {
         GL15.glBufferSubData(var0, var1, var3);
      }
   }

   public static void a(int var0, int var1, long var2, long var4, long var6) {
      if (bQQ) {
         GL31.glCopyBufferSubData(var0, var1, var2, var4, var6);
      } else {
         ARBCopyBuffer.glCopyBufferSubData(var0, var1, var2, var4, var6);
      }
   }

   public static String Ll() {
      return bQI == null ? "<unknown>" : bQI;
   }
}
