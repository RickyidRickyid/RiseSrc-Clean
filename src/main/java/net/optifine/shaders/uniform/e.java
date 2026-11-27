package net.optifine.shaders.uniform;

import net.optifine.shaders.ah;

public enum e {
   eMz("biome"),
   eMA("temperature"),
   eMB("rainfall"),
   eMC(ah.eDx),
   eMD(ah.eDy),
   eME(ah.eDz),
   eMF(ah.eDA),
   eMG(ah.eDF),
   eMH(ah.eDG),
   eMI(ah.eDH),
   eMJ(ah.eDI),
   eMK(ah.eDJ),
   eML(ah.eDK),
   eMM(ah.eDL),
   eMN(ah.eDM),
   eMO(ah.eDN),
   eMP(ah.eDO),
   eMQ(ah.eDP),
   eMR(ah.eDQ),
   eMS(ah.eDR),
   eMT(ah.eDS),
   eMU(ah.eEj),
   eMV(ah.eEk),
   eMW(ah.eEl, new String[]{"x", "y"}),
   eMX(ah.eEn, new String[]{"x", "y"}),
   eMY(ah.eEo),
   eMZ(ah.eEp),
   eNa(ah.eEq),
   eNb(ah.eEr),
   eNc(ah.eEs),
   eNd(ah.eEt),
   eNe(ah.eEu),
   eNf(ah.eEv, new String[]{"x", "y"}),
   eNg(ah.eDY, new String[]{"x", "y", "z"}),
   eNh(ah.eDX, new String[]{"x", "y", "z"}),
   eNi(ah.eDT, new String[]{"x", "y", "z"}),
   eNj(ah.eDU, new String[]{"x", "y", "z"}),
   eNk(ah.eDV, new String[]{"x", "y", "z"}),
   eNl(ah.eDW, new String[]{"x", "y", "z"}),
   eNm(ah.eDE, new String[]{"r", "g", "b"}),
   eNn(ah.eEc, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNo(ah.eEd, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNp(ah.eEb, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNq(ah.eDZ, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNr(ah.eEa, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNs(ah.eEe, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNt(ah.eEf, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNu(ah.eEg, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNv(ah.eEh, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"}),
   eNw(ah.eEi, new String[]{"0", "1", "2", "3"}, new String[]{"0", "1", "2", "3"});

   private final String eNx;
   private n eNy;
   private String[] eNz;
   private String[] eNA;

   private e(String var3) {
      this.eNx = var3;
   }

   private e(n var3) {
      this.eNx = var3.getName();
      this.eNy = var3;
      if (!a(var3, g.class, h.class)) {
         throw new IllegalArgumentException("Invalid uniform type for enum: " + this + ", uniform: " + var3.getClass().getName());
      }
   }

   private e(n var3, String[] var4) {
      this.eNx = var3.getName();
      this.eNy = var3;
      this.eNz = var4;
      if (!a(var3, j.class, i.class, k.class, l.class)) {
         throw new IllegalArgumentException("Invalid uniform type for enum: " + this + ", uniform: " + var3.getClass().getName());
      }
   }

   private e(n var3, String[] var4, String[] var5) {
      this.eNx = var3.getName();
      this.eNy = var3;
      this.eNz = var4;
      this.eNA = var5;
      if (!a(var3, o.class)) {
         throw new IllegalArgumentException("Invalid uniform type for enum: " + this + ", uniform: " + var3.getClass().getName());
      }
   }

   public String getName() {
      return this.eNx;
   }

   public n aJt() {
      return this.eNy;
   }

   public String[] aJu() {
      return this.eNz;
   }

   public String[] aJv() {
      return this.eNA;
   }

   public float bT(int var1, int var2) {
      if (this.eNz == null || var1 >= 0 && var1 <= this.eNz.length) {
         if (this.eNA == null || var2 >= 0 && var2 <= this.eNA.length) {
            switch (this) {
               case eMz:
                  net.minecraft.util.b var3 = ah.aHD();
                  net.minecraft.world.biome.j var4 = ah.aHC().aF(var3);
                  return (float)var4.dKE;
               case eMA:
                  net.minecraft.util.b var5 = ah.aHD();
                  net.minecraft.world.biome.j var6 = ah.aHC().aF(var5);
                  return var6 != null ? var6.bi(var5) : 0.0F;
               case eMB:
                  net.minecraft.util.b var7 = ah.aHD();
                  net.minecraft.world.biome.j var8 = ah.aHC().aF(var7);
                  return var8 != null ? var8.axN() : 0.0F;
               default:
                  if (this.eNy instanceof g) {
                     return ((g)this.eNy).getValue();
                  } else if (this.eNy instanceof h) {
                     return (float)((h)this.eNy).aIf();
                  } else if (this.eNy instanceof j) {
                     return (float)((j)this.eNy).aJy()[var1];
                  } else if (this.eNy instanceof i) {
                     return ((i)this.eNy).aJx()[var1];
                  } else if (this.eNy instanceof k) {
                     return ((k)this.eNy).aJx()[var1];
                  } else if (this.eNy instanceof l) {
                     return ((l)this.eNy).aJx()[var1];
                  } else if (this.eNy instanceof o) {
                     return ((o)this.eNy).bV(var1, var2);
                  } else {
                     throw new IllegalArgumentException("Unknown uniform type: " + this);
                  }
            }
         } else {
            net.minecraft.src.a.warn("Invalid index2, parameter: " + this + ", index: " + var2);
            return 0.0F;
         }
      } else {
         net.minecraft.src.a.warn("Invalid index1, parameter: " + this + ", index: " + var1);
         return 0.0F;
      }
   }

   private static boolean a(Object var0, Class... var1) {
      if (var0 == null) {
         return false;
      } else {
         Class var2 = var0.getClass();

         for (int var3 = 0; var3 < var1.length; var3++) {
            Class var4 = var1[var3];
            if (var4.isAssignableFrom(var2)) {
               return true;
            }
         }

         return false;
      }
   }
}
