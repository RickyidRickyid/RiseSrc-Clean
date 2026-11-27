package net.minecraft.client.renderer;

import net.minecraft.util.ao;

public enum EnumFaceDirection {
   bNE(
      new EnumFaceDirection$VertexInformation[]{
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNN)
      }
   ),
   bNF(
      new EnumFaceDirection$VertexInformation[]{
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNQ)
      }
   ),
   bNG(
      new EnumFaceDirection$VertexInformation[]{
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNQ)
      }
   ),
   bNH(
      new EnumFaceDirection$VertexInformation[]{
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNN)
      }
   ),
   bNI(
      new EnumFaceDirection$VertexInformation[]{
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNS, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNN)
      }
   ),
   bNJ(
      new EnumFaceDirection$VertexInformation[]{
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNN),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNR, EnumFaceDirection$Constants.bNQ),
         new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.bNP, EnumFaceDirection$Constants.bNO, EnumFaceDirection$Constants.bNQ)
      }
   );

   private static final EnumFaceDirection[] bNK = new EnumFaceDirection[6];
   private final EnumFaceDirection$VertexInformation[] bNL;

   public static EnumFaceDirection h(ao var0) {
      return bNK[var0.PK()];
   }

   private EnumFaceDirection(EnumFaceDirection$VertexInformation[] var3) {
      this.bNL = var3;
   }

   public EnumFaceDirection$VertexInformation cB(int var1) {
      return this.bNL[var1];
   }

   static {
      bNK[EnumFaceDirection$Constants.bNR] = bNE;
      bNK[EnumFaceDirection$Constants.bNO] = bNF;
      bNK[EnumFaceDirection$Constants.bNQ] = bNG;
      bNK[EnumFaceDirection$Constants.bNN] = bNH;
      bNK[EnumFaceDirection$Constants.bNS] = bNI;
      bNK[EnumFaceDirection$Constants.bNP] = bNJ;
   }
}
