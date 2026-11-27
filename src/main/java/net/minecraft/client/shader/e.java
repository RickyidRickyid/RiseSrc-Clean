package net.minecraft.client.shader;

import net.minecraft.client.renderer.OpenGlHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class e {
   private static final Logger cqc = LogManager.getLogger();
   private static e cqd;

   public static void Si() {
      cqd = new e();
   }

   public static e Sj() {
      return cqd;
   }

   public void a(h var1) {
      var1.Sv().a(var1);
      var1.Su().a(var1);
      OpenGlHelper.cZ(var1.Sw());
   }

   public int Sk() {
      int var1 = OpenGlHelper.Lf();
      if (var1 <= 0) {
         throw new net.minecraft.client.util.b("Could not create shader program (returned program ID " + var1 + ")");
      } else {
         return var1;
      }
   }

   public void b(h var1) {
      var1.Sv().c(var1);
      var1.Su().c(var1);
      OpenGlHelper.da(var1.Sw());
      int var2 = OpenGlHelper.S(var1.Sw(), OpenGlHelper.bQb);
      if (var2 == 0) {
         cqc.warn("Error encountered when linking program containing VS " + var1.Su().Sl() + " and FS " + var1.Sv().Sl() + ". Log output:");
         cqc.warn(OpenGlHelper.W(var1.Sw(), 32768));
      }
   }
}
