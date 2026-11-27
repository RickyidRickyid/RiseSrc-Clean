package net.optifine.shaders;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumType;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;

public class aa {
   public static final int ezz = 14;
   public static final int ezA = 8;
   public static final int ezB = 10;
   public static final int ezC = 12;
   public static final VertexFormat ezD = aFI();

   public static VertexFormat aFG() {
      VertexFormat var0 = new VertexFormat();
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfS, 3));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfI, VertexFormatElement$EnumUsage.cfU, 4));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfV, 2));
      var0.a(new VertexFormatElement(1, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfV, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfT, 3));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfY, 1));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfY, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      return var0;
   }

   public static VertexFormat aFH() {
      VertexFormat var0 = new VertexFormat();
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfS, 3));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfI, VertexFormatElement$EnumUsage.cfU, 4));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfV, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfT, 3));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfY, 1));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfY, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      return var0;
   }

   public static VertexFormat aFI() {
      VertexFormat var0 = new VertexFormat();
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfS, 3));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfI, VertexFormatElement$EnumUsage.cfY, 4));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfV, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfT, 3));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfY, 1));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfY, 2));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      return var0;
   }

   public static void b(VertexFormat var0) {
      if (var0 != null) {
         var0.clear();
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfS, 3));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfI, VertexFormatElement$EnumUsage.cfU, 4));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfV, 2));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 2));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfT, 3));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfJ, VertexFormatElement$EnumUsage.cfY, 1));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfY, 2));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
         var0.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfL, VertexFormatElement$EnumUsage.cfY, 4));
      }
   }

   public static VertexFormat c(VertexFormat var0) {
      if (var0 == null) {
         return null;
      } else {
         VertexFormat var1 = new VertexFormat();
         a(var0, var1);
         return var1;
      }
   }

   public static void a(VertexFormat var0, VertexFormat var1) {
      if (var0 != null && var1 != null) {
         var1.clear();

         for (int var2 = 0; var2 < var0.PG(); var2++) {
            var1.a(var0.dS(var2));
         }
      }
   }
}
