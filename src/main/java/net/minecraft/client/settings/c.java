package net.minecraft.client.settings;

import net.minecraft.util.bt;

public enum c {
   cnh("options.invertMouse", false, true),
   cni("options.sensitivity", true, false),
   cnj("options.fov", true, false, 30.0F, 110.0F, 1.0F),
   cnk("options.gamma", true, false),
   cnl("options.saturation", true, false),
   cnm("options.renderDistance", true, false, 2.0F, 16.0F, 1.0F),
   cnn("options.viewBobbing", false, true),
   cno("options.anaglyph", false, true),
   cnp("options.framerateLimit", true, false, 0.0F, 260.0F, 5.0F),
   cnq("options.fboEnable", false, true),
   cnr("options.renderClouds", false, false),
   cns("options.graphics", false, false),
   cnt("options.ao", false, false),
   cnu("options.guiScale", false, false),
   cnv("options.particles", false, false),
   cnw("options.chat.visibility", false, false),
   cnx("options.chat.color", false, true),
   cny("options.chat.links", false, true),
   cnz("options.chat.opacity", true, false),
   cnA("options.chat.links.prompt", false, true),
   cnB("options.snooper", false, true),
   cnC("options.fullscreen", false, true),
   cnD("options.vsync", false, true),
   cnE("options.vbo", false, true),
   cnF("options.touchscreen", false, true),
   cnG("options.chat.scale", true, false),
   cnH("options.chat.width", true, false),
   cnI("options.chat.height.focused", true, false),
   cnJ("options.chat.height.unfocused", true, false),
   cnK("options.mipmapLevels", true, false, 0.0F, 4.0F, 1.0F),
   cnL("options.forceUnicodeFont", false, true),
   cnM("options.blockAlternatives", false, true),
   cnN("options.reducedDebugInfo", false, true),
   cnO("options.entityShadows", false, true),
   cnP("options.realmsNotifications", false, true),
   cnQ("of.options.FOG_FANCY", false, false),
   cnR("of.options.FOG_START", false, false),
   cnS("of.options.MIPMAP_TYPE", true, false, 0.0F, 3.0F, 1.0F),
   cnT("of.options.SMOOTH_FPS", false, false),
   cnU("of.options.CLOUDS", false, false),
   cnV("of.options.CLOUD_HEIGHT", true, false),
   cnW("of.options.TREES", false, false),
   cnX("of.options.RAIN", false, false),
   cnY("of.options.ANIMATED_WATER", false, false),
   cnZ("of.options.ANIMATED_LAVA", false, false),
   coa("of.options.ANIMATED_FIRE", false, false),
   cob("of.options.ANIMATED_PORTAL", false, false),
   coc("of.options.AO_LEVEL", true, false),
   cod("of.options.LAGOMETER", false, false),
   coe("of.options.SHOW_FPS", false, false),
   cof("of.options.AUTOSAVE_TICKS", false, false),
   cog("of.options.BETTER_GRASS", false, false),
   coh("of.options.ANIMATED_REDSTONE", false, false),
   coi("of.options.ANIMATED_EXPLOSION", false, false),
   coj("of.options.ANIMATED_FLAME", false, false),
   cok("of.options.ANIMATED_SMOKE", false, false),
   col("of.options.WEATHER", false, false),
   com("of.options.SKY", false, false),
   conn("of.options.STARS", false, false),
   coo("of.options.SUN_MOON", false, false),
   cop("of.options.VIGNETTE", false, false),
   coq("of.options.CHUNK_UPDATES", false, false),
   cor("of.options.CHUNK_UPDATES_DYNAMIC", false, false),
   cos("of.options.TIME", false, false),
   cot("of.options.CLEAR_WATER", false, false),
   cou("of.options.SMOOTH_WORLD", false, false),
   cov("of.options.VOID_PARTICLES", false, false),
   cow("of.options.WATER_PARTICLES", false, false),
   cox("of.options.RAIN_SPLASH", false, false),
   coy("of.options.PORTAL_PARTICLES", false, false),
   coz("of.options.POTION_PARTICLES", false, false),
   coA("of.options.FIREWORK_PARTICLES", false, false),
   coB("of.options.PROFILER", false, false),
   coC("of.options.DRIPPING_WATER_LAVA", false, false),
   coD("of.options.BETTER_SNOW", false, false),
   coE("of.options.FULLSCREEN_MODE", true, false, 0.0F, (float)net.minecraft.src.a.apa().length, 1.0F),
   coF("of.options.ANIMATED_TERRAIN", false, false),
   coG("of.options.SWAMP_COLORS", false, false),
   coH("of.options.RANDOM_ENTITIES", false, false),
   coI("of.options.SMOOTH_BIOMES", false, false),
   coJ("of.options.CUSTOM_FONTS", false, false),
   coK("of.options.CUSTOM_COLORS", false, false),
   coL("of.options.SHOW_CAPES", false, false),
   coM("of.options.CONNECTED_TEXTURES", false, false),
   coNN("of.options.CUSTOM_ITEMS", false, false),
   coO("of.options.AA_LEVEL", true, false, 0.0F, 16.0F, 1.0F),
   coP("of.options.AF_LEVEL", true, false, 1.0F, 16.0F, 1.0F),
   coQ("of.options.ANIMATED_TEXTURES", false, false),
   coR("of.options.NATURAL_TEXTURES", false, false),
   coS("of.options.EMISSIVE_TEXTURES", false, false),
   coT("of.options.HELD_ITEM_TOOLTIPS", false, false),
   coU("of.options.DROPPED_ITEMS", false, false),
   coV("of.options.LAZY_CHUNK_LOADING", false, false),
   coW("of.options.CUSTOM_SKY", false, false),
   coX("of.options.FAST_MATH", false, false),
   coY("of.options.FAST_RENDER", false, false),
   coZ("of.options.TRANSLUCENT_BLOCKS", false, false),
   cpa("of.options.DYNAMIC_FOV", false, false),
   cpb("of.options.DYNAMIC_LIGHTS", false, false),
   cpc("of.options.ALTERNATE_BLOCKS", false, false),
   cpd("of.options.CUSTOM_ENTITY_MODELS", false, false),
   cpe("of.options.ADVANCED_TOOLTIPS", false, false),
   cpf("of.options.SCREENSHOT_SIZE", false, false),
   cpg("of.options.CUSTOM_GUIS", false, false),
   cph("of.options.RENDER_REGIONS", false, false),
   cpi("of.options.SHOW_GL_ERRORS", false, false),
   cpj("of.options.SMART_ANIMATIONS", false, false);

