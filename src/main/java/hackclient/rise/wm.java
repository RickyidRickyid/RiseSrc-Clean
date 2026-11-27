package hackclient.rise;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

public class wm implements ahk, aeh {
   public Set<String> ayE;
   @EventLink
   public dk<Event_fj> ayL;
   public String ayG;
   @EventLink
   public dk<ej> ayJ;
   public static long ayB = 750L;
   public List<zg> ayC = new ArrayList<>();
   public rip.vantage.commons.util.time.a ayF;
   public boolean ayI;
   @EventLink
   public dk<Event_dq> ayK;
   private static int[] _obf_55;
   public long ayH;
   public static boolean ayA = false;
   public List<zg> ayD = new ArrayList<>();
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   @Generated
   public rip.vantage.commons.util.time.a nC() {
      return this.ayF;
   }

   public void au(String var1) {
      Object[] var10 = new Object[8];
      long[] var11 = new long[8];
      var10[3] = StringUtils.trimToEmpty(var1);
      if (!((String)var10[3]).isEmpty()) {
         long var12 = System.currentTimeMillis();
         var11[6] = var12;
         if (!((String)var10[3]).equals(this.ayG) || var11[6] - this.ayH > 750L) {
            this.ayG = (String)var10[3];
            this.ayH = var11[6];
            var10[4] = this.ayD.iterator();

            while (((Iterator)var10[4]).hasNext()) {
               var10[7] = (zg)((Iterator)var10[4]).next();
               if ((zg)var10[7] instanceof zh) {
                  ((zh)((zg)var10[7])).ar((String)var10[3]);
               }
            }
         }
      }
   }

   public void a(zg var1) {
      this.ayC.add(var1);
      a.a.e().b(var1);
   }

   @Generated
   public String ow() {
      return this.ayG;
   }

   public wm() {
      this.ayE = ConcurrentHashMap.newKeySet();
      this.ayF = new rip.vantage.commons.util.time.a();
      this.ayG = "";
      this.ayJ = this::f;
      this.ayK = this::c;
      this.ayL = this::h;
   }

   @Generated
   public List<zg> ot() {
      return this.ayC;
   }

   public void init() {
      a.a.e().b(this);
      if (!this.os()) {
         this.ayI = false;
      } else {
         this.a(new zj());
         this.a(new zo());
         this.b(new zl());
         this.b(new zk());
         this.b(new zn());
         this.b(new zi());
         this.b(new zp());
         this.b(new zq());
         this.b(new zm());
      }
   }

   @Generated
   public dk<Event_dq> oA() {
      return this.ayK;
   }

   public void h(Event_fj var1) {
      Object[] var3 = new Object[1];
      if (this.os()) {
         if (var1.ds() instanceof net.minecraft.network.play.client.b) {
            var3[0] = var1.ds();
            this.au(((net.minecraft.network.play.client.b)var3[0]).getMessage());
         }
      }
   }

   static {
      o0Oo000O0oO();
   }

   @Generated
   public dk<ej> oz() {
      return this.ayJ;
   }

   @Generated
   public dk<Event_fj> oB() {
      return this.ayL;
   }

   @Generated
   public boolean oy() {
      return this.ayI;
   }

   public void as(String var1) {
      Object[] var4 = new Object[2];
      if (this.os()) {
         var4[1] = rip.vantage.util.a.kX(var1);
         if ((String)var4[1] != null) {
            rip.vantage.util.a.aN((String)var4[1], var1);
         }
      }
   }

   @Generated
   public Set<String> ov() {
      return this.ayE;
   }

   private static void o0Oo000O0oO() {
      _obf_55 = new int[54];
      _obf_55[23] = -95;
      _obf_55[45] = -1;
      _obf_55[51] = -1;
      _obf_55[50] = 57;
      _obf_55[41] = 39;
      _obf_55[12] = -31;
      _obf_55[20] = 799063683;
      _obf_55[40] = -134;
      _obf_55[30] = -31;
      _obf_55[48] = -1;
      _obf_55[29] = 31;
      _obf_55[7] = 536870923;
      _obf_55[9] = 3;
      _obf_55[38] = 19;
      _obf_55[5] = -121;
      _obf_55[18] = 1;
      _obf_55[15] = -1;
      _obf_55[43] = -61;
      _obf_55[31] = -83;
      _obf_55[13] = -1926714301;
      _obf_55[53] = -1;
      _obf_55[47] = 27;
      _obf_55[17] = 33;
      _obf_55[36] = 29884416;
      _obf_55[0] = -652400097;
      _obf_55[10] = 29;
      _obf_55[44] = 1;
      _obf_55[37] = 13;
      _obf_55[32] = -4194305;
      _obf_55[19] = -1473577003;
      _obf_55[52] = -69;
      _obf_55[1] = 79;
      _obf_55[26] = 5;
      _obf_55[21] = 17;
      _obf_55[11] = 282132749;
      _obf_55[42] = 33;
      _obf_55[4] = 41;
      _obf_55[25] = 1552397334;
      _obf_55[24] = 652835029;
      _obf_55[22] = 15;
      _obf_55[14] = -55;
      _obf_55[33] = -1;
      _obf_55[3] = 168;
      _obf_55[35] = 17;
      _obf_55[8] = 11;
      _obf_55[6] = 87;
      _obf_55[39] = 57;
      _obf_55[28] = 1;
      _obf_55[46] = 5;
      _obf_55[27] = 27;
      _obf_55[16] = 33;
      _obf_55[2] = 111;
      _obf_55[49] = 12;
      _obf_55[34] = 15;
   }

   public boolean os() {
      return true;
   }

   public void b(zg var1) {
      this.ayD.add(var1);
      a.a.e().b(var1);
   }

   public void f(ej var1) {
      if (!this.os()) {
         this.ayI = false;
      } else {
         if (this.ayF.T(10000L)) {
            aQf.execute(() -> {
               Object[] var8 = new Object[7];
               long[] var9 = new long[7];
               long var10 = -4354823331696835966L;
               var9[1] = var10;
               var10 = var9[1] ^ ((long)0 << 32 ^ var9[1]) & -4294967296L;
               var9[1] = var10;
               var8[6] = this.ayC.iterator();

               while (((Iterator)var8[6]).hasNext()) {
                  var8[5] = (zg)((Iterator)var8[6]).next();
                  if (((zg)var8[5]).or()) {
                     var10 = var9[1] ^ (4294967296L ^ var9[1]) & -4294967296L;
                     var9[1] = var10;
                     this.c(((zg)var8[5]).getReason(), false);
                     break;
                  }
               }

               var8[6] = this.ayD.iterator();

               while (((Iterator)var8[6]).hasNext()) {
                  var8[5] = (zg)((Iterator)var8[6]).next();
                  if (((zg)var8[5]).or()) {
                     this.c(((zg)var8[5]).getReason(), true);
                  }
               }

               this.ayI = ((int)(var9[1] >>> 32)) != 0;
            });
            this.ayF.aX();
         }
      }
   }

   @Generated
   public List<zg> ou() {
      return this.ayD;
   }

   @Generated
   public long ox() {
      return this.ayH;
   }

   public void c(Event_dq var1) {
      if (this.os()) {
         this.au(var1.getMessage());
      }
   }

   public void at(String var1) {
      this.c(var1, true);
   }

   public void c(String var1, boolean var2) {
      if (this.os()) {
         if (!StringUtils.isBlank(var1) && this.ayE.add(var1)) {
            this.as(var1);
         }
      }
   }
}
