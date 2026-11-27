package net.minecraft.world.storage;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.an;
import net.minecraft.world.ao;
import net.minecraft.world.ap;

public class o {
   public static final net.minecraft.world.f dXj = net.minecraft.world.f.dFj;
   private long dXk;
   ap dHb = ap.dHT;
   String dXl = "";
   int dXm;
   int dXn;
   int dXo;
   long dXp;
   long dfv;
   private long dWQ;
   private long dWR;
   private net.minecraft.nbt.n dXq;
   int cwk;
   private String dXr;
   int dXs;
   private int dXt;
   boolean dXu;
   int dXv;
   boolean dXw;
   int dXx;
   ao dHG;
   boolean dHH;
   boolean dWU;
   boolean dXy;
   private boolean OA;
   private net.minecraft.world.f cll;
   private boolean dit;
   private double dXz = 0.0;
   private double dXA = 0.0;
   private double dXB = 6.0E7;
   private long dXC = 0L;
   private double dXD = 0.0;
   private double dXE = 5.0;
   private double dXF = 0.2;
   private int dXG = 5;
   private int dXH = 15;
   private net.minecraft.world.i dXI = new net.minecraft.world.i();

   protected o() {
   }

   public o(net.minecraft.nbt.n var1) {
      this.dXk = var1.eK("RandomSeed");
      if (var1.C("generatorName", 8)) {
         String var2 = var1.eN("generatorName");
         this.dHb = ap.gF(var2);
         if (this.dHb == null) {
            this.dHb = ap.dHT;
         } else if (this.dHb.axA()) {
            int var3 = 0;
            if (var1.C("generatorVersion", 99)) {
               var3 = var1.eJ("generatorVersion");
            }

            this.dHb = this.dHb.ij(var3);
         }

         if (var1.C("generatorOptions", 8)) {
            this.dXl = var1.eN("generatorOptions");
         }
      }

      this.dHG = ao.ii(var1.eJ("GameType"));
      if (var1.C("MapFeatures", 99)) {
         this.dHH = var1.eR("MapFeatures");
      } else {
         this.dHH = true;
      }

      this.dXm = var1.eJ("SpawnX");
      this.dXn = var1.eJ("SpawnY");
      this.dXo = var1.eJ("SpawnZ");
      this.dXp = var1.eK("Time");
      if (var1.C("DayTime", 99)) {
         this.dfv = var1.eK("DayTime");
      } else {
         this.dfv = this.dXp;
      }

      this.dWQ = var1.eK("LastPlayed");
      this.dWR = var1.eK("SizeOnDisk");
      this.dXr = var1.eN("LevelName");
      this.dXs = var1.eJ("version");
      this.dXt = var1.eJ("clearWeatherTime");
      this.dXv = var1.eJ("rainTime");
      this.dXu = var1.eR("raining");
      this.dXx = var1.eJ("thunderTime");
      this.dXw = var1.eR("thundering");
      this.dWU = var1.eR("hardcore");
      if (var1.C("initialized", 99)) {
         this.OA = var1.eR("initialized");
      } else {
         this.OA = true;
      }

      if (var1.C("allowCommands", 99)) {
         this.dXy = var1.eR("allowCommands");
      } else {
         this.dXy = this.dHG == ao.dHO;
      }

      if (var1.C("Player", 10)) {
         this.dXq = var1.eQ("Player");
         this.cwk = this.dXq.eJ("Dimension");
      }

      if (var1.C("GameRules", 10)) {
         this.dXI.a(var1.eQ("GameRules"));
      }

      if (var1.C("Difficulty", 99)) {
         this.cll = net.minecraft.world.f.ib(var1.eH("Difficulty"));
      }

      if (var1.C("DifficultyLocked", 1)) {
         this.dit = var1.eR("DifficultyLocked");
      }

      if (var1.C("BorderCenterX", 99)) {
         this.dXz = var1.eM("BorderCenterX");
      }

      if (var1.C("BorderCenterZ", 99)) {
         this.dXA = var1.eM("BorderCenterZ");
      }

      if (var1.C("BorderSize", 99)) {
         this.dXB = var1.eM("BorderSize");
      }

      if (var1.C("BorderSizeLerpTime", 99)) {
         this.dXC = var1.eK("BorderSizeLerpTime");
      }

      if (var1.C("BorderSizeLerpTarget", 99)) {
         this.dXD = var1.eM("BorderSizeLerpTarget");
      }

      if (var1.C("BorderSafeZone", 99)) {
         this.dXE = var1.eM("BorderSafeZone");
      }

      if (var1.C("BorderDamagePerBlock", 99)) {
         this.dXF = var1.eM("BorderDamagePerBlock");
      }

      if (var1.C("BorderWarningBlocks", 99)) {
         this.dXG = var1.eJ("BorderWarningBlocks");
      }

      if (var1.C("BorderWarningTime", 99)) {
         this.dXH = var1.eJ("BorderWarningTime");
      }
   }

