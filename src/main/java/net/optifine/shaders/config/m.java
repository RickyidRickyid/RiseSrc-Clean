package net.optifine.shaders.config;

import net.minecraft.util.cy;
import net.minecraft.util.cz;
import net.optifine.shaders.ah;

public class m {
   private static final String eKi = "MC_";
   public static final String eKj = "MC_VERSION";
   public static final String eKk = "MC_GL_VERSION";
   public static final String eKl = "MC_GLSL_VERSION";
   public static final String eKm = "MC_OS_WINDOWS";
   public static final String eKn = "MC_OS_MAC";
   public static final String eKo = "MC_OS_LINUX";
   public static final String eKp = "MC_OS_OTHER";
   public static final String eKq = "MC_GL_VENDOR_ATI";
   public static final String eKr = "MC_GL_VENDOR_INTEL";
   public static final String eKs = "MC_GL_VENDOR_NVIDIA";
   public static final String eKt = "MC_GL_VENDOR_XORG";
   public static final String eKu = "MC_GL_VENDOR_OTHER";
   public static final String eKv = "MC_GL_RENDERER_RADEON";
   public static final String eKw = "MC_GL_RENDERER_GEFORCE";
   public static final String eKx = "MC_GL_RENDERER_QUADRO";
   public static final String eKy = "MC_GL_RENDERER_INTEL";
   public static final String eKz = "MC_GL_RENDERER_GALLIUM";
   public static final String eKA = "MC_GL_RENDERER_MESA";
   public static final String eKB = "MC_GL_RENDERER_OTHER";
   public static final String eKC = "MC_FXAA_LEVEL";
   public static final String eKD = "MC_NORMAL_MAP";
   public static final String eKE = "MC_SPECULAR_MAP";
   public static final String eKF = "MC_RENDER_QUALITY";
   public static final String eKG = "MC_SHADOW_QUALITY";
   public static final String eKH = "MC_HAND_DEPTH";
   public static final String eKI = "MC_OLD_HAND_LIGHT";
   public static final String eKJ = "MC_OLD_LIGHTING";
   private static l[] eKK;

   public static String aII() {
      cz var0 = cy.auB();
      switch (var0) {
         case dDS:
            return "MC_OS_WINDOWS";
         case dDT:
            return "MC_OS_MAC";
         case dDQ:
            return "MC_OS_LINUX";
         default:
            return "MC_OS_OTHER";
      }
   }

   public static String aIJ() {
      String var0 = net.minecraft.src.a.drk;
      if (var0 == null) {
         return "MC_GL_VENDOR_OTHER";
      } else {
         var0 = var0.toLowerCase();
         return var0.startsWith("ati")
            ? "MC_GL_VENDOR_ATI"
            : (
               var0.startsWith("intel")
                  ? "MC_GL_VENDOR_INTEL"
                  : (var0.startsWith("nvidia") ? "MC_GL_VENDOR_NVIDIA" : (var0.startsWith("x.org") ? "MC_GL_VENDOR_XORG" : "MC_GL_VENDOR_OTHER"))
            );
      }
   }

   public static String aIK() {
      String var0 = net.minecraft.src.a.drj;
      if (var0 == null) {
         return "MC_GL_RENDERER_OTHER";
      } else {
         var0 = var0.toLowerCase();
         return var0.startsWith("amd")
            ? "MC_GL_RENDERER_RADEON"
            : (
               var0.startsWith("ati")
                  ? "MC_GL_RENDERER_RADEON"
                  : (
                     var0.startsWith("radeon")
                        ? "MC_GL_RENDERER_RADEON"
                        : (
                           var0.startsWith("gallium")
                              ? "MC_GL_RENDERER_GALLIUM"
                              : (
                                 var0.startsWith("intel")
                                    ? "MC_GL_RENDERER_INTEL"
                                    : (
                                       var0.startsWith("geforce")
                                          ? "MC_GL_RENDERER_GEFORCE"
                                          : (
                                             var0.startsWith("nvidia")
                                                ? "MC_GL_RENDERER_GEFORCE"
                                                : (
                                                   var0.startsWith("quadro")
                                                      ? "MC_GL_RENDERER_QUADRO"
                                                      : (
                                                         var0.startsWith("nvs")
                                                            ? "MC_GL_RENDERER_QUADRO"
                                                            : (var0.startsWith("mesa") ? "MC_GL_RENDERER_MESA" : "MC_GL_RENDERER_OTHER")
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
      }
   }

   public static String aIL() {
      return "MC_";
   }

   public static l[] aIM() {
      if (eKK == null) {
         String[] var0 = net.minecraft.src.a.anK();
         l[] var1 = new l[var0.length];

         for (int var2 = 0; var2 < var0.length; var2++) {
            var1[var2] = new l("MC_" + var0[var2], "");
         }

         eKK = var1;
      }

      return eKK;
   }

   public static String aIN() {
      StringBuilder var0 = new StringBuilder();
      a(var0, "MC_VERSION", net.minecraft.src.a.anF());
      a(var0, "MC_GL_VERSION " + net.minecraft.src.a.anI().aCI());
      a(var0, "MC_GLSL_VERSION " + net.minecraft.src.a.anJ().aCI());
      a(var0, aII());
      a(var0, aIJ());
      a(var0, aIK());
      return var0.toString();
   }

   public static String aIO() {
      StringBuilder var0 = new StringBuilder();
      if (ah.eGy > 0) {
         a(var0, "MC_FXAA_LEVEL", ah.eGy);
      }

      if (ah.eGu) {
         a(var0, "MC_NORMAL_MAP");
      }

      if (ah.eGv) {
         a(var0, "MC_SPECULAR_MAP");
      }

      a(var0, "MC_RENDER_QUALITY", ah.eGl);
      a(var0, "MC_SHADOW_QUALITY", ah.eGm);
      a(var0, "MC_HAND_DEPTH", ah.eGk);
      if (ah.aFV()) {
         a(var0, "MC_OLD_HAND_LIGHT");
      }

      if (ah.aFW()) {
         a(var0, "MC_OLD_LIGHTING");
      }

      return var0.toString();
   }

   private static void a(StringBuilder var0, String var1, int var2) {
      var0.append("#define ");
      var0.append(var1);
      var0.append(" ");
      var0.append(var2);
      var0.append("\n");
   }

   private static void a(StringBuilder var0, String var1, float var2) {
      var0.append("#define ");
      var0.append(var1);
      var0.append(" ");
      var0.append(var2);
      var0.append("\n");
   }

   private static void a(StringBuilder var0, String var1) {
      var0.append("#define ");
      var0.append(var1);
      var0.append("\n");
   }
}
