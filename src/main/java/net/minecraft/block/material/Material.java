package net.minecraft.block.material;

public class Material {
   public static final Material bhM = new MaterialTransparent(MapColor.bha);
   public static final Material bhN = new Material(MapColor.bhb);
   public static final Material bhO = new Material(MapColor.bhk);
   public static final Material bhP = new Material(MapColor.bhn).An();
   public static final Material bhQ = new Material(MapColor.bhl).Am();
   public static final Material bhR = new Material(MapColor.bhg).Am();
   public static final Material bhS = new Material(MapColor.bhg).Am().Au();
   public static final Material bhT = new MaterialLiquid(MapColor.bhm).At();
   public static final Material bhU = new MaterialLiquid(MapColor.bhe).At();
   public static final Material bhV = new Material(MapColor.bhh).An().Al().At();
   public static final Material bhW = new MaterialLogic(MapColor.bhh).At();
   public static final Material bhX = new MaterialLogic(MapColor.bhh).An().At().Ap();
   public static final Material bhY = new Material(MapColor.bhs);
   public static final Material bhZ = new Material(MapColor.bhd).An();
   public static final Material bia = new MaterialTransparent(MapColor.bha).At();
   public static final Material bib = new Material(MapColor.bhc);
   public static final Material bic = new MaterialLogic(MapColor.bha).At();
   public static final Material bid = new MaterialLogic(MapColor.bhd).An();
   public static final Material bie = new Material(MapColor.bha).Al().Av();
   public static final Material bif = new Material(MapColor.bha).Av();
   public static final Material big = new Material(MapColor.bhe).An().Al();
   public static final Material bih = new Material(MapColor.bhh).At();
   public static final Material bii = new Material(MapColor.bhf).Al().Av();
   public static final Material bij = new Material(MapColor.bhf).Av();
   public static final Material bik = new MaterialLogic(MapColor.bhi).Ap().Al().Am().At();
   public static final Material bil = new Material(MapColor.bhi).Am();
   public static final Material bim = new Material(MapColor.bhh).Al().At();
   public static final Material bin = new Material(MapColor.bhj);
   public static final Material bio = new Material(MapColor.bhh).At();
   public static final Material bip = new Material(MapColor.bhh).At();
   public static final Material biq = new MaterialPortal(MapColor.bha).Au();
   public static final Material bir = new Material(MapColor.bha).At();
   public static final Material bis = new Material$1(MapColor.bhd).Am().At();
   public static final Material bit = new Material(MapColor.bhl).Au();
   public static final Material biu = new Material(MapColor.bha).Am().Au();
   private boolean biv;
   private boolean biw;
   private boolean bix;
   private final MapColor biy;
   private boolean biz = true;
   private int biA;
   private boolean biB;

   public Material(MapColor var1) {
      this.biy = var1;
   }

   public boolean Ah() {
      return false;
   }

   public boolean Ai() {
      return true;
   }

   public boolean Aj() {
      return true;
   }

   public boolean Ak() {
      return true;
   }

   private Material Al() {
      this.bix = true;
      return this;
   }

   protected Material Am() {
      this.biz = false;
      return this;
   }

   protected Material An() {
      this.biv = true;
      return this;
   }

   public boolean Ao() {
      return this.biv;
   }

   public Material Ap() {
      this.biw = true;
      return this;
   }

   public boolean Aq() {
      return this.biw;
   }

   public boolean isOpaque() {
      return !this.bix && this.Ak();
   }

   public boolean Ar() {
      return this.biz;
   }

   public int As() {
      return this.biA;
   }

   protected Material At() {
      this.biA = 1;
      return this;
   }

   protected Material Au() {
      this.biA = 2;
      return this;
   }

   protected Material Av() {
      this.biB = true;
      return this;
   }

   public MapColor Aw() {
      return this.biy;
   }
}
