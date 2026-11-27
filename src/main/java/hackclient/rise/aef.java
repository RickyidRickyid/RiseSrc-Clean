package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;
import lombok.Generated;

public enum aef {
   aGl("Aubergine", new Color(170, 7, 107), new Color(97, 4, 95), net.minecraft.util.an.dzg, aeg.aHp, aeg.aHi),
   aGm("Aqua", new Color(185, 250, 255), new Color(79, 199, 200), net.minecraft.util.an.dzm, aeg.aHn),
   aGn("Banana", new Color(253, 236, 177), new Color(255, 255, 255), net.minecraft.util.an.dzp, aeg.aHk),
   aGo("Blend", new Color(71, 148, 253), new Color(71, 253, 160), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHl),
   aGp("Blossom", new Color(226, 208, 249), new Color(49, 119, 115), net.minecraft.util.an.dze, aeg.aHq, aeg.aHr),
   aGq("Bubblegum", new Color(243, 145, 216), new Color(152, 165, 243), net.minecraft.util.an.dzo, aeg.aHq, aeg.aHp),
   aGr("Candy Cane", new Color(255, 0, 0), new Color(255, 255, 255), net.minecraft.util.an.dzn, aeg.aHi),
   aGs("Cherry", new Color(187, 55, 125), new Color(251, 211, 233), net.minecraft.util.an.dzn, aeg.aHi, aeg.aHp, aeg.aHq),
   aGt("Christmas", new Color(255, 64, 64), new Color(255, 255, 255), new Color(64, 255, 64), net.minecraft.util.an.dzn, aeg.aHi, aeg.aHl),
   aGu("Coral", new Color(244, 168, 150), new Color(52, 133, 151), net.minecraft.util.an.dze, aeg.aHq, aeg.aHj, aeg.aHo),
   aGv("Digital Horizon", new Color(95, 195, 228), new Color(229, 93, 135), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHi, aeg.aHq),
   aGw("Express", new Color(173, 83, 137), new Color(60, 16, 83), net.minecraft.util.an.dzg, aeg.aHp, aeg.aHq),
   aGx("Lime Water", new Color(18, 255, 247), new Color(179, 255, 171), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHl),
   aGy("Lush", new Color(168, 224, 99), new Color(86, 171, 47), net.minecraft.util.an.dzl, aeg.aHl, aeg.aHm),
   aGz("Halogen", new Color(255, 65, 108), new Color(255, 75, 43), net.minecraft.util.an.dzn, aeg.aHi, aeg.aHj),
   aGA("Hyper", new Color(236, 110, 173), new Color(52, 148, 230), net.minecraft.util.an.dzo, aeg.aHq, aeg.aHo, aeg.aHn),
   aGB("Magic", new Color(74, 0, 224), new Color(142, 45, 226), net.minecraft.util.an.dzk, aeg.aHo, aeg.aHp),
   aGC("May", new Color(238, 79, 238), new Color(253, 219, 245), net.minecraft.util.an.dzo, aeg.aHq, aeg.aHp),
   aGD("Orange Juice", new Color(252, 74, 26), new Color(247, 183, 51), net.minecraft.util.an.dzh, aeg.aHj, aeg.aHk),
   aGE("Pastel", new Color(243, 155, 178), new Color(207, 196, 243), net.minecraft.util.an.dzo, aeg.aHq),
   aGF("Pumpkin", new Color(241, 166, 98), new Color(255, 216, 169), new Color(227, 139, 42), net.minecraft.util.an.dzh, aeg.aHj),
   aGG("Satin", new Color(215, 60, 67), new Color(140, 23, 39), net.minecraft.util.an.dzn, aeg.aHi),
   aGH("Snowy Sky", new Color(1, 171, 179), new Color(234, 234, 234), new Color(18, 232, 232), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHr),
   aGI("Steel Fade", new Color(66, 134, 244), new Color(55, 59, 68), net.minecraft.util.an.dzk, aeg.aHo, aeg.aHr),
   aGJ("Sundae", new Color(206, 74, 126), new Color(122, 44, 77), net.minecraft.util.an.dzn, aeg.aHq, aeg.aHp, aeg.aHi),
   aGK("Sunkist", new Color(242, 201, 76), new Color(242, 153, 74), net.minecraft.util.an.dzp, aeg.aHk, aeg.aHj),
   aGL("Water", new Color(12, 232, 199), new Color(12, 163, 232), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHo),
   aGM("Legacy", new Color(7393023), new Color(7393023), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHo),
   aGN("Winter", Color.WHITE, Color.WHITE, net.minecraft.util.an.dzi, aeg.aHr, aeg.aHr),
   aGO("Peony", new Color(226, 208, 249), new Color(207, 171, 255), net.minecraft.util.an.dze, aeg.aHq, aeg.aHr),
   aGP("Shadow", new Color(97, 131, 255), new Color(206, 212, 255), net.minecraft.util.an.dzm, aeg.aHn),
   aGQ("Wood", new Color(79, 109, 81), new Color(170, 139, 87), new Color(240, 235, 206), net.minecraft.util.an.dzd, aeg.aHm),
   aGR("Creida", new Color(-11644304).brighter().brighter(), new Color(-11644304).darker(), net.minecraft.util.an.dzr, aeg.aHr),
   aGS("Creida Two", new Color(-6632725), new Color(-8406042).darker(), net.minecraft.util.an.dzr, aeg.aHr),
   aGT("Gothic", new Color(31, 30, 30), new Color(196, 190, 190), net.minecraft.util.an.dzr, aeg.aHr),
   aGU("Rue", new Color(234, 118, 176), new Color(31, 30, 30), net.minecraft.util.an.dzg, aeg.aHq),
   aGV("Purple", new Color(5391249), new Color(5391249).brighter(), net.minecraft.util.an.dzr),
   aGW("Rainbow", var0 -> ajd.aB((int)((var0.getX() + var0.getY()) * 10.0)), net.minecraft.util.an.dzn),
   aGX("Nord", new Color(143, 188, 187), new Color(163, 190, 140), new Color(236, 239, 244), net.minecraft.util.an.dzm, aeg.aHn, aeg.aHr);

