package net.optifine.shaders.config;

public enum a {
   eIU("of.options.shaders.ANTIALIASING", "antialiasingLevel", "0"),
   eIV("of.options.shaders.NORMAL_MAP", "normalMapEnabled", "true"),
   eIW("of.options.shaders.SPECULAR_MAP", "specularMapEnabled", "true"),
   eIX("of.options.shaders.RENDER_RES_MUL", "renderResMul", "1.0"),
   eIY("of.options.shaders.SHADOW_RES_MUL", "shadowResMul", "1.0"),
   eIZ("of.options.shaders.HAND_DEPTH_MUL", "handDepthMul", "0.125"),
   eJa("of.options.shaders.CLOUD_SHADOW", "cloudShadow", "true"),
   eJb("of.options.shaders.OLD_HAND_LIGHT", "oldHandLight", "default"),
   eJc("of.options.shaders.OLD_LIGHTING", "oldLighting", "default"),
   eJd("of.options.shaders.SHADER_PACK", "shaderPack", ""),
   eJe("of.options.shaders.TWEAK_BLOCK_DAMAGE", "tweakBlockDamage", "false"),
   eJf("of.options.shaders.SHADOW_CLIP_FRUSTRUM", "shadowClipFrustrum", "true"),
   eJg("of.options.shaders.TEX_MIN_FIL_B", "TexMinFilB", "0"),
   eJh("of.options.shaders.TEX_MIN_FIL_N", "TexMinFilN", "0"),
   eJi("of.options.shaders.TEX_MIN_FIL_S", "TexMinFilS", "0"),
   eJj("of.options.shaders.TEX_MAG_FIL_B", "TexMagFilB", "0"),
   eJk("of.options.shaders.TEX_MAG_FIL_N", "TexMagFilN", "0"),
   eJl("of.options.shaders.TEX_MAG_FIL_S", "TexMagFilS", "0");

   private String cMc = null;
   private String eJm = null;
   private String eJn = null;

   private a(String var3, String var4, String var5) {
      this.cMc = var3;
      this.eJm = var4;
      this.eJn = var5;
   }

   public String acR() {
      return this.cMc;
   }

   public String aIa() {
      return this.eJm;
   }

   public String aIb() {
      return this.eJn;
   }
}