   public o(an var1, String var2) {
      this.c(var1);
      this.dXr = var2;
      this.cll = dXj;
      this.OA = false;
   }

   public void c(an var1) {
      this.dXk = var1.awp();
      this.dHG = var1.IR();
      this.dHH = var1.axn();
      this.dWU = var1.axm();
      this.dHb = var1.axo();
      this.dXl = var1.alZ();
      this.dXy = var1.axp();
   }

   public o(o var1) {
      this.dXk = var1.dXk;
      this.dHb = var1.dHb;
      this.dXl = var1.dXl;
      this.dHG = var1.dHG;
      this.dHH = var1.dHH;
      this.dXm = var1.dXm;
      this.dXn = var1.dXn;
      this.dXo = var1.dXo;
      this.dXp = var1.dXp;
      this.dfv = var1.dfv;
      this.dWQ = var1.dWQ;
      this.dWR = var1.dWR;
      this.dXq = var1.dXq;
      this.cwk = var1.cwk;
      this.dXr = var1.dXr;
      this.dXs = var1.dXs;
      this.dXv = var1.dXv;
      this.dXu = var1.dXu;
      this.dXx = var1.dXx;
      this.dXw = var1.dXw;
      this.dWU = var1.dWU;
      this.dXy = var1.dXy;
      this.OA = var1.OA;
      this.dXI = var1.dXI;
      this.cll = var1.cll;
      this.dit = var1.dit;
      this.dXz = var1.dXz;
      this.dXA = var1.dXA;
      this.dXB = var1.dXB;
      this.dXC = var1.dXC;
      this.dXD = var1.dXD;
      this.dXE = var1.dXE;
      this.dXF = var1.dXF;
      this.dXH = var1.dXH;
      this.dXG = var1.dXG;
   }