   private final String aGY;
   private Color aGZ = null;
   private Color aHa = null;
   private Color aHb = null;
   private Function<Vector2d, Color> aHc;
   private final net.minecraft.util.an aHd;
   private final ArrayList<aeg> aHe;
   private final boolean aHf;
   static Color aHg = new Color(0, 0, 0, 110);
   private static final aef[] aHh = sv();

   private aef(String var3, Color var4, Color var5, net.minecraft.util.an var6, aeg... var7) {
      this.aGY = var3;
      this.aGZ = this.aHb = var4;
      this.aHa = var5;
      this.aHd = var6;
      this.aHe = new ArrayList<>(Arrays.asList(var7));
      this.aHf = false;
   }

   private aef(String var3, Color var4, Color var5, Color var6, net.minecraft.util.an var7, aeg... var8) {
      this.aGY = var3;
      this.aGZ = var4;
      this.aHa = var5;
      this.aHb = var6;
      this.aHd = var7;
      this.aHe = new ArrayList<>(Arrays.asList(var8));
      this.aHf = true;
   }

   private aef(String var3, Function<Vector2d, Color> var4, net.minecraft.util.an var5, aeg... var6) {
      this.aGY = var3;
      this.aHc = var4;
      this.aHd = var5;
      this.aHe = new ArrayList<>(Arrays.asList(var6));
      this.aHf = true;
   }

   public Color sk() {
      return this.aHc == null ? this.aGZ : this.k(new Vector2d(0.0, 0.0));
   }

   public Color sl() {
      return this.aHc == null ? this.aHa : this.k(new Vector2d(0.0, 50.0));
   }

   public Color sm() {
      return this.aHc == null ? this.aHb : this.k(new Vector2d(0.0, 100.0));
   }

   public Color k(Vector2d var1) {
      if (this.aHc != null) {
         return this.aHc.apply(var1);
      } else if (this.aHf) {
         double var2 = this.l(var1);
         return var2 <= 0.5 ? ajd.a(this.sl(), this.sk(), var2 * 2.0) : ajd.a(this.sm(), this.sl(), (var2 - 0.5) * 2.0);
      } else {
         return ajd.a(this.sk(), this.sl(), this.l(var1));
      }
   }

   public Color sn() {
      return this.k(new Vector2d(0.0, 0.0));
   }

   @Deprecated
   public int pW() {
      try {
         InterfaceModule var1 = a.a.g().c(InterfaceModule.class);
         if (var1 != null) {
            return (int)var1.mp();
         }
      } catch (Exception var2) {
      }

      return 4;
   }

   public float qO() {
      return 4.5F;
   }

   public Color so() {
      return new Color(0, 0, 0, 190);
   }

   public double l(Vector2d var1) {
      return Math.sin((double)System.currentTimeMillis() / 600.0 + var1.getX() * 0.005 + var1.getY() * 0.06) * 0.5 + 0.5;
   }

   @Generated
   public String sp() {
      return this.aGY;
   }

   @Generated
   public Function<Vector2d, Color> sq() {
      return this.aHc;
   }

   @Generated
   public net.minecraft.util.an sr() {
      return this.aHd;
   }

   @Generated
   public ArrayList<aeg> ss() {
      return this.aHe;
   }

   @Generated
   public boolean st() {
      return this.aHf;
   }

   @Generated
   public static Color su() {
      return aHg;
   }

   @Generated
   public static void c(Color var0) {
      aHg = var0;
   }

   private static aef[] sv() {
      return new aef[]{
         aGl,
         aGm,
         aGn,
         aGo,
         aGp,
         aGq,
         aGr,
         aGs,
         aGt,
         aGu,
         aGv,
         aGw,
         aGx,
         aGy,
         aGz,
         aGA,
         aGB,
         aGC,
         aGD,
         aGE,
         aGF,
         aGG,
         aGH,
         aGI,
         aGJ,
         aGK,
         aGL,
         aGM,
         aGN,
         aGO,
         aGP,
         aGQ,
         aGR,
         aGS,
         aGT,
         aGU,
         aGV,
         aGW,
         aGX
      };
   }
}
