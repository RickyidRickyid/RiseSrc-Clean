package net.minecraft.client.renderer;

import net.minecraft.util.ao;

enum BlockModelRenderer$VertexTranslations {
   bLF(0, 1, 2, 3),
   bLG(2, 3, 0, 1),
   bLH(3, 0, 1, 2),
   bLI(0, 1, 2, 3),
   bLJ(3, 0, 1, 2),
   bLK(1, 2, 3, 0);

   final int bLL;
   final int bLM;
   final int bLN;
   final int bLO;
   private static final BlockModelRenderer$VertexTranslations[] bLP = new BlockModelRenderer$VertexTranslations[6];

   private BlockModelRenderer$VertexTranslations(int var3, int var4, int var5, int var6) {
      this.bLL = var3;
      this.bLM = var4;
      this.bLN = var5;
      this.bLO = var6;
   }

   public static BlockModelRenderer$VertexTranslations g(ao var0) {
      return bLP[var0.PK()];
   }

   static {
      bLP[ao.dzG.PK()] = bLF;
      bLP[ao.dzH.PK()] = bLG;
      bLP[ao.dzI.PK()] = bLH;
      bLP[ao.dzJ.PK()] = bLI;
      bLP[ao.dzK.PK()] = bLJ;
      bLP[ao.dzL.PK()] = bLK;
   }
}
