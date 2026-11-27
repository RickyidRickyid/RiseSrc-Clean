package net.optifine.expr;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.bt;

public enum k {
   elq(10, f.ele, "+", new f[]{f.ele, f.ele}),
   elr(10, f.ele, "-", new f[]{f.ele, f.ele}),
   els(11, f.ele, "*", new f[]{f.ele, f.ele}),
   elt(11, f.ele, "/", new f[]{f.ele, f.ele}),
   elu(11, f.ele, "%", new f[]{f.ele, f.ele}),
   elv(12, f.ele, "neg", new f[]{f.ele}),
   elw(f.ele, "pi", new f[0]),
   elx(f.ele, "sin", new f[]{f.ele}),
   ely(f.ele, "cos", new f[]{f.ele}),
   elz(f.ele, "asin", new f[]{f.ele}),
   elA(f.ele, "acos", new f[]{f.ele}),
   elB(f.ele, "tan", new f[]{f.ele}),
   elC(f.ele, "atan", new f[]{f.ele}),
   elD(f.ele, "atan2", new f[]{f.ele, f.ele}),
   elE(f.ele, "torad", new f[]{f.ele}),
   elF(f.ele, "todeg", new f[]{f.ele}),
   elG(f.ele, "min", new t().b(f.ele).c(f.ele)),
   elH(f.ele, "max", new t().b(f.ele).c(f.ele)),
   elI(f.ele, "clamp", new f[]{f.ele, f.ele, f.ele}),
   elJ(f.ele, "abs", new f[]{f.ele}),
   elK(f.ele, "floor", new f[]{f.ele}),
   elL(f.ele, "ceil", new f[]{f.ele}),
   elM(f.ele, "exp", new f[]{f.ele}),
   elN(f.ele, "frac", new f[]{f.ele}),
   elO(f.ele, "log", new f[]{f.ele}),
   elP(f.ele, "pow", new f[]{f.ele, f.ele}),
   elQ(f.ele, "random", new f[0]),
   elR(f.ele, "round", new f[]{f.ele}),
   elS(f.ele, "signum", new f[]{f.ele}),
   elT(f.ele, "sqrt", new f[]{f.ele}),
   elU(f.ele, "fmod", new f[]{f.ele, f.ele}),
   elV(f.ele, "time", new f[0]),
   elW(f.ele, "if", new t().b(f.elg, f.ele).c(f.elg, f.ele).d(f.ele)),
   elX(12, f.elg, "!", new f[]{f.elg}),
   elY(3, f.elg, "&&", new f[]{f.elg, f.elg}),
   elZ(2, f.elg, "||", new f[]{f.elg, f.elg}),
   ema(8, f.elg, ">", new f[]{f.ele, f.ele}),
   emb(8, f.elg, ">=", new f[]{f.ele, f.ele}),
   emc(8, f.elg, "<", new f[]{f.ele, f.ele}),
   emd(8, f.elg, "<=", new f[]{f.ele, f.ele}),
   eme(7, f.elg, "==", new f[]{f.ele, f.ele}),
   emf(7, f.elg, "!=", new f[]{f.ele, f.ele}),
   emg(7, f.elg, "between", new f[]{f.ele, f.ele, f.ele}),
   emh(7, f.elg, "equals", new f[]{f.ele, f.ele, f.ele}),
   emi(f.elg, "in", new t().b(f.ele).c(f.ele).d(f.ele)),
   emj(f.ele, "smooth", new t().b(f.ele).c(f.ele).jx(4)),
   emk(f.elg, "true", new f[0]),
   eml(f.elg, "false", new f[0]),
   emm(f.elf, "vec2", new f[]{f.ele, f.ele}),
   emn(f.elf, "vec3", new f[]{f.ele, f.ele, f.ele}),
   emo(f.elf, "vec4", new f[]{f.ele, f.ele, f.ele, f.ele});

   private int emp;
   private f emq;
   private String gK;
   private r emr;
   public static k[] ems = values();
   private static final Map<Integer, Float> emt = new HashMap<>();

   private k(f var3, String var4, f[] var5) {
   }

   private k(int var3, f var4, String var5, f[] var6) {
   }

   private k(f var3, String var4, r var5) {
   }

   private k(int var3, f var4, String var5, r var6) {
      this.emp = var3;
      this.emq = var4;
      this.gK = var5;
      this.emr = var6;
   }

   public String getName() {
      return this.gK;
   }

   public int aDk() {
      return this.emp;
   }

   public f aDc() {
      return this.emq;
   }

   public r aDl() {
      return this.emr;
   }

   public int a(l[] var1) {
      return this.emr.b(var1).length;
   }

   public f[] b(l[] var1) {
      return this.emr.b(var1);
   }

