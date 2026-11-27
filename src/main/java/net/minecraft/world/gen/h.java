package net.minecraft.world.gen;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class h {
   static final Gson dQD = new GsonBuilder().registerTypeAdapter(h.class, new i()).create();
   public float dPd = 684.412F;
   public float dPe = 684.412F;
   public float dPf = 512.0F;
   public float dPg = 512.0F;
   public float dPh = 200.0F;
   public float dPi = 200.0F;
   public float dPj = 0.5F;
   public float dPk = 80.0F;
   public float dPl = 160.0F;
   public float dPm = 80.0F;
   public float dPn = 8.5F;
   public float dPo = 12.0F;
   public float dPp = 1.0F;
   public float dQE = 0.0F;
   public float dPr = 1.0F;
   public float dPs = 0.0F;
   public int dPt = 63;
   public boolean dPu = true;
   public boolean dPv = true;
   public int dPw = 8;
   public boolean dPx = true;
   public boolean dPy = true;
   public boolean dPz = true;
   public boolean dPA = true;
   public boolean dPB = true;
   public boolean dPC = true;
   public boolean dPD = true;
   public int dPE = 4;
   public boolean dPF = true;
   public int dPG = 80;
   public boolean dPH = false;
   public int dPI = -1;
   public int dPJ = 4;
   public int dPK = 4;
   public int dPL = 33;
   public int dPM = 10;
   public int dPN = 0;
   public int dPO = 256;
   public int dPP = 33;
   public int dPQ = 8;
   public int dPR = 0;
   public int dPS = 256;
   public int dPT = 33;
   public int dPU = 10;
   public int dPV = 0;
   public int dPW = 80;
   public int dPX = 33;
   public int dPY = 10;
   public int dPZ = 0;
   public int dQa = 80;
   public int dQb = 33;
   public int dQc = 10;
   public int dQd = 0;
   public int dQe = 80;
   public int dQf = 17;
   public int dQg = 20;
   public int dQh = 0;
   public int dQi = 128;
   public int dQj = 9;
   public int dQk = 20;
   public int dQl = 0;
   public int dQm = 64;
   public int dQn = 9;
   public int dQo = 2;
   public int dQp = 0;
   public int dQq = 32;
   public int dQr = 8;
   public int dQs = 8;
   public int dQt = 0;
   public int dQu = 16;
   public int dQv = 8;
   public int dQw = 1;
   public int dQx = 0;
   public int dQy = 16;
   public int dQz = 7;
   public int dQA = 1;
   public int dQB = 16;
   public int dQC = 16;

   public static h gK(String var0) {
      if (var0.length() == 0) {
         return new h();
      } else {
         try {
            return (h)dQD.fromJson(var0, h.class);
         } catch (Exception var2) {
            return new h();
         }
      }
   }

   @Override
   public String toString() {
      return dQD.toJson(this);
   }

   public h() {
      this.ayT();
   }

   public void ayT() {
      this.dPd = 684.412F;
      this.dPe = 684.412F;
      this.dPf = 512.0F;
      this.dPg = 512.0F;
      this.dPh = 200.0F;
      this.dPi = 200.0F;
      this.dPj = 0.5F;
      this.dPk = 80.0F;
      this.dPl = 160.0F;
      this.dPm = 80.0F;
      this.dPn = 8.5F;
      this.dPo = 12.0F;
      this.dPp = 1.0F;
      this.dQE = 0.0F;
      this.dPr = 1.0F;
      this.dPs = 0.0F;
      this.dPt = 63;
      this.dPu = true;
      this.dPv = true;
      this.dPw = 8;
      this.dPx = true;
      this.dPy = true;
      this.dPz = true;
      this.dPA = true;
      this.dPB = true;
      this.dPC = true;
      this.dPD = true;
      this.dPE = 4;
      this.dPF = true;
      this.dPG = 80;
      this.dPH = false;
      this.dPI = -1;
      this.dPJ = 4;
      this.dPK = 4;
      this.dPL = 33;
      this.dPM = 10;
      this.dPN = 0;
      this.dPO = 256;
      this.dPP = 33;
      this.dPQ = 8;
      this.dPR = 0;
      this.dPS = 256;
      this.dPT = 33;
      this.dPU = 10;
      this.dPV = 0;
      this.dPW = 80;
      this.dPX = 33;
      this.dPY = 10;
      this.dPZ = 0;
      this.dQa = 80;
      this.dQb = 33;
      this.dQc = 10;
      this.dQd = 0;
      this.dQe = 80;
      this.dQf = 17;
      this.dQg = 20;
      this.dQh = 0;
      this.dQi = 128;
      this.dQj = 9;
      this.dQk = 20;
      this.dQl = 0;
      this.dQm = 64;
      this.dQn = 9;
      this.dQo = 2;
      this.dQp = 0;
      this.dQq = 32;
      this.dQr = 8;
      this.dQs = 8;
      this.dQt = 0;
      this.dQu = 16;
      this.dQv = 8;
      this.dQw = 1;
      this.dQx = 0;
      this.dQy = 16;
      this.dQz = 7;
      this.dQA = 1;
      this.dQB = 16;
      this.dQC = 16;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         h var2 = (h)var1;
         return this.dQc == var2.dQc
            && this.dQe == var2.dQe
            && this.dQd == var2.dQd
            && this.dQb == var2.dQb
            && Float.compare(var2.dPn, this.dPn) == 0
            && Float.compare(var2.dQE, this.dQE) == 0
            && Float.compare(var2.dPp, this.dPp) == 0
            && Float.compare(var2.dPs, this.dPs) == 0
            && Float.compare(var2.dPr, this.dPr) == 0
            && this.dPJ == var2.dPJ
            && this.dQg == var2.dQg
            && this.dQi == var2.dQi
            && this.dQh == var2.dQh
            && this.dQf == var2.dQf
            && Float.compare(var2.dPd, this.dPd) == 0
            && Float.compare(var2.dPj, this.dPj) == 0
            && Float.compare(var2.dPh, this.dPh) == 0
            && Float.compare(var2.dPi, this.dPi) == 0
            && this.dQw == var2.dQw
            && this.dQy == var2.dQy
            && this.dQx == var2.dQx
            && this.dQv == var2.dQv
            && this.dPY == var2.dPY
            && this.dQa == var2.dQa
            && this.dPZ == var2.dPZ
            && this.dPX == var2.dPX
            && this.dPM == var2.dPM
            && this.dPO == var2.dPO
            && this.dPN == var2.dPN
            && this.dPL == var2.dPL
            && this.dPw == var2.dPw
            && this.dPI == var2.dPI
            && this.dQo == var2.dQo
            && this.dQq == var2.dQq
            && this.dQp == var2.dQp
            && this.dQn == var2.dQn
            && this.dPU == var2.dPU
            && this.dPW == var2.dPW
            && this.dPV == var2.dPV
            && this.dPT == var2.dPT
            && this.dPQ == var2.dPQ
            && this.dPS == var2.dPS
            && this.dPR == var2.dPR
            && this.dPP == var2.dPP
            && Float.compare(var2.dPe, this.dPe) == 0
            && this.dQk == var2.dQk
            && this.dQm == var2.dQm
            && this.dQl == var2.dQl
            && this.dQj == var2.dQj
            && this.dQB == var2.dQB
            && this.dQA == var2.dQA
            && this.dQz == var2.dQz
            && this.dQC == var2.dQC
            && this.dPG == var2.dPG
            && Float.compare(var2.dPg, this.dPg) == 0
            && Float.compare(var2.dPk, this.dPk) == 0
            && Float.compare(var2.dPl, this.dPl) == 0
            && Float.compare(var2.dPm, this.dPm) == 0
            && this.dQs == var2.dQs
            && this.dQu == var2.dQu
            && this.dQt == var2.dQt
            && this.dQr == var2.dQr
            && this.dPK == var2.dPK
            && this.dPt == var2.dPt
            && Float.compare(var2.dPo, this.dPo) == 0
            && Float.compare(var2.dPf, this.dPf) == 0
            && this.dPu == var2.dPu
            && this.dPv == var2.dPv
            && this.dPF == var2.dPF
            && this.dPH == var2.dPH
            && this.dPz == var2.dPz
            && this.dPC == var2.dPC
            && this.dPx == var2.dPx
            && this.dPA == var2.dPA
            && this.dPB == var2.dPB
            && this.dPy == var2.dPy
            && this.dPD == var2.dPD
            && this.dPE == var2.dPE;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.dPd != 0.0F ? Float.floatToIntBits(this.dPd) : 0;
      var1 = 31 * var1 + (this.dPe != 0.0F ? Float.floatToIntBits(this.dPe) : 0);
      var1 = 31 * var1 + (this.dPf != 0.0F ? Float.floatToIntBits(this.dPf) : 0);
      var1 = 31 * var1 + (this.dPg != 0.0F ? Float.floatToIntBits(this.dPg) : 0);
      var1 = 31 * var1 + (this.dPh != 0.0F ? Float.floatToIntBits(this.dPh) : 0);
      var1 = 31 * var1 + (this.dPi != 0.0F ? Float.floatToIntBits(this.dPi) : 0);
      var1 = 31 * var1 + (this.dPj != 0.0F ? Float.floatToIntBits(this.dPj) : 0);
      var1 = 31 * var1 + (this.dPk != 0.0F ? Float.floatToIntBits(this.dPk) : 0);
      var1 = 31 * var1 + (this.dPl != 0.0F ? Float.floatToIntBits(this.dPl) : 0);
      var1 = 31 * var1 + (this.dPm != 0.0F ? Float.floatToIntBits(this.dPm) : 0);
      var1 = 31 * var1 + (this.dPn != 0.0F ? Float.floatToIntBits(this.dPn) : 0);
      var1 = 31 * var1 + (this.dPo != 0.0F ? Float.floatToIntBits(this.dPo) : 0);
      var1 = 31 * var1 + (this.dPp != 0.0F ? Float.floatToIntBits(this.dPp) : 0);
      var1 = 31 * var1 + (this.dQE != 0.0F ? Float.floatToIntBits(this.dQE) : 0);
      var1 = 31 * var1 + (this.dPr != 0.0F ? Float.floatToIntBits(this.dPr) : 0);
      var1 = 31 * var1 + (this.dPs != 0.0F ? Float.floatToIntBits(this.dPs) : 0);
      var1 = 31 * var1 + this.dPt;
      var1 = 31 * var1 + (this.dPu ? 1 : 0);
      var1 = 31 * var1 + (this.dPv ? 1 : 0);
      var1 = 31 * var1 + this.dPw;
      var1 = 31 * var1 + (this.dPx ? 1 : 0);
      var1 = 31 * var1 + (this.dPy ? 1 : 0);
      var1 = 31 * var1 + (this.dPz ? 1 : 0);
      var1 = 31 * var1 + (this.dPA ? 1 : 0);
      var1 = 31 * var1 + (this.dPB ? 1 : 0);
      var1 = 31 * var1 + (this.dPC ? 1 : 0);
      var1 = 31 * var1 + (this.dPD ? 1 : 0);
      var1 = 31 * var1 + this.dPE;
      var1 = 31 * var1 + (this.dPF ? 1 : 0);
      var1 = 31 * var1 + this.dPG;
      var1 = 31 * var1 + (this.dPH ? 1 : 0);
      var1 = 31 * var1 + this.dPI;
      var1 = 31 * var1 + this.dPJ;
      var1 = 31 * var1 + this.dPK;
      var1 = 31 * var1 + this.dPL;
      var1 = 31 * var1 + this.dPM;
      var1 = 31 * var1 + this.dPN;
      var1 = 31 * var1 + this.dPO;
      var1 = 31 * var1 + this.dPP;
      var1 = 31 * var1 + this.dPQ;
      var1 = 31 * var1 + this.dPR;
      var1 = 31 * var1 + this.dPS;
      var1 = 31 * var1 + this.dPT;
      var1 = 31 * var1 + this.dPU;
      var1 = 31 * var1 + this.dPV;
      var1 = 31 * var1 + this.dPW;
      var1 = 31 * var1 + this.dPX;
      var1 = 31 * var1 + this.dPY;
      var1 = 31 * var1 + this.dPZ;
      var1 = 31 * var1 + this.dQa;
      var1 = 31 * var1 + this.dQb;
      var1 = 31 * var1 + this.dQc;
      var1 = 31 * var1 + this.dQd;
      var1 = 31 * var1 + this.dQe;
      var1 = 31 * var1 + this.dQf;
      var1 = 31 * var1 + this.dQg;
      var1 = 31 * var1 + this.dQh;
      var1 = 31 * var1 + this.dQi;
      var1 = 31 * var1 + this.dQj;
      var1 = 31 * var1 + this.dQk;
      var1 = 31 * var1 + this.dQl;
      var1 = 31 * var1 + this.dQm;
      var1 = 31 * var1 + this.dQn;
      var1 = 31 * var1 + this.dQo;
      var1 = 31 * var1 + this.dQp;
      var1 = 31 * var1 + this.dQq;
      var1 = 31 * var1 + this.dQr;
      var1 = 31 * var1 + this.dQs;
      var1 = 31 * var1 + this.dQt;
      var1 = 31 * var1 + this.dQu;
      var1 = 31 * var1 + this.dQv;
      var1 = 31 * var1 + this.dQw;
      var1 = 31 * var1 + this.dQx;
      var1 = 31 * var1 + this.dQy;
      var1 = 31 * var1 + this.dQz;
      var1 = 31 * var1 + this.dQA;
      var1 = 31 * var1 + this.dQB;
      return 31 * var1 + this.dQC;
   }

   public g ayU() {
      return new g(this);
   }
}
