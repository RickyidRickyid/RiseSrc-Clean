package net.minecraft.client.renderer.vertex;

public enum VertexFormatElement$EnumUsage {
   cfS("Position"),
   cfT("Normal"),
   cfU("Vertex Color"),
   cfV("UV"),
   cfW("Bone Matrix"),
   cfX("Blend Weight"),
   cfY("Padding");

   private final String cfZ;

   private VertexFormatElement$EnumUsage(String var3) {
      this.cfZ = var3;
   }

   public String getDisplayName() {
      return this.cfZ;
   }
}