   private final boolean cpk;
   private final boolean cpl;
   private final String cpm;
   private final float cpn;
   final float cpo;
   float cpp;

   public static c dZ(int var0) {
      for (c var4 : values()) {
         if (var4.RJ() == var0) {
            return var4;
         }
      }

      return null;
   }

   private c(String var3, boolean var4, boolean var5) {
      this(var3, var4, var5, 0.0F, 1.0F, 0.0F);
   }

   private c(String var3, boolean var4, boolean var5, float var6, float var7, float var8) {
      this.cpm = var3;
      this.cpk = var4;
      this.cpl = var5;
      this.cpo = var6;
      this.cpp = var7;
      this.cpn = var8;
   }

   public boolean RH() {
      return this.cpk;
   }

   public boolean RI() {
      return this.cpl;
   }

   public int RJ() {
      return this.ordinal();
   }

   public String RK() {
      return this.cpm;
   }

   public float RL() {
      return this.cpp;
   }

   public void aH(float var1) {
      this.cpp = var1;
   }

   public float aI(float var1) {
      return bt.I((this.aK(var1) - this.cpo) / (this.cpp - this.cpo), 0.0F, 1.0F);
   }

   public float aJ(float var1) {
      return this.aK(this.cpo + (this.cpp - this.cpo) * bt.I(var1, 0.0F, 1.0F));
   }

   public float aK(float var1) {
      var1 = this.aL(var1);
      return bt.I(var1, this.cpo, this.cpp);
   }

   private float aL(float var1) {
      if (this.cpn > 0.0F) {
         var1 = this.cpn * (float)Math.round(var1 / this.cpn);
      }

      return var1;
   }
}
