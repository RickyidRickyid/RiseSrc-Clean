package hackclient.rise;

import java.util.ArrayDeque;
import java.util.Deque;

public final class ahw {
   private static final int aQE = 64;
   private final Deque<ahy> aQF = new ArrayDeque<>();
   private ahz aQG;
   private int aQH;
   private int aQI;
   private ahz aQJ;
   private double aQK;
   private double aQL;
   private int aQM;
   private boolean aQN;
   private boolean GW;
   private int aQO = -1;
   private String aQP;
   private String aQQ;

   public void aX() {
      this.aQF.clear();
      this.aQG = null;
      this.aQJ = null;
      this.aQK = this.aQL = 0.0;
      this.aQM = 0;
      this.aQN = this.GW = false;
      this.aQO = -1;
      this.aQP = null;
      this.aQQ = null;
   }

   public ahx a(ahz var1) {
      this.aQO = -1;
      if (this.aQP != null) {
         return ahx.aQR;
      } else if (!var1.vE()) {
         this.cg("non-finite teleport");
         return ahx.aQU;
      } else if (this.aQQ != null) {
         this.aX();
         this.aQJ = var1;
         return ahx.aQT;
      } else if (this.aQG != null && this.aQG.b(var1)) {
         this.aX();
         this.aQJ = var1;
         return ahx.aQT;
      } else if (this.GW && this.aQJ != null && this.aQJ.b(var1)) {
         this.cg("server repeated an already observed target; newer replies outstanding=" + this.aQF.size());
         return ahx.aQU;
      } else {
         boolean var2 = false;
         if (!this.aQF.isEmpty()) {
            ahz var3 = this.aQF.peekFirst().aQW;
            int var4 = 0;

            for (ahy var6 : this.aQF) {
               var4++;
               if (var6.aQW.b(var1)) {
                  var2 = true;
                  this.aQO = var6.aQX;
                  break;
               }
            }

            if (!var2) {
               this.cg(
                  "target mismatch: expected "
                     + var3
                     + " actual "
                     + var1
                     + String.format(
                        " deltaXYZ=(%a,%a,%a) deltaYaw=%a deltaPitch=%a",
                        var1.aQY - var3.aQY,
                        var1.aQZ - var3.aQZ,
                        var1.aRa - var3.aRa,
                        var1.aRb - var3.aRb,
                        var1.aRc - var3.aRc
                     )
               );
               return ahx.aQU;
            }

            while (var4-- > 0) {
               this.aQF.removeFirst();
            }
         }

         if (!var2) {
            this.aQG = null;
         }

         if (this.aQJ != null && !var2) {
            double var8 = var1.aQY - this.aQJ.aQY;
            double var9 = var1.aRa - this.aQJ.aRa;
            boolean var7 = o(var1.aQZ, this.aQJ.aQZ) && g(var1.aRb, this.aQJ.aRb) && g(var1.aRc, this.aQJ.aRc);
            if (var7 && Double.isFinite(var8) && Double.isFinite(var9) && (var8 != 0.0 || var9 != 0.0)) {
               this.aQM = this.aQN && o(var8, this.aQK) && o(var9, this.aQL) ? this.aQM + 1 : 0;
               this.aQK = var8;
               this.aQL = var9;
               this.aQN = true;
            } else {
               this.aQN = false;
               this.aQM = 0;
            }
         }

         this.aQJ = var1;
         return var2 ? ahx.aQS : ahx.aQR;
      }
   }

   public ahz a(int var1, int var2, float var3, float var4) {
      return this.a(var1, var2, 3, var3, var4);
   }

   public ahz a(int var1, int var2, int var3, ahz var4, ahz var5) {
      return this.a(var1, var2, var3, var4, var5, true);
   }

   public ahz a(int var1, int var2, int var3, int var4, ahz var5, ahz var6) {
      ahz var7 = this.a(var1, var2, var3, var5, var6, false);
      if (var7 != null) {
         this.aQG = var7;
         this.aQH = var1;
         this.aQI = var1 + Math.max(0, var4);
      }

      return var7;
   }

