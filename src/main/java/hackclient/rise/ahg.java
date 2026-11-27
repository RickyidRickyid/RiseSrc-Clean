package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class ahg {
   private final ahe aNf = ahe.uV();
   private static final int aNg = 9;
   private static final int aNh = 64;
   private boolean aNi;
   private String aNj = "";
   private List<String> aNk = Collections.emptyList();
   private List<String> aNl = Collections.emptyList();
   private int aNm = 0;
   private int aEd = 0;
   private int aNn = ahh.vj();

   public int uW() {
      this.vd();
      return this.aEd;
   }

   public boolean uL() {
      this.vd();
      return this.aNi;
   }

   public String uX() {
      this.vd();
      return this.aNj;
   }

   public List<String> uY() {
      this.vd();
      return this.aNk;
   }

   public int uZ() {
      this.vd();
      return this.aNl == null ? 0 : this.aNl.size();
   }

   public int va() {
      this.vd();
      if (!this.aNi) {
         return 0;
      } else {
         return this.aNm <= 0 ? 0 : this.aNm / 9;
      }
   }

   public int vb() {
      this.vd();
      int var1 = this.uZ();
      return var1 <= 0 ? 0 : (var1 + 9 - 1) / 9;
   }

   public String vc() {
      this.vd();
      int var1 = this.uZ();
      if (var1 <= 9) {
         return "";
      } else {
         int var2 = this.va() + 1;
         int var3 = this.vb();
         return " (" + var2 + "/" + var3 + ")";
      }
   }

   public void aX() {
      this.aNi = false;
      this.aNj = "";
      this.aNk = Collections.emptyList();
      this.aNl = Collections.emptyList();
      this.aNm = 0;
      this.aEd = 0;
   }

   private void vd() {
      int var1 = ahh.vj();
      if (var1 != this.aNn) {
         this.aX();
         this.aNn = var1;
      }
   }

   public boolean a(agw var1, char var2, int var3) {
      if (var1 == null) {
         return false;
      } else {
         this.vd();
         if (this.aNi) {
            if ((var3 == 201 || var3 == 26) && this.vh()) {
               return true;
            }

            if ((var3 == 209 || var3 == 27) && this.vi()) {
               return true;
            }
         }

         if (this.aNi) {
            if (var3 == 15) {
               if (this.aNk != null && !this.aNk.isEmpty()) {
                  this.aEd = (this.aEd + 1) % this.aNk.size();
               }

               return true;
            }

            if (var3 == 200) {
               if (this.uZ() > 9) {
                  this.vh();
                  return true;
               }

               if (this.aNk != null && !this.aNk.isEmpty()) {
                  this.aEd = (this.aEd - 1 + this.aNk.size()) % this.aNk.size();
               }

               return true;
            }

            if (var3 == 208) {
               if (this.uZ() > 9) {
                  this.vi();
                  return true;
               }

               if (this.aNk != null && !this.aNk.isEmpty()) {
                  this.aEd = (this.aEd + 1) % this.aNk.size();
               }

               return true;
            }

            if (var3 == 203) {
               if (this.aNk != null && !this.aNk.isEmpty()) {
                  this.aEd = (this.aEd - 1 + this.aNk.size()) % this.aNk.size();
               }

               return true;
            }

            if (var3 == 205) {
               if (this.aNk != null && !this.aNk.isEmpty()) {
                  this.aEd = (this.aEd + 1) % this.aNk.size();
               }

               return true;
            }
         }

         if (var3 == 1) {
            if (this.aNi) {
               this.aX();
               return true;
            } else {
               return false;
            }
         } else if (this.aNi && var3 >= 2 && var3 <= 10) {
            int var5 = var3 - 2;
            if (var5 < this.aNk.size()) {
               this.a(var1, this.aNm + var5);
            }

            return true;
         } else if (var3 == 14) {
            if (!this.aNi) {
               return false;
            } else {
               if (!this.aNj.isEmpty()) {
                  this.aNj = this.aNj.substring(0, this.aNj.length() - 1);
                  if (this.aNj.isEmpty()) {
                     this.aX();
                  } else {
                     this.vf();
                  }
               } else {
                  this.aX();
               }

               return true;
            }
         } else if (var3 != 57 && var3 != 28) {
            if (n(var2)) {
               char var4 = Character.toLowerCase(var2);
               this.ve();
               this.aNj = this.aNj + var4;
               this.vf();
               return true;
            } else if (this.aNi && var2 != 0 && !Character.isISOControl(var2)) {
               if (!this.aNk.isEmpty()) {
                  this.a(var1, this.aNm + this.aEd);
               } else if (!this.aNj.isEmpty()) {
                  var1.bW(this.aNj);
                  this.aX();
               }

               return false;
            } else {
               return false;
            }
         } else if (!this.aNi) {
            return false;
         } else {
            if (!this.aNk.isEmpty()) {
               this.a(var1, this.aNm + this.aEd);
            } else {
               var1.bW(this.aNj);
               this.aX();
            }

            return true;
         }
      }
   }

   private void ve() {
      if (!this.aNi) {
         this.aNi = true;
         this.aNj = "";
         this.aNk = Collections.emptyList();
         this.aNl = Collections.emptyList();
         this.aNm = 0;
         this.aEd = 0;
      }
   }

   private void vf() {
      if (this.aNi) {
         String var1 = this.aNj.toLowerCase(Locale.ROOT);
         ArrayList var2 = new ArrayList<>(this.aNf.s(var1, 64));
         this.aNl = var2;
         this.aNm = 0;
         this.aNk = this.vg();
         this.aEd = 0;
      }
   }

   private List<String> vg() {
      if (this.aNl != null && !this.aNl.isEmpty()) {
         int var1 = Math.max(0, Math.min(this.aNm, this.aNl.size() - 1));
         int var2 = Math.min(this.aNl.size(), var1 + 9);
         return var1 >= var2 ? Collections.emptyList() : this.aNl.subList(var1, var2);
      } else {
         return Collections.emptyList();
      }
   }

   private boolean vh() {
      if (!this.aNi) {
         return false;
      } else {
         int var1 = this.uZ();
         if (var1 <= 9) {
            return false;
         } else {
            int var2 = Math.max(0, this.aNm - 9);
            if (var2 == this.aNm) {
               return false;
            } else {
               this.aNm = var2;
               this.aNk = this.vg();
               this.aEd = Math.min(this.aEd, Math.max(0, this.aNk.size() - 1));
               return true;
            }
         }
      }
   }

   private boolean vi() {
      if (!this.aNi) {
         return false;
      } else {
         int var1 = this.uZ();
         if (var1 <= 9) {
            return false;
         } else {
            int var2 = Math.max(0, (var1 - 1) / 9 * 9);
            int var3 = Math.min(var2, this.aNm + 9);
            if (var3 == this.aNm) {
               return false;
            } else {
               this.aNm = var3;
               this.aNk = this.vg();
               this.aEd = Math.min(this.aEd, Math.max(0, this.aNk.size() - 1));
               return true;
            }
         }
      }
   }

   private void a(agw var1, int var2) {
      if (this.aNi) {
         if (this.aNl != null && !this.aNl.isEmpty()) {
            int var3 = Math.max(0, Math.min(var2, this.aNl.size() - 1));
            String var4 = this.aNl.get(var3);
            String var5 = this.aNj == null ? "" : this.aNj.toLowerCase(Locale.ROOT);
            var1.bW(var4);
            if (!var5.isEmpty() && var4 != null && !var4.isEmpty()) {
               ahi.vl().D(var5, var4);
            }

            this.aX();
         }
      }
   }

   private static boolean n(char var0) {
      return var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z';
   }
}
