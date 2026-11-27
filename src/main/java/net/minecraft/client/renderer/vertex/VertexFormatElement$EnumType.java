package net.minecraft.client.renderer.vertex;

public enum VertexFormatElement$EnumType {
   cfH(4, "Float", 5126),
   cfI(1, "Unsigned Byte", 5121),
   cfJ(1, "Byte", 5120),
   cfK(2, "Unsigned Short", 5123),
   cfL(2, "Short", 5122),
   cfM(4, "Unsigned Int", 5125),
   cfN(4, "Int", 5124);

   private final int cfO;
   private final String cfP;
   private final int cfQ;

   private VertexFormatElement$EnumType(int var3, String var4, int var5) {
      this.cfO = var3;
      this.cfP = var4;
      this.cfQ = var5;
   }

   public int getSize() {
      return this.cfO;
   }

   public String getDisplayName() {
      return this.cfP;
   }

   public int PN() {
      return this.cfQ;
   }
}