   private ahz a(int var1, int var2, int var3, ahz var4, ahz var5, boolean var6) {
      this.p(var1, var2);
      if (this.aQG != null) {
         return null;
      } else if (this.aQQ != null) {
         return null;
      } else if (this.aQP != null || this.aQJ == null || !this.aQN || this.aQM < 1) {
         return null;
      } else if (!var4.vE() || !var5.vE()) {
         this.cg("non-finite movement");
         return null;
      } else if (g(var5.aRb, this.aQJ.aRb) && g(var5.aRc, this.aQJ.aRc)) {
         if (this.vu().c(var4)) {
            if (this.aQF.size() >= Math.max(1, Math.min(64, var3))) {
               this.ch("prediction window full; waiting for a real correction");
               return null;
            } else {
               return this.a(var1, var2, var3, var5.aRb, var5.aRc, var6);
            }
         } else if (!this.GW && this.aQF.isEmpty()) {
            this.aQN = false;
            this.aQM = 0;
            return null;
         } else {
            this.cg("movement origin mismatch: expected " + this.vu() + " actual " + var4);
            return null;
         }
      } else {
         if (!this.aQF.isEmpty()) {
            this.ch("rotation changed with predicted replies outstanding");
         } else {
            this.aQN = false;
            this.aQM = 0;
         }

         return null;
      }
   }

   private ahz vu() {
      return this.aQF.isEmpty() ? this.aQJ : this.aQF.peekLast().aQW;
   }

   private ahz a(int var1, int var2, int var3, float var4, float var5) {
      return this.a(var1, var2, var3, var4, var5, true);
   }

   private ahz a(int var1, int var2, int var3, float var4, float var5, boolean var6) {
      this.p(var1, var2);
      if (this.aQP == null && this.aQQ == null && this.aQG == null) {
         if (this.aQJ != null
            && this.aQN
            && this.aQM >= 1
            && this.aQF.size() < Math.max(1, Math.min(64, var3))
            && g(var4, this.aQJ.aRb)
            && g(var5, this.aQJ.aRc)) {
            ahz var7 = this.vu();
            ahz var8 = new ahz(var7.aQY + this.aQK, var7.aQZ, var7.aRa + this.aQL, var7.aRb, var7.aRc);
            if (var8.vE() && !var8.b(var7)) {
               if (var6) {
                  this.aQF.addLast(new ahy(var8, var1));
                  this.GW = true;
               }

               return var8;
            } else {
               this.cg("step cannot advance the target");
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean vv() {
      return this.aQG != null;
   }

   public int vw() {
      return this.aQG == null ? -1 : this.aQH;
   }

   public int vx() {
      return this.aQG == null ? -1 : this.aQI;
   }

   public ahz o(int var1, int var2) {
      this.p(var1, var2);
      if (this.aQG == null || this.aQP != null || this.aQQ != null || var1 < this.aQI) {
         return null;
      } else if (var1 > this.aQI) {
         this.cg("planned reply missed its dispatch tick");
         return null;
      } else {
         ahz var3 = this.aQG;
         this.aQG = null;
         this.aQF.addLast(new ahy(var3, var1));
         this.GW = true;
         return var3;
      }
   }

   public void cg(String var1) {
      if (this.aQP == null) {
         this.aQP = var1;
      }

      this.aQF.clear();
      this.aQG = null;
   }

   private void ch(String var1) {
      if (this.aQP == null && this.aQQ == null) {
         this.aQQ = var1;
      }

      this.aQG = null;
   }

   private void p(int var1, int var2) {
      if (!this.aQF.isEmpty() && var1 - this.aQF.peekFirst().aQX > var2) {
         this.ch("prediction feedback timed out; waiting for a real correction");
         this.aQF.clear();
      }
   }

   public String vy() {
      return this.aQQ;
   }

   public int vz() {
      return this.aQF.size();
   }

   public int vA() {
      return this.aQO;
   }

   public String vB() {
      return this.aQP;
   }

   static boolean o(double var0, double var2) {
      return Double.doubleToRawLongBits(var0) == Double.doubleToRawLongBits(var2);
   }

   static boolean g(float var0, float var1) {
      return Float.floatToRawIntBits(var0) == Float.floatToRawIntBits(var1);
   }
}
