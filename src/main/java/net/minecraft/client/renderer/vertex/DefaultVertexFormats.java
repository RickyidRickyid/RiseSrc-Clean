package net.minecraft.client.renderer.vertex;

import java.lang.reflect.Field;
import net.minecraft.src.a;
import net.optifine.reflect.h;
import net.optifine.reflect.j;
import net.optifine.shaders.aa;

public class DefaultVertexFormats {
   public static VertexFormat ceT = new VertexFormat();
   public static VertexFormat ceU = new VertexFormat();
   private static final VertexFormat ceV = ceT;
   private static final VertexFormat ceW = ceU;
   public static h ceX = new h("net.minecraftforge.client.model.Attributes");
   public static j ceY = new j(ceX, "DEFAULT_BAKED_FORMAT");
   private static final VertexFormat ceZ = aa.c((VertexFormat)a(ceY));
   public static final VertexFormat cfa = new VertexFormat();
   public static final VertexFormat cfb = new VertexFormat();
   public static final VertexFormat cfc = new VertexFormat();
   public static final VertexFormat cfd = new VertexFormat();
   public static final VertexFormat cfe = new VertexFormat();
   public static final VertexFormat cff = new VertexFormat();
   public static final VertexFormat cfg = new VertexFormat();
   public static final VertexFormat cfh = new VertexFormat();
   public static final VertexFormat cfi = new VertexFormat();
   public static final VertexFormat cfj = new VertexFormat();
   public static final VertexFormatElement cfk = new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfS, 3);
   public static final VertexFormatElement cfl = new VertexFormatElement(0, VertexFormatElement$EnumType.cfI, VertexFormatElement$EnumUsage.cfU, 4);
   public static final VertexFormatElement cfm = new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfV, 2);
   public static final VertexFormatElement cfn = new VertexFormatElement(1, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfV, 2);
   public static final VertexFormatElement cfo = new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfT, 3);
   public static final VertexFormatElement cfp = new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfY, 1);

   public static void Pt() {
      if (a.aps()) {
         ceT = aa.aFG();
         ceU = aa.aFH();
         if (ceY.aEm()) {
            aa.b((VertexFormat)ceY.xq());
         }
      } else {
         ceT = ceV;
         ceU = ceW;
         if (ceY.aEm()) {
            aa.a(ceZ, (VertexFormat)ceY.xq());
         }
      }
   }

   public static Object a(j var0) {
      try {
         Field var1 = var0.aEq();
         return var1 == null ? null : var1.get(null);
      } catch (Throwable var3) {
         var3.printStackTrace();
         return null;
      }
   }

   static {
      ceT.a(cfk);
      ceT.a(cfl);
      ceT.a(cfm);
      ceT.a(cfn);
      ceU.a(cfk);
      ceU.a(cfl);
      ceU.a(cfm);
      ceU.a(cfo);
      ceU.a(cfp);
      cfa.a(cfk);
      cfa.a(cfm);
      cfa.a(cfo);
      cfa.a(cfp);
      cfb.a(cfk);
      cfb.a(cfm);
      cfb.a(cfl);
      cfb.a(cfn);
      cfc.a(cfk);
      cfd.a(cfk);
      cfd.a(cfl);
      cfe.a(cfk);
      cfe.a(cfm);
      cff.a(cfk);
      cff.a(cfo);
      cff.a(cfp);
      cfg.a(cfk);
      cfg.a(cfm);
      cfg.a(cfl);
      cfh.a(cfk);
      cfh.a(cfm);
      cfh.a(cfo);
      cfh.a(cfp);
      cfi.a(cfk);
      cfi.a(cfm);
      cfi.a(cfn);
      cfi.a(cfl);
      cfj.a(cfk);
      cfj.a(cfm);
      cfj.a(cfl);
      cfj.a(cfo);
      cfj.a(cfp);
   }
}