   public net.minecraft.nbt.n Vh() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.a(var1, this.dXq);
      return var1;
   }

   public net.minecraft.nbt.n P(net.minecraft.nbt.n var1) {
      net.minecraft.nbt.n var2 = new net.minecraft.nbt.n();
      this.a(var2, var1);
      return var2;
   }

   private void a(net.minecraft.nbt.n var1, net.minecraft.nbt.n var2) {
      var1.d("RandomSeed", this.dXk);
      var1.R("generatorName", this.dHb.axu());
      var1.B("generatorVersion", this.dHb.axx());
      var1.R("generatorOptions", this.dXl);
      var1.B("GameType", this.dHG.axq());
      var1.o("MapFeatures", this.dHH);
      var1.B("SpawnX", this.dXm);
      var1.B("SpawnY", this.dXn);
      var1.B("SpawnZ", this.dXo);
      var1.d("Time", this.dXp);
      var1.d("DayTime", this.dfv);
      var1.d("SizeOnDisk", this.dWR);
      var1.d("LastPlayed", MinecraftServer.amz());
      var1.R("LevelName", this.dXr);
      var1.B("version", this.dXs);
      var1.B("clearWeatherTime", this.dXt);
      var1.B("rainTime", this.dXv);
      var1.o("raining", this.dXu);
      var1.B("thunderTime", this.dXx);
      var1.o("thundering", this.dXw);
      var1.o("hardcore", this.dWU);
      var1.o("allowCommands", this.dXy);
      var1.o("initialized", this.OA);
      var1.b("BorderCenterX", this.dXz);
      var1.b("BorderCenterZ", this.dXA);
      var1.b("BorderSize", this.dXB);
      var1.d("BorderSizeLerpTime", this.dXC);
      var1.b("BorderSafeZone", this.dXE);
      var1.b("BorderDamagePerBlock", this.dXF);
      var1.b("BorderSizeLerpTarget", this.dXD);
      var1.b("BorderWarningBlocks", (double)this.dXG);
      var1.b("BorderWarningTime", (double)this.dXH);
      if (this.cll != null) {
         var1.a("Difficulty", (byte)this.cll.avL());
      }

      var1.o("DifficultyLocked", this.dit);
      var1.b("GameRules", this.dXI.avT());
      if (var2 != null) {
         var1.b("Player", var2);
      }
   }

   public long awp() {
      return this.dXk;
   }

   public int azZ() {
      return this.dXm;
   }

   public int aAa() {
      return this.dXn;
   }

   public int aAb() {
      return this.dXo;
   }

   public long aAc() {
      return this.dXp;
   }

   public long getWorldTime() {
      return this.dfv;
   }

   public long akK() {
      return this.dWR;
   }

   public net.minecraft.nbt.n aAd() {
      return this.dXq;
   }

   public void iM(int var1) {
      this.dXm = var1;
   }

   public void iN(int var1) {
      this.dXn = var1;
   }

   public void iO(int var1) {
      this.dXo = var1;
   }

   public void P(long var1) {
      this.dXp = var1;
   }

   public void o(long var1) {
      this.dfv = var1;
   }

   public void bx(net.minecraft.util.b var1) {
      this.dXm = var1.xf();
      this.dXn = var1.xg();
      this.dXo = var1.xj();
   }

   public String alZ() {
      return this.dXr;
   }

   public void fF(String var1) {
      this.dXr = var1;
   }

   public int ayG() {
      return this.dXs;
   }

   public void iP(int var1) {
      this.dXs = var1;
   }

   public long aAe() {
      return this.dWQ;
   }

   public int aAx() {
      return this.dXt;
   }

   public void iS(int var1) {
      this.dXt = var1;
   }

   public boolean awv() {
      return this.dXw;
   }

   public void cG(boolean var1) {
      this.dXw = var1;
   }

   public int aAf() {
      return this.dXx;
   }

   public void iQ(int var1) {
      this.dXx = var1;
   }

   public boolean aww() {
      return this.dXu;
   }

   public void cH(boolean var1) {
      this.dXu = var1;
   }

   public int aAg() {
      return this.dXv;
   }

   public void iR(int var1) {
      this.dXv = var1;
   }

   public ao IR() {
      return this.dHG;
   }

   public boolean axn() {
      return this.dHH;
   }

   public void cL(boolean var1) {
      this.dHH = var1;
   }

   public void a(ao var1) {
      this.dHG = var1;
   }

   public boolean aAh() {
      return this.dWU;
   }

   public void cM(boolean var1) {
      this.dWU = var1;
   }

   public ap axo() {
      return this.dHb;
   }

   public void a(ap var1) {
      this.dHb = var1;
   }

   public String aAy() {
      return this.dXl;
   }

   public boolean axp() {
      return this.dXy;
   }

   public void cI(boolean var1) {
      this.dXy = var1;
   }

   public boolean oT() {
      return this.OA;
   }

   public void cJ(boolean var1) {
      this.OA = var1;
   }

   public net.minecraft.world.i aAi() {
      return this.dXI;
   }

   public double aAz() {
      return this.dXz;
   }

   public double aAA() {
      return this.dXA;
   }

   public double aAB() {
      return this.dXB;
   }

   public void aU(double var1) {
      this.dXB = var1;
   }

   public long aAC() {
      return this.dXC;
   }

   public void Q(long var1) {
      this.dXC = var1;
   }

   public double aAD() {
      return this.dXD;
   }

   public void aV(double var1) {
      this.dXD = var1;
   }

   public void aW(double var1) {
      this.dXA = var1;
   }

   public void aX(double var1) {
      this.dXz = var1;
   }

   public double aAE() {
      return this.dXE;
   }

   public void aY(double var1) {
      this.dXE = var1;
   }

   public double aAF() {
      return this.dXF;
   }

   public void aZ(double var1) {
      this.dXF = var1;
   }

   public int aAG() {
      return this.dXG;
   }

   public int aAH() {
      return this.dXH;
   }

   public void iT(int var1) {
      this.dXG = var1;
   }

   public void iU(int var1) {
      this.dXH = var1;
   }

   public net.minecraft.world.f agY() {
      return this.cll;
   }

   public void c(net.minecraft.world.f var1) {
      this.cll = var1;
   }

   public boolean isDifficultyLocked() {
      return this.dit;
   }

   public void cK(boolean var1) {
      this.dit = var1;
   }

   public void c(net.minecraft.crash.i var1) {
      var1.a("Level seed", new p(this));
      var1.a("Level generator", new q(this));
      var1.a("Level generator options", new r(this));
      var1.a("Level spawn location", new s(this));
      var1.a("Level time", new t(this));
      var1.a("Level dimension", new u(this));
      var1.a("Level storage version", new v(this));
      var1.a("Level weather", new w(this));
      var1.a("Level game mode", new x(this));
   }
}