   public float c(l[] var1) {
      switch (this) {
         case elq:
            return a(var1, 0) + a(var1, 1);
         case elr:
            return a(var1, 0) - a(var1, 1);
         case els:
            return a(var1, 0) * a(var1, 1);
         case elt:
            return a(var1, 0) / a(var1, 1);
         case elu:
            float var2 = a(var1, 0);
            float var3 = a(var1, 1);
            return var2 - var3 * (float)((int)(var2 / var3));
         case elv:
            return -a(var1, 0);
         case elw:
            return bt.dCj;
         case elx:
            return bt.bx(a(var1, 0));
         case ely:
            return bt.bB(a(var1, 0));
         case elz:
            return net.optifine.util.z.cn(a(var1, 0));
         case elA:
            return net.optifine.util.z.co(a(var1, 0));
         case elB:
            return (float)Math.tan((double)a(var1, 0));
         case elC:
            return (float)Math.atan((double)a(var1, 0));
         case elD:
            return (float)bt.z((double)a(var1, 0), (double)a(var1, 1));
         case elE:
            return net.optifine.util.z.cq(a(var1, 0));
         case elF:
            return net.optifine.util.z.cp(a(var1, 0));
         case elG:
            return this.d(var1);
         case elH:
            return this.e(var1);
         case elI:
            return bt.I(a(var1, 0), a(var1, 1), a(var1, 2));
         case elJ:
            return bt.bz(a(var1, 0));
         case elK:
            return (float)bt.bL(a(var1, 0));
         case elL:
            return (float)bt.bM(a(var1, 0));
         case elM:
            return (float)Math.exp((double)a(var1, 0));
         case elN:
            return (float)bt.aN((double)a(var1, 0));
         case elO:
            return (float)Math.log((double)a(var1, 0));
         case elP:
            return (float)Math.pow((double)a(var1, 0), (double)a(var1, 1));
         case elQ:
            return (float)Math.random();
         case elR:
            return (float)Math.round(a(var1, 0));
         case elS:
            return Math.signum(a(var1, 0));
         case elT:
            return bt.bK(a(var1, 0));
         case elU:
            float var4 = a(var1, 0);
            float var5 = a(var1, 1);
            return var4 - var5 * (float)bt.bL(var4 / var5);
         case elV:
            net.minecraft.client.d var6 = net.minecraft.client.d.BL();
            net.minecraft.client.multiplayer.j var7 = var6.bkd;
            if (var7 == null) {
               return 0.0F;
            }

            return (float)(var7.getTotalWorldTime() % 24000L) + net.minecraft.src.a.caw;
         case elW:
            int var8 = (var1.length - 1) / 2;

            for (int var14 = 0; var14 < var8; var14++) {
               int var15 = var14 * 2;
               if (b(var1, var15)) {
                  return a(var1, var15 + 1);
               }
            }

            return a(var1, var8 * 2);
         case elX:
         case elY:
         case elZ:
         case ema:
         case emb:
         case emc:
         case emd:
         case eme:
         case emf:
         case emg:
         case emh:
         case emi:
         default:
            net.minecraft.src.a.warn("Unknown function type: " + this);
            return 0.0F;
         case emj:
            int var9 = (int)a(var1, 0);
            float var10 = a(var1, 1);
            float var11 = var1.length > 2 ? a(var1, 2) : 1.0F;
            float var12 = var1.length > 3 ? a(var1, 3) : var11;
            return net.optifine.shaders.uniform.q.b(var9, var10, var11, var12);
      }
   }

   private float d(l[] var1) {
      if (var1.length == 2) {
         return Math.min(a(var1, 0), a(var1, 1));
      } else {
         float var2 = a(var1, 0);

         for (int var3 = 1; var3 < var1.length; var3++) {
            float var4 = a(var1, var3);
            if (var4 < var2) {
               var2 = var4;
            }
         }

         return var2;
      }
   }

   private float e(l[] var1) {
      if (var1.length == 2) {
         return Math.max(a(var1, 0), a(var1, 1));
      } else {
         float var2 = a(var1, 0);

         for (int var3 = 1; var3 < var1.length; var3++) {
            float var4 = a(var1, var3);
            if (var4 > var2) {
               var2 = var4;
            }
         }

         return var2;
      }
   }

   private static float a(l[] var0, int var1) {
      o var2 = (o)var0[var1];
      return var2.aDd();
   }

   public boolean f(l[] var1) {
      switch (this) {
         case elX:
            return !b(var1, 0);
         case elY:
            return b(var1, 0) && b(var1, 1);
         case elZ:
            return b(var1, 0) || b(var1, 1);
         case ema:
            return a(var1, 0) > a(var1, 1);
         case emb:
            return a(var1, 0) >= a(var1, 1);
         case emc:
            return a(var1, 0) < a(var1, 1);
         case emd:
            return a(var1, 0) <= a(var1, 1);
         case eme:
            return a(var1, 0) == a(var1, 1);
         case emf:
            return a(var1, 0) != a(var1, 1);
         case emg:
            float var2 = a(var1, 0);
            return var2 >= a(var1, 1) && var2 <= a(var1, 2);
         case emh:
            float var3 = a(var1, 0) - a(var1, 1);
            float var4 = a(var1, 2);
            return Math.abs(var3) <= var4;
         case emi:
            float var5 = a(var1, 0);

            for (int var6 = 1; var6 < var1.length; var6++) {
               float var7 = a(var1, var6);
               if (var5 == var7) {
                  return true;
               }
            }

            return false;
         case emj:
         default:
            net.minecraft.src.a.warn("Unknown function type: " + this);
            return false;
         case emk:
            return true;
         case eml:
            return false;
      }
   }

   private static boolean b(l[] var0, int var1) {
      m var2 = (m)var0[var1];
      return var2.aDf();
   }

   public float[] g(l[] var1) {
      switch (this) {
         case emm:
            return new float[]{a(var1, 0), a(var1, 1)};
         case emn:
            return new float[]{a(var1, 0), a(var1, 1), a(var1, 2)};
         case emo:
            return new float[]{a(var1, 0), a(var1, 1), a(var1, 2), a(var1, 3)};
         default:
            net.minecraft.src.a.warn("Unknown function type: " + this);
            return null;
      }
   }

   public static k ik(String var0) {
      for (int var1 = 0; var1 < ems.length; var1++) {
         k var2 = ems[var1];
         if (var2 != null && var2.getName() != null && var2.getName().equals(var0)) {
            return var2;
         }
      }

      return null;
   }
}
