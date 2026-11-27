package hackclient.rise;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.awt.Color;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ac;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.combat.killaura.name", "Aura", "Force Field"},
   description = "module.combat.killaura.description",
   category = Category.COMBAT
)
public class KillAuraModule extends gj {
   public BooleanModeValue lX;
   @EventLink
   public dk<ej> oR;
   public BooleanValue mw;
   public int or;
   public BooleanValue mn;
   @EventLink
   public dk<fh> oS;
   public int oC;
   public int nY;
   public NumberValue mk;
   public BooleanValue nI;
   public NumberValue nc;
   public float ol;
   public BooleanValue nC;
   public NumberValue mm;
   public NumberValue nm;
   public static boolean mD;
   public BooleanModeValue mP;
   public BooleanValue mr;
   public static String O0OoOO0OOOOO;
   public BooleanValue nK;
   public BooleanValue mQ;
   public static String _obf_12;
   public static String oooO00ooO0;
   public BooleanValue mx;
   public BooleanModeValue mV;
   public NumberValue nf;
   @EventLink
   public dk<Event_ek> oU;
   public int mJ;
   public NumberValue ng;
   public BooleanValue nN;
   public static String Oo0o00000O00;
   public boolean oH;
   public int ov;
   public static String oO0O0O0OOO0O;
   @EventLink(
      cH = 3
   )
   public dk<Event_fx> oX;
   public BooleanValue no;
   public static String o0o000o0O0o0;
   public static String OO000ooO00;
   public static String oO000O00OO00;
   public NumberValue nu;
   public NumberValue nb;
   public static String oOoo00Ooo0;
   public NumberValue ns;
   @EventLink
   public dk<Event_eh> oW;
   public static String _obf_13;
   public double mL;
   public static String oo0O0o0OOo0O;
   public BooleanValue mh;
   public static String o00o0000o0;
   public BooleanValue mO;
   public BooleanValue mU;
   public static boolean nU;
   public BooleanValue mt;
   public NumberValue ni;
   public NumberValue mX;
   public BooleanValue md;
   public int og;
   public static String _obf_14;
   public Random of;
   public static String o0o0000o00;
   public rip.vantage.commons.util.time.a nQ;
   @EventLink
   public dk<ft> pf;
   public List<EntityLivingBase> nX;
   public static String o0000000O000;
   @EventLink(
      cH = 3
   )
   public dk<Event_fj> oY;
   public static String oOoO00OoO0;
   public static String ooo00oo0Ooo0;
   public BooleanModeValue mg;
   public String mG;
   public BooleanValue nO;
   public static String ooOo00oOo0;
   @EventLink
   public dk<Event_en> pe;
   public static String[] OoOO0o0OO0 = new String[1];
   public String nG;
   public static String _obf_15;
   public Map<Entity, Integer> oN;
   public BoundsNumberValue ml;
   public static String OOOo0ooo00;
   public int oh;
   public static boolean nS;
   public long oz;
   public static String _obf_16;
   public NumberValue nl;
   public static String O0o00oOo00;
   public aej<EntityLivingBase> oM;
   public int oA;
   @EventLink
   public dk<Event_eb> oZ;
   public static String oo0000o000;
   public NumberValue np;
   public static String oooo00ooo0;
   public Vector3d ot;
   public static String _obf_17;
   public BoundsNumberValue lW;
   public static float oj;
   public static String oOOo00OOo0;
   public NumberValue nt;
   public boolean oG;
   @EventLink
   public dk<Event_dr> pa;
   public BooleanValue lZ;
   public int oq;
   public NumberValue nn;
   public BooleanValue nJ;
   public static String _obf_18;
   public NumberValue mZ;
   public static String o00O0000O0;
   public afq oQ;
   public NumberValue mj;
   public BooleanValue my;
   public Vector2f nv;
   public BooleanValue nB;
   public static String o0OO00OOO0OO;
   public Queue<Packet<?>> nP;
   public rip.vantage.commons.util.time.a nR;
   public Vector3d os;
   public long ow;
   public BooleanValue nF;
   public int ox;
   public static String o0oO00oOO0oO;
   public boolean oy;
   public Entity mK;
   public int hV;
   public EntityLivingBase jF;
   public BooleanValue mS;
   public boolean mE;
   public boolean oK;
   public NumberValue ne;
   public long nV;
   public NumberValue mq;
   public float om;
   public NumberValue nh;
   @EventLink
   public dk<Event_fs> oV;
   public static String Oo000o0000;
   public static String o0O000O0O0O0;
   public BooleanValue nz;
   public static String _obf_19;
   public BooleanValue nA;
   public int mH;
   public BooleanValue mb;
   public float on;
   public BooleanValue me;
   public static Object[] O00O0oO0O0 = new Object[356];
   public BooleanValue mR;
   public static String o0O0000O00;
   public int oD;
   public int nZ;
   public NumberValue nr;
   public int mA;
   public static String oo000o00Oo00;
   public static String oOoO0OoOOOoO;
   public static String[] _obf_20 = new String[4];
   @EventLink
   public dk<Event_ed> pc;
   public static String oO00O0OO0ooO;
   public static String ooOO0oOOOoOO;
   public net.minecraft.util.ce mT;
   public static Object[] _obf_21;
   public float ok;
   public BooleanModeValue mf;
   public float oB;
   public boolean od;
   public BooleanValue ma;
   public static String ooO00oO0OoO0;
   public NumberValue mi;
   public static String oooO0ooOOooO;
   public NumberValue mW;
   public NumberValue mY;
   public static String o00O000OO00O;
   public Vector2f op;
   public int oc;
   public int oE;
   public BooleanValue lY;
   public List<EntityLivingBase> oO;
   public Vector3d ou;
   public int oJ;
   public boolean oL;
   public BooleanValue nw;
   public float oo;
   public boolean oe;
   public BooleanValue nH;
   public BooleanValue ny;
   public BooleanValue mv;
   public int mC;
   public BooleanValue nq;
   public static String O0O00oOO00;
   @EventLink
   public dk<Event_eo> pd;
   public boolean nW;
   public static String _obf_22;
   public static Object ooOO00oOO0;
   public BooleanModeValue lV;
   public static String oOO00OO0OOO0;
   public static String o0Oo000O0oO;
   public NumberValue na;
   public static String _obf_23;
   public BooleanValue ms;
   public int oa;
   public boolean mM;
   public static String oO0000O000;
   public static String OOoO0oo0O0;
   public static String _obf_24;
   public boolean oF;
   public gv mF;
   public static String Oooo0o0oo0;
   public static String OOoo0oo0o0;
   public NumberValue nj;
   public BooleanValue nD;
   public static boolean cK;
   public ModeValue<cb> mu;
   public BooleanValue nE;
   public int ob;
   public boolean oI;
   public static String _obf_25;
   public static String OooO0o0oO0;
   public Vector2f mI;
   public afq oP;
   public BooleanValue mp;
   public static String oOo00Oo0OOo0;
   public BooleanModeValue mN;
   public static String _obf_26;
   @EventLink(
      cH = 3
   )
   public dk<Event_ek> oT;
   public static boolean nT;
   public static String O00o0oO0o0;
   public NumberValue nd;
   public boolean mB;
   public BooleanValue mz;
   public BooleanValue nM;
   public BoundsNumberValue mo;
   public NumberValue nk;
   public static String OoOo0o0Oo0;
   public BooleanValue nL;
   public BooleanValue nx;
   public static String oOOO0OOOOOOO;
   @EventLink
   public dk<Event_ee> pb;
   public static float oi;
   private static int OOOO0ooooO;
   private static boolean _obf_27;

   public void d(EntityLivingBase var1) {
      if (var1 != null) {
         this.b(new net.minecraft.util.ce(var1, var1.aQ(1.0F)));
      }
   }

   public static boolean d(double var0, EntityLivingBase var2) {
      return (double)aHu.bki.T((Entity)var2) <= var0;
   }

   public boolean gf() {
      return this.lX.xq().getName().equals("None") || this.lX.xq().getName().equals((String)O00O0oO0O0[143]);
   }

   public void f(ft var1) {
      Object[] var54 = new Object[52];
      long[] var55 = new long[52];
      if (this.mn.xq() && !(this.mm.xq().doubleValue() >= 360.0) || this.mv.xq()) {
         long var56 = Double.doubleToRawLongBits(this.mm.xq().doubleValue());
         var55[2] = var56;
         int var10000 = var1.dz().getScaledWidth();
         var56 = 1715622146191756968L;
         var55[44] = var56;
         var56 = var55[44] ^ ((long)var10000 << 32 ^ var55[44]) & -4294967296L;
         var55[44] = var56;
         var10000 = var1.dz().getScaledHeight();
         var56 = -718411330108766255L;
         var55[10] = var56;
         var56 = var55[10] ^ ((long)var10000 << 32 ^ var55[10]) & -4294967296L;
         var55[10] = var56;
         var56 = (long)Float.floatToRawIntBits((float)((int)(var55[44] >>> 32)) / 2.0F);
         var55[5] = var56;
         var56 = (long)Float.floatToRawIntBits((float)((int)(var55[10] >>> 32)) / 2.0F);
         var55[42] = var56;
         var54[37] = this.jF;
         var56 = Double.doubleToRawLongBits(0.0);
         var55[22] = var56;
         var56 = var55[10] ^ (0L ^ var55[10]) & 4294967295L;
         var55[10] = var56;
         if ((EntityLivingBase)var54[37] == null) {
            var56 = Double.doubleToRawLongBits(Double.MAX_VALUE);
            var55[20] = var56;
            var56 = Double.doubleToRawLongBits(this.mj.xq().doubleValue() + 3.0);
            var55[26] = var56;
            var54[0] = aHu.bkd.dGi.iterator();

            while (((Iterator)var54[0]).hasNext()) {
               var54[14] = (Entity)((Iterator)var54[0]).next();
               if ((Entity)var54[14] instanceof EntityLivingBase && (Entity)var54[14] != aHu.bki) {
                  var54[47] = (EntityLivingBase)((Entity)var54[14]);
                  if (!((EntityLivingBase)var54[47]).cvw && (!((EntityLivingBase)var54[47]).isInvisible() || this.nC.xq())) {
                     var56 = Double.doubleToRawLongBits((double)aHu.bki.T((Entity)((EntityLivingBase)var54[47])));
                     var55[32] = var56;
                     if (Double.longBitsToDouble(var55[32]) < Double.longBitsToDouble(var55[20])
                        && Double.longBitsToDouble(var55[32]) <= Double.longBitsToDouble(var55[26])) {
                        var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[32]));
                        var55[20] = var56;
                        var54[37] = (EntityLivingBase)var54[47];
                     }
                  }
               }
            }
         }

         if ((EntityLivingBase)var54[37] != null) {
            var54[20] = ajj.z((EntityLivingBase)var54[37]);
            var56 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(((Vector2f)var54[20]).x - aHu.bki.pn));
            var55[27] = var56;
            var56 = Double.doubleToRawLongBits((double)Float.intBitsToFloat((int)var55[27]));
            var55[22] = var56;
            if (this.jF != null && !this.nX.isEmpty()) {
               if (Double.longBitsToDouble(var55[2]) >= 360.0) {
                  var56 = var55[10] ^ (1L ^ var55[10]) & 4294967295L;
                  var55[10] = var56;
               } else {
                  var56 = var55[10]
                     ^ ((long)((double)Math.abs(Float.intBitsToFloat((int)var55[27])) <= Double.longBitsToDouble(var55[2]) / 2.0 ? 1 : 0) ^ var55[10])
                        & 4294967295L;
                  var55[10] = var56;
               }
            }
         }

         var56 = Double.doubleToRawLongBits((int)var55[10] != 0 ? 16.0 : 10.0);
         var55[20] = var56;
         this.oP.S(Double.longBitsToDouble(var55[20]));
         var56 = (long)Float.floatToRawIntBits((float)this.oP.tp());
         var55[26] = var56;
         var56 = Double.doubleToRawLongBits((EntityLivingBase)var54[37] != null ? Double.longBitsToDouble(var55[22]) : 0.0);
         var55[17] = var56;
         this.oQ.S(Double.longBitsToDouble(var55[17]));
         var56 = Double.doubleToRawLongBits(this.oQ.tp());
         var55[14] = var56;
         GL11.glPushMatrix();
         GL11.glDisable(3553);
         GL11.glEnable(2848);
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         GL11.glLineWidth(1.5F);
         if (this.mn.xq() && Double.longBitsToDouble(var55[2]) < 360.0) {
            var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[2]) / 2.0);
            var55[32] = var56;
            var56 = Double.doubleToRawLongBits(270.0 + Double.longBitsToDouble(var55[14]));
            var55[11] = var56;
            var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[11]) - Double.longBitsToDouble(var55[32]));
            var55[36] = var56;
            var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[11]) + Double.longBitsToDouble(var55[32]));
            var55[34] = var56;
            GL11.glBegin(3);
            var54[39] = this.sj().sk();
            var56 = (long)Float.floatToRawIntBits((int)var55[10] != 0 ? 1.0F : 0.5F);
            var55[51] = var56;
            GL11.glColor4f(
               (float)((Color)var54[39]).getRed() / 255.0F,
               (float)((Color)var54[39]).getGreen() / 255.0F,
               (float)((Color)var54[39]).getBlue() / 255.0F,
               Float.intBitsToFloat((int)var55[51])
            );
            var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[36]));
            var55[33] = var56;

            while (Double.longBitsToDouble(var55[33]) <= Double.longBitsToDouble(var55[34])) {
               var56 = Double.doubleToRawLongBits(Math.toRadians(Double.longBitsToDouble(var55[33])));
               var55[48] = var56;
               var56 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var55[5]) + (float)(Math.cos(Double.longBitsToDouble(var55[48])) * (double)Float.intBitsToFloat((int)var55[26]))
               );
               var55[50] = var56;
               var56 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var55[42]) + (float)(Math.sin(Double.longBitsToDouble(var55[48])) * (double)Float.intBitsToFloat((int)var55[26]))
               );
               var55[35] = var56;
               GL11.glVertex2f(Float.intBitsToFloat((int)var55[50]), Float.intBitsToFloat((int)var55[35]));
               var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[33]) + 2.0);
               var55[33] = var56;
            }

            GL11.glEnd();
         }

         if (this.mv.xq() && this.mu.xq() != cb.gG && this.jF != null && bs.fk != null) {
            var56 = (long)Float.floatToRawIntBits(bs.fk.x);
            var55[32] = var56;
            var56 = Double.doubleToRawLongBits((double)net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var55[32]) - aHu.bki.pn));
            var55[24] = var56;
            var56 = Double.doubleToRawLongBits(270.0 + Double.longBitsToDouble(var55[24]) - 45.0);
            var55[9] = var56;
            var56 = Double.doubleToRawLongBits(270.0 + Double.longBitsToDouble(var55[24]) + 45.0);
            var55[16] = var56;
            var56 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var55[26]) * 0.75F);
            var55[43] = var56;
            GL11.glBegin(3);
            var54[39] = this.sj().sl();
            GL11.glColor4f(
               (float)((Color)var54[39]).getRed() / 255.0F, (float)((Color)var54[39]).getGreen() / 255.0F, (float)((Color)var54[39]).getBlue() / 255.0F, 0.6F
            );
            var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[9]));
            var55[51] = var56;

            while (Double.longBitsToDouble(var55[51]) <= Double.longBitsToDouble(var55[16])) {
               var56 = Double.doubleToRawLongBits(Math.toRadians(Double.longBitsToDouble(var55[51])));
               var55[40] = var56;
               var56 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var55[5]) + (float)(Math.cos(Double.longBitsToDouble(var55[40])) * (double)Float.intBitsToFloat((int)var55[43]))
               );
               var55[29] = var56;
               var56 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var55[42]) + (float)(Math.sin(Double.longBitsToDouble(var55[40])) * (double)Float.intBitsToFloat((int)var55[43]))
               );
               var55[50] = var56;
               GL11.glVertex2f(Float.intBitsToFloat((int)var55[29]), Float.intBitsToFloat((int)var55[50]));
               var56 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[51]) + 2.0);
               var55[51] = var56;
            }

            GL11.glEnd();
         }

         GlStateManager.ul();
         GL11.glDisable(2848);
         GL11.glEnable(3553);
         GL11.glPopMatrix();
         GlStateManager.KJ();
      }
   }

   public boolean fs() {
      return !this.mU.xq();
   }

   public void c(net.minecraft.util.ce var1) {
      if (!aHu.bjS.a(aHu.bki, var1.dCM, var1)) {
         aHu.bjS.b(aHu.bki, var1.dCM);
      }
   }

   @Override
   public void onEnable() {
      this.mB = false;
      this.oD = -1;
      this.oE = -1;
      this.oF = false;
      this.oG = false;
      this.oH = false;
      this.oI = false;
      this.oJ = -1;
      this.oK = aHu.aLB.ckS.RQ();
      this.oL = false;
      this.nY = 0;
      this.oa = 0;
      this.nV = 0L;
      this.mC = -1;
      this.mF = null;
      this.mG = "";
      this.mH = -1;
      this.eY();
      if (this.mb.xq() && Math.random() > 0.7) {
         String var10000 = oO0000O000;
         if (oO0000O000 == null) {
            var10000 = oO0000O000 = "hold right click to autoblock or tu" + "rn off right click to autoblock";
         }

         ChatUtil.b(var10000);
      }
   }

   public boolean gd() {
      return this.lX.xq().getName().equals("None") || this.lX.xq().getName().equals("Fake");
   }

   public boolean gi() {
      return !this.lX.xq().getName().equals("Watchdog");
   }

   public Vector2f a(EntityLivingBase var1, Vector2f var2) {
      Object[] var7 = new Object[4];
      var7[1] = this.i(var1);
      if ((String)var7[1] != null) {
         var7[2] = (String)var7[1];
         this.a("rejected:" + (String)var7[2], this.mF);
         return var2;
      } else {
         this.a("applied", this.mF);
         return new Vector2f(this.mF.pi, var2.getY());
      }
   }

   public boolean fU() {
      return !this.mQ.xq();
   }

   public boolean fu() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean b(AxisAlignedBB var1) {
      return this.a(var1, KillAuraModule::a);
   }

   public boolean ff() {
      return !this.nH.xq();
   }

   public boolean h(EntityLivingBase var1) {
      return this.g(var1) && aHu.bki.ug < 0.0;
   }

   public boolean f(EntityLivingBase var1) {
      return this.i(var1) == null;
   }

   public boolean a(EntityLivingBase var1, gv var2) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (this.h(var1)) {
         return false;
      } else {
         return var1.cxN > 0 ? true : var2.pl >= 120.0 || aHu.bki.T((Entity)var1) <= 2.6F;
      }
   }

   public boolean eX() {
      return this.mr.xq();
   }

   public void a(Vector2f var1, Vector2f var2) {
      long[] var28 = new long[24];
      long var29 = (long)Float.floatToRawIntBits(this.na.xq().floatValue());
      var28[11] = var29;
      if (!(Float.intBitsToFloat((int)var28[11]) <= 0.0F)) {
         var29 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(this.ne.xq().floatValue() / 100.0F, 0.4F, 1.0F));
         var28[2] = var29;
         var29 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var28[11]) * (1.15F - Float.intBitsToFloat((int)var28[2]) * 0.35F));
         var28[23] = var29;
         var29 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(var2.x - var1.x));
         var28[10] = var29;
         var29 = (long)Float.floatToRawIntBits(var2.y - var1.y);
         var28[16] = var29;
         var29 = (long)Float.floatToRawIntBits((float)Math.hypot((double)Float.intBitsToFloat((int)var28[10]), (double)Float.intBitsToFloat((int)var28[16])));
         var28[15] = var29;
         if (!(Float.intBitsToFloat((int)var28[15]) < 9.0F) && !(this.of.nextFloat() * 100.0F > Float.intBitsToFloat((int)var28[23]))) {
            var29 = (long)Float.floatToRawIntBits(this.nb.xq().floatValue());
            var28[9] = var29;
            var29 = (long)Float.floatToRawIntBits(this.nc.xq().floatValue());
            var28[5] = var29;
            var29 = (long)Float.floatToRawIntBits(
               Math.min(Float.intBitsToFloat((int)var28[5]), Math.max(1.5F, Float.intBitsToFloat((int)var28[15]) * Float.intBitsToFloat((int)var28[9])))
            );
            var28[8] = var29;
            var29 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var28[8]) * (0.9F + (1.0F - Float.intBitsToFloat((int)var28[2])) * 0.35F));
            var28[8] = var29;
            var29 = (long)Float.floatToRawIntBits(Math.max(0.001F, Float.intBitsToFloat((int)var28[15])));
            var28[19] = var29;
            var29 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var28[10]) / Float.intBitsToFloat((int)var28[19]));
            var28[0] = var29;
            var29 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var28[16]) / Float.intBitsToFloat((int)var28[19]));
            var28[3] = var29;
            var29 = (long)Float.floatToRawIntBits(-Float.intBitsToFloat((int)var28[3]));
            var28[18] = var29;
            var29 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var28[0]));
            var28[20] = var29;
            var29 = (long)Float.floatToRawIntBits(
               Float.intBitsToFloat((int)var28[8]) + Math.abs(this.b(Float.intBitsToFloat((int)var28[8]) * 0.25F, Float.intBitsToFloat((int)var28[8])))
            );
            var28[12] = var29;
            var29 = (long)Float.floatToRawIntBits(this.b(Float.intBitsToFloat((int)var28[8]) * 0.35F, Float.intBitsToFloat((int)var28[8])));
            var28[13] = var29;
            var29 = (long)Float.floatToRawIntBits(
               var2.x
                  + Float.intBitsToFloat((int)var28[0]) * Float.intBitsToFloat((int)var28[12])
                  + Float.intBitsToFloat((int)var28[18]) * Float.intBitsToFloat((int)var28[13])
            );
            var28[17] = var29;
            var29 = (long)Float.floatToRawIntBits(
               net.minecraft.util.bt.I(
                  var2.y
                     + Float.intBitsToFloat((int)var28[3]) * Float.intBitsToFloat((int)var28[12])
                     + Float.intBitsToFloat((int)var28[20]) * Float.intBitsToFloat((int)var28[13]) * 0.65F,
                  -89.0F,
                  89.0F
               )
            );
            var28[1] = var29;
            this.op = new Vector2f(Float.intBitsToFloat((int)var28[17]), Float.intBitsToFloat((int)var28[1]));
            this.oq = 8 + this.of.nextInt(6);
         }
      }
   }

   public void e(Event_fj var1) {
      Object[] var5 = new Object[3];
      if (!var1.isCancelled()) {
         var5[0] = var1.ds();
         if ((Packet)var5[0] instanceof net.minecraft.network.play.client.m) {
            cK = true;
         } else if ((Packet)var5[0] instanceof net.minecraft.network.play.client.e) {
            cK = false;
         }

         this.d(var1);
      }
   }

   public static double n(EntityLivingBase var0) {
      return (double)var0.cxN;
   }

   public boolean fS() {
      return !this.mU.xq();
   }

   public void eN() {
      if (this.oH) {
         this.oH = false;
         this.r(true);
         super.setEnabled(false);
      }
   }

   public boolean e(double var1, EntityLivingBase var3) {
      return !this.a(var3, var1);
   }

   public void a(Event_ed var1) {
      if (this.lX.xq().getName().equals("Watchdog")
         && this.jF != null
         && aiv.v(this.jF) <= 3.0 + ait.speed()
         && this.mx.xq()
         && this.lY.xq()
         && aHu.bki.ae >= (0 | 229376 >>> 15)) {
         var1.setSlowDown(1.0);
      }
   }

   public static int a(EntityLivingBase var0, EntityLivingBase var1) {
      long[] var9 = new long[6];
      byte var10000 = (byte)(bx.n(var0.yH()) ? 1 : 0);
      long var10 = 8321567676031985462L;
      var9[4] = var10;
      var10 = var9[4] ^ ((long)var10000 ^ var9[4]) & 4294967295L;
      var9[4] = var10;
      var10 = var9[4] ^ ((long)(bx.n(var1.yH()) ? 1 : 0) << 32 ^ var9[4]) & -4294967296L;
      var9[4] = var10;
      if ((int)var9[4] != 0 && (int)(var9[4] >>> 32) == 0) {
         return -1;
      } else {
         return (int)var9[4] == 0 && (int)(var9[4] >>> 32) != 0 ? 1 : 0;
      }
   }

   public void m(EntityLivingBase var1) {
      if (!this.mQ.xq()) {
         this.d(var1);
      }

      this.e(var1);
   }

   public boolean fc() {
      Object[] var4 = new Object[]{this.e(VelocityModule.class), null, null};
      return (VelocityModule)var4[0] != null
         && ((VelocityModule)var4[0]).isEnabled()
         && ((VelocityModule)var4[0]).qR.xq().getName().equals("Grim")
         && Velocity_GrimMode.tS;
   }

   public boolean ge() {
      return !this.lX.xq().getName().equals("None") && !this.lX.xq().getName().equals((String)O00O0oO0O0[289]);
   }

   @Override
   public void setEnabled(boolean var1) {
      if (!var1 && this.isEnabled() && this.eC() && aHu.bki != null && aHu.bkd != null && aHu.BG() != null) {
         this.oH = true;
      } else {
         if (var1) {
            this.oH = false;
         }

         super.setEnabled(var1);
      }
   }

   public Vector3d a(Vector3d var1, AxisAlignedBB var2) {
      long[] var11 = new long[7];
      long var12 = Double.doubleToRawLongBits(Math.max(var2.dwX, Math.min(var1.x, var2.dxa)));
      var11[6] = var12;
      var12 = Double.doubleToRawLongBits(Math.max(var2.dwY, Math.min(var1.y, var2.dxb)));
      var11[5] = var12;
      var12 = Double.doubleToRawLongBits(Math.max(var2.dwZ, Math.min(var1.z, var2.dxc)));
      var11[1] = var12;
      return new Vector3d(Double.longBitsToDouble(var11[6]), Double.longBitsToDouble(var11[5]), Double.longBitsToDouble(var11[1]));
   }

   public static boolean b(aks var0) {
      return var0.getName().equals("Dual Sword");
   }

   public static boolean a(Entry var0) {
      return aHu.bki.aUE - (Integer)var0.getValue() <= 5;
   }

   public void b(Vector2f var1, double var2) {
      Object[] var7 = new Object[3];
      if (var1 != null) {
         var7[0] = aep.a(var1, var2, this.ep(), aHu.bki, this.eo());
         if ((net.minecraft.util.ce)var7[0] != null && ((net.minecraft.util.ce)var7[0]).dCK == net.minecraft.util.cf.dCP) {
            this.mT = (net.minecraft.util.ce)var7[0];
         }
      }
   }

   public void a(Event_fx var1) {
      if (this.jF != null && !this.lX.xq().getName().equals((String)O00O0oO0O0[568328192 >>> 21 | 568328192 << 11]) && this.eZ()) {
         var1.a(net.minecraft.item.a.cXP);
         var1.l(true);
      }
   }

   public boolean eD() {
      return this.eC() || this.oI;
   }

   @Override
   public void onDisable() {
      long[] var8 = new long[6];
      this.oH = false;
      this.oJ = -1;
      this.oL = false;
      this.mB = false;
      this.nP.forEach(ahu::n);
      this.nP.clear();
      bc.dispatch();
      this.jF = null;
      this.mF = null;
      this.mG = "";
      this.mH = -1;
      this.eY();
      if (this.lX.xq().getName().equals("Watchdog 1.8") && nS) {
         String var10000 = OO000ooO00;
         if (OO000ooO00 == null) {
            var10000 = OO000ooO00 = "for Autoblock to work best keep Killaura enabled " + "unless it's necessary to turn off";
         }

         ChatUtil.c(var10000);
      }

      if (this.eC()) {
         this.r(true);
      } else if (this.lX.xq().getName().equals("Watchdog 1.12")) {
         if (!bb.aW()) {
            long var9 = 6481933177337490909L;
            var8[1] = var9;
            var9 = var8[1] ^ ((long)aHu.bjS.bHa << 32 ^ var8[1]) & -4294967296L;
            var8[1] = var9;

            do {
               var9 = var8[1] ^ ((long)ThreadLocalRandom.current().nextInt(8) ^ var8[1]) & 4294967295L;
               var8[1] = var9;
            } while ((int)(var8[1] >>> 32) == (int)var8[1]);

            if (nS && !bu.dj) {
               aHu.BG().u(new net.minecraft.network.play.client.l((int)var8[1]));
               aHu.bjS.bHa = (int)var8[1];
               aHu.BG().u(new net.minecraft.network.play.client.l((int)(var8[1] >>> 32)));
               aHu.bjS.bHa = (int)(var8[1] >>> 32);
               nS = false;
            }
         }
      } else if (this.lX.xq().getName().equals("Watchdog") && !this.mB && !bu.dj && nS) {
         this.eB();
      } else if (!bb.aW()) {
         this.q(false);
      }

      aHu.aLB.ckS.az(false);
      bc.cR = false;
      this.oN.clear();
      this.oO.clear();
      if (this.oI) {
         this.lX.cs("Dual Sword");
         this.oI = false;
      }
   }

   public void eK() {
      if (!this.eC()) {
         this.oG = false;
      } else {
         if (!this.eH()) {
            if (!this.oG) {
               String var10000 = oooO00ooO0;
               if (oooO00ooO0 == null) {
                  var10000 = oooO00ooO0 = "Dual Sword Auto Block requires two swords in your hotbar. Get a" + " second sword.";
               }

               ChatUtil.b(var10000);
               this.oG = true;
            }
         } else {
            this.oG = false;
         }
      }
   }

   public Vector2f a(EntityLivingBase var1, double var2, boolean var4) {
      Object[] var16 = new Object[11];
      long[] var17 = new long[11];
      if (var1 == null) {
         return new Vector2f(aHu.bki.pn, aHu.bki.po);
      } else {
         long var18 = -8371601924103458432L;
         var17[5] = var18;
         var18 = var17[5] ^ ((long)aHu.bki.aUE << 32 ^ var17[5]) & -4294967296L;
         var17[5] = var18;
         if (this.mI != null && this.mJ == (int)(var17[5] >>> 32) && this.mK == var1 && this.mL == var2 && this.mM == var4) {
            return this.mI;
         } else {
            var16[9] = var1.Ve();
            if ((AxisAlignedBB)var16[9] != null && !((AxisAlignedBB)var16[9]).arI()) {
               var18 = (long)Float.floatToRawIntBits(this.ep());
               var17[7] = var18;
               var16[9] = ((AxisAlignedBB)var16[9])
                  .af((double)Float.intBitsToFloat((int)var17[7]), (double)Float.intBitsToFloat((int)var17[7]), (double)Float.intBitsToFloat((int)var17[7]));
               var16[10] = ajj.a(var1, (AxisAlignedBB)var16[9], true, var2, var4, Float.intBitsToFloat((int)var17[7]));
            } else {
               var16[10] = ajj.a(var1, true, var2);
            }

            this.mI = (Vector2f)var16[10];
            this.mJ = (int)(var17[5] >>> 32);
            this.mK = var1;
            this.mL = var2;
            this.mM = var4;
            return (Vector2f)var16[10];
         }
      }
   }

   public Boolean c(Vector2f var1) {
      nU = ajj.a(var1, this.jF, this.mj.xq().doubleValue(), this.eo(), this.ep());
      return nU;
   }

   public boolean ft() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   static {
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      long var25 = 6608514392067370646L;
      var24[1] = var25;
      var25 = var24[1] ^ ((long)0 << 32 ^ var24[1]) & -4294967296L;
      var24[1] = var25;
      String var10000 = OoOO0o0OO0[0];
      if (OoOO0o0OO0[0] == null) {
         String var10001 = _obf_20[0];
         if (_obf_20[0] == null) {
            var23[17] = "僱淭࣮\ueeea菡凜탙죕埗㋓탌\ud7c8髇哂ᶿ붻邲垩➪\ueba6隝斘⮕\uda91蚐斏횈킄鎃潾╻\ue377ꉮ略⥦쁢噘酕Q\uf14d嵏晋⍄콀蜿唺☷숳갪攡Ⱒ묞鴕鈑\u0b0dᄉ蠈嬇⬀\u0cfc叺懶׳\ue5ef딆惽㓾뷺䣰泬⣩Ꮵ雤㫣ﯜ៘釗䃒\u0acf퓋诂䚹諸\uf4b6鎭皨⚥횡斣澟\u0f98\uea94薓厎\u038b욇ꭾ晵⑶ᝲ周魥⍡읝偟䙛Ք뉐兎鍋ᅇ뉃ꐺ阶\uf132섮ꤥ映؝혙鐘椗ᐐ쨌蠋䴆ⴃ쯿럖㯍⯎퇊蟁䮼펹쾵䦷憳ব놨骧䂢ྟ삛궒㢉⦊쪆ꭽ偸\u2d75\ue971魰䡯㝨쩤腣湞쉛\uda57蹎䵅⩆쵂괹洴⤱\ud82d砯甫⠤혠ꄟ訛퀗\ue213丅䬁☂\ue8fe꯵䟰⯭뇩蛨凧⇠폜进䛖㓓엏\ua7e6嫝Ꮮ퓚䫐柌\ud7c9\ueac5迄櫃Ⴜ언碶抲㖯\ud7ab管㮙캚솖ꦍ守펅햁玃轼ࡸᡴ灲㡮㕫홧\ua95e啕\u1756ᝒ艉䙄❁\ud83d眿椻\ud934먰ꐯ昪\ud927̣夕訖␒윎焄餁૽럹곸价⯰წ黫䗦⧣췟떶莲\uf0aeᢪ辡额⢙\ue895骔掓\u058c\uea88ꚇ庂ﹿᑻ譲衮Ѫᑦ罜幘⹕\ud851ꕐ住텈\ue744轃謿㔻\ue737䠩琥\ud926혢딙渔퐑윍䠏挋Є묀ꗿ釻⋷ퟳ듪铦ˢÞ哔䧐\ufbcd량ꗈ䳇變\ue3bc冺嚶\udeb3ᆯꛆ裂諭릺貱䊬\uf6a9\ud9a5ꎤ䦣វ\ud898꺗澒⎏놋颂潹≺멶ꅭ赩\u0b65\ue561荠桟≘ᙔꭓ㽎쥋멇甽㠵ᐶल鬩鐥С\uda1d鬜弛ᨔ퐐꼏渊␇\uea03韺旱៲ᗮ䷤廠훝\ueed9磛㳗⫐\udacc\ua7cb毆ᗃ쮿䆑䂍\uf78e\uec8a鮁恼\u1979\u0e75衴佳\u2e6c\ue068瑦汢쩟ज़筑义왊쑆\ua63d㼸卑\ue931ꨰ㤯ศ\ue324꘣栞픛됗唉鰊퐆\ue202忸軵컱௭藬觨실\u0be0篞蛛ৗ\ue9d3ꋊ廁ૂᲾꢵ鲱⒭ᖩ咫䶧ﮠ\udd9c䪚䚖ᮓ\ue08f喡憝\u009e\udc9a龑涌\u0089쪅莄䊃ⅼ\u0b78鱷鑳᭯쭫鉢轞\udc5a\ue756镍䭈\uf845ࡁ虀㸿\uf538딴串鴯⠫\ude27騞帕⸖\udb12ꬉ䈄ࠁ닽峿迸\uf8f4죰鳯鳫\udce7\uefe3迚濑\uead2웎臅壀잽뮹碻䦷ڰ\ue8ac喪䪦\uf5a3\uda9fꁶ㡭칮왪ꝡ塜⥙ᵕ꽔塓≌่筆婂ᔿ밻谲朩ᠪ\uec26䠜⨘✕\uda11专㈏✈츄䬂諿⋻뿷瓭⫥\uf8e6쏢꧙㗔⃑\udfcd鿌㫋ᣄ쇀ꖿ憺\u07b7\udab3閪媡ﶢ\uee9e겕䂐⎍உ箋掇ﾀ롼굻㥶쭳ꡯ龆誂쁾\ued7a橰⡬쭩뉥筧㭣\u135cꡘꍗ䱒≏퍋絁㤹⸺딶餭䄨ሥ쬡鴠堟⌘\ue914䨒鈏ላ\ue307黾擵ᗶ௲髩嫤\u0ee1닝胜㫛틔\udcd0鿏⫊ﳇ\uecc3䢵宱ಲ몮䲤喠\u139d욙嶛讔Ẑ뾌劊㪆ⶃ쉿腖轒쵎ꥊ䭀㠼쬹\ue335䬷䜳∬밨缦昢ᰟ씛괒䤉ည뼆篼䇸ⷵ짱䳳諬￨웤꿣䃞ᣛ\ue2d7䧉旅ˆૂ꺹⦴ޱྭ亯䒫쪤Ơ芟斚ʗ᎓꞊貆ં\ue07e饵穰ᥭ챩硫摧\uee60ၜ㩚䁖S쉏獥偝⍞텚蕑彌᥉롅꽄䑃᰼켸耷䐲퀯봫瀡⤙ⴚ\uef16砌䌈팅뼁缃旿\u0df8쳴ꇳ觯웫쇧鿞䛕\uf2d6웒軉䷄\uf1c1ʽ鲼䞻δ붰辯䂪\uf0a7\ue5a3ꆚ躖\uf292꺎膅袁\u197d\ue679艸㙷\uf270ꡬ牪恦ݣ\udf5f鸶嬭⌮똪传昜̙\uec15騔弓ᴌ줈鴇㴂⏿\ue4fb僭嫩싪\udbe6竜嫘ﻕ엑ꏐ䗏\u0dc8뫄盂枾ﲻᆷ玭嚥Ҧ쒢榘冔\uee91톍膌㾋ᦄ늀獾赻ٷ롳䉥彡͢뵞鍕浐\uec4d녉靈幇쑀눼漺㬶\uee33య襆䴽מּ뀺䤰戬Ἡ̥ꌤ㼣ⴜ똘縖嘒\uf20f긋鰂巹\u18fa\ue3f6濬㣨ᣥᇡ雠柟⃘싔槒㻎Ë엇䊹䂵톶낲鲩室ᾡຝ窟墛ប뺐鶏厊\uf087얃䵵山ᡲ\ue06e䅤嵠ѝ쑙罛塗᱐덌䉊䉆﵃\udb3f䈑㰍숎\udc0a眀䇼\u0cf9껵瓷懳۬루鯧㛢ໟ쇛苒㟉샊쏆ꂽ㎸ҵ뮱鮰隬효튤辣䶞⊛쾗澍宅ឆ\ue482鹹奴\uf571항ꕬ\u2d6b٤ɠꁟ⽚W뱓硉ぁ⑂ᐾ鄵舱먭똩蔨稧ᜠ\u001c圚倖ԓꈏ阦⼝᨞댚簐䰌\ufb09\ude05꜄茀Ӽꋸ㻶峲웯듫臢菞\uecda헖䋌⿈⟅贈郀㒿\uedb8벴垲⊮Ⴋʧ螞䎕솖뚒颉钅\uf681끽筿奻\uf374뉰㭮嵪뭧\ue563䁕兑\uf852쵎ꝅ偀섽령ꄸ攷\uea30쨬霫\u2d26옣ᔟ緵⋭\uf5ee듪珠埜쏙퇕飔叓琉폈䓆磂\u12bf뺻邲碭ඪ\ue4a6钝⊘➕몑鮐岏\ue388횄箂⩾ﵻ빷鉮⩥੦쩢煘晔ᙑ淚硏剋\uf844홀餿儺\uf837ȳ鴪愡씢ꌞ耕䨐ᔍ뤉ꄈ搇쀀뿼髻䓶퓳믯䬁㣽⇾웺韱僬é쯥䏧旣ￜ律鯗壒\u1acf쟋釂䖹᪺뒶螭䒨ﮥ說璣暟ﺘ뎔銓妎\uea8b쒇畽䝵ᕶ쁲䅨䅤፡\ue75d㉟荘쁔\uda50筎杊ᙇ\ue543診贶쌲쀮ꜥ㜠ᄝ괙蠘㸗\ue110ꀌ砊嬆ă\udcff鯖㏍헎닊绀閽늹좵粷䆳\uf4ac\ue4a8䶦䞢႟횛㊍㢉力ކ鵽學ᅵ\udf71瑳婯❨ꁤ㭢䉞\uf35b앗罍偅왆\ue542甸㐴씱씭㬯搫ᴤ봠鐟☚ȗ옓礉㨁ं\udbfe髵困\uf3ed럩雨藤\ue8e0폜䧚䇖웓헏燥囝῞뫚毐䓌쇉죅胄凃\uebbc풸鞷䦲ឯ벫ꖢ䆙얚횖讍㦈অ\ude81熃彿ὸ르杲坮롫끧襞㭕쭖셒鉉蝅ੁ뀽砿蘸\uf734꠰訯䌪ᜧ넣䬕⌑\u0b12ꌎ〄娀\u05fdﳹ査⇷Ự컬瓪㳦ዣ\uf0df覶⢭Ʈ벪窠䒜▙뾕碗撓ﮌ쎈䮆媂뭿칻鑲䝩\ue66aﭦ瑜ㅘཕ퉑㵓乏ﱈ비鹃⼾봻씷眭严봦諸椘䀔\u0011\udb0d怏䤋\uf404렀鋿嗺\u18f7\udef3珩燥â죞櫔凐ọ뷉曋哇쿀쪼璺㶶ﾳ뺯䗁燁¾ࢺ㶰䒬\uf7a9뺥鲤⦣ẜﶘ䖖䖒\u088fڋ榁剹ｺ\uf676䑬䩨읥핡絣㑟๘퉔齓㭎\ue44bꅇ蔾ⰵ\uef36גּ砨谥\uf721ꄝ䐟褘\ue814\uf610透吊ଇ묃翹忱쇲꣮旤䫠ঢ়꿙瓛䫗\u1ad0훌竊蟇\uefc3즿禕螒Ǝಊ羀罼\ueb79흵罷䭳\uf86cը敦䥢롟륛㡍坉덊牢鸽㰸ἵ븱霰砯Ἠ촤連尞；촗㬉㜅\uf106븂跹藵\ue5f1\udced毯䗫\ue6e4뻠燞勚컗맓櫉軆\ue9c2꾾斴⒰캭꾩銨䦧쒠천粚䮖\uea93ﮏ醦㮝캞ບ鲑躍ಉ뺅檇ⶃɼꥸ瑶䩲᭯롫艢ⱙ讀걖艍䡈롅읁煃㬿\u1c38넴礲笮뤫蠟紝蜚ܖ\ud812舉㸄ᰁ\ud8fd狿㻻ᓴ뗰㫮䗪\ue2e7듣鋚㿑\uf2d2훎賅僀ಽֹ閸䢷\ue9b0튬龫炦Ⴃ뚟鍶灱᙮﹪桠祜\ue259졕煗ㅓᵌ\ud948杆❂ᴿ턻蠲䤩पꬦ蜝崘ጕ꜑訐⼏\udb08딄伂䯾ᏻ폷俩勥ᣦ싢駙仔ˑ짍跌蟈᳄뷀麿➺\uecb7荒璩䦡ຢ첞疔⮐뒍ꖉ涋⊇\ueb80Ѽ橺⥶ၳ땯貆⡽奄칺䱰㭬뵩魥楧Ᵽ\uf05c願艗葓\uf64f\udc4b灁⠹\ued3a븶紬ㄨᄥꐡ眣丟\ued18ꬔ蠓夎ᔋ\udc07觾㳵\ueaf6죲㷨䫤\u0de1쓝㧟巛ዔﻐ滎巊\ue2c7ꯃ檹᮱ல튮覥庠뮝Ι覘⦗ᾐ늌炊來ኃ쉿癕㱍앎J鹁ⴼ\uf139쌵䔷䠳ሬ(阧耣밟\udf1b錒㜉ᄊꌆ珼㷸\u0af5맱旳篯\uf7e8냤濢㓞\uf0db꿗跎叅\ue5c6퓂檸岴춱颭妯咫뾤슠㾞䪚Η\udc93鎊劁ኂ쁾奴印舘ũ陨ᩧꭠ로汚獖ན\ueb4f睥剝﹞쵚牐䵌\ue349Ʌ㩇繃봼뀸锷嘲/\uf32b挡䬙చ꼖㌌∈洞騁簃珿\uf6f8쯴緲\u31ee\udeeb탧矝俕᳖飒拈㓄뻁뺽㺿䆻뎴練㪮↪\uf1a7톣辚↑ᒒ붎碄㶀\uee7d쵹捻噷\u0f70뙬睪桦ﵣꍟ㐱㜭\u082e똪洠⌜밙\uf015訔笓쌌툈〆嘂\uf6ff\uaafb燱䣩ც웦秜㇘໕ꋑ㳓峏마ￄ姂㾾ྻ뒷莮喥Φ廉㲘ᮔ붑ꢍ膌⺋\u0984呂ㅾ\u2e7a\uf577쁳艪ㅡ\udf62빞㕔嵐\uf44dꍉ襈噇\ueb40<㌺䨶ጳ鰯㽁☽ా츺茱ℬ딩픥椧㴣ܜ쀘縖㈒\uef0f鸋甁䟹\udcfa뗶苭䧨\uf6e5뿡㻣募\uedd8쟔糒㏎᷋ꛇ覾⊵ஶ뚲邩㊤\ueda1궝鞜䂛ஔ\uf890疎疊\uea87ꪃ癹䩱ﵲ뽮豥❠\ueb5d덙艘ⵗ\uf750셌彊ᵆ륃옿鈖匍ᄎ쨊踁盼돹공揷㛳뛬탨跧᳢\ufddf샛鋒㋉\uf4caꛆ嶼䞸꺵ꚱ妳㲯\uf6a8ꊤ嶢䶞릛쒗嶍㚅\udd86겂屸㍴덱ꕭ襬\u2d6b퉤쑠轟博\uf757읓譊䡁ൂ쬾攴䄰\ue22d팩末䘧\uf320ꨜ⬚㸖\ude13꜏津圝\uec1eﰚ簐簌\uf609혅锄吃꿼\uaaf8ヶ䣲ۯ훫蟢䇙ך퓖铍终\ue5c5쓁峃䂿\udcb8ꊴ袳殮\ue0ab\uf3a7斝䲕\u0096ﲒ鞉➄\ue081\uf47d衼䡻\ue274큰据穪է쑣㽕獕\uf652텎桄ᵀ\udd3d\ue839猻⨷ରﴬ㈪否\uf123퀟⧱㛭ᓮ췪蟡ボ\uf0d9꧕臔⛓࿌컈濆\u20c2\ueebfꎻ熱䲩\uf0aaꆦ㎜䶘ﲕ\ued91螐䪏ᖈﾄ悂䕾\uef7b흷㭩䩥\ue666덢橘灔ꉑ\uf64d睏╋\uf044\uf040显⼺\ue137젳琩瀥ᘢꘞ朔紐ﰍ섉匋戇뀀\ua6fc電⿶\uddf3짯簅⓽\u0ffe뗺㳰㳬믩헥㛧\u1ae3ᛜ쟘懖⻒볏쓋燁溽\u09baﲶ抬䊨\uf1a5ꊡ沣皟\uee98\uf394貓玎\ueb8b\uf387べ䥵\ue276챲㡨㙤ࡡ콝筟ቛࡔꭐ赏ᅊ끇뭃氹ᴱา옮嬤瘠넝촙琛瘗렐ꨌ樊圆퀃\uf2ff⏑᷍\ue5ceꯊ蓁䞼\ueeb9햵薴コ\uf1acﶨ檦䊢ટ\uf19b薒澍ꮊ쎆穼䍸둵땱葰䱯h걤晢\u125e\uee5b綾㉉❅\ue846흂㘸䘴\ue731줭萬┫Ф꼠㔞ᬚ\ue717댓昉䬁Ђ뛾铵哰\ue7ed\ua7e9棫惧\ueee0\ufadc燚㗖\ueed3껏详⯝\ue9de컚译嗌뇉髅㛇Ⓝ\uedbc鎸璶㦲\uf7af떫㒝咙릚Ꚗ册悈\ue385좁㎃呿\uf578鹴蹳䩮ꥫ덧轞⅕땖핒恈筄\uda41쬽褼愻ꤴ逰甮洪팧ꄣ圙㌑뀒︎鐅䬀\ud7fd꣹叻懷װﯬ⧪绦\uf3e3\ua7df薶䊭ꦮﮪ纠瞜ᒙ馕厗䲓\uea8cꒈ莇玂끿쭻灱⥩뽪ꁦ潜橘ŕ遑⹓㑏ై둄葃\u243e\u0b3b쀷蘮Ⱕ\uf426렢帘䴔\uee11넍』䐋\ue104꤀痾仺\ue2f7ꃳ⫥㿡Ǣ郞濔䳐்웉裈䇇\uf4c0龼殺熶ᖳꖯ廅⎽־뢺グ羬ຩ즥瞧ᢣ\uea9c나斖碒\uf08f겋疁㑹ﹺ顶奬ᅨ\ue965깡兣\u2e5fɘꍔ㕒᥎Ջꅇ耾ἵ턶ꤲ舩䨤\ued21켝期䜛\ued14鐐愎㐊\ue507븃蟺㿱\uedf2꿮臥䃠\udadd엙还⣗໐駌⫊仆듃뒿岕澑\uf18e쪊⎀䍼\udb79陵晷⑳\ue36c\ue868詧㽢य़륛艒摍\ud84a띆嘼䠸\ue835\uf631怳ᜯ\uef28ꐤ蠣㔞\ue61b锗戍䄅\uf606頂拸練뛱ﻭ㻯櫫Ǥ럠曞毚˗샓磉\u20c1\ue8c2즾皴ᚰ떭ꂩ憫㖧\uefa0몜蚛Ზғ잏澥䆝\ued9e캚媐⦌\udd89뮅蒄⺃\ua87c꩸豷桲\uf86f둫幡⩙ٚ읖㉌䕈\ud845쭁⥃┿\udd38頴⠲椮쨫옧堝⠕烙訒紈⌄\ue801鋽峿䳻\udff4쟰路䧪\ue3e7\ua7e3哙䇑닒ꏎ迅㟀튽ꂹ劻䶷ڰ궬芫羦ࢣ鮟杵ᡭ쩮빪赡ੜꭙꉕ蹔㉓Ɍ칈衇䝂뜿鰻眱㴩\udd2a뤦⸜爘ꄕ렑舐䴏괈긄眂翾û\ufff7续ῥﯦ\ue1e2⫘㷔닑껍描䃋\ue3c4쏀涾瞺\ue6b7鞳咩⎡\ueba2讞檔⎐ꪍ꺉趈涇ঀ챼獺潶\ue473읯撅ώ驾칺歰䉬합멥穧♣\ude5c롘䭖䥒\ue64f왋杁ጹ墨렶㰬\u2428\uf325ꌡ⬣ᰟﴘ謔昒☎\uf40b\uf407哽拹৶쓲狨㗤ৡ铝䯟嫛\ue0d4싐忎⟊퓇췃㒵㾱ʲ뒮暤㪠ඝ얙抛㎗ঐ\uf58c纊㪆\uec83썿腖楑Nꅊ慀䄼ꜹ섵強椳\uda2cꜨ⌦朢ꌟꐛ脒䴉Ԋ밆ーỸϵ꧱竳ᗯ뗨\ueee4㷢῞\udbdb샗⣉⇅Ᶎꏂ躹᪴ꎱꞭ⎯䶫즤궠犞ᾚ\uf097늓⦅炅쪂걾晴ተ쥭ꁩᡫ㹧꽠뵜䥚๖\ue253\uef4f牥♝͞멚⭐ौى쁅扇♃\uea3c켸ᠶ漲꤯\uef2b脢㈙Țꨖ希焈\udd05\uee01贀⧿\ue7f8ꋴ菳泮꯫닧⻙惙ۖ닒藉䗄\uedc1낽墿ẻ\uebb4벰傮ኪڧ鶣膚ゑҒ鲎溄ኀ墳왹虸ⅷ\ue770구屪䉦깣\ueb5f⠱㌭젮댪⸠愜\ue019踕搗ᰓ\uef0c똈茇㨂\ue3ffꗻ䣱◩쿪鷦竜࿘崙\ueed1⋓㛏쯈\uf6c4泂➾\uf1bb銷䢭↥횦늢粘斔\uf091늍箏梋\uee84馀絾❺\uf377꙳䡩汥띢띞婔ᡐ띍멉䥋幇\uda40센堺ሶ\ue633꤯佅䀽\ue93e鄺夰䐬\ue629逥堧ᜣ騜묘䠖㤒툏ꘋ瀁ⷹﯺꣶ蟭嫨\uf6e5ꛡ烣揟틘샔珒曎ꏋ\ue2c7憽ᚵ궶覲妨护ꚡ슝綟ល骔隐澎涊އ麃摹䙱\ue772\udb6e牤Ṡ\ued5d녙瑛⅗ِ\ued4c浊楆\uf843괿倕䈍\ue00e쌊蘁䃼퇹\ueef5瓷揳\ue5ec\ue0e8胧䟢퇟\uecdb泑ⷉ\ue9ca곆Ⲽ㮸\ue0b5貱箳㪯\uf7a8邤⊢ᦞﾛ뾗膎\u0e85펆릂⽸䝴콱驭㕯ቫꉤ酠瑞ᱚ\uf857왓灉❁\ue242뤾儴Ȱ\udb2d뀩儫ḧ\ue220鼜√㐖\udc13騏弥䘝퐞鰚ⴐḌ퐉꜅ᰇ愃\ud9fc\ue3f8矶㟲퇯跫蛢᧙ퟚ迖峌㻈暈쓁懃㊿\uf1b8隴↲Ꭾ\ue6ab낧蚞ᾕ킖\ue392垈㒄ﲁ靽摿ᕻٴ遰╮ㅪ\uf567顣教ṑ텒Ꙏᵄ㹀ﰽꜹ礻ḷ\uf830올挪∦\ue323錟秵㓭훮雪僠痜ߙ\uedd5壗᧓\udaccꃈ櫆⟂ﲿ릻玱ẩ\udeaa잦窜䖘\uef95骑厓澏\udb88ꎄኂ橾ﹻꑷ汭᭥\uda66酢筘㝔\udb51빍穏ᵋ\udf44ꅀ放嬺\ueb37팳圩甥꘢鸞愔ᴐ懶\ue609脈☇\uea00苼曺⟶\ue7f3곯眅㿽\uf1fe\ue1fa竰召\uf4e9귥曧㯣퇜釘瓖㣒\uf0cf雋᾽↹\udaba馶螭Ⴈ\ue7a5\ue0a1纣\u2d9f\udb98몔喒䒎\ue48b솇⭹ふ\ued76ꭲ孨⡤ѡ멝䉟㽛\uf754ꡐ兎㙊쉇끃䴹䘱\ue632键∤⬠\ufe1d먙创搗\uf010\ue30c萋ࠆꈃ铿痕㋍\udece释蛁岼\ue1b9誵犷⚳ꎬ\ue7a8檦ᶢ\ue89f颛熑ࢉﮊ麆祼㍸ݵ艱癳ㅯ퍨饤杢╞\uf45bꍗ畍⡅Ꝇ땂欸ᴴ쨱댭唯ȫ\ud924ꤠ搞㈚\udc17鬓瘉ἁ\uf202ꗾ壴ᓰ￭鷩姫ᇧߠ胜毚㣖駓돏篥㷝\uddde\ue4da䧐ᯌ죉诅拇ᗃ\uf6bc鮸禶²꒯\ue4ab斡▙鶚麖䮌㲈\uf385龁⒃╿\ud978앴瑲㕮셫뙧卝恙핖ꅒ版\u0a44칁鐽怿ሻꄴ錰娮ᜪ\uf627뜣缙㬑\uf712쐎蔅ጀ\uf2fd闹惻㻷鋰꣬⓪囦쇣食檵㎭\ueeae몪瞠⪜풙얕᪗嚓ﮌꒈ䢆ᦂﱿ끻呱ၩ\ud86aꭦ䅜㉘\udd55\uda51䙓ᱏ\ud848腄兂ㄾ줻ꄷ⸩ᬥ鬦\ue022笘ଔ\uf711踍式⼋꤄言矾⧺헷釳矩⛡\uf3e2釞勔ⓐ鿍\ua8c9巋᫇쿀鲼妺㾶ﺳ\udfaf篅⺽ꂾ뾺媰㶬\ue9a9閥榧⚣힜ꂘ疖⮒ꦏ랋庁ⅹ\udc7a鉶ᩬ杨ﵥ\uda61屣たﭘ\ue154硒㙎ꅋ豇漽⨵\ue836ꬲ䤨嬤\ue721錝䤟㘛\ud814輐倎倊옇밃哹曵짲닮懤壠\ua7dd鏙绛㻗髐藌曊ᛆ\uddc3颿碕ᚍﶎ붊䪀婼\ud879띵⽷孳\ue76c땨兦Ɫ\uf75f鹛桑㥉ꑊ鹆焼⤸쬵꼱笳\u192f\uee28\uda24嘢\u181e亂댗眍堉锆霂峸㣴ﳱ\udded峯⓫죤鏠糞㟚꿗跓叉ুﷂ꒾Ⲵᖰ\uf7ad让犫ڧ튠뢜窚ゖ\uf193龏溥ઝ馞뾚宐妌\uf689閅ⲇ\u0e83ﭼ豸Ṷ割ﵯ뵫獡㝙\ude5aꝖ筌᱈\ud845魁剃᰿\uea38꠴尲ီ턫괧ᬙᬕ\ueb16뤒焈\u0a04혁鷽哿\u1bfbﯴ믰櫮㧪\ue2e7뿣泙ᣑ틒뿎滄壀﮽붹冻㚷즰ꢬ冪䪦\uf8a3馟煵ﭭ\ude6e蝪╠塜\uf459譕塗ﭓ\ue94cꑈ瑆Ṃ\uf83f餻䤱Ἡ\uea2a넦䠜㈘\uf815\ud811䈓㈏\ue708ꬄ䨂᧾\ue2fb뿷旭㻥ퟦ껢䓘࿔鯑\ue4cdᛏ㛋쓄鏀涾ᮺ\uf3b7\ue7b3抩ࢡﶢ鶞沔⒐캍붉綋㺇즀뙼䱺ࡶ\uf573뽯枅ս롾鉺⑰Ѭ황ꉥ潧㵣로識瑖ᝒ\udc4fꍋ奁ⰹ\uda3a댶焬\u2d28錥錡琣\u321f\ue818뜔䰒ᔎ\ud80b밇国ᛵ뫶뇲旨\u09e4룡뿝哟旛뫔郐䏎ⷊ\udac7뗃ᢵ斵ﺲ鶮梤垠\udf9d뾙䊛ᖗﺐ\ued8cẊ斆\ued83녿䡕⡍魎蹊䥀戼\udc39됵့ᔳ\uf62c逨䴦ሢ鼟\udb1b㨑ఉ\udb0a踆盼僸퇵탱䋳◯\udbe8볤埢⫞\ueddb韗䏍υ컆귂喸δ\ue5b1\ue5ad妯⺫햤풠䎞徚쾗ꖓ⊅\u0081횂靾䁴並\uec6d걩籫彧\uf160繟癚ፖ쥓鱏湥䥡镞뱚嵐屌\uec49驅㩇㙃\uf53c픸㬶ᬲ숯똫嘡᠙휚舖氌崈ꌅꀁᨃ\u13ff\ue0f8뛴仲ᳮ샫뷧拝\u1fd5헖跒泈Ǆ\udfc1뎽庿請횴鮰Ხኪ\ueea7\ue0a3沙ﺑ\udb92鮎ᮄ\u0a80\uf57d腹㽻ཷ\ud870ꍬ\u206a嵦\ue263ꍟ夵⌭뼮礩ภᬜ휙\ue015㤗\u0013렌금᠆ਂ헿駻揱￩믪ꛦ㿜\uf8d8폕鷑䣓ۏ\udcc8ꏄ烂墾킻꺷ᾩᚥ펦鞢溘Δ횑芍抏㲋\uf084ꎀ䙾㝺\udd77ꝳ卩佥\ueb62덞Ṕぐ鉍\ue149䍋ⅇ\ueb40갼椺制鸳阯䵅\u193d쨾輺䠰伬輩败洧伣ꄜ되㰖ؒ\ude0fꬋ洁\uf8f9죺꿶瓬姨탥\ue6e1廣㛟룘雔䫒Ⳏ볋資嚽ᆵ잶颲ᦨತ횡힝ட⾛힔튐䂎ᚊ\ue287\ud983湹ॱ\uee72녮剤ୠ\uec5d饙䱛䡗쭐鵌楊⍆\ue943ꤿ唕ဍ쬎찊猀ዼ\ue3f9軵价Ᏻ웬럨泦ৢ퇟돛淑\u20c9ꟊ黆冼θ麵躱䮳ય좨ꢤ榢⒞솛銗掍ẅ鎆ꒂ፸ぴ\uef71둭灯ᑫ\ue464虠呞♚\ue257罒歉แ퉂脾挴а픭괩攫ᔧ\ude20ꜜ怚ਖ쀓簎津㐝\ue91e\ue41a儐弌쬉褅㰇ﰃ闼鳸䃶勲훯釫䣡\u2fd9헚跖揌㗈\ue2c5藁柃\u07bf\ue9b8내枲⊮풫\ue4a7榝ᆕ\uf796낒㺈䦄\ue581ꅽ⑿ᵻ푴米瑮ժ챧ꥣ䉙⡑\ue452꽎᱄ὀ\ue53d輹眻ᴷ\uf530꤬䘪Ц\uf423ꈟ揵೭\uf6ee質矠ො\uead9껕䛗⧓郌뛈瓆ૂ튿箺ᆭᦩ춪馦䢜㆘\ude95\udc91涓㒏\ud888醄㾂;뽻홷䙭\u0b65륦聢彘㝔\ue851祌䩏ً鹄김怾场휷鼳ḥ⸡퐢阞䤔ᴐ\uf70d鸉椋帇\ud900\uddfc仺姶\ue8f3胯儅˽쏾鏺拰۬\ue3e9퓥ᇧ凣쿜鳘㋖ے\uefcf鏋俁咽욺碵㶬\uf8a8쪥龡㦣㖟麘뚔殒⪎뢋겇ቹ\u1775\udf76ꑲ㍨坤\ued61豝慟⭛셔籓䍎⅊\ude47聃挹⨱\uf632逮朤⤠\ud91d팙尛７\ue310퀌ᘊ⬆윃\uaaffῑ哑闎ꟊダ₼첹龵䢷㒳鎬膨㺦咢鎟粚殑⎉늊邆佼ɸ\ue075酱平կ\ude68텤ㅢ偞\ue25b蕗ፉŅ\udf46艂䰸ش픱쨭㸯ԫ錤蔠သ⨚鼗ꔓ倉ἁ\uf502鿾泴ᷰ역臩䃫\uf3e7\ue3e0ꗜ䷚᳖죓狎䛥\uf1dd헞껚㿐㗌\uf7c9ꇅ泇\uf2c3쎼躸庶⢲躯誫䊡傝좚ꖖ䢌ஈ톅麁\u0e83噿镸해䕲⩮쵫齧屝≕\uda56둒偈♄鵁픽ᘿሻ쌴錰伮ܪ\uf527ꜣ琙⨑뀒贎唄☀鳽퓹㋻ﷷ돰탬ც\uf2e6훣뗟ᶱ侱삮義梠䮜\uec99횕掗ᖓ\ue38c궈涆ᶂ썿陻୭坭\ue26a獥摜ᅘ텕睐ᅓॏ酈졄兂ᄾ뜻輷甭ਥ阦稡Иఔ\ue811鄍䐏ऋ전ꀀ㋾\u0dfa탷ꣳ俩⧡쟢矝滔⟐쟍髉䣋嗇\ue8c0蒼㮺➶\ueeb3궯濅嗁\ue7beꂺ榰䲬잩醥䎧㖣솜莘喖\u0992袏貋悁ɹ롺瑵䡬ཨ쥥鉡䝣\uf45f酘煗䥒\uf14e詋葇伽࠵줶ꄲԨ․섡턝ᜟ┛묔脐䴎␊\ue707較叹˱\uebf2꣮㟤\uf4e0생엙䣛\u12d7觐蟌囊⟆\ue0c3炾ទ䮑잎綉涀\u2e7c챹酵勺䡳퍬ꑨ䙦䥢\ue05f遛䁑ᕉ쵊ꅆ刼ᄸ팵젱ଳ⠯\ue128砧㘢ᤞ\ueb1b餗服စ稅꼂ㇸ៴췱죭䗯௫룤鏠懞\uf0da\ue3d7盒㟉Á쯂킾喴Ꮀ뒭辩溫ᢧ얠莜㆚᪖\ue093窎䒥\u2d9d窝꾚㒐\uf58c잉ꦅ㎇⮃詼ꕸ敶ٲꩯꉫ噡ᅙ쵚뭖䩌၈\uec45襁㩃ȿ쐸ꌴ匲ီ笪褧氝ﬕ젖꜒椈Ⰴ켁苽ヿ᧻间꣰ᓮ\u0fea헧쏣凙俕\ue3d2탎τᫀ랽纸喻ⲷ莰좬䂪\uf4a6\udba3醟䥵᭭\ue86e轪㍠ᙜ뭙艕噗禎띌襈框壟鐿鸻匱⠩혪萦帜䌘쌕騑朓吏\uda08瘇䈂ᗾ뛻꿷㗭ᇥ\udbe6釢擘⏔金諍ハ䏋엄퓀া冺醷箲㺩¡좢ꚞ䞔㮐\ue58dꎉ沋\uea87횀홼浺䭶큳쁯咅ٽ끾硹孰䩬\ued69魥啧᭣譜굘䑖\ueb52\ud84f깋䁁\uf039쀺瘵䐬䰨耥갡帣ట\ue518稗〒Ἆ\ue10b켇函⟵퇶藲䟨\uf1e4\ue2e1꿝㇟ⓛ컔釐Îߊ\uefc7귃㖹⺱잲邮ত\ueba0\udb9d皘䂛ₗ\ue090풌ঊᒆ\uec83셿展ݍ멎桉䅀ⴼ쨹稴攷ళ턬缫昦ᔢ队輛圑伍뤊瘅濼䯸\ue6f5称寳⳯雨ꃤ䗢᳞\ue4db컗ૉ䳉컆헂徸Ⲵ\uedb1좭嚯▫\ue3a4芠㖞亚뾗ꂓ垉䮅벂꽾慴佰繬푩捫≧譠왜㭚\uf456赓ꁏ⭥ౝ핞襚䙐\u244c衉鑅杇﹃쀼霸唶ﰲ됯谫夡\ufb19鐚贖㐌行谅脁嬃⓿맸賴۲⛮\ud8eb绦࿙⿕쳖菒䓈醙헁馽䂿»蚴螰㒮䮪\ue0a7鞣㦙ґ잒ꆎ⮄ក롽瑸ൻ䭷\ue270歯捪ቦꭣ葟怵ܭ촮蘪㼠Ἔ줙ꔕ㤗⌓\ue10c蜈昆\uf202\udeff黻䯱\uebe9裪췦䷜\ue8d8쳕귑揓\ue9cf跈菄䏂⎾뾻状庭䲩뢦纡⢘ﶔ螑캍徏ʋ躄溃⭾ﹺ덷썳⽩╡앢驞ࡔ\u0a50푍案佋ⵇ赀輼\u0a3aἶ촳頯婅=줾輺аשּׁ댩樤䬧㰣贜鼘伖\uef12\ue50fꐋ䌁ⷹ糹瓵曬\u0fe8胥秠㳣\ueadf웘櫗姒\uebceꯋ죇亽➵\ue2b6粱涨₤햡纜䊟䦛ꮔ蚐㢎\uf58a\uda87芃啹፱\ue272앮敤♠쁝遙䕛\uf557\udd50獏䍊ᩆ덃甾\u0a11ԍ팎鰊嬀Ỽ\ue0f9苵价俳\ue2ec苨㏦᧢뫟苛䗑䗍\uaaca毅亼䎸삵躱ʳ↯\ue6a8芤䊢\ue89e\udc9b禖ಉ\uec85쎆辂偸tꡱ칭ٯ\uec6b녤襠䱞ᩚ\udc57潒孉䱅썂쌾䄴ะ쬭輩愫\uf827렠쌜㨚№\ue413騏ⴥਝ봞쌚塚☌쌉茅ง\ue803췼샸㻶᯲\ue3ef磪䗡໙짚쏖⿌ৈ迅飁擃⎿\ue7b8粷ⶲ䂮身蚧憝侙좖澑很\u0d84\ue681驽䕿䉻虴罳乮䅪콧聣㡙\uf351왒湍晄鹿밽漸㸻㬷뤰蠬㠪臘蜣洞俵\ue2ed컮绩㿠ۜ賙쿕巗ﯓ\ud8cc苈俆߂\ue1bf캻ㆱ➩뢪骦斜滛붕榐ғᢏ\ud988銄庂ൾ\ua87b汶䝭\ued65衦襢㍘ቔ쁑ꝍ䕏\ue84bꥄ癃崾\uf63a댷眲ࠥᨡ씢옞䤔ࠐ\udf0d씉昋䜇윀鏼曺䳶틳맯丅\ue0fd쓾샺䏰\uf1ec껩胥೧䗣蟜狛㿖Ꮢ폏苋囁\uf1b9횺삶⦬\uf7a8薥瞠㞣䎟쎘쎔\u0892䢎\ue58b麇ݹ䱹ꉶ襲卨d홡潜嵟\ue35b읔鍐䝎תּꁇ灂吹✱ꀲ氭∤ഠ됝怘䀛䴗蜐鼌倊\ue206츃뻿姕䓑싎臊㧀Ⴜ肹澴ҷ䦳趬辨⎦䎢肟辛ﺍ\uf289莊膆≼ὸ쑵ꑱѳᵯ덨蕤Ɫ\ued5e罚鍗㉍᥅蕆瑁唸老퐱씭䔯༫봤蔠⌞䌚옗鼓㐉\uf001쌂臾⿴Ựꋭ싩￫䋧跠菜寚ූ샓懎䷥ᗝ틞泙䛐\uf2cc蛉跅叇ೃ쾼蒸﮶²랯ꖫ₡㮝膚碕完ᖈ캅羀䚃使ꉸ潷㑲\uea6e덫捦㱝\uf455녖鑒䅈\ue744聁簼ⰿ\u0a3b簷鬰䴮┪퐧鴣㰙︑댒逎唄\uf200竼郹\ufafb᷷싰端嫪ዦꃣ쇟↵ᶭ펮芪\uf8a0ᒜ쪙綔䊗\ued93螌綋㦆䊂ꑿ魻⩱ၩ썪鍦卜\u2458셕慐㹓䱏퍈뭄㡂\ue73e봻耷﨩%섦稡團နꨑ鼍㌏喇萄鄀嫾\uf5fa맷烲囩ۡ탢苞巔\uf7d0緌懈ߋᏇꯀ炿了䆶쎳뮯㛅\uf6bdힾ殹⪰ﺬ슩炤䞧㦣뢜抛\u0096䞒늏욋嚁㡽큺癵䉬ɨ둥왡䁣⩟牛煗\uea52ᵎ뉋蝇䈽ጵ씶礱Ĩ㈤笠茝㘟ěꄔ촐\uea0e䄊혇눃۵\uedf1싲닮㿤\ue2e0뿝룙㧛\ue8d7ꇐ擏\uf8ca\uf3c6藃瞾䪕ﾍꞎ暉\uea80\ue77c쑹捴䅷ၳ쥬鱨≦䑢퍟葛け\ue249큊遆㐼ሸ섵焰∳㼯欫숤㼢㼞뼛编\ueb09㼉稅攁廸ዴ翰뿭⋯௫쏤觠Ǟ\u0bda뛗懒\uebc5\ue2c1꓂梽ﾴ聆햭잩喫\ue7a7풠羟ʚ䊖ꖓ梎䂥ᲝꞞ鶚➐ኌ떉麅އ廙퉼摻ㅶၲ桮敪䩡ݙ籙捕㽌وꩅ镁㝃\u173f머搷䐲䌮줫逧㴝ܕ쌖稑䌈〄섁駽巿\ue3fb냴烳䃮\uf2ea폧秢⏙ዑ꣒蟎\ufbc4\ue0c0좽袹嚻ﾷ횰綯\uf0aaឦ쒣枞ⅵ\uee6d흮鵪㍠՜\ud959煔㉗ﵓ祏摋う䙂줿缺〱ᜩ퐪急㜜\ue518ꐕ씑䨓䘏栋븄ﰂ\u0efeꏻ狶㫭\ueee5뇦鿢㋘\uf4d4컑櫌\ufbcf\ufbcb컄싀"
               .toCharArray();
            var25 = 0L;
            var24[12] = var25;

            while ((int)var24[12] < ((char[])var23[17]).length) {
               ((char[])var23[17])[(int)var24[12]] = (char)(
                  (char)(
                     (char)(
                              (char)(
                                    (char)(
                                             (char)(
                                                   (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         << 6
                                                      | (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         >>> '\n'
                                                )
                                                ^ 630
                                          )
                                          << '\f'
                                       | (char)(
                                             (char)(
                                                   (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         << 6
                                                      | (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         >>> '\n'
                                                )
                                                ^ 630
                                          )
                                          >>> 4
                                 )
                                 ^ '\ue518'
                           )
                           << 4
                        | (char)(
                              (char)(
                                    (char)(
                                             (char)(
                                                   (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         << 6
                                                      | (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         >>> '\n'
                                                )
                                                ^ 630
                                          )
                                          << '\f'
                                       | (char)(
                                             (char)(
                                                   (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         << 6
                                                      | (char)(
                                                            ~(
                                                               (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                >>> '\f'
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(((char[])var23[17])[(int)var24[12]] ^ '薀')
                                                                                                                     >>> 2
                                                                                                                  | (char)(
                                                                                                                        ((char[])var23[17])[(int)var24[12]]
                                                                                                                           ^ '薀'
                                                                                                                     )
                                                                                                                     << 14
                                                                                                            )
                                                                                                            + (int)var24[12]
                                                                                                      )
                                                                                                      - 32140
                                                                                                )
                                                                                                << 4
                                                                                       )
                                                                                       + '뛒'
                                                                                 )
                                                                                 + 13779
                                                                           )
                                                                           ^ (int)var24[12]
                                                                     )
                                                                     - '鬄'
                                                               )
                                                            )
                                                         )
                                                         >>> '\n'
                                                )
                                                ^ 630
                                          )
                                          >>> 4
                                 )
                                 ^ '\ue518'
                           )
                           >>> '\f'
                  )
               );
               var25 = (long)((int)var24[12] + 1);
               var24[12] = var25;
            }

            var10001 = _obf_20[0] = new String((char[])var23[17]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var23[4] = var10000.toCharArray();
      var25 = -4475880292187334756L;
      var24[20] = var25;
      var25 = var24[20] ^ ((long)4238 << 32 ^ var24[20]) & -4294967296L;
      var24[20] = var25;
      var25 = 3953822067003782390L;
      var24[3] = var25;
      var25 = var24[3] ^ ((long)0 << 32 ^ var24[3]) & -4294967296L;
      var24[3] = var25;

      while ((int)(var24[3] >>> 32) < (int)(var24[20] >>> 32)) {
         char[] var44 = (char[])var23[4];
         int var47 = (int)(var24[3] >>> 32);
         var25 = var24[3] + 4294967296L;
         var24[3] = var25;
         char var45 = var44[var47];
         var25 = 5185409878580485342L;
         var24[10] = var25;
         var25 = var24[10] ^ ((long)var45 << 32 ^ var24[10]) & -4294967296L;
         var24[10] = var25;
         char[] var46 = (char[])var23[4];
         var47 = (int)(var24[3] >>> 32);
         var25 = var24[3] + 4294967296L;
         var24[3] = var25;
         var25 = var24[20] ^ ((long)var46[var47] ^ var24[20]) & 4294967295L;
         var24[20] = var25;
         var25 = var24[10] ^ ((long)((int)(var24[10] >>> 32) << 16 | (int)var24[20]) ^ var24[10]) & 4294967295L;
         var24[10] = var25;
         var23[18] = new char[(int)var24[10]];
         var25 = var24[3] ^ (0L ^ var24[3]) & 4294967295L;
         var24[3] = var25;

         while ((int)var24[3] < (int)var24[10]) {
            ((char[])var23[18])[(int)var24[3]] = ((char[])var23[4])[(int)(var24[3] >>> 32) + (int)var24[3]];
            var25 = var24[3] ^ (var24[3] ^ var24[3] + 1L) & 4294967295L;
            var24[3] = var25;
         }

         var47 = (int)(var24[1] >>> 32);
         var25 = var24[1] + 4294967296L;
         var24[1] = var25;
         O00O0oO0O0[var47] = new String((char[])var23[18]);
         var25 = var24[3] ^ ((long)((int)(var24[3] >>> 32) + (int)var24[10]) << 32 ^ var24[3]) & -4294967296L;
         var24[3] = var25;
      }

      mD = false;
      oi = (float)Math.sqrt(3.0);
      oj = (float)Math.sqrt(5.0);
   }

   public void b(Event_ee var1) {
      if (this.mz.xq() && this.mE && !aHu.bki.isSprinting()) {
         var1.cF();
      } else {
         if (!this.lX.xq().getName().equals("Watchdog") || this.mb.xq() && !aHu.aLB.ckS.RQ()) {
            if (this.mx.xq() && aHu.bki.aUE % 2 == 0 && mD && this.jF != null && aiv.v(this.jF) <= 3.0 + ait.speed()) {
               var1.cF();
            }
         } else if (!this.lY.xq() && this.mx.xq() && this.oa == 2 && mD && this.jF != null && aiv.v(this.jF) <= 3.0 + ait.speed()) {
            var1.cF();
         }
      }
   }

   public boolean fB() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public static boolean a(aks var0) {
      return var0.getName().equals("Watchdog");
   }

   public KillAuraModule() {
      super();
      Object[] var7 = new Object[6];
      long[] var8 = new long[6];
      this.lV = new BooleanModeValue("Attack Mode", this).add(new SubMode("Single")).add(new SubMode("Switch")).add(new SubMode("Multiple")).cr("Single");
      this.lW = new BoundsNumberValue("Switch Delay", this, 0, 0, 0, 10, 1, this::ej);
      BooleanModeValue var10001 = new BooleanModeValue("Auto Block", this)
         .add(new SubMode("None"))
         .add(new SubMode("Fake"))
         .add(new SubMode("Vanilla"))
         .add(new SubMode("NCP"))
         .add(new SubMode("Legit"))
         .add(new SubMode("Grim"))
         .add(new SubMode("Intave"))
         .add(new SubMode("Old Intave"));
      aks[] var10002 = new aks[1];
      String var10007 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10007 = o0Oo000O0oO = "Imperfect Va" + "nilla";
      }

      SubMode var10005 = new SubMode(var10007);
      var10002[0] = var10005;
      this.lX = var10001.add(var10002)
         .add(new SubMode("Vanilla ReBlock"))
         .add(new SubMode("Watchdog 1.12"))
         .add(new SubMode("New NCP"))
         .add(new SubMode("Universal"))
         .add(new SubMode("Watchdog"))
         .add(new SubMode("Dual Sword"))
         .add(new SubMode("Watchdog 1.8"))
         .cr("None");
      String var10003 = _obf_18;
      if (_obf_18 == null) {
         var10003 = _obf_18 = "New (you need this toggled on currently on hypix" + "el)";
      }

      BooleanValue var14 = new BooleanValue(var10003, this, false, this::gi);
      this.lY = var14;
      var10003 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10003 = Oo0o00000O00 = "Fallback to Wat" + "chdog";
      }

      BooleanValue var15 = new BooleanValue(var10003, this, false, this::gh);
      this.lZ = var15;
      var10003 = oO00O0OO0ooO;
      if (oO00O0OO0ooO == null) {
         var10003 = oO00O0OO0ooO = "Hide Sec" + "ond Swor" + "d";
      }

      BooleanValue var16 = new BooleanValue(var10003, this, true, this::gg);
      this.ma = var16;
      var10003 = _obf_25;
      if (_obf_25 == null) {
         var10003 = _obf_25 = "Right Click" + " Only";
      }

      BooleanValue var17 = new BooleanValue(var10003, this, false, this::gf);
      this.mb = var17;
      var10003 = O0OoOO0OOOOO;
      if (O0OoOO0OOOOO == null) {
         var10003 = O0OoOO0OOOOO = "Prevent Serverside Bloc" + "king";
      }

      BooleanValue var18 = new BooleanValue(var10003, this, false, this::ge);
      this.md = var18;
      this.me = new BooleanValue("Block Slowdown", this, false, this::gd);
      this.mf = new BooleanModeValue("Sorting", this).add(new SubMode("Distance")).add(new SubMode("Health")).add(new SubMode("Hurt Time")).cr("Distance");
      var10003 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var10003 = ooo00oo0Ooo0 = "Click Delay " + "Mode";
      }

      var10001 = new BooleanModeValue(var10003, this);
      var10001 = var10001.add(new SubMode("Normal")).add(new SubMode("Hit Select")).add(new SubMode("1.9+"));
      var10002 = new aks[1];
      var10007 = o0o000o0O0o0;
      if (o0o000o0O0o0 == null) {
         var10007 = o0o000o0O0o0 = "1.9+ With 1." + "8 Animations";
      }

      var10005 = new SubMode(var10007);
      var10002[0] = var10005;
      this.mg = var10001.add(var10002).cr("Normal");
      var10003 = oOo00Oo0OOo0;
      if (oOo00Oo0OOo0 == null) {
         var10003 = oOo00Oo0OOo0 = "Randomize 1.9+ Sp" + "eed";
      }

      BooleanValue var21 = new BooleanValue(var10003, this, false, this::gc);
      this.mh = var21;
      var10003 = oo000o00Oo00;
      if (oo000o00Oo00 == null) {
         var10003 = oo000o00Oo00 = "Randomize F" + "actor";
      }

      NumberValue var22 = new NumberValue(var10003, this, 0.2, 0.05, 1.0, 0.05, this::gb);
      this.mi = var22;
      this.mj = new NumberValue("Range", this, 3, 3, 6, 0.1);
      this.mk = new NumberValue("Rotation Range", this, 3, 0, 6, 0.1);
      this.ml = new BoundsNumberValue("Rotation speed", this, 5, 10, 0, 10, 1);
      this.mm = new NumberValue("FOV", this, 360, 0, 360, 1);
      this.mn = new BooleanValue("Show FOV Circle", this, false, this::ga);
      this.mo = new BoundsNumberValue("CPS", this, 10, 15, 1, 20, 1);
      this.mp = new BooleanValue("Velocity Boost", this, false);
      this.mq = new NumberValue("Boost Ticks", this, 4, 1, 10, 1, this::fZ);
      var10003 = o0000000O000;
      if (o0000000O000 == null) {
         var10003 = o0000000O000 = "Knockback Displaceme" + "nt";
      }

      BooleanValue var23 = new BooleanValue(var10003, this, true);
      this.mr = var23;
      var10003 = oO000O00OO00;
      if (oO000O00OO00 == null) {
         var10003 = oO000O00OO00 = "Knockback Displacement Deb" + "ug";
      }

      BooleanValue var24 = new BooleanValue(var10003, this, false, this::fY);
      this.ms = var24;
      var10003 = ooO00oO0OoO0;
      if (ooO00oO0OoO0 == null) {
         var10003 = ooO00oO0OoO0 = "Silent Rot" + "ations";
      }

      BooleanValue var25 = new BooleanValue(var10003, this, true);
      this.mt = var25;
      var10003 = o0O000O0O0O0;
      if (o0O000O0O0O0 == null) {
         var10003 = o0O000O0O0O0 = "Movement correc" + "tion";
      }

      ModeValue var26 = new ModeValue(var10003, this);
      this.mu = var26;
      var10003 = oOO00OO0OOO0;
      if (oOO00OO0OOO0 == null) {
         var10003 = oOO00OO0OOO0 = "Show Move" + "ment Arc";
      }

      BooleanValue var27 = new BooleanValue(var10003, this, false, this::fX);
      this.mv = var27;
      this.mw = new BooleanValue("Keep sprint", this, false);
      var10003 = oooO0ooOOooO;
      if (oooO0ooOOooO == null) {
         var10003 = oooO0ooOOooO = "Old Prediction Keep spr" + "int";
      }

      BooleanValue var28 = new BooleanValue(var10003, this, false);
      this.mx = var28;
      var10003 = o0oO00oOO0oO;
      if (o0oO00oOO0oO == null) {
         var10003 = o0oO00oOO0oO = "Old Movefix" + " Boost";
      }

      BooleanValue var29 = new BooleanValue(var10003, this, false);
      this.my = var29;
      var10003 = oOoO0OoOOOoO;
      if (oOoO0OoOOOoO == null) {
         var10003 = oOoO0OoOOOoO = "New Universal Kee" + "p sprint";
      }

      BooleanValue var30 = new BooleanValue(var10003, this, false);
      this.mz = var30;
      this.mA = 0;
      this.mB = false;
      this.mC = -1;
      this.mE = false;
      this.mG = "";
      this.mH = -1;
      this.mJ = -1;
      this.mN = new BooleanModeValue("Target ESP Mode", this).add(new SubMode("Ring")).add(new SubMode("Box")).add(new SubMode("None")).cr("Ring");
      var10003 = oo0O0o0OOo0O;
      if (oo0O0o0OOo0O == null) {
         var10003 = oo0O0o0OOo0O = "Colored S" + "igma Ring";
      }

      BooleanValue var31 = new BooleanValue(var10003, this, true, this::fW);
      this.mO = var31;
      this.mP = new BooleanModeValue("Box Mode", this, this::fV).add(new SubMode("Above")).add(new SubMode("Full")).cr("Ring");
      this.mQ = new BooleanValue("Ray cast", this, false);
      this.mR = new BooleanValue("Subtick Raycast", this, true, this::fU);
      this.mS = new BooleanValue("Through Walls", this, false, this::fT);
      this.mU = new BooleanValue("Advanced", this, false);
      var10001 = new BooleanModeValue("Rotation Mode", this, this::fS).add(new SubMode("Legit/Normal")).add(new SubMode("Snap")).add(new SubMode("NCP"));
      var10002 = new aks[1];
      var10007 = o00O000OO00O;
      if (o00O000OO00O == null) {
         var10007 = o00O000OO00O = "Autistic AntiCh" + "eat";
      }

      var10005 = new SubMode(var10007);
      var10002[0] = var10005;
      this.mV = var10001.add(var10002).add(new SubMode("Advanced")).add(new SubMode("Grim")).cr("Legit/Normal");
      var10003 = oO0O0O0OOO0O;
      if (oO0O0O0OOO0O == null) {
         var10003 = oO0O0O0OOO0O = "Advanced Grav" + "ity";
      }

      NumberValue var33 = new NumberValue(var10003, this, 9, 1, 20, 0.1, this::fR);
      this.mW = var33;
      this.mX = new NumberValue("Advanced Wind", this, 6, 0, 10, 0.1, this::fQ);
      var10003 = ooOO0oOOOoOO;
      if (ooOO0oOOOoOO == null) {
         var10003 = ooOO0oOOOoOO = "Advanced Damped Di" + "stance";
      }

      NumberValue var34 = new NumberValue(var10003, this, 12, 1, 45, 1, this::fP);
      this.mY = var34;
      var10003 = o0OO00OOO0OO;
      if (o0OO00OOO0OO == null) {
         var10003 = o0OO00OOO0OO = "Advanced " + "Max Step";
      }

      NumberValue var35 = new NumberValue(var10003, this, 15, 3, 60, 0.5, this::fO);
      this.mZ = var35;
      var10003 = oOOO0OOOOOOO;
      if (oOOO0OOOOOOO == null) {
         var10003 = oOOO0OOOOOOO = "Advanced Overs" + "hoot Chance";
      }

      NumberValue var36 = new NumberValue(var10003, this, 77, 0, 100, 1, this::fN);
      this.na = var36;
      var10003 = oooo00ooo0;
      if (oooo00ooo0 == null) {
         var10003 = oooo00ooo0 = "Advanced Overs" + "hoot Scale";
      }

      NumberValue var37 = new NumberValue(var10003, this, 0.0, 0.0, 0.6, 0.01, this::fM);
      this.nb = var37;
      var10003 = Oooo0o0oo0;
      if (Oooo0o0oo0 == null) {
         var10003 = Oooo0o0oo0 = "Advanced Overs" + "hoot Max";
      }

      NumberValue var38 = new NumberValue(var10003, this, 17, 2, 45, 0.5, this::fL);
      this.nc = var38;
      var10003 = _obf_16;
      if (_obf_16 == null) {
         var10003 = _obf_16 = "Advanced" + " Gaussia" + "n";
      }

      NumberValue var39 = new NumberValue(var10003, this, 0.0, 0, 0.6, 0.01, this::fK);
      this.nd = var39;
      var10003 = oOoo00Ooo0;
      if (oOoo00Ooo0 == null) {
         var10003 = oOoo00Ooo0 = "Advanced Accura" + "cy";
      }

      NumberValue var40 = new NumberValue(var10003, this, 40, 40, 100, 1, this::fJ);
      this.ne = var40;
      var10003 = OOoo0oo0o0;
      if (OOoo0oo0o0 == null) {
         var10003 = OOoo0oo0o0 = "Advanced Mi" + "n Step";
      }

      NumberValue var41 = new NumberValue(var10003, this, 0, 0.0, 8.0, 0.1, this::fI);
      this.nf = var41;
      var10003 = _obf_26;
      if (_obf_26 == null) {
         var10003 = _obf_26 = "Advanced Pred" + "iction";
      }

      NumberValue var42 = new NumberValue(var10003, this, 1.0, 0, 3.5, 0.05, this::fH);
      this.ng = var42;
      var10003 = o00o0000o0;
      if (o00o0000o0 == null) {
         var10003 = o00o0000o0 = "Advanced Dead" + "zone";
      }

      NumberValue var43 = new NumberValue(var10003, this, 1.0, 0.25, 4.5, 0.05, this::fG);
      this.nh = var43;
      this.ni = new NumberValue("Advanced Anchor", this, 0.0, 0.0, 0.7, 0.01, this::fF);
      var10003 = O00o0oO0o0;
      if (O00o0oO0o0 == null) {
         var10003 = O00o0oO0o0 = "Advanced H" + "old Ticks";
      }

      NumberValue var44 = new NumberValue(var10003, this, 2, 0, 8, 1, this::fE);
      this.nj = var44;
      var10003 = _obf_14;
      if (_obf_14 == null) {
         var10003 = _obf_14 = "Advanced C" + "ruise Floo" + "r";
      }

      NumberValue var45 = new NumberValue(var10003, this, 1.0, 0.0, 5.0, 0.05, this::fD);
      this.nk = var45;
      var10003 = ooOo00oOo0;
      if (ooOo00oOo0 == null) {
         var10003 = ooOo00oOo0 = "Advanced Pac" + "e Jitter";
      }

      NumberValue var46 = new NumberValue(var10003, this, 0.0, 0.0, 0.8, 0.01, this::fC);
      this.nl = var46;
      var10003 = OoOo0o0Oo0;
      if (OoOo0o0Oo0 == null) {
         var10003 = OoOo0o0Oo0 = "Advanced Burs" + "t Chance";
      }

      NumberValue var47 = new NumberValue(var10003, this, 21, 0, 100, 1, this::fB);
      this.nm = var47;
      var10003 = _obf_17;
      if (_obf_17 == null) {
         var10003 = _obf_17 = "Advanced Burst Str" + "ength";
      }

      NumberValue var48 = new NumberValue(var10003, this, 0.0, 0.0, 1.0, 0.01, this::fA);
      this.nn = var48;
      var10003 = oOOo00OOo0;
      if (oOOo00OOo0 == null) {
         var10003 = oOOo00OOo0 = "Advanced Flick Gua" + "rd";
      }

      BooleanValue var49 = new BooleanValue(var10003, this, true, this::fz);
      this.no = var49;
      var10003 = OOOo0ooo00;
      if (OOOo0ooo00 == null) {
         var10003 = OOOo0ooo00 = "Advanced Flick " + "Max";
      }

      NumberValue var50 = new NumberValue(var10003, this, 29, 4, 60, 0.5, this::fy);
      this.np = var50;
      this.nq = new BooleanValue("Advanced Swing", this, true, this::fx);
      var10003 = _obf_24;
      if (_obf_24 == null) {
         var10003 = _obf_24 = "Advanced Aim React" + "ion";
      }

      NumberValue var51 = new NumberValue(var10003, this, 180, 30, 450, 5, this::fw);
      this.nr = var51;
      var10003 = o0o0000o00;
      if (o0o0000o00 == null) {
         var10003 = o0o0000o00 = "Advanced Aim Reaction" + " Jitter";
      }

      NumberValue var52 = new NumberValue(var10003, this, 44, 0, 220, 1, this::fv);
      this.ns = var52;
      var10003 = O0o00oOo00;
      if (O0o00oOo00 == null) {
         var10003 = O0o00oOo00 = "Advanced Trig" + "ger Reaction";
      }

      NumberValue var53 = new NumberValue(var10003, this, 95, 0, 300, 5, this::fu);
      this.nt = var53;
      var10003 = _obf_19;
      if (_obf_19 == null) {
         var10003 = _obf_19 = "Advanced Trigger React" + "ion Jitter";
      }

      NumberValue var54 = new NumberValue(var10003, this, 30, 0, 140, 1, this::ft);
      this.nu = var54;
      this.nv = null;
      var10003 = oo0000o000;
      if (oo0000o000 == null) {
         var10003 = oo0000o000 = "Attack whilst Scaf" + "folding";
      }

      BooleanValue var55 = new BooleanValue(var10003, this, false, this::fs);
      this.nw = var55;
      this.nx = new BooleanValue("No swing", this, false, this::fr);
      this.ny = new BooleanValue("Auto disable", this, false, this::fq);
      var10003 = Oo000o0000;
      if (Oo000o0000 == null) {
         var10003 = Oo000o0000 = "BadPacke" + "ts check";
      }

      BooleanValue var56 = new BooleanValue(var10003, this, true, this::fp);
      this.nz = var56;
      this.nA = new BooleanValue("Targets", this, false);
      this.nB = new BooleanValue("Player", this, true, this::fo);
      this.nC = new BooleanValue("Invisibles", this, false, this::fn);
      this.nD = new BooleanValue("Animals", this, false, this::fm);
      this.nE = new BooleanValue("Mobs", this, false, this::fl);
      var10003 = _obf_13;
      if (_obf_13 == null) {
         var10003 = _obf_13 = "Player Te" + "ammates";
      }

      BooleanValue var57 = new BooleanValue(var10003, this, true, this::fk);
      this.nF = var57;
      this.nG = null;
      this.nH = new BooleanValue("Weapons", this, false);
      this.nI = new BooleanValue("Fist", this, false, this::fj);
      this.nJ = new BooleanValue("Swords", this, true, this::fi);
      this.nK = new BooleanValue("Axes", this, false, this::fh);
      this.nL = new BooleanValue("Extra", this, false, this::fg);
      this.nM = new BooleanValue("Sharpness", this, false, this::ff);
      this.nN = new BooleanValue("Knockback", this, false, this::fe);
      this.nO = new BooleanValue("Fire aspect", this, false, this::fd);
      this.nP = new ConcurrentLinkedQueue<>();
      this.nQ = new rip.vantage.commons.util.time.a();
      this.nR = new rip.vantage.commons.util.time.a();
      this.nW = false;
      this.of = new Random();
      this.og = 100;
      this.oh = 0;
      this.or = Integer.MIN_VALUE;
      this.ot = new Vector3d(0.0, 0.0, 0.0);
      this.ou = new Vector3d(0.0, 0.0, 0.0);
      this.ox = Integer.MIN_VALUE;
      this.oC = -1;
      this.oD = -1;
      this.oE = -1;
      this.oJ = -1;
      this.oM = new aej<>(9);
      this.oN = new HashMap<>();
      this.oO = new ArrayList<>();
      this.oP = new afq(afr.aJE, 300L);
      this.oQ = new afq(afr.aJE, 250L);
      this.oR = this::d;
      this.oS = this::e;
      this.oT = this::f;
      this.oU = this::e;
      this.oV = this::b;
      this.oW = this::b;
      this.oX = this::a;
      this.hV = 0;
      this.oY = this::e;
      this.oZ = this::a;
      this.pa = this::a;
      this.pb = this::b;
      this.pc = this::a;
      this.pd = this::a;
      this.pe = this::a;
      this.pf = this::f;
      var7[1] = cb.values();
      int var10000 = ((cb[])var7[1]).length;
      long var9 = 2121485407394707914L;
      var8[2] = var9;
      var9 = var8[2] ^ ((long)var10000 << 32 ^ var8[2]) & -4294967296L;
      var8[2] = var9;
      var9 = var8[2] ^ (0L ^ var8[2]) & 4294967295L;
      var8[2] = var9;

      while ((int)var8[2] < (int)(var8[2] >>> 32)) {
         cb var4 = ((cb[])var7[1])[(int)var8[2]];
         this.mu.add(var4);
         var9 = var8[2] ^ (var8[2] ^ var8[2] + 1L) & 4294967295L;
         var8[2] = var9;
      }

      this.mu.p(cb.gG);
   }

   public boolean g(EntityLivingBase var1) {
      return var1 != null
         && aHu.bki.cvA > 0.0F
         && !aHu.bki.aO
         && !aHu.bki.isOnLadder()
         && !aHu.bki.isInWater()
         && !aHu.bki.a(net.minecraft.potion.a.dka)
         && aHu.bki.cva == null;
   }

   public boolean fq() {
      return !this.mU.xq();
   }

   public boolean eB() {
      long[] var8 = new long[6];
      if (aHu.bki == null || bu.dj) {
         return false;
      } else if (this.oC == aHu.bki.aUE) {
         return false;
      } else {
         bu var10000 = this.d(bu.class);
         int var14 = bu.bQ();
         long var9 = -3209777214696461265L;
         var8[2] = var9;
         var9 = var8[2] ^ ((long)var14 ^ var8[2]) & 4294967295L;
         var8[2] = var9;
         var9 = var8[2] ^ ((long)ThreadLocalRandom.current().nextInt(9) << 32 ^ var8[2]) & -4294967296L;
         var8[2] = var9;

         while ((int)(var8[2] >>> 32) == (int)var8[2]) {
            var9 = var8[2] ^ ((long)ThreadLocalRandom.current().nextInt(9) << 32 ^ var8[2]) & -4294967296L;
            var8[2] = var9;
         }

         bm.dispatch();
         if (ahm.wh()) {
            if (!this.me.xq()) {
               bu.setSlot((int)(var8[2] >>> 32));
               bu.setSlot((int)var8[2]);
            }

            this.q(true);
         } else {
            this.q(true);
            if (!this.me.xq()) {
               bu.setSlot((int)(var8[2] >>> 32));
               bu.setSlot((int)var8[2]);
            }
         }

         this.oC = aHu.bki.aUE;
         return true;
      }
   }

   public void a(Event_en var1) {
      Object[] var7 = new Object[5];
      long[] var8 = new long[5];
      var7[0] = this.lX.xq().getName();
      long var9 = -176755943381125072L;
      var8[4] = var9;
      var9 = var8[4] ^ ((long)-1 << 32 ^ var8[4]) & -4294967296L;
      var8[4] = var9;
      switch (((String)var7[0]).hashCode()) {
         case -1885322919:
            if (((String)var7[0]).equals("Dual Sword")) {
               var9 = var8[4] ^ (8589934592L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case -1336727224:
            if (((String)var7[0]).equals("Watchdog 1.8")) {
               var9 = var8[4] ^ (12884901888L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 73298841:
            if (((String)var7[0]).equals("Legit")) {
               var9 = var8[4] ^ (0L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 609795629:
            if (((String)var7[0]).equals("Watchdog")) {
               var9 = var8[4] ^ (4294967296L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 1511128849:
            if (((String)var7[0]).equals("Watchdog 1.12")) {
               var9 = var8[4] ^ (17179869184L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
      }

      switch ((int)(var8[4] >>> 32)) {
         case 0:
         default:
            break;
         case 1:
            if (this.jF != null && aHu.bki.VW() != null && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
               var1.cF();
            }
            break;
         case 2:
            if (this.jF != null && aHu.bki.VW() != null && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
               var1.cF();
            }
            break;
         case 3:
            if (this.jF != null && aHu.bki.VW() != null && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
               var1.cF();
            }
            break;
         case 4:
            if (this.jF != null && aHu.bki.VW() != null && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
               var1.cF();
            }
      }

      if (this.me.xq() && nS && this.eZ()) {
         var1.setCancelled(false);
         var1.l(true);
      }
   }

   public boolean a(AxisAlignedBB var1, Material var2) {
      return this.a(var1, KillAuraModule::a);
   }

   public void eY() {
      this.ok = 0.0F;
      this.ol = 0.0F;
      this.om = 0.0F;
      this.on = 0.0F;
      this.oo = this.mZ.xq().floatValue();
      this.op = null;
      this.oq = 0;
      this.os = null;
      this.ot = new Vector3d(0.0, 0.0, 0.0);
      this.ou = new Vector3d(0.0, 0.0, 0.0);
      this.ov = 0;
      this.ow = 0L;
      this.ox = Integer.MIN_VALUE;
      this.oy = false;
      this.oz = 0L;
      this.oA = 0;
      this.oB = 0.0F;
      this.or = Integer.MIN_VALUE;
   }

   public void ew() {
      if (this.eT()) {
         if (this.nq.xq() && !this.nx.xq()) {
            aHu.bki.swingItem();
            this.nR.aX();
         }
      }
   }

   public boolean es() {
      return aHu.bki.ae < 8 && !this.fb();
   }

   public boolean eE() {
      return this.lX.xq().getName().equals("Watchdog") || this.eC();
   }

   public void e(Event_ek var1) {
      Object[] var8 = new Object[6];
      long[] var9 = new long[6];
      if (!this.oH && !this.oL) {
         if (this.jF != null && !aHu.bki.cvw) {
            if (this.eu()) {
               this.mA = 2;
            }

            var8[2] = this.lX.xq().getName();
            long var10 = 3433656015356489362L;
            var9[1] = var10;
            var10 = var9[1] ^ ((long)-1 << 32 ^ var9[1]) & -4294967296L;
            var9[1] = var10;
            switch (((String)var8[2]).hashCode()) {
               case -1336727224:
                  if (((String)var8[2]).equals("Watchdog 1.8")) {
                     var10 = var9[1] ^ (0L ^ var9[1]) & -4294967296L;
                     var9[1] = var10;
                  }
               default:
                  switch ((int)(var9[1] >>> 32)) {
                     case 0:
                        if (aHu.bki.cxL == 3) {
                        }
                     default:
                        this.d(this.nX);
                        if (this.eZ()) {
                           this.ey();
                        }
                  }
            }
         }
      }
   }

   public boolean gb() {
      return !this.mh.xq() || !this.mg.xq().getName().contains("1.9+");
   }

   public boolean eo() {
      Object[] var3 = new Object[]{this.e(PeircingModule.class), null};
      return this.mQ.xq() && (this.mS.xq() || (PeircingModule)var3[0] != null && ((PeircingModule)var3[0]).isEnabled());
   }

   public void eJ() {
      Object[] var7 = new Object[6];
      long[] var8 = new long[6];
      var7[2] = this.eF();
      int var10000 = ((int[])var7[2])[0] != -1 && ((int[])var7[2])[1] == -1 ? 1 : 0;
      long var9 = -8210843865512690280L;
      var8[0] = var9;
      var9 = var8[0] ^ ((long)var10000 << 32 ^ var8[0]) & -4294967296L;
      var8[0] = var9;
      if (this.oI) {
         if (!this.lX.xq().getName().equals("Watchdog")) {
            this.oI = false;
         } else if ((int)(var8[0] >>> 32) == 0 || !this.lZ.xq()) {
            if (!nS || this.eB()) {
               this.mB = false;
               this.oI = false;
               this.lX.xH().stream().filter(KillAuraModule::b).findFirst().ifPresent(this.lX::c);
               if (((int[])var7[2])[1] != -1) {
               }
            }
         }
      } else if (this.eC() && this.lZ.xq() && (int)(var8[0] >>> 32) != 0) {
         this.r(true);
         this.oG = false;
         this.lX.xH().stream().filter(KillAuraModule::a).findFirst().ifPresent(this.lX::c);
         this.oI = true;
      }
   }

   public String i(EntityLivingBase var1) {
      if (!this.eX()) {
         return "disabled";
      } else if (var1 == null) {
         return "no-target";
      } else if (this.mF == null) {
         return "no-plan";
      } else if (!this.eV()) {
         return "no-kb-source";
      } else if (this.mF.ph != var1.getEntityId()) {
         return "target-swap";
      } else if (this.mA <= 0 && !this.ev()) {
         String var10000 = OooO0o0oO0;
         if (OooO0o0oO0 == null) {
            var10000 = OooO0o0oO0 = "no-attack-win" + "dow";
         }

         return var10000;
      } else {
         return this.h(var1) ? "crit-priority" : null;
      }
   }

   public gv j(EntityLivingBase var1) {
      Object[] var21 = new Object[19];
      long[] var22 = new long[19];
      var21[11] = var1.Ve();
      gv var3 = null;
      long var23 = -6576048616679994021L;
      var22[17] = var23;
      var23 = var22[17] ^ ((long)0 << 32 ^ var22[17]) & -4294967296L;
      var22[17] = var23;

      while ((int)(var22[17] >>> 32) < 32) {
         var23 = Double.doubleToRawLongBits((Math.PI * 2) * (double)((int)(var22[17] >>> 32)) / 32.0);
         var22[0] = var23;
         var23 = Double.doubleToRawLongBits(-Math.sin(Double.longBitsToDouble(var22[0])));
         var22[14] = var23;
         var23 = Double.doubleToRawLongBits(Math.cos(Double.longBitsToDouble(var22[0])));
         var22[4] = var23;
         var23 = Double.doubleToRawLongBits(0.8);
         var22[1] = var23;

         while (Double.longBitsToDouble(var22[1]) <= 5.0) {
            var21[9] = ((AxisAlignedBB)var21[11])
               .ag(
                  Double.longBitsToDouble(var22[14]) * Double.longBitsToDouble(var22[1]),
                  0.0,
                  Double.longBitsToDouble(var22[4]) * Double.longBitsToDouble(var22[1])
               );
            var21[2] = this.a(
               var1, (AxisAlignedBB)var21[9], Double.longBitsToDouble(var22[14]), Double.longBitsToDouble(var22[4]), Double.longBitsToDouble(var22[1])
            );
            if ((gv)var21[2] != null && (var3 == null || ((gv)var21[2]).pl > var3.pl)) {
               var3 = (gv)var21[2];
            }

            if (!aHu.bkd.a(var1, ((AxisAlignedBB)var21[9]).ah(0.02, 0.0, 0.02)).isEmpty()) {
               break;
            }

            var23 = Double.doubleToRawLongBits(Double.longBitsToDouble(var22[1]) + 0.35);
            var22[1] = var23;
         }

         var23 = var22[17] + 4294967296L;
         var22[17] = var23;
      }

      return var3 != null && var3.pl >= 45.0 ? var3 : null;
   }

   public boolean fI() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fM() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fy() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public void d(List<EntityLivingBase> var1) {
      Object[] var47 = new Object[45];
      long[] var48 = new long[45];
      if (!this.mz.xq() || this.jF == null || this.es() || !this.et() || !this.er()) {
         int var10000 = this.eT() ? 1 : 0;
         long var49 = -1700968917514720915L;
         var48[26] = var49;
         var49 = var48[26] ^ ((long)var10000 ^ var48[26]) & 4294967295L;
         var48[26] = var49;
         if ((int)var48[26] == 0) {
            this.ox = Integer.MIN_VALUE;
            this.oy = false;
            this.oz = 0L;
         }

         if (!this.mV.xq().getName().equals("Grim") || !this.fc()) {
            if (!this.eC() && this.mp.xq() && this.jF != null && (nT || !this.nz.xq())) {
               var49 = (long)aHu.bki.ae;
               var48[22] = var49;
               var10000 = this.mq.xq().intValue();
               var49 = 2667138821332380737L;
               var48[24] = var49;
               var49 = var48[24] ^ ((long)var10000 << 32 ^ var48[24]) & -4294967296L;
               var48[24] = var49;
               if ((int)var48[22] < (int)(var48[24] >>> 32) && aHu.bki.aUE != this.mC) {
                  this.mC = aHu.bki.aUE;
                  var49 = var48[26] ^ ((long)(this.mV.xq().getName().equals("Grim") && this.nv != null ? 1 : 0) << 32 ^ var48[26]) & -4294967296L;
                  var48[26] = var49;
                  if ((int)(var48[26] >>> 32) != 0) {
                     var49 = (long)Float.floatToRawIntBits(aHu.bki.pn + net.minecraft.util.bt.bN(this.nv.getX() - aHu.bki.pn));
                     var48[4] = var49;
                     ahu.m(
                        new net.minecraft.network.play.client.h(
                           aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, Float.intBitsToFloat((int)var48[4]), this.nv.getY(), aHu.bki.aO
                        )
                     );
                  }

                  var47[4] = this.lV.xq().getName();
                  var49 = -1L;
                  var48[38] = var49;
                  switch (((String)var47[4]).hashCode()) {
                     case -1818398616:
                        if (((String)var47[4]).equals("Single")) {
                           var49 = 1L;
                           var48[38] = var49;
                        }
                        break;
                     case -1805606060:
                        if (((String)var47[4]).equals("Switch")) {
                           var49 = 0L;
                           var48[38] = var49;
                        }
                        break;
                     case 718473776:
                        if (((String)var47[4]).equals("Multiple")) {
                           var49 = 2L;
                           var48[38] = var49;
                        }
                  }

                  switch ((int)var48[38]) {
                     case 0:
                     case 1:
                        var47[35] = this.a((int)(var48[26] >>> 32) != 0 ? this.nv : bs.fk, this.mj.xq().doubleValue());
                        if ((net.minecraft.util.ce)var47[35] != null) {
                           this.b((net.minecraft.util.ce)var47[35]);
                        } else if (!this.mQ.xq()) {
                           this.d(this.jF);
                        }

                        this.e(this.jF);
                        break;
                     case 2:
                        var49 = Double.doubleToRawLongBits(this.mj.xq().doubleValue());
                        var48[31] = var49;
                        var1.stream().filter(var0x -> KillAuraModule.d(Double.longBitsToDouble(var48[31]), var0x)).forEach(this::m);
                  }

                  if ((int)(var48[26] >>> 32) != 0) {
                     ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, aHu.bki.aO));
                  }

                  this.nQ.aX();
                  return;
               }
            }

            var49 = this.eC() ? 1L : 0L;
            var48[22] = var49;
            net.minecraft.util.cw var4 = (int)var48[22] != 0 ? null : this.eq();
            var49 = Double.doubleToRawLongBits((int)var48[22] != 0 ? -1.0 : (Double)var4.wV());
            var48[40] = var49;
            var49 = (long)((int)var48[22] == 0 && (Boolean)var4.wU() ? 1 : 0);
            var48[38] = var49;
            var10000 = (int)var48[22] != 0
               ? (this.oE != -1 && aHu.bki.aUE - this.oE < 2 ? 0 : 1)
               : (!this.nQ.T(this.nV) || !this.nR.T((long)(Double.longBitsToDouble(var48[40]) * 50.0)) && (int)var48[38] == 0 ? 0 : 1);
            var49 = -2579398992067077263L;
            var48[32] = var49;
            var49 = var48[32] ^ ((long)var10000 ^ var48[32]) & 4294967295L;
            var48[32] = var49;
            if ((int)var48[32] != 0 && this.jF != null) {
               if ((int)var48[22] == 0) {
                  var49 = (long)((double)this.mo.xx().longValue() * 1.5);
                  var48[31] = var49;
                  this.nV = 1000L / var48[31];
               }

               if (((int)var48[22] != 0 || Math.sin((double)this.nV) + 1.0 > Math.random() || this.nQ.T(this.nV + 500L) || Math.random() > 0.5)
                  && (nT || !this.nz.xq())) {
                  var49 = Double.doubleToRawLongBits(this.mj.xq().doubleValue());
                  var48[31] = var49;
                  var10000 = this.mV.xq().getName().equals("Grim") && this.nv != null ? 1 : 0;
                  var49 = -969027368137193751L;
                  var48[28] = var49;
                  var49 = var48[28] ^ ((long)var10000 << 32 ^ var48[28]) & -4294967296L;
                  var48[28] = var49;
                  var47[19] = (int)(var48[28] >>> 32) != 0 ? this.nv : bs.fk;
                  var47[30] = this.a((Vector2f)var47[19], Double.longBitsToDouble(var48[31]));
                  if ((int)(var48[28] >>> 32) != 0) {
                     var49 = (long)Float.floatToRawIntBits(aHu.bki.pn + net.minecraft.util.bt.bN(this.nv.getX() - aHu.bki.pn));
                     var48[12] = var49;
                     ahu.m(
                        new net.minecraft.network.play.client.h(
                           aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, Float.intBitsToFloat((int)var48[12]), this.nv.getY(), aHu.bki.aO
                        )
                     );
                  }

                  var47[12] = this.lV.xq().getName();
                  var49 = -965450462576023504L;
                  var48[14] = var49;
                  var49 = var48[14] ^ ((long)-1 ^ var48[14]) & 4294967295L;
                  var48[14] = var49;
                  switch (((String)var47[12]).hashCode()) {
                     case -1818398616:
                        if (((String)var47[12]).equals("Single")) {
                           var49 = var48[14] ^ (1L ^ var48[14]) & 4294967295L;
                           var48[14] = var49;
                        }
                        break;
                     case -1805606060:
                        if (((String)var47[12]).equals("Switch")) {
                           var49 = var48[14] ^ (0L ^ var48[14]) & 4294967295L;
                           var48[14] = var49;
                        }
                        break;
                     case 718473776:
                        if (((String)var47[12]).equals("Multiple")) {
                           var49 = var48[14] ^ (2L ^ var48[14]) & 4294967295L;
                           var48[14] = var49;
                        }
                  }

                  switch ((int)var48[14]) {
                     case 0:
                     case 1:
                        var49 = var48[14]
                           ^ (
                                 (long)(
                                          (!((double)aHu.bki.T((Entity)this.jF) <= Double.longBitsToDouble(var48[31])) || this.mQ.xq())
                                                && ((net.minecraft.util.ce)var47[30] == null || ((net.minecraft.util.ce)var47[30]).dCM != this.jF)
                                             ? 0
                                             : 1
                                       )
                                       << 32
                                    ^ var48[14]
                              )
                              & -4294967296L;
                        var48[14] = var49;
                        if ((int)(var48[14] >>> 32) != 0) {
                           if ((int)var48[26] == 0 || this.a(this.jF, (net.minecraft.util.ce)var47[30], Double.longBitsToDouble(var48[31]))) {
                              if ((net.minecraft.util.ce)var47[30] != null) {
                                 this.b((net.minecraft.util.ce)var47[30]);
                              } else {
                                 this.d(this.jF);
                              }

                              this.e(this.jF);
                           }
                        } else if ((net.minecraft.util.ce)var47[30] == null || ((net.minecraft.util.ce)var47[30]).dCK != net.minecraft.util.cf.dCP) {
                           var47[10] = this.mg.xq().getName();
                           var49 = var48[32] ^ (-4294967296L ^ var48[32]) & -4294967296L;
                           var48[32] = var49;
                           switch (((String)var47[10]).hashCode()) {
                              case -1955878649:
                                 if (((String)var47[10]).equals("Normal")) {
                                    var49 = var48[32] ^ (0L ^ var48[32]) & -4294967296L;
                                    var48[32] = var49;
                                 }
                                 break;
                              case -957532567:
                                 if (((String)var47[10]).equals("Hit Select")) {
                                    var49 = var48[32] ^ (4294967296L ^ var48[32]) & -4294967296L;
                                    var48[32] = var49;
                                 }
                           }

                           switch ((int)(var48[32] >>> 32)) {
                              case 0:
                              case 1:
                                 if (aHu.bjS.bGV != 0.0F) {
                                    return;
                                 }

                                 if ((int)var48[26] != 0) {
                                    this.ew();
                                 }
                           }
                        } else if (((net.minecraft.util.ce)var47[30]).dCM instanceof EntityLivingBase) {
                           this.b((net.minecraft.util.ce)var47[30]);
                           this.e((EntityLivingBase)((net.minecraft.util.ce)var47[30]).dCM);
                        }
                        break;
                     case 2:
                        var1.removeIf(var0x -> KillAuraModule.c(Double.longBitsToDouble(var48[31]), var0x));
                        if (!var1.isEmpty()) {
                           var1.forEach(this::l);
                        }
                  }

                  if ((int)(var48[28] >>> 32) != 0) {
                     ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, aHu.bki.aO));
                  }

                  this.nQ.aX();
               }
            }
         }
      }
   }

   public void d(ej var1) {
      Object[] var18 = new Object[16];
      long[] var19 = new long[16];
      if (!this.oL) {
         label124: {
            this.nP.forEach(ahu::n);
            this.nP.clear();
            this.oc++;
            bu var10000 = this.d(bu.class);
            if (bu.bO() != null) {
               var10000 = this.d(bu.class);
               if (bu.bO().bP() instanceof net.minecraft.item.cp) {
                  break label124;
               }
            }

            nS = false;
         }

         if (!be.aY()) {
            if (this.jF == null || aHu.bki.cvw || this.e(ScaffoldModule.class).isEnabled()) {
               if (this.eC()) {
                  this.r(true);
               } else if (!this.lX.xq().getName().equals("Watchdog 1.12")) {
                  if (this.lX.xq().getName().equals("Watchdog") && !this.mB && nS && !bu.dj) {
                     if (this.eB()) {
                        this.mB = true;
                     }
                  } else if (!bb.aW()) {
                     this.q(false);
                  }
               } else if (!bb.aW()) {
                  long var20 = 5130630948606154717L;
                  var19[0] = var20;
                  var20 = var19[0] ^ ((long)aHu.bjS.bHa << 32 ^ var19[0]) & -4294967296L;
                  var19[0] = var20;

                  do {
                     var20 = var19[0] ^ ((long)ThreadLocalRandom.current().nextInt(8) ^ var19[0]) & 4294967295L;
                     var19[0] = var20;
                  } while ((int)(var19[0] >>> 32) == (int)var19[0]);

                  if (nS && !bu.dj) {
                     aHu.BG().u(new net.minecraft.network.play.client.l((int)var19[0]));
                     aHu.bjS.bHa = (int)var19[0];
                     aHu.BG().u(new net.minecraft.network.play.client.l((int)(var19[0] >>> 32)));
                     aHu.bjS.bHa = (int)(var19[0] >>> 32);
                     nS = false;
                  }
               }

               this.jF = null;
            }

            if (this.jF != null) {
               if (!this.mN.xq().getName().equals("None")) {
                  this.ek();
                  List<EntityLivingBase> var2;
                  if (this.lV.xq().getName().equals("Single")) {
                     var2 = new ArrayList<>();
                     if (this.jF != null) {
                        var2.add(this.jF);
                     }
                  } else {
                     var2 = this.nX;
                  }

                  var18[15] = var2.iterator();

                  while (((Iterator)var18[15]).hasNext()) {
                     var18[1] = (EntityLivingBase)((Iterator)var18[15]).next();
                     cn var5 = new cn(this.sj().sk(), this.sj().sl(), this.sj().sk());
                     if (!this.mO.xq()) {
                        var5 = new cn(Color.WHITE, Color.WHITE, Color.WHITE);
                     }

                     var18[14] = this.mN.xq().getName();
                     long var24 = -7853577695786956555L;
                     var19[11] = var24;
                     var24 = var19[11] ^ ((long)-1 << 32 ^ var19[11]) & -4294967296L;
                     var19[11] = var24;
                     switch (((String)var18[14]).hashCode()) {
                        case 66987:
                           if (((String)var18[14]).equals("Box")) {
                              var24 = var19[11] ^ (4294967296L ^ var19[11]) & -4294967296L;
                              var19[11] = var24;
                           }
                           break;
                        case 2547280:
                           if (((String)var18[14]).equals("Ring")) {
                              var24 = var19[11] ^ (0L ^ var19[11]) & -4294967296L;
                              var19[11] = var24;
                           }
                     }

                     switch ((int)(var19[11] >>> 32)) {
                        case 0:
                           cf.a(new ct((EntityLivingBase)var18[1], var5));
                           break;
                        case 1:
                           var18[9] = this.mP.xq().getName();
                           var24 = var19[11] ^ ~var19[11] & 4294967295L;
                           var19[11] = var24;
                           switch (((String)var18[9]).hashCode()) {
                              case 2201263:
                                 if (((String)var18[9]).equals("Full")) {
                                    var24 = var19[11] ^ (0L ^ var19[11]) & 4294967295L;
                                    var19[11] = var24;
                                 }
                                 break;
                              case 63058813:
                                 if (((String)var18[9]).equals("Above")) {
                                    var24 = var19[11] ^ (1L ^ var19[11]) & 4294967295L;
                                    var19[11] = var24;
                                 }
                           }

                           switch ((int)var19[11]) {
                              case 0:
                                 cf.a(new cp((EntityLivingBase)var18[1], var5));
                                 break;
                              case 1:
                                 cf.a(new co((EntityLivingBase)var18[1], var5));
                           }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean fb() {
      Object[] var3 = new Object[]{this.e(SpeedModule.class), null};
      return ((SpeedModule)var3[0]).isEnabled()
         && ((SpeedModule)var3[0]).hn().xq() instanceof Speed_GrimMode
         && ((Speed_GrimMode)((SpeedModule)var3[0]).hn().xq()).Sb.xq();
   }

   public boolean a(EntityLivingBase var1, net.minecraft.util.ce var2, double var3) {
      long[] var18 = new long[12];
      if (!this.eT()) {
         return true;
      } else if (var1 == null) {
         this.ox = Integer.MIN_VALUE;
         this.oy = false;
         this.oz = 0L;
         return false;
      } else {
         int var10000 = (this.mQ.xq() || !((double)aHu.bki.T((Entity)var1) <= var3)) && (var2 == null || var2.dCM != var1) ? 0 : 1;
         long var19 = -3133444296411455833L;
         var18[8] = var19;
         var19 = var18[8] ^ ((long)var10000 ^ var18[8]) & 4294967295L;
         var18[8] = var19;
         if ((int)var18[8] == 0) {
            this.oy = false;
            this.ox = Integer.MIN_VALUE;
            this.oz = 0L;
            return false;
         } else {
            var19 = var18[8] ^ ((long)var1.getEntityId() << 32 ^ var18[8]) & -4294967296L;
            var18[8] = var19;
            var19 = System.currentTimeMillis();
            var18[9] = var19;
            if (this.oy && this.ox == (int)(var18[8] >>> 32)) {
               return var18[9] >= this.oz;
            } else {
               this.ox = (int)(var18[8] >>> 32);
               this.oy = true;
               var19 = this.a(this.nt.xq().doubleValue(), this.nu.xq().doubleValue(), 0L, 450L);
               var18[11] = var19;
               this.oz = var18[9] + var18[11];
               return var18[11] <= 0L;
            }
         }
      }
   }

   public boolean fP() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean gc() {
      return !this.mg.xq().getName().contains("1.9+");
   }

   public Vector2f b(Vector2f var1) {
      Object[] var59 = new Object[57];
      long[] var60 = new long[57];
      if (!this.eT()) {
         return var1;
      } else {
         var59[36] = this.eS();
         if (this.jF == null) {
            return var1;
         } else {
            long var61 = (long)Float.floatToRawIntBits(this.mZ.xq().floatValue());
            var60[41] = var61;
            var61 = (long)Float.floatToRawIntBits(this.mY.xq().floatValue());
            var60[27] = var61;
            var61 = (long)Float.floatToRawIntBits(Math.max(0.25F, this.nf.xq().floatValue()));
            var60[56] = var61;
            var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(this.ne.xq().floatValue() / 100.0F, 0.4F, 1.0F));
            var60[20] = var61;
            if (this.oo <= 0.001F) {
               this.oo = Float.intBitsToFloat((int)var60[41]);
            }

            int var10000 = this.jF.getEntityId();
            var61 = -1107274486070775667L;
            var60[19] = var61;
            var61 = var60[19] ^ ((long)var10000 ^ var60[19]) & 4294967295L;
            var60[19] = var61;
            if ((int)var60[19] != this.or) {
               this.ok = 0.0F;
               this.ol = 0.0F;
               this.om = 0.0F;
               this.on = 0.0F;
               this.oo = Float.intBitsToFloat((int)var60[41]);
               this.op = null;
               this.oq = 0;
               this.os = null;
               this.ov = 0;
               this.ow = 0L;
               this.ox = Integer.MIN_VALUE;
               this.oy = false;
               this.oz = 0L;
               this.oA = 0;
               this.oB = 0.0F;
               this.or = (int)var60[19];
               this.a((Vector2f)var59[36], var1);
            }

            var59[49] = var1;
            var61 = 5338581638949659881L;
            var60[47] = var61;
            var61 = var60[47] ^ ((long)0 << 32 ^ var60[47]) & -4294967296L;
            var60[47] = var61;
            if (this.op != null) {
               var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(this.op.x - ((Vector2f)var59[36]).x));
               var60[50] = var61;
               var61 = (long)Float.floatToRawIntBits(this.op.y - ((Vector2f)var59[36]).y);
               var60[5] = var61;
               var61 = (long)Float.floatToRawIntBits(
                  (float)Math.hypot((double)Float.intBitsToFloat((int)var60[50]), (double)Float.intBitsToFloat((int)var60[5]))
               );
               var60[8] = var61;
               if (!(Float.intBitsToFloat((int)var60[8]) < 1.15F) && this.oq-- > 0) {
                  var59[49] = this.op;
                  var61 = var60[47] ^ (4294967296L ^ var60[47]) & -4294967296L;
                  var60[47] = var61;
               } else {
                  this.op = null;
               }
            }

            var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(((Vector2f)var59[49]).x - ((Vector2f)var59[36]).x));
            var60[50] = var61;
            var61 = (long)Float.floatToRawIntBits(((Vector2f)var59[49]).y - ((Vector2f)var59[36]).y);
            var60[5] = var61;
            var61 = (long)Float.floatToRawIntBits((float)Math.hypot((double)Float.intBitsToFloat((int)var60[50]), (double)Float.intBitsToFloat((int)var60[5])));
            var60[8] = var61;
            var61 = (long)Float.floatToRawIntBits(Math.max(0.001F, Float.intBitsToFloat((int)var60[8])));
            var60[3] = var61;
            var61 = (long)Float.floatToRawIntBits(this.nh.xq().floatValue());
            var60[54] = var61;
            var59[55] = aep.a((Vector2f)var59[36], this.mj.xq().doubleValue() + 0.15, this.ep(), aHu.bki, this.eo());
            var61 = var60[19]
               ^ (
                     (long)(
                              (net.minecraft.util.ce)var59[55] != null
                                    && ((net.minecraft.util.ce)var59[55]).dCK == net.minecraft.util.cf.dCP
                                    && ((net.minecraft.util.ce)var59[55]).dCM == this.jF
                                 ? 1
                                 : 0
                           )
                           << 32
                        ^ var60[19]
                  )
                  & -4294967296L;
            var60[19] = var61;
            if ((int)(var60[47] >>> 32) == 0 && (int)(var60[19] >>> 32) != 0 && Float.intBitsToFloat((int)var60[8]) <= Float.intBitsToFloat((int)var60[54])) {
               this.ov = Math.max(this.ov, this.nj.xq().intValue());
            }

            if ((int)(var60[47] >>> 32) == 0
               && this.ov > 0
               && (int)(var60[19] >>> 32) != 0
               && Float.intBitsToFloat((int)var60[8]) <= Float.intBitsToFloat((int)var60[54]) * 1.35F) {
               this.ov--;
               this.om *= 0.42F;
               this.on *= 0.42F;
               return ajj.b(new Vector2f(((Vector2f)var59[36]).x, ((Vector2f)var59[36]).y), (Vector2f)var59[36]);
            } else {
               if (this.ov > 0) {
                  this.ov--;
               }

               if (Float.intBitsToFloat((int)var60[8]) < 0.001F) {
                  this.om *= 0.6F;
                  this.on *= 0.6F;
                  return ajj.b(new Vector2f(((Vector2f)var59[36]).x, net.minecraft.util.bt.I(((Vector2f)var59[36]).y, -90.0F, 90.0F)), (Vector2f)var59[36]);
               } else {
                  var61 = (long)Float.floatToRawIntBits(Math.min(this.mX.xq().floatValue(), Float.intBitsToFloat((int)var60[8])));
                  var60[15] = var61;
                  if (Float.intBitsToFloat((int)var60[8]) >= Float.intBitsToFloat((int)var60[27])) {
                     this.ok = this.ok / oi + this.b(Float.intBitsToFloat((int)var60[15]) / oj, Float.intBitsToFloat((int)var60[15]));
                     this.ol = this.ol / oi + this.b(Float.intBitsToFloat((int)var60[15]) / oj, Float.intBitsToFloat((int)var60[15]));
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[41]) * (0.78F + this.of.nextFloat() * 0.32F));
                     var60[32] = var61;
                     this.oo = Math.max(this.oo, Float.intBitsToFloat((int)var60[32]));
                  } else {
                     this.ok = this.ok / oi;
                     this.ol = this.ol / oi;
                     if (this.oo < Float.intBitsToFloat((int)var60[56])) {
                        this.oo = Float.intBitsToFloat((int)var60[56]) + this.of.nextFloat() * 0.7F;
                     } else {
                        this.oo = Math.max(Float.intBitsToFloat((int)var60[56]), this.oo / oj);
                     }
                  }

                  var61 = (long)Float.floatToRawIntBits(this.mW.xq().floatValue());
                  var60[32] = var61;
                  if (Float.intBitsToFloat((int)var60[8]) < 3.5F) {
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[32]) * (0.82F + Float.intBitsToFloat((int)var60[20]) * 0.12F));
                     var60[32] = var61;
                  }

                  this.om = this.om
                     + this.ok
                     + Float.intBitsToFloat((int)var60[32]) * Float.intBitsToFloat((int)var60[50]) / Float.intBitsToFloat((int)var60[3]);
                  this.on = this.on
                     + this.ol
                     + Float.intBitsToFloat((int)var60[32]) * Float.intBitsToFloat((int)var60[5]) / Float.intBitsToFloat((int)var60[3]);
                  var61 = (long)Float.floatToRawIntBits(1.0F);
                  var60[6] = var61;
                  var61 = (long)Float.floatToRawIntBits(this.nl.xq().floatValue());
                  var60[28] = var61;
                  if (Float.intBitsToFloat((int)var60[28]) > 1.0E-4F) {
                     var61 = (long)Float.floatToRawIntBits(
                        Float.intBitsToFloat((int)var60[6]) + this.b(Float.intBitsToFloat((int)var60[28]) * 0.42F, Float.intBitsToFloat((int)var60[28]))
                     );
                     var60[6] = var61;
                  }

                  if ((int)(var60[47] >>> 32) == 0
                     && Float.intBitsToFloat((int)var60[8]) > Float.intBitsToFloat((int)var60[54]) * 1.6F
                     && Float.intBitsToFloat((int)var60[8]) < Float.intBitsToFloat((int)var60[27]) * 1.45F) {
                     var61 = (long)Float.floatToRawIntBits(this.nm.xq().floatValue() / 100.0F);
                     var60[23] = var61;
                     if (this.oA <= 0 && Float.intBitsToFloat((int)var60[23]) > 1.0E-4F && this.of.nextFloat() < Float.intBitsToFloat((int)var60[23]) * 0.12F) {
                        this.oA = 1 + this.of.nextInt(2);
                        this.oB = this.nn.xq().floatValue() * (0.65F + this.of.nextFloat() * 0.55F);
                     }
                  }

                  if (this.oA > 0) {
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[6]) * (1.0F + this.oB));
                     var60[6] = var61;
                     this.oA--;
                  } else {
                     this.oB *= 0.55F;
                  }

                  var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var60[6]), 0.72F, 1.55F));
                  var60[6] = var61;
                  var61 = (long)Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int)var60[56]), this.oo * Float.intBitsToFloat((int)var60[6])));
                  var60[23] = var61;
                  var61 = (long)Float.floatToRawIntBits((float)Math.hypot((double)this.om, (double)this.on));
                  var60[42] = var61;
                  if (Float.intBitsToFloat((int)var60[42]) > Float.intBitsToFloat((int)var60[23])) {
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[23]) * (0.52F + this.of.nextFloat() * 0.48F));
                     var60[43] = var61;
                     this.om = this.om / Float.intBitsToFloat((int)var60[42]) * Float.intBitsToFloat((int)var60[43]);
                     this.on = this.on / Float.intBitsToFloat((int)var60[42]) * Float.intBitsToFloat((int)var60[43]);
                  }

                  if (Float.intBitsToFloat((int)var60[8]) < 2.0F) {
                     var61 = (long)Float.floatToRawIntBits(0.86F + Float.intBitsToFloat((int)var60[20]) * 0.08F);
                     var60[43] = var61;
                     this.om = this.om * Float.intBitsToFloat((int)var60[43]);
                     this.on = this.on * Float.intBitsToFloat((int)var60[43]);
                  } else if (Float.intBitsToFloat((int)var60[8]) < 5.0F) {
                     this.om *= 0.94F;
                     this.on *= 0.94F;
                  }

                  var61 = (long)Float.floatToRawIntBits(this.nk.xq().floatValue());
                  var60[43] = var61;
                  if ((int)(var60[47] >>> 32) == 0
                     && Float.intBitsToFloat((int)var60[43]) > 0.01F
                     && Float.intBitsToFloat((int)var60[8]) > Float.intBitsToFloat((int)var60[54]) * 1.25F
                     && Float.intBitsToFloat((int)var60[8]) < 14.0F) {
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[43]) * (0.86F + this.of.nextFloat() * 0.24F));
                     var60[18] = var61;
                     var61 = (long)Float.floatToRawIntBits((float)Math.hypot((double)this.om, (double)this.on));
                     var60[46] = var61;
                     if (Float.intBitsToFloat((int)var60[46]) < Float.intBitsToFloat((int)var60[18])) {
                        var61 = (long)Float.floatToRawIntBits(
                           (Float.intBitsToFloat((int)var60[18]) - Float.intBitsToFloat((int)var60[46])) * (0.72F + this.of.nextFloat() * 0.36F)
                        );
                        var60[51] = var61;
                        this.om = this.om + Float.intBitsToFloat((int)var60[50]) / Float.intBitsToFloat((int)var60[3]) * Float.intBitsToFloat((int)var60[51]);
                        this.on = this.on + Float.intBitsToFloat((int)var60[5]) / Float.intBitsToFloat((int)var60[3]) * Float.intBitsToFloat((int)var60[51]);
                     }
                  }

                  var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var60[8]) / 45.0F, 0.0F, 1.0F));
                  var60[18] = var61;
                  var61 = (long)Float.floatToRawIntBits(
                     (0.16F + Float.intBitsToFloat((int)var60[18]) * 0.42F) * (0.55F + Float.intBitsToFloat((int)var60[20]) * 0.45F)
                  );
                  var60[46] = var61;
                  var61 = (long)Float.floatToRawIntBits(
                     Float.intBitsToFloat((int)var60[46]) * net.minecraft.util.bt.I(0.88F + (Float.intBitsToFloat((int)var60[6]) - 1.0F) * 0.5F, 0.74F, 1.18F)
                  );
                  var60[46] = var61;
                  if (this.oB > 0.02F) {
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[46]) * (1.0F + this.oB * 0.35F));
                     var60[46] = var61;
                  }

                  if ((int)(var60[47] >>> 32) != 0) {
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[46]) * 0.55F);
                     var60[46] = var61;
                  }

                  var61 = (long)Float.floatToRawIntBits(
                     ((Vector2f)var59[36]).x + this.om + Float.intBitsToFloat((int)var60[50]) * Float.intBitsToFloat((int)var60[46])
                  );
                  var60[51] = var61;
                  var61 = (long)Float.floatToRawIntBits(
                     net.minecraft.util.bt.I(
                        ((Vector2f)var59[36]).y + this.on + Float.intBitsToFloat((int)var60[5]) * Float.intBitsToFloat((int)var60[46]) * 0.85F, -89.9F, 89.9F
                     )
                  );
                  var60[40] = var61;
                  if ((int)(var60[47] >>> 32) == 0 && Float.intBitsToFloat((int)var60[8]) < 1.65F) {
                     var61 = (long)Float.floatToRawIntBits((0.56F + Float.intBitsToFloat((int)var60[20]) * 0.28F) * (0.94F + this.of.nextFloat() * 0.1F));
                     var60[16] = var61;
                     var61 = (long)Float.floatToRawIntBits(
                        ((Vector2f)var59[36]).x + Float.intBitsToFloat((int)var60[50]) * Float.intBitsToFloat((int)var60[16])
                     );
                     var60[51] = var61;
                     var61 = (long)Float.floatToRawIntBits(
                        net.minecraft.util.bt.I(
                           ((Vector2f)var59[36]).y + Float.intBitsToFloat((int)var60[5]) * Float.intBitsToFloat((int)var60[16]), -89.9F, 89.9F
                        )
                     );
                     var60[40] = var61;
                     this.om *= 0.55F;
                     this.on *= 0.55F;
                  }

                  var61 = (long)Float.floatToRawIntBits(this.nd.xq().floatValue());
                  var60[16] = var61;
                  if (Float.intBitsToFloat((int)var60[16]) > 0.0F && Float.intBitsToFloat((int)var60[8]) > 0.35F) {
                     var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var60[8]) / 16.0F, 0.25F, 1.0F));
                     var60[2] = var61;
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[2]) * (1.05F - Float.intBitsToFloat((int)var60[20]) * 0.35F));
                     var60[2] = var61;
                     if ((int)(var60[47] >>> 32) != 0) {
                        var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[2]) * 0.8F);
                        var60[2] = var61;
                     }

                     var61 = (long)Float.floatToRawIntBits(
                        Float.intBitsToFloat((int)var60[51])
                           + this.b(
                              Float.intBitsToFloat((int)var60[16]) * Float.intBitsToFloat((int)var60[2]),
                              Float.intBitsToFloat((int)var60[16]) * 2.2F * Float.intBitsToFloat((int)var60[2])
                           )
                     );
                     var60[51] = var61;
                     var61 = (long)Float.floatToRawIntBits(
                        Float.intBitsToFloat((int)var60[40])
                           + this.b(
                              Float.intBitsToFloat((int)var60[16]) * 0.45F * Float.intBitsToFloat((int)var60[2]),
                              Float.intBitsToFloat((int)var60[16]) * 1.5F * Float.intBitsToFloat((int)var60[2])
                           )
                     );
                     var60[40] = var61;
                     var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var60[40]), -89.9F, 89.9F));
                     var60[40] = var61;
                  }

                  if (this.no.xq() && (int)(var60[47] >>> 32) == 0) {
                     var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var60[51]) - ((Vector2f)var59[36]).x));
                     var60[2] = var61;
                     var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[40]) - ((Vector2f)var59[36]).y);
                     var60[24] = var61;
                     var61 = (long)Float.floatToRawIntBits(
                        (float)Math.hypot((double)Float.intBitsToFloat((int)var60[2]), (double)Float.intBitsToFloat((int)var60[24]))
                     );
                     var60[34] = var61;
                     if (Float.intBitsToFloat((int)var60[34]) > 0.001F) {
                        var61 = (long)Float.floatToRawIntBits(this.np.xq().floatValue());
                        var60[37] = var61;
                        var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var60[8]) / 24.0F, 0.0F, 1.0F));
                        var60[31] = var61;
                        var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[37]) * (0.85F + Float.intBitsToFloat((int)var60[31]) * 0.4F));
                        var60[37] = var61;
                        var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[37]) * (0.92F + this.of.nextFloat() * 0.2F));
                        var60[37] = var61;
                        if (Float.intBitsToFloat((int)var60[34]) > Float.intBitsToFloat((int)var60[37])) {
                           var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[37]) / Float.intBitsToFloat((int)var60[34]));
                           var60[7] = var61;
                           var61 = (long)Float.floatToRawIntBits(
                              ((Vector2f)var59[36]).x + Float.intBitsToFloat((int)var60[2]) * Float.intBitsToFloat((int)var60[7])
                           );
                           var60[51] = var61;
                           var61 = (long)Float.floatToRawIntBits(
                              net.minecraft.util.bt.I(
                                 ((Vector2f)var59[36]).y + Float.intBitsToFloat((int)var60[24]) * Float.intBitsToFloat((int)var60[7]), -89.9F, 89.9F
                              )
                           );
                           var60[40] = var61;
                           this.om *= 0.82F;
                           this.on *= 0.82F;
                        }
                     }
                  }

                  return ajj.b(new Vector2f(Float.intBitsToFloat((int)var60[51]), Float.intBitsToFloat((int)var60[40])), (Vector2f)var59[36]);
               }
            }
         }
      }
   }

   public Vector3d eR() {
      Object[] var12 = new Object[11];
      long[] var13 = new long[11];
      var12[1] = aHu.bki.Uz().x(0.0, (double)aHu.bki.getEyeHeight(), 0.0);
      long var14 = Double.doubleToRawLongBits(((Vector3d)var12[1]).g(new Vector3d(this.jF.gW, this.jF.gX + (double)this.jF.height * 0.75, this.jF.gY)));
      var13[2] = var14;
      var14 = Double.doubleToRawLongBits(Math.min(3.5, Math.max(0.0, this.ng.xq().doubleValue() + Double.longBitsToDouble(var13[2]) * 0.017)));
      var13[10] = var14;
      var12[4] = this.ot.f(this.ou);
      var14 = Double.doubleToRawLongBits(Math.max(0.35, Math.min((double)this.jF.height * 0.82, (double)this.jF.height - 0.12)));
      var13[9] = var14;
      Vector3d var9 = new Vector3d(this.jF.gW, this.jF.gX + Double.longBitsToDouble(var13[9]), this.jF.gY);
      var12[0] = var9.e(((Vector3d)var12[4]).aj(Double.longBitsToDouble(var13[10])));
      var12[8] = this.jF.Ve().af(0.18, 0.1, 0.18);
      var12[0] = this.a((Vector3d)var12[0], (AxisAlignedBB)var12[8]);
      return (Vector3d)var12[0];
   }

   public boolean fi() {
      return !this.nH.xq();
   }

   public boolean fH() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public float d(double var1, double var3) {
      return (float)Math.toDegrees(Math.atan2(-var1, var3)) - 90.0F;
   }

   public Vector2f c(EntityLivingBase var1) {
      return this.a(var1, this.mj.xq().doubleValue(), this.eo());
   }

   public void eQ() {
      Vector3d var1 = new Vector3d(this.jF.gW - this.jF.cvC, this.jF.gX - this.jF.cvD, this.jF.gY - this.jF.cvE);
      Vector3d var2 = new Vector3d(aHu.bki.gW - aHu.bki.cvC, aHu.bki.gX - aHu.bki.cvD, aHu.bki.gY - aHu.bki.cvE);
      this.ot = this.ot.aj(0.72).e(var1.aj(0.28));
      this.ou = this.ou.aj(0.76).e(var2.aj(0.24));
   }

   public boolean fQ() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public double a(AxisAlignedBB var1, int var2) {
      Object[] var34 = new Object[31];
      long[] var35 = new long[31];
      long var36 = Double.doubleToRawLongBits(1.0E-4);
      var35[10] = var36;
      int var10000 = net.minecraft.util.bt.aI(var1.dwX + 1.0E-4);
      var36 = 3249897184247992124L;
      var35[16] = var36;
      var36 = var35[16] ^ ((long)var10000 ^ var35[16]) & 4294967295L;
      var35[16] = var36;
      var10000 = net.minecraft.util.bt.aI(var1.dxa - 1.0E-4);
      var36 = 9114846606413231385L;
      var35[22] = var36;
      var36 = var35[22] ^ ((long)var10000 << 32 ^ var35[22]) & -4294967296L;
      var35[22] = var36;
      var10000 = net.minecraft.util.bt.aI(var1.dwZ + 1.0E-4);
      var36 = -6413414975697381617L;
      var35[18] = var36;
      var36 = var35[18] ^ ((long)var10000 ^ var35[18]) & 4294967295L;
      var35[18] = var36;
      var10000 = net.minecraft.util.bt.aI(var1.dxc - 1.0E-4);
      var36 = 2719067093656780144L;
      var35[1] = var36;
      var36 = var35[1] ^ ((long)var10000 << 32 ^ var35[1]) & -4294967296L;
      var35[1] = var36;
      var36 = var35[16] ^ ((long)(net.minecraft.util.bt.aI(var1.dwY) - 1) << 32 ^ var35[16]) & -4294967296L;
      var35[16] = var36;
      var10000 = Math.max(0, (int)(var35[16] >>> 32) - var2);
      var36 = -6636316189738504563L;
      var35[28] = var36;
      var36 = var35[28] ^ ((long)var10000 ^ var35[28]) & 4294967295L;
      var35[28] = var36;
      double var11 = Double.POSITIVE_INFINITY;
      var36 = var35[28] ^ ((long)((int)var35[16]) << 32 ^ var35[28]) & -4294967296L;
      var35[28] = var36;

      while ((int)(var35[28] >>> 32) <= (int)(var35[22] >>> 32)) {
         var36 = var35[22] ^ ((long)((int)var35[18]) ^ var35[22]) & 4294967295L;
         var35[22] = var36;

         while ((int)var35[22] <= (int)(var35[1] >>> 32)) {
            var36 = var35[18] ^ (0L ^ var35[18]) & -4294967296L;
            var35[18] = var36;
            var36 = var35[1] ^ ((long)((int)(var35[16] >>> 32)) ^ var35[1]) & 4294967295L;
            var35[1] = var36;

            while ((int)var35[1] >= (int)var35[28]) {
               net.minecraft.util.b var17 = new net.minecraft.util.b((int)(var35[28] >>> 32), (int)var35[1], (int)var35[22]);
               var34[3] = aHu.bkd.L(var17);
               var34[13] = ((IBlockState)var34[3]).dg().a(aHu.bkd, var17, (IBlockState)var34[3]);
               if ((AxisAlignedBB)var34[13] != null) {
                  var36 = Double.doubleToRawLongBits(Math.max(0.0, var1.dwY - ((AxisAlignedBB)var34[13]).dxb));
                  var35[23] = var36;
                  var11 = Math.min(var11, Double.longBitsToDouble(var35[23]));
                  var36 = var35[18] ^ (4294967296L ^ var35[18]) & -4294967296L;
                  var35[18] = var36;
                  break;
               }

               var36 = var35[1] ^ (var35[1] ^ var35[1] + -1L) & 4294967295L;
               var35[1] = var36;
            }

            if ((int)(var35[18] >>> 32) == 0) {
               return -1.0;
            }

            var36 = var35[22] ^ (var35[22] ^ var35[22] + 1L) & 4294967295L;
            var35[22] = var36;
         }

         var36 = var35[28] + 4294967296L;
         var35[28] = var36;
      }

      return var11 == Double.POSITIVE_INFINITY ? -1.0 : var11;
   }

   public boolean fh() {
      return !this.nH.xq();
   }

   public Vec3 k(EntityLivingBase var1) {
      Object[] var10 = new Object[8];
      long[] var11 = new long[8];
      if (var1 == null) {
         return new Vec3(0.0, 0.0, 0.0);
      } else {
         var10[5] = aHu.bki.aQ(1.0F);
         var10[2] = aHu.bki.t(bs.fk.getY(), bs.fk.getX());
         long var12 = Double.doubleToRawLongBits(this.mj.xq().doubleValue());
         var11[0] = var12;
         var10[3] = ((Vec3)var10[5])
            .an(
               ((Vec3)var10[2]).dDW * Double.longBitsToDouble(var11[0]),
               ((Vec3)var10[2]).dDX * Double.longBitsToDouble(var11[0]),
               ((Vec3)var10[2]).dDY * Double.longBitsToDouble(var11[0])
            );
         var10[7] = var1.Ve().af(0.1, 0.1, 0.1).c((Vec3)var10[5], (Vec3)var10[3]);
         return (net.minecraft.util.ce)var10[7] != null && ((net.minecraft.util.ce)var10[7]).dei != null
            ? ((net.minecraft.util.ce)var10[7]).dei.v(new Vec3(var1.gW, var1.gX, var1.gY))
            : new Vec3(0.0, (double)var1.getEyeHeight() * 0.5, 0.0);
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var28 = new Object[26];
      long[] var29 = new long[26];
      Object[] var10000 = _obf_21;
      if (_obf_21 == null) {
         var10000 = _obf_21 = new Object[1];
         var28[12] = new byte[16];
         ((byte[])var28[12])[10] = -29;
         ((byte[])var28[12])[6] = -49;
         ((byte[])var28[12])[14] = 4;
         ((byte[])var28[12])[7] = -124;
         ((byte[])var28[12])[9] = 25;
         ((byte[])var28[12])[13] = 28;
         ((byte[])var28[12])[2] = -121;
         ((byte[])var28[12])[15] = -9;
         ((byte[])var28[12])[4] = -114;
         ((byte[])var28[12])[5] = 62;
         ((byte[])var28[12])[1] = 90;
         ((byte[])var28[12])[0] = -34;
         ((byte[])var28[12])[11] = 19;
         ((byte[])var28[12])[8] = 31;
         ((byte[])var28[12])[12] = -40;
         ((byte[])var28[12])[3] = 31;
         var10000[0] = (byte[])var28[12];
      }

      var28[25] = (byte[])var10000[0];
      if (ooOO00oOO0 == null) {
         var28[18] = new byte[32];
         ((byte[])var28[18])[26] = 59;
         ((byte[])var28[18])[0] = 54;
         ((byte[])var28[18])[23] = -101;
         ((byte[])var28[18])[25] = 94;
         ((byte[])var28[18])[9] = 124;
         ((byte[])var28[18])[27] = -68;
         ((byte[])var28[18])[30] = 40;
         ((byte[])var28[18])[21] = 70;
         ((byte[])var28[18])[15] = -54;
         ((byte[])var28[18])[29] = -73;
         ((byte[])var28[18])[12] = 120;
         ((byte[])var28[18])[13] = -84;
         ((byte[])var28[18])[20] = 11;
         ((byte[])var28[18])[24] = -57;
         ((byte[])var28[18])[5] = -78;
         ((byte[])var28[18])[22] = 5;
         ((byte[])var28[18])[19] = 126;
         ((byte[])var28[18])[3] = -117;
         ((byte[])var28[18])[17] = 20;
         ((byte[])var28[18])[31] = -67;
         ((byte[])var28[18])[2] = -48;
         ((byte[])var28[18])[10] = 66;
         ((byte[])var28[18])[6] = 58;
         ((byte[])var28[18])[4] = 124;
         ((byte[])var28[18])[7] = -37;
         ((byte[])var28[18])[11] = -92;
         ((byte[])var28[18])[14] = 31;
         ((byte[])var28[18])[8] = -66;
         ((byte[])var28[18])[18] = -50;
         ((byte[])var28[18])[16] = -46;
         ((byte[])var28[18])[1] = 111;
         ((byte[])var28[18])[28] = -126;
         var28[9] = new byte[((byte[])var28[25]).length + ((byte[])var28[18]).length];
         System.arraycopy((byte[])var28[25], 0, (byte[])var28[9], 0, ((byte[])var28[25]).length);
         System.arraycopy((byte[])var28[18], 0, (byte[])var28[9], ((byte[])var28[25]).length, ((byte[])var28[18]).length);
         String var37 = _obf_20[1];
         if (_obf_20[1] == null) {
            var28[21] = "镉黉鬉鉉駉髉ꀉ鶉届ꥉ\ueb48\uf488\uf188（鄈镈\ue188\ue388".toCharArray();
            long var30 = 0L;
            var29[7] = var30;

            while ((int)var29[7] < ((char[])var28[21]).length) {
               ((char[])var28[21])[(int)var29[7]] = (char)(
                  (char)(
                     (char)(
                              ~(
                                 (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                     (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           >>> '\n'
                                                                        | (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           << 6
                                                                  )
                                                                  >>> 7
                                                               | (char)(
                                                                     (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           >>> '\n'
                                                                        | (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           << 6
                                                                  )
                                                                  << '\t'
                                                         )
                                                         ^ 'ꈡ'
                                                   )
                                                   ^ (int)var29[7]
                                             )
                                             - (int)var29[7]
                                       )
                                       + 2627
                                 )
                              )
                           )
                           >>> '\f'
                        | (char)(
                              ~(
                                 (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                     (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           >>> '\n'
                                                                        | (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           << 6
                                                                  )
                                                                  >>> 7
                                                               | (char)(
                                                                     (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           >>> '\n'
                                                                        | (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          << 5
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   << 11
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          >>> '\t'
                                                                                                                                       | (char)(
                                                                                                                                             ~((char[])var28[21])[(int)var29[7]]
                                                                                                                                          )
                                                                                                                                          << 7
                                                                                                                                 )
                                                                                                                                 ^ 28633
                                                                                                                           )
                                                                                                                           ^ (int)var29[7]
                                                                                                                     )
                                                                                                                     - '\ue419'
                                                                                                               )
                                                                                                               - (int)var29[7]
                                                                                                         )
                                                                                                         - (int)var29[7]
                                                                                                   )
                                                                                                   >>> 5
                                                                                          )
                                                                                          >>> 11
                                                                                 )
                                                                              )
                                                                           )
                                                                           << 6
                                                                  )
                                                                  << '\t'
                                                         )
                                                         ^ 'ꈡ'
                                                   )
                                                   ^ (int)var29[7]
                                             )
                                             - (int)var29[7]
                                       )
                                       + 2627
                                 )
                              )
                           )
                           << 4
                  )
               );
               var30 = (long)((int)var29[7] + 1);
               var29[7] = var30;
            }

            var37 = _obf_20[1] = new String((char[])var28[21]);
         }

         var28[11] = SecretKeyFactory.getInstance(var37);
         var28[5] = new byte[16];
         ((byte[])var28[5])[10] = -109;
         ((byte[])var28[5])[0] = 101;
         ((byte[])var28[5])[7] = 89;
         ((byte[])var28[5])[12] = 88;
         ((byte[])var28[5])[2] = -17;
         ((byte[])var28[5])[13] = 112;
         ((byte[])var28[5])[9] = -51;
         ((byte[])var28[5])[11] = 69;
         ((byte[])var28[5])[3] = 2;
         ((byte[])var28[5])[1] = 79;
         ((byte[])var28[5])[6] = 51;
         ((byte[])var28[5])[5] = 47;
         ((byte[])var28[5])[4] = -28;
         ((byte[])var28[5])[14] = -97;
         ((byte[])var28[5])[8] = -60;
         ((byte[])var28[5])[15] = 106;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var28[9], StandardCharsets.UTF_8).toCharArray(), (byte[])var28[5], 27, 256);
         var28[24] = ((SecretKeyFactory)var28[11]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var28[24];
         String var10003 = _obf_20[2];
         if (_obf_20[2] == null) {
            var28[21] = "ܑ̏\ufb0d".toCharArray();
            long var33 = 0L;
            var29[7] = var33;

            while ((int)var29[7] < ((char[])var28[21]).length) {
               ((char[])var28[21])[(int)var29[7]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                        -(
                                                                           (char)(
                                                                              (char)(
                                                                                    (char)((char)((char)(~((char[])var28[21])[(int)var29[7]]) + '\udf18') + '깯')
                                                                                       - '딴'
                                                                                 )
                                                                                 - (int)var29[7]
                                                                           )
                                                                        )
                                                                     )
                                                                     - 23156
                                                               )
                                                               + 24327
                                                         )
                                                         + '쌪'
                                                   )
                                                   + (int)var29[7]
                                             )
                                             >>> '\t'
                                          | (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                        -(
                                                                           (char)(
                                                                              (char)(
                                                                                    (char)((char)((char)(~((char[])var28[21])[(int)var29[7]]) + '\udf18') + '깯')
                                                                                       - '딴'
                                                                                 )
                                                                                 - (int)var29[7]
                                                                           )
                                                                        )
                                                                     )
                                                                     - 23156
                                                               )
                                                               + 24327
                                                         )
                                                         + '쌪'
                                                   )
                                                   + (int)var29[7]
                                             )
                                             << 7
                                    )
                                    ^ 15930
                              )
                              + (int)var29[7]
                        )
                        + (int)var29[7]
                  )
               );
               var33 = (long)((int)var29[7] + 1);
               var29[7] = var33;
            }

            var10003 = _obf_20[2] = new String((char[])var28[21]);
         }

         SecretKeySpec var38 = new SecretKeySpec(var10002, var10003);
         ooOO00oOO0 = var38;
      }

      var28[0] = Base64.getDecoder().decode(var1);
      var28[3] = Arrays.copyOfRange((byte[])var28[0], 0, 16);
      var28[14] = Arrays.copyOfRange((byte[])var28[0], 16, ((byte[])var28[0]).length);
      String var39 = _obf_20[3];
      if (_obf_20[3] == null) {
         var28[21] = "⬊\udb01\ueb38ᬷପꬢꭚ\udb56鯉㯁毺寱⯪诡謜\ueb1a\udb92鮫ᮦ鮻".toCharArray();
         long var35 = 0L;
         var29[7] = var35;

         while ((int)var29[7] < ((char[])var28[21]).length) {
            ((char[])var28[21])[(int)var29[7]] = (char)(
               (char)(
                  (char)(
                        (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                                   (char)(
                                                         (char)(
                                                               -(
                                                                  (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             ~(
                                                                                                (char)(
                                                                                                   (char)(
                                                                                                            -(
                                                                                                               (char)(
                                                                                                                  (char)(~((char[])var28[21])[(int)var29[7]])
                                                                                                                        << 6
                                                                                                                     | (char)(
                                                                                                                           ~((char[])var28[21])[(int)var29[7]]
                                                                                                                        )
                                                                                                                        >>> '\n'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         >>> '\t'
                                                                                                      | (char)(
                                                                                                            -(
                                                                                                               (char)(
                                                                                                                  (char)(~((char[])var28[21])[(int)var29[7]])
                                                                                                                        << 6
                                                                                                                     | (char)(
                                                                                                                           ~((char[])var28[21])[(int)var29[7]]
                                                                                                                        )
                                                                                                                        >>> '\n'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         << 7
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          ^ (int)var29[7]
                                                                                    )
                                                                                    - 11497
                                                                              )
                                                                              ^ (int)var29[7]
                                                                        )
                                                                        - '띝'
                                                                  )
                                                               )
                                                            )
                                                            - (int)var29[7]
                                                      )
                                                      ^ '핅'
                                                )
                                                >>> '\t'
                                             | (char)(
                                                   (char)(
                                                         (char)(
                                                               -(
                                                                  (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             ~(
                                                                                                (char)(
                                                                                                   (char)(
                                                                                                            -(
                                                                                                               (char)(
                                                                                                                  (char)(~((char[])var28[21])[(int)var29[7]])
                                                                                                                        << 6
                                                                                                                     | (char)(
                                                                                                                           ~((char[])var28[21])[(int)var29[7]]
                                                                                                                        )
                                                                                                                        >>> '\n'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         >>> '\t'
                                                                                                      | (char)(
                                                                                                            -(
                                                                                                               (char)(
                                                                                                                  (char)(~((char[])var28[21])[(int)var29[7]])
                                                                                                                        << 6
                                                                                                                     | (char)(
                                                                                                                           ~((char[])var28[21])[(int)var29[7]]
                                                                                                                        )
                                                                                                                        >>> '\n'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         << 7
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          ^ (int)var29[7]
                                                                                    )
                                                                                    - 11497
                                                                              )
                                                                              ^ (int)var29[7]
                                                                        )
                                                                        - '띝'
                                                                  )
                                                               )
                                                            )
                                                            - (int)var29[7]
                                                      )
                                                      ^ '핅'
                                                )
                                                << 7
                                       )
                                       - (int)var29[7]
                                 )
                                 ^ '뚾'
                           )
                           - (int)var29[7]
                     )
                     - (int)var29[7]
               )
            );
            var35 = (long)((int)var29[7] + 1);
            var29[7] = var35;
         }

         var39 = _obf_20[3] = new String((char[])var28[21]);
      }

      var28[8] = Cipher.getInstance(var39);
      ((Cipher)var28[8]).init(2, (SecretKey)ooOO00oOO0, new IvParameterSpec((byte[])var28[3]));
      var28[16] = ((Cipher)var28[8]).doFinal((byte[])var28[14]);
      return OoOO0o0OO0[var0] = new String((byte[])var28[16], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void f(Event_ek var1) {
      Object[] var20 = new Object[18];
      long[] var21 = new long[18];
      this.oF = false;
      this.oL = false;
      if (!this.eI()) {
         if (this.oH) {
            this.eN();
         } else {
            this.eJ();
            this.eK();
            if (aHu.bki.isSprinting() || this.jF == null || !this.mz.xq()) {
               this.mE = false;
            }

            if (!bs.bK()) {
               if (this.mA > 0) {
                  this.mA--;
               }

               mD = this.mA > 0;
               if (this.lX.xq().getName().equals("Watchdog 1.12")
                  && !ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)
                  && bi.dx != null
                  && bi.dx.contains("hypixel")
                  && aHu.bki.aUE % 5 == 0) {
                  String var10000 = oOoO00OoO0;
                  if (oOoO00OoO0 == null) {
                     var10000 = oOoO00OoO0 = "USE THIS AUTOBLOCK CONFIG ON 1.20 NOT 1.8 instead use Watchdog 1.8 Autobloc" + "k on 1.8";
                  }

                  ChatUtil.b(var10000);
               }

               if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)
                  && bi.dx != null
                  && bi.dx.contains("hypixel")
                  && aHu.bki.aUE % 5 == 0
                  && this.lX.xq().getName().equals("Watchdog 1.8")) {
                  String var31 = OOoO0oo0O0;
                  if (OOoO0oo0O0 == null) {
                     var31 = OOoO0oo0O0 = "USE THIS AUTOBLOCK CONFIG ON 1.8 NOT 1.20 instead use Watch" + "dog 1.12 Autoblock on 1.20";
                  }

                  ChatUtil.b(var31);
               }

               if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)
                  && bi.dx != null
                  && bi.dx.contains("hypixel")
                  && aHu.bki.aUE % 5 == 0
                  && this.lX.xq().getName().equals("Watchdog")) {
                  String var32 = _obf_23;
                  if (_obf_23 == null) {
                     var32 = _obf_23 = "USE THIS AUTOBLOCK CONFIG ON 1.8 NOT 1.20 instead use Watchd" + "og 1.12 Autoblock on 1.20";
                  }

                  ChatUtil.b(var32);
               }

               if (this.mV.xq().getName().equals("Grim") && aHu.bki.aUE % 20 == 0) {
                  int var33 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)
                        && !ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_20_5)
                     ? 1
                     : 0;
                  long var22 = 3272660288737301435L;
                  var21[2] = var22;
                  var22 = var21[2] ^ ((long)var33 << 32 ^ var21[2]) & -4294967296L;
                  var21[2] = var22;
                  if ((int)(var21[2] >>> 32) == 0) {
                     String var34 = o00O0000O0;
                     if (o00O0000O0 == null) {
                        var34 = o00O0000O0 = "OnTick rotation only works correctly on versions 1.17-1.20.6. Pleas" + "e switch to a version in that range.";
                     }

                     ChatUtil.b(var34);
                  }
               }

               aHu.bkr.al(1.0F);
               nT = !bb.a(false, false, false, true, true);
               if ((double)aHu.bki.getHealth() <= 0.0 && this.ny.xq()) {
                  this.toggle();
               }

               if (!this.e(ScaffoldModule.class).isEnabled() || this.nw.xq()) {
                  if (BreakerModule.aeR && this.e(BreakerModule.class).isEnabled() && !this.e(BreakerModule.class).aeH.xq()) {
                     this.jF = null;
                     this.em();
                  } else if (!this.fa()) {
                     this.jF = null;
                     this.em();
                  } else {
                     this.nY = Math.max(Math.min(this.nY, this.nY - 2), 0);
                     var20[6] = this.e(InventoryManagerModule.class);
                     var20[16] = this.e(OldInventoryManagerModule.class);
                     var20[12] = this.e(ChestStealerModule.class);
                     int var35 = (InventoryManagerModule)var20[6] != null
                           && ((InventoryManagerModule)var20[6]).isEnabled()
                           && ((InventoryManagerModule)var20[6]).kp()
                        ? 1
                        : 0;
                     long var25 = -5127342370773792618L;
                     var21[11] = var25;
                     var25 = var21[11] ^ ((long)var35 << 32 ^ var21[11]) & -4294967296L;
                     var21[11] = var25;
                     var35 = (OldInventoryManagerModule)var20[16] != null
                           && ((OldInventoryManagerModule)var20[16]).isEnabled()
                           && ((OldInventoryManagerModule)var20[16]).kp()
                        ? 1
                        : 0;
                     var25 = -7658814612996767742L;
                     var21[7] = var25;
                     var25 = var21[7] ^ ((long)var35 ^ var21[7]) & 4294967295L;
                     var21[7] = var25;
                     var25 = var21[11]
                        ^ (
                              (long)(
                                    (ChestStealerModule)var20[12] != null
                                          && ((ChestStealerModule)var20[12]).isEnabled()
                                          && aHu.bkp instanceof net.minecraft.client.gui.inventory.h
                                       ? 1
                                       : 0
                                 )
                                 ^ var21[11]
                           )
                           & 4294967295L;
                     var21[11] = var25;
                     var25 = var21[7]
                        ^ (
                              (long)(
                                       !be.aY()
                                             && !aHu.aLB.ckS.RQ()
                                             && !bb.a(true, false, false, false, true, false)
                                             && (int)var21[7] == 0
                                             && (int)var21[11] == 0
                                          ? 0
                                          : 1
                                    )
                                    << 32
                                 ^ var21[7]
                           )
                           & -4294967296L;
                     var21[7] = var25;
                     if (aHu.bki.aUE % 20 == 0 && !this.lX.xq().getName().equals("Watchdog 1.8")) {
                        this.nZ = (int)(this.mk.xq().doubleValue() + Math.random() * 0.5);
                     }

                     if (aHu.bki.aUE % 2 == 0 && this.lX.xq().getName().equals("Watchdog 1.8") && (int)(var21[7] >>> 32) == 0) {
                        this.nZ = (int)(5.0 + Math.random() * 0.5);
                     }

                     if ((int)(var21[7] >>> 32) != 0 && this.lX.xq().getName().equals("Watchdog 1.8")) {
                        this.nZ = (int)(this.mk.xq().doubleValue() + Math.random() * 0.5);
                     }

                     if (!be.aY()) {
                        this.ek();
                        if (this.nX.isEmpty()) {
                           this.jF = null;
                           this.eY();
                           this.em();
                        } else {
                           this.jF = this.nX.get(0);
                           if (this.jF != null && !aHu.bki.cvw) {
                              if (this.eZ()) {
                                 this.ez();
                              } else {
                                 this.em();
                              }

                              this.eU();
                              this.en();
                              this.oO = this.oN
                                 .entrySet()
                                 .stream()
                                 .filter(KillAuraModule::a)
                                 .map(Entry::getKey)
                                 .map(EntityLivingBase.class::cast)
                                 .collect(Collectors.toList());
                              if (this.lV.xq().getName().equals("Single") && this.jF != null) {
                                 this.oO.clear();
                                 this.oO.add(this.jF);
                              }
                           } else {
                              this.eY();
                              this.em();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean fZ() {
      return !this.mp.xq();
   }

   public static boolean a(Block var0, Block var1) {
      return var1 == var0;
   }

   public boolean fl() {
      return !this.nA.xq();
   }

   public boolean fr() {
      return !this.mU.xq();
   }

   public boolean ej() {
      return !this.lV.xq().getName().equals("Switch");
   }

   public boolean fn() {
      return !this.nA.xq();
   }

   public void ey() {
      Object[] var7 = new Object[6];
      long[] var8 = new long[6];
      var7[3] = this.lX.xq().getName();
      long var9 = 5516872163304741475L;
      var8[4] = var9;
      var9 = var8[4] ^ ((long)-1 << 32 ^ var8[4]) & -4294967296L;
      var8[4] = var9;
      switch (((String)var7[3]).hashCode()) {
         case -2099899231:
            if (((String)var7[3]).equals("Intave")) {
               var9 = var8[4] ^ (4294967296L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case -1885322919:
            if (((String)var7[3]).equals("Dual Sword")) {
               var9 = var8[4] ^ (30064771072L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case -1844299644:
            String var10000 = (String)var7[3];
            String var10001 = _obf_12;
            if (_obf_12 == null) {
               var10001 = _obf_12 = "Imperfect Van" + "illa";
            }

            if (var10000.equals(var10001)) {
               var9 = var8[4] ^ (17179869184L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case -1336727224:
            if (((String)var7[3]).equals("Watchdog 1.8")) {
               var9 = var8[4] ^ (12884901888L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 73298841:
            if (((String)var7[3]).equals("Legit")) {
               var9 = var8[4] ^ (0L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 341887541:
            if (((String)var7[3]).equals("Vanilla ReBlock")) {
               var9 = var8[4] ^ (21474836480L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 609795629:
            if (((String)var7[3]).equals("Watchdog")) {
               var9 = var8[4] ^ (25769803776L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
            break;
         case 1897755483:
            if (((String)var7[3]).equals("Vanilla")) {
               var9 = var8[4] ^ (8589934592L ^ var8[4]) & -4294967296L;
               var8[4] = var9;
            }
      }

      switch ((int)(var8[4] >>> 32)) {
         case 0:
         case 1:
         default:
            break;
         case 2:
            if (this.oc != 0) {
               this.a(false, true);
            }
            break;
         case 3:
            nT = false;
            this.oa++;
            bm.blink();
            if (this.oa % 2 == 0) {
            }

            if (aHu.bki.ae == 1) {
            }

            if (aHu.bjS.bGV != 0.0F && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
            }
            break;
         case 4:
            if (this.oc == 1 && aHu.bki.cxK && Math.random() > 0.1) {
               this.a(false, true);
            }
            break;
         case 5:
            if (this.oc == 1) {
               this.a(false, true);
            }
            break;
         case 6:
            if (!this.nW) {
               if (this.oa == 2) {
                  nT = false;
                  this.a(true, false);
                  bm.blink();
                  this.mB = false;
                  nS = true;
               }
            } else if (this.oa == 1) {
               nT = false;
               this.a(true, false);
               bm.blink();
               this.mB = false;
               nS = true;
            }
            break;
         case 7:
            if (this.oF) {
               this.a(true, false);
            }
      }
   }

   public boolean a(net.minecraft.util.ce var1, EntityLivingBase var2) {
      return var1 != null && var1.dCK == net.minecraft.util.cf.dCP && var1.dCM == var2;
   }

   public void b(Event_eh var1) {
      if (!this.oL) {
         if (this.jF != null && this.eZ()) {
            this.eO();
         }
      }
   }

   public boolean fo() {
      return !this.nA.xq();
   }

   public boolean fp() {
      return !this.mU.xq();
   }

   public boolean ev() {
      Object[] var9 = new Object[8];
      long[] var10 = new long[8];
      var9[1] = this.eq();
      long var11 = Double.doubleToRawLongBits((Double)((net.minecraft.util.cw)var9[1]).wV());
      var10[4] = var11;
      byte var10000 = (byte)((Boolean)((net.minecraft.util.cw)var9[1]).wU() ? 1 : 0);
      var11 = -8414214641324781094L;
      var10[7] = var11;
      var11 = var10[7] ^ ((long)var10000 << 32 ^ var10[7]) & -4294967296L;
      var10[7] = var11;
      return this.nQ.T(this.nV - 1L)
         && this.jF != null
         && (this.nR.T((long)(Double.longBitsToDouble(var10[4]) * 50.0) - 50L) || (int)(var10[7] >>> 32) != 0)
         && (!this.mg.xq().getName().equals("Hit Select") || (long)this.jF.cxN <= bl.getPing() / 50L - 1L || aHu.bki.ae <= 11)
         && nT;
   }

   public boolean a(AxisAlignedBB var1, Class<? extends Block> var2) {
      return this.a(var1, var2::isInstance);
   }

   public void ek() {
      Object[] var10 = new Object[9];
      long[] var11 = new long[9];
      long var12 = Double.doubleToRawLongBits(this.mj.xq().doubleValue());
      var11[8] = var12;
      this.nX = bv.f(Double.longBitsToDouble(var11[8]));
      if (this.lV.xq().getName().equals("Switch")) {
         this.nX.removeAll(this.oM);
      }

      if (this.nX.isEmpty()) {
         this.oM.clear();
         this.nX = bv.f(Double.longBitsToDouble(var11[8]) + (double)this.nZ);
      }

      if (this.mm.xq().doubleValue() < 360.0) {
         var12 = Double.doubleToRawLongBits(this.mm.xq().doubleValue() / 2.0);
         var11[0] = var12;
         this.nX.removeIf(var1x -> this.e(Double.longBitsToDouble(var11[0]), var1x));
      }

      var10[0] = this.mf.xq().getName();
      var12 = 3892949675837603453L;
      var11[7] = var12;
      var12 = var11[7] ^ ((long)-1 << 32 ^ var11[7]) & -4294967296L;
      var11[7] = var12;
      switch (((String)var10[0]).hashCode()) {
         case -2137395588:
            if (((String)var10[0]).equals((String)O00O0oO0O0[~(-(1200 * -1775253149))])) {
               var12 = var11[7] ^ (0L ^ var11[7]) & -4294967296L;
               var11[7] = var12;
            }
            break;
         case -2087977922:
            if (((String)var10[0]).equals("Hurt Time")) {
               var12 = var11[7] ^ (4294967296L ^ var11[7]) & -4294967296L;
               var11[7] = var12;
            }
      }

      switch ((int)(var11[7] >>> 32)) {
         case 0:
            this.nX.sort(Comparator.comparingDouble(EntityLivingBase::getHealth));
            this.el();
            break;
         case 1:
            this.nX.sort(Comparator.comparingDouble(KillAuraModule::n));
            this.el();
      }
   }

   public boolean fR() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fz() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fd() {
      return !this.nH.xq();
   }

   public net.minecraft.util.ce a(Vector2f var1, double var2) {
      this.mT = null;
      if (this.mR.xq()) {
         aHu.bkr.al(1.0F);
         if (this.a(aHu.bkA, this.jF)) {
            this.mT = aHu.bkA;
            return this.mT;
         }
      }

      this.b(var1, var2);
      if (!this.a(this.mT, this.jF)) {
         this.b(bs.fk, var2);
      }

      if (!this.a(this.mT, this.jF)) {
         this.b(bs.fm, var2);
      }

      if (this.a(this.mT, this.jF)) {
         this.b(this.mT);
         return this.mT;
      } else {
         return this.mT != null && this.mT.dCK == net.minecraft.util.cf.dCP ? this.mT : null;
      }
   }

   public boolean fL() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public void q(boolean var1) {
      if (nS && (!var1 || !cK)) {
         ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deu, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG));
         nS = false;
      }

      if (aHu.aLB.ckS.RQ()) {
         bu var10000 = this.d(bu.class);
         if (bu.bO() != null) {
            var10000 = this.d(bu.class);
            if (bu.bO().bP() instanceof net.minecraft.item.cp) {
            }
         }
      }
   }

   public void r(boolean var1) {
      long[] var9 = new long[6];
      if (aHu.bki == null) {
         this.oD = -1;
         nS = false;
      } else {
         long var10 = 5034855941677822641L;
         var9[1] = var10;
         var10 = var9[1] ^ ((long)aHu.bki.cLn.cMU ^ var9[1]) & 4294967295L;
         var9[1] = var10;
         var10 = var9[1] ^ ((long)(var1 && this.oD != -1 && this.oD != (int)var9[1] && !bu.dj ? 1 : 0) << 32 ^ var9[1]) & -4294967296L;
         var9[1] = var10;
         if ((int)(var9[1] >>> 32) != 0) {
            bu.b((int)var9[1], false);
            nS = false;
         } else if (nS) {
            this.q(false);
         }

         this.oD = -1;
      }
   }

   public void a(String var1, gv var2) {
      Object[] var8 = new Object[5];
      if (this.ms.xq() && aHu.bki != null) {
         if (var2 == null) {
            var8[0] = String.format("%s hurt=%d", var1, this.jF == null ? -1 : this.jF.cxN);
         } else {
            String var10000 = _obf_22;
            if (_obf_22 == null) {
               var10000 = _obf_22 = "%s %s score=%.1f yaw=%.1f pitch" + "=%.1f dist=%.2f hurt=%d";
            }

            var8[0] = String.format(var10000, var1, var2.pm, var2.pl, var2.pi, var2.pj, var2.pk, this.jF == null ? -1 : this.jF.cxN);
         }

         if (!((String)var8[0]).equals(this.mG) || aHu.bki.aUE - this.mH >= 8) {
            this.mG = (String)var8[0];
            this.mH = aHu.bki.aUE;
            String var9 = ChatUtil.getPrefix();
            var8[3] = (String)var8[0];
            var8[2] = var9;
            ChatUtil.c((String)var8[2] + "[KD] " + (String)var8[3]);
         }
      }
   }

   public void en() {
      Object[] var31 = new Object[30];
      long[] var32 = new long[30];
      long var33 = (long)Float.floatToRawIntBits(this.ml.xx().floatValue());
      var32[16] = var33;
      if (!this.eT()) {
         this.eY();
      }

      var31[26] = this.mV.xq().getName();
      var33 = 7083492583811935053L;
      var32[10] = var33;
      var33 = var32[10] ^ ((long)-1 ^ var32[10]) & 4294967295L;
      var32[10] = var33;
      switch (((String)var31[26]).hashCode()) {
         case -1631405611:
            String var10000 = (String)var31[26];
            String var10001 = _obf_15;
            if (_obf_15 == null) {
               var10001 = _obf_15 = "Autistic A" + "ntiCheat";
            }

            if (var10000.equals(var10001)) {
               var33 = var32[10] ^ (3L ^ var32[10]) & 4294967295L;
               var32[10] = var33;
            }
            break;
         case -654193598:
            if (((String)var31[26]).equals("Advanced")) {
               var33 = var32[10] ^ (4L ^ var32[10]) & 4294967295L;
               var32[10] = var33;
            }
            break;
         case 77115:
            if (((String)var31[26]).equals("NCP")) {
               var33 = var32[10] ^ (1L ^ var32[10]) & 4294967295L;
               var32[10] = var33;
            }
            break;
         case 2228079:
            if (((String)var31[26]).equals("Grim")) {
               var33 = var32[10] ^ (5L ^ var32[10]) & 4294967295L;
               var32[10] = var33;
            }
            break;
         case 2581482:
            if (((String)var31[26]).equals("Snap")) {
               var33 = var32[10] ^ (2L ^ var32[10]) & 4294967295L;
               var32[10] = var33;
            }
            break;
         case 1951303741:
            if (((String)var31[26]).equals("Legit/Normal")) {
               var33 = var32[10] ^ (0L ^ var32[10]) & 4294967295L;
               var32[10] = var33;
            }
      }

      switch ((int)var32[10]) {
         case 0:
            var31[29] = this.c(this.jF);
            var31[29] = this.a(this.jF, (Vector2f)var31[29]);
            if (Float.intBitsToFloat((int)var32[16]) != 0.0F) {
               bs.a((Vector2f)var31[29], (double)Float.intBitsToFloat((int)var32[16]), this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(), this::c, this.mt.xq());
            }
            break;
         case 1:
            var33 = var32[10] ^ ((long)((int)(Math.random() * 1.0)) << 32 ^ var32[10]) & -4294967296L;
            var32[10] = var33;
            Vector3d var6 = new Vector3d(this.jF.gW, this.jF.gX, this.jF.gY);
            Vector3d var7 = new Vector3d(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
            var31[21] = ait.a(this.jF, new Vector2f(0.0F, 1.0F), (int)(var32[10] >>> 32), aHu.bki.isSprinting());
            this.jF.setPosition(((Vector3d)var31[21]).x, ((Vector3d)var31[21]).y, ((Vector3d)var31[21]).z);
            aHu.bki
               .setPosition(
                  aHu.bki.gW + aHu.bki.uf * (double)((int)(var32[10] >>> 32)),
                  aHu.bki.gX + (aHu.bki.ug + 0.17) * (double)((int)(var32[10] >>> 32)),
                  aHu.bki.gY + aHu.bki.uh * (double)((int)(var32[10] >>> 32))
               );
            var31[23] = ajj.m(this.c(this.jF));
            this.jF.setPosition(var6.x, var6.y, var6.z);
            aHu.bki.setPosition(var7.x, var7.y, var7.z);
            var31[23] = this.a(this.jF, (Vector2f)var31[23]);
            if (Float.intBitsToFloat((int)var32[16]) != 0.0F) {
               if (Math.random() > 0.1) {
                  bs.a((Vector2f)var31[23], (double)Float.intBitsToFloat((int)var32[16]), this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(), null, this.mt.xq());
               } else {
                  bs.a((Vector2f)var31[23], (double)Float.intBitsToFloat((int)var32[16]), this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(), null, this.mt.xq());
               }
            }
            break;
         case 2:
            var31[9] = this.a(this.jF, this.c(this.jF));
            if (Float.intBitsToFloat((int)var32[16]) != 0.0F && this.ev()) {
               bs.d(false);
               bs.a((Vector2f)var31[9], (double)Float.intBitsToFloat((int)var32[16]), this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(), null, this.mt.xq());
            } else {
               bs.d(false);
            }
            break;
         case 3:
            var31[1] = this.a(this.jF, this.c(this.jF));
            var31[7] = aep.a((Vector2f)var31[1], (double)this.mj.xq().floatValue(), this.ep(), aHu.bki, this.eo());
            int var48 = (net.minecraft.util.ce)var31[7] != null && ((net.minecraft.util.ce)var31[7]).dCM == this.jF ? 1 : 0;
            var33 = 3387787941493970417L;
            var32[20] = var33;
            var33 = var32[20] ^ ((long)var48 << 32 ^ var32[20]) & -4294967296L;
            var32[20] = var33;
            var33 = var32[20] ^ (1L ^ var32[20]) & 4294967295L;
            var32[20] = var33;
            if (this.mQ.xq()) {
               var31[14] = aep.a((Vector2f)var31[1], (double)this.mj.xq().floatValue(), this.ep(), aHu.bki, this.eo());
               var33 = var32[20]
                  ^ ((long)((net.minecraft.util.ce)var31[14] != null && ((net.minecraft.util.ce)var31[14]).dCM == this.jF ? 1 : 0) ^ var32[20]) & 4294967295L;
               var32[20] = var33;
            }

            if (Float.intBitsToFloat((int)var32[16]) != 0.0F && this.ev() && (int)(var32[20] >>> 32) != 0 && (int)var32[20] != 0 && this.mQ.xq()) {
               bs.d(false);
               bs.a((Vector2f)var31[1], (double)Float.intBitsToFloat((int)var32[16]), this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(), null, this.mt.xq());
            } else {
               bs.d(false);
               bs.a(
                  new Vector2f(bs.fk.x + Float.intBitsToFloat((int)var32[16]) * 10.0F, 90.0F),
                  (double)(Float.intBitsToFloat((int)var32[16]) * 10.0F / 18.0F),
                  this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(),
                  null,
                  this.mt.xq()
               );
            }
            break;
         case 4:
            var31[14] = this.a(this.jF, this.eP());
            if (Float.intBitsToFloat((int)var32[16]) != 0.0F) {
               var31[6] = this.b((Vector2f)var31[14]);
               bs.a((Vector2f)var31[6], (double)Float.intBitsToFloat((int)var32[16]), this.mu.xq() == cb.gG ? cb.gG : this.mu.xq(), null, this.mt.xq());
            }
            break;
         case 5:
            this.nv = this.a(this.jF, this.c(this.jF));
      }
   }

   public void ez() {
      Object[] var22 = new Object[21];
      long[] var23 = new long[21];
      var22[8] = this.lX.xq().getName();
      long var24 = -522599462473122937L;
      var23[13] = var24;
      var24 = var23[13] ^ ((long)-1 ^ var23[13]) & 4294967295L;
      var23[13] = var24;
      switch (((String)var22[8]).hashCode()) {
         case -2099899231:
            if (((String)var22[8]).equals("Intave")) {
               var24 = var23[13] ^ (2L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case -1885322919:
            if (((String)var22[8]).equals("Dual Sword")) {
               var24 = var23[13] ^ (9L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case -1558462246:
            if (((String)var22[8]).equals("Old Intave")) {
               var24 = var23[13] ^ (6L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case -1336727224:
            if (((String)var22[8]).equals("Watchdog 1.8")) {
               var24 = var23[13] ^ (10L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case -786683237:
            if (((String)var22[8]).equals("New NCP")) {
               var24 = var23[13] ^ (5L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case 77115:
            if (((String)var22[8]).equals("NCP")) {
               var24 = var23[13] ^ (1L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case 2228079:
            if (((String)var22[8]).equals("Grim")) {
               var24 = var23[13] ^ (3L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case 73298841:
            if (((String)var22[8]).equals("Legit")) {
               var24 = var23[13] ^ (0L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case 609795629:
            if (((String)var22[8]).equals("Watchdog")) {
               var24 = var23[13] ^ (8L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case 1511128849:
            if (((String)var22[8]).equals("Watchdog 1.12")) {
               var24 = var23[13] ^ (4L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
            break;
         case 1594433067:
            if (((String)var22[8]).equals("Universal")) {
               var24 = var23[13] ^ (7L ^ var23[13]) & 4294967295L;
               var23[13] = var24;
            }
      }

      switch ((int)var23[13]) {
         case 0:
            var24 = Double.doubleToRawLongBits(aiv.v(this.jF));
            var23[12] = var24;
            aHu.aLB.ckS.az(Double.longBitsToDouble(var23[12]) < 3.0 && this.oc <= 5 && aHu.bki.ae >= 5);
            this.oa++;
            if (aHu.aLB.ckS.RS() || aHu.bki.isUsingItem()) {
               this.oa = 0;
            }

            nT = this.oa >= 2;
            break;
         case 1:
         case 2:
            nT = true;
            break;
         case 3:
            bu var58 = this.d(bu.class);
            ahu.m(new net.minecraft.network.play.client.l(bu.bQ() % 8 + 1));
            var58 = this.d(bu.class);
            ahu.m(new net.minecraft.network.play.client.l(bu.bQ()));
            this.a(false, false);
            break;
         case 4:
            var24 = -8779145833946230147L;
            var23[6] = var24;
            var24 = var23[6] ^ ((long)aHu.bjS.bHa ^ var23[6]) & 4294967295L;
            var23[6] = var24;

            do {
               var24 = var23[6] ^ ((long)ThreadLocalRandom.current().nextInt(8) << 32 ^ var23[6]) & -4294967296L;
               var23[6] = var24;
            } while ((int)var23[6] == (int)(var23[6] >>> 32));

            if (nS && !bu.dj) {
               aHu.BG().u(new net.minecraft.network.play.client.l((int)(var23[6] >>> 32)));
               aHu.bjS.bHa = (int)(var23[6] >>> 32);
               aHu.BG().u(new net.minecraft.network.play.client.l((int)var23[6]));
               aHu.bjS.bHa = (int)var23[6];
               nS = false;
            }

            if (!bb.a(false, false, false, false, true, true)) {
               nT = true;
            } else {
               nT = false;
            }
            break;
         case 5:
            if (nS) {
               bu var56 = this.d(bu.class);
               ahu.m(new net.minecraft.network.play.client.l(bu.bQ() % 8 + 1));
               var56 = this.d(bu.class);
               ahu.m(new net.minecraft.network.play.client.l(bu.bQ()));
               nS = false;
            }
            break;
         case 6:
            if (aHu.bki.isUsingItem()) {
               bu var10002 = this.d(bu.class);
               ahu.m(new net.minecraft.network.play.client.l(bu.bQ() % 8 + 1));
               var10002 = this.d(bu.class);
               ahu.m(new net.minecraft.network.play.client.l(bu.bQ()));
            }
            break;
         case 7:
            if (aHu.bjS.bGV != 0.0F && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
               this.oa = 0;
               return;
            }

            this.oa++;
            if (this.oa > 5) {
               this.oa = 2;
            }

            bm.a(99999, false, false, false, false, true);
            switch (this.oa) {
               case 2:
                  this.a(false, true);
                  return;
               case 3:
                  this.q(false);
                  return;
               default:
                  return;
            }
         case 8:
            if (aHu.bjS.bGV != 0.0F && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
               this.oa = 0;
            }

            this.oa++;
            if (this.oa >= (this.nW ? 3 : 4)) {
               this.oa = 1;
            }

            switch (this.oa) {
               case 1:
                  this.nW = !this.lY.xq();
                  if (!nS && this.mB) {
                  }

                  bu var53 = this.d(bu.class);
                  int var54 = bu.bQ();
                  var24 = -2346955562508431121L;
                  var23[19] = var24;
                  var24 = var23[19] ^ ((long)var54 << 32 ^ var23[19]) & -4294967296L;
                  var23[19] = var24;
                  var24 = var23[13] ^ ((long)ThreadLocalRandom.current().nextInt(9) << 32 ^ var23[13]) & -4294967296L;
                  var23[13] = var24;

                  while ((int)(var23[13] >>> 32) == (int)(var23[19] >>> 32)) {
                     var24 = var23[13] ^ ((long)ThreadLocalRandom.current().nextInt(9) << 32 ^ var23[13]) & -4294967296L;
                     var23[13] = var24;
                  }

                  if (ahm.wh() && Math.random() > 0.5 && !this.me.xq() && !this.nW) {
                     bu.setSlot((int)(var23[13] >>> 32));
                     bu.setSlot((int)(var23[19] >>> 32));
                     this.q(false);
                  }

                  bm.blink();
                  return;
               case 2:
                  if (!ahm.wh()) {
                     this.q(false);
                  }

                  if (!nS && this.mB) {
                  }

                  if (this.nW) {
                     bu var52 = this.d(bu.class);
                     var24 = (long)bu.bQ();
                     var23[16] = var24;
                     var24 = (long)ThreadLocalRandom.current().nextInt(9);
                     var23[2] = var24;

                     while ((int)var23[2] == (int)var23[16]) {
                        var24 = (long)ThreadLocalRandom.current().nextInt(9);
                        var23[2] = var24;
                     }

                     nT = false;
                     bm.bf();
                     if (!this.me.xq()) {
                        bu.setSlot((int)var23[2]);
                        bu.setSlot((int)var23[16]);
                     }

                     this.q(true);
                     this.mB = true;
                  }

                  return;
               case 3:
                  if (!this.mB && nS && !bu.dj) {
                  }

                  if (!this.nW) {
                     bu var10000 = this.d(bu.class);
                     var24 = (long)bu.bQ();
                     var23[16] = var24;
                     var24 = (long)ThreadLocalRandom.current().nextInt(9);
                     var23[2] = var24;

                     while ((int)var23[2] == (int)var23[16]) {
                        var24 = (long)ThreadLocalRandom.current().nextInt(9);
                        var23[2] = var24;
                     }

                     nT = false;
                     bm.bf();
                     if (ahm.wh()) {
                        if (!this.me.xq()) {
                           bu.setSlot((int)var23[2]);
                           bu.setSlot((int)var23[16]);
                        }

                        this.q(true);
                     } else {
                        this.q(true);
                        if (!this.me.xq()) {
                           bu.setSlot((int)var23[2]);
                           bu.setSlot((int)var23[16]);
                        }
                     }

                     this.mB = true;
                  }

                  return;
               default:
                  return;
            }
         case 9:
            nT = this.eM() && !bb.a(false, false, false, true, true) && !ahm.wh() || this.eM() && !bb.a(false, false, false, true, true) && Math.random() < 0.6;
            break;
         case 10:
            bm.bf();
            this.a(false, true);
      }
   }

   public int[] eF() {
      Object[] var10 = new Object[9];
      long[] var11 = new long[9];
      var10[4] = new int[]{-1, -1};
      if (aHu.bki == null) {
         return (int[])var10[4];
      } else {
         long var12 = 6503731491669136921L;
         var11[8] = var12;
         var12 = var11[8] ^ ((long)0 << 32 ^ var11[8]) & -4294967296L;
         var11[8] = var12;
         var12 = var11[8] ^ (0L ^ var11[8]) & 4294967295L;
         var11[8] = var12;

         while ((int)var11[8] < 9 && (int)(var11[8] >>> 32) < ((int[])var10[4]).length) {
            var10[0] = aHu.bki.cLn.fi((int)var11[8]);
            if ((ItemStack)var10[0] != null && ((ItemStack)var10[0]).bP() instanceof net.minecraft.item.cp) {
               int[] var10000 = (int[])var10[4];
               int var10001 = (int)(var11[8] >>> 32);
               var12 = var11[8] + 4294967296L;
               var11[8] = var12;
               var10000[var10001] = (int)var11[8];
            }

            var12 = var11[8] ^ (var11[8] ^ var11[8] + 1L) & 4294967295L;
            var11[8] = var12;
         }

         return (int[])var10[4];
      }
   }

   public void l(EntityLivingBase var1) {
      if (!this.mQ.xq()) {
         this.d(var1);
      }

      this.e(var1);
   }

   public void b(Event_fs var1) {
      var1.i(var1.dC() + this.mj.xq().doubleValue() - 3.0);
   }

   public void a(Event_eb var1) {
      Object[] var9 = new Object[7];
      long[] var10 = new long[7];
      if (this.jF != null) {
         bu var10000 = this.d(bu.class);
         if (bu.bO() != null) {
            var10000 = this.d(bu.class);
            if (bu.bO().bP() instanceof net.minecraft.item.cp) {
               var9[1] = this.lX.xq().getName();
               long var11 = 1304348078434739918L;
               var10[6] = var11;
               var11 = var10[6] ^ ((long)-1 << 32 ^ var10[6]) & -4294967296L;
               var10[6] = var11;
               switch (((String)var9[1]).hashCode()) {
                  case 2182005:
                     if (((String)var9[1]).equals("Fake")) {
                        var11 = var10[6] ^ (0L ^ var10[6]) & -4294967296L;
                        var10[6] = var11;
                     }
                     break;
                  case 2433880:
                     if (((String)var9[1]).equals("None")) {
                        var11 = var10[6] ^ (4294967296L ^ var10[6]) & -4294967296L;
                        var10[6] = var11;
                     }
                     break;
                  case 73298841:
                     if (((String)var9[1]).equals("Legit")) {
                        var11 = var10[6] ^ (8589934592L ^ var10[6]) & -4294967296L;
                        var10[6] = var11;
                     }
               }

               switch ((int)(var10[6] >>> 32)) {
                  case 0:
                  case 1:
                     if (!this.md.xq()) {
                        return;
                     }

                     var10000 = this.d(bu.class);
                     if (bu.bO() == null) {
                        return;
                     }

                     var10000 = this.d(bu.class);
                     if (!(bu.bO().bP() instanceof net.minecraft.item.cp)) {
                        return;
                     }

                     var1.cF();
                  case 2:
                     break;
                  default:
                     var1.cF();
               }

               return;
            }
         }
      }
   }

   public void a(boolean var1, boolean var2) {
      Object[] var9 = new Object[6];
      if (!nS || !var1) {
         var9[1] = aep.c(bs.fl, 3.0);
         if (var2 && (net.minecraft.util.ce)var9[1] != null && ((net.minecraft.util.ce)var9[1]).dCK == net.minecraft.util.cf.dCP) {
            this.c((net.minecraft.util.ce)var9[1]);
         }

         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19) && !bm.enabled) {
            var9[2] = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            var9[3] = PacketWrapper.create(ServerboundPackets1_19.USE_ITEM, (UserConnection)var9[2]);
            ((PacketWrapper)var9[3]).write(Types.VAR_INT, 0);
            ((PacketWrapper)var9[3]).write(Types.VAR_INT, aHu.bjS.Ia());
         }

         bu var10002 = this.d(bu.class);
         ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
         nS = true;
      }
   }

   public void b(net.minecraft.util.ce var1) {
      if (var1 != null && var1.dCK == net.minecraft.util.cf.dCP) {
         aHu.bkA = var1;
         aHu.bkk = var1.dCM;
      }
   }

   public float a(EntityLivingBase var1, float var2) {
      Object[] var19 = new Object[16];
      long[] var20 = new long[16];
      if (var1 == null) {
         return aHu.bki.po;
      } else {
         var19[4] = aHu.bki.aQ(1.0F);
         Vec3 var4 = new Vec3(var1.gW, var1.gX + (double)var1.getEyeHeight() * 0.9, var1.gY);
         long var21 = Double.doubleToRawLongBits(var4.dDW - ((Vec3)var19[4]).dDW);
         var20[14] = var21;
         var21 = Double.doubleToRawLongBits(var4.dDX - ((Vec3)var19[4]).dDX);
         var20[1] = var21;
         var21 = Double.doubleToRawLongBits(var4.dDY - ((Vec3)var19[4]).dDY);
         var20[0] = var21;
         var21 = Double.doubleToRawLongBits(Math.toRadians((double)var2));
         var20[6] = var21;
         var21 = Double.doubleToRawLongBits(
            -Double.longBitsToDouble(var20[14]) * Math.sin(Double.longBitsToDouble(var20[6]))
               + Double.longBitsToDouble(var20[0]) * Math.cos(Double.longBitsToDouble(var20[6]))
         );
         var20[9] = var21;
         var21 = Double.doubleToRawLongBits(Math.toDegrees(Math.atan2(-Double.longBitsToDouble(var20[1]), Double.longBitsToDouble(var20[9]))));
         var20[11] = var21;
         var21 = Double.doubleToRawLongBits(Math.max(-90.0, Math.min(90.0, Double.longBitsToDouble(var20[11]))));
         var20[11] = var21;
         return (float)Double.longBitsToDouble(var20[11]);
      }
   }

   public static boolean c(double var0, EntityLivingBase var2) {
      return (double)aHu.bki.T((Entity)var2) > var0;
   }

   public void b(gv var1) {
      long[] var6 = new long[3];
      if (var1 != null && aHu.bki != null) {
         long var7 = (long)Float.floatToRawIntBits(this.eW());
         var6[2] = var7;
         var7 = (long)Float.floatToRawIntBits(aHu.bki.pn + net.minecraft.util.bt.bN(var1.pi - aHu.bki.pn));
         var6[0] = var7;
      }
   }

   public boolean eZ() {
      if (!this.mb.xq() || aHu.aLB.ckS.RQ()) {
         bu var10000 = this.d(bu.class);
         if (bu.bO() != null) {
            var10000 = this.d(bu.class);
            if (bu.bO().bP() instanceof net.minecraft.item.cp && (!this.eC() || this.eG())) {
               return true;
            }
         }
      }

      return false;
   }

   public net.minecraft.util.cw<Boolean, Double> eq() {
      Object[] var15 = new Object[14];
      long[] var16 = new long[14];
      long var17 = Double.doubleToRawLongBits(-1.0);
      var16[13] = var17;
      var17 = 8568331682934184462L;
      var16[0] = var17;
      var17 = var16[0] ^ ((long)0 ^ var16[0]) & 4294967295L;
      var16[0] = var17;
      var15[8] = this.mg.xq().getName();
      var17 = var16[0] ^ (-4294967296L ^ var16[0]) & -4294967296L;
      var16[0] = var17;
      switch (((String)var15[8]).hashCode()) {
         case 1505775:
            if (((String)var15[8]).equals("1.9+")) {
               var17 = var16[0] ^ (4294967296L ^ var16[0]) & -4294967296L;
               var16[0] = var17;
            }
            break;
         case 1934158813:
            String var10000 = (String)var15[8];
            String var10001 = o0O0000O00;
            if (o0O0000O00 == null) {
               var10001 = o0O0000O00 = "1.9+ With 1.8 Animat" + "ions";
            }

            if (var10000.equals(var10001)) {
               var17 = var16[0] ^ (0L ^ var16[0]) & -4294967296L;
               var16[0] = var17;
            }
      }

      switch ((int)(var16[0] >>> 32)) {
         case 0:
         case 1:
            String var37 = this.mg.xq().getName();
            String var38 = O0O00oOO00;
            if (O0O00oOO00 == null) {
               var38 = O0O00oOO00 = "1.9+ With 1.8 Anima" + "tions";
            }

            if (var37.equals(var38) && Math.random() > 0.2) {
               RenderUtil.E(this.jF);
            }

            var17 = Double.doubleToRawLongBits(4.0);
            var16[3] = var17;
            if (aHu.bki.VW() != null) {
               var15[2] = aHu.bki.VW().bP();
               if ((Item)var15[2] instanceof net.minecraft.item.cp) {
                  var17 = Double.doubleToRawLongBits(1.6);
                  var16[3] = var17;
               } else if ((Item)var15[2] instanceof net.minecraft.item.cn) {
                  var17 = Double.doubleToRawLongBits(1.0);
                  var16[3] = var17;
               } else if ((Item)var15[2] instanceof net.minecraft.item.bw) {
                  var17 = Double.doubleToRawLongBits(1.2);
                  var16[3] = var17;
               } else if ((Item)var15[2] instanceof ac) {
                  switch (gu.pg[((ac)((Item)var15[2])).aeK().ordinal()]) {
                     case 1:
                     case 2:
                        var17 = Double.doubleToRawLongBits(0.8);
                        var16[3] = var17;
                        break;
                     case 3:
                        var17 = Double.doubleToRawLongBits(0.9);
                        var16[3] = var17;
                        break;
                     default:
                        var17 = Double.doubleToRawLongBits(1.0);
                        var16[3] = var17;
                  }
               } else if ((Item)var15[2] instanceof net.minecraft.item.bj) {
                  switch (gu.pg[((net.minecraft.item.bj)((Item)var15[2])).aeK().ordinal()]) {
                     case 1:
                     case 4:
                        var17 = Double.doubleToRawLongBits(1.0);
                        var16[3] = var17;
                        break;
                     case 2:
                        var17 = Double.doubleToRawLongBits(2.0);
                        var16[3] = var17;
                        break;
                     case 3:
                        var17 = Double.doubleToRawLongBits(3.0);
                        var16[3] = var17;
                  }
               }
            }

            if (this.mh.xq()) {
               var17 = Double.doubleToRawLongBits(Double.longBitsToDouble(var16[3]) - Math.random() * this.mi.xq().doubleValue());
               var16[3] = var17;
            }

            var17 = Double.doubleToRawLongBits(1.0 / Double.longBitsToDouble(var16[3]) * 20.0 - 1.0);
            var16[13] = var17;
         default:
            var17 = Double.doubleToRawLongBits(this.j(Double.longBitsToDouble(var16[13])));
            var16[13] = var17;
            return new net.minecraft.util.cw<>(Boolean.valueOf(((int)var16[0]) != 0), Double.longBitsToDouble(var16[13]));
      }
   }

   public boolean eC() {
      return this.lX.xq().getName().equals("Dual Sword");
   }

   public boolean fe() {
      return !this.nH.xq();
   }

   public boolean eH() {
      return aHu.bki != null && this.eF()[1] != -1;
   }

   public Vector2f eS() {
      return new Vector2f(bs.bH());
   }

   public void a(Event_eo var1) {
      if (this.lX.xq().getName().equals("Watchdog") && this.jF != null && aiv.v(this.jF) <= 3.0 + ait.speed() && this.mx.xq() && this.lY.xq() && aHu.bki.ae > 7
         )
       {
         aHu.bki.setSprinting(false);
      }

      if (this.lX.xq().getName().equals("Watchdog") && (!this.mb.xq() || aHu.aLB.ckS.RQ())) {
         if (!this.lY.xq()
            && this.mx.xq()
            && this.oa > (-68 ^ 99) - 75 + 109
            && mD
            && this.jF != null
            && aiv.v(this.jF) <= 3.0 + ait.speed()
            && (aHu.bki.ae >= 7 || this.fb())) {
            aHu.bki.setSprinting(false);
         }
      } else if (this.mx.xq() && aHu.bki.aUE % 2 == 0 && mD && this.jF != null && aiv.v(this.jF) <= 3.0 + ait.speed() && (aHu.bki.ae >= 7 || this.fb())) {
         aHu.bki.setSprinting(false);
      }
   }

   public boolean fG() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean a(AxisAlignedBB var1, Predicate<Block> var2) {
      Object[] var30 = new Object[27];
      long[] var31 = new long[27];
      long var32 = Double.doubleToRawLongBits(1.0E-4);
      var31[17] = var32;
      int var10000 = net.minecraft.util.bt.aI(var1.dwX + 1.0E-4);
      var32 = -742604423121104300L;
      var31[5] = var32;
      var32 = var31[5] ^ ((long)var10000 ^ var31[5]) & 4294967295L;
      var31[5] = var32;
      var10000 = net.minecraft.util.bt.aI(var1.dxa - 1.0E-4);
      var32 = 7865288275405222348L;
      var31[12] = var32;
      var32 = var31[12] ^ ((long)var10000 << 32 ^ var31[12]) & -4294967296L;
      var31[12] = var32;
      var10000 = net.minecraft.util.bt.aI(var1.dwY + 1.0E-4);
      var32 = -3043530367534399724L;
      var31[21] = var32;
      var32 = var31[21] ^ ((long)var10000 << 32 ^ var31[21]) & -4294967296L;
      var31[21] = var32;
      var32 = var31[5] ^ ((long)net.minecraft.util.bt.aI(var1.dxb - 1.0E-4) << 32 ^ var31[5]) & -4294967296L;
      var31[5] = var32;
      var10000 = net.minecraft.util.bt.aI(var1.dwZ + 1.0E-4);
      var32 = -4762936992466685973L;
      var31[8] = var32;
      var32 = var31[8] ^ ((long)var10000 ^ var31[8]) & 4294967295L;
      var31[8] = var32;
      var32 = var31[21] ^ ((long)net.minecraft.util.bt.aI(var1.dxc - 1.0E-4) ^ var31[21]) & 4294967295L;
      var31[21] = var32;
      var32 = var31[8] ^ ((long)((int)var31[5]) << 32 ^ var31[8]) & -4294967296L;
      var31[8] = var32;

      while ((int)(var31[8] >>> 32) <= (int)(var31[12] >>> 32)) {
         var10000 = (int)(var31[21] >>> 32);
         var32 = -7643341326421821247L;
         var31[0] = var32;
         var32 = var31[0] ^ ((long)var10000 << 32 ^ var31[0]) & -4294967296L;
         var31[0] = var32;

         while ((int)(var31[0] >>> 32) <= (int)(var31[5] >>> 32)) {
            var32 = var31[12] ^ ((long)((int)var31[8]) ^ var31[12]) & 4294967295L;
            var31[12] = var32;

            while ((int)var31[12] <= (int)var31[21]) {
               var30[1] = aHu.bkd.L(new net.minecraft.util.b((int)(var31[8] >>> 32), (int)(var31[0] >>> 32), (int)var31[12])).dg();
               if (var2.test((Block)var30[1])) {
                  return true;
               }

               var32 = var31[12] ^ (var31[12] ^ var31[12] + 1L) & 4294967295L;
               var31[12] = var32;
            }

            var32 = var31[0] + 4294967296L;
            var31[0] = var32;
         }

         var32 = var31[8] + 4294967296L;
         var31[8] = var32;
      }

      return false;
   }

   public boolean ga() {
      return this.mm.xq().doubleValue() >= 360.0;
   }

   public boolean gg() {
      return !this.eD();
   }

   public Vector2f eP() {
      Object[] var30 = new Object[29];
      long[] var31 = new long[29];
      if (!this.eT()) {
         return this.jF == null ? new Vector2f(aHu.bki.pn, aHu.bki.po) : this.c(this.jF);
      } else if (this.jF == null) {
         return new Vector2f(aHu.bki.pn, aHu.bki.po);
      } else {
         var30[3] = this.jF.Ve();
         if ((AxisAlignedBB)var30[3] != null && !((AxisAlignedBB)var30[3]).arI()) {
            this.eQ();
            var30[6] = this.eR();
            long var32 = System.currentTimeMillis();
            var31[16] = var32;
            var32 = Double.doubleToRawLongBits((double)aHu.bki.T((Entity)this.jF));
            var31[9] = var32;
            if (this.os == null) {
               this.os = (Vector3d)var30[6];
               this.ow = var31[16] + this.p(false);
            } else {
               var30[25] = ((Vector3d)var30[6]).f(this.os);
               double var8 = 0.028 + Math.min(0.2, Double.longBitsToDouble(var31[9]) * 0.006);
               var32 = Double.doubleToRawLongBits(((Vector3d)var30[25]).xh());
               var31[14] = var32;
               var32 = Double.doubleToRawLongBits(0.36 + Math.min(0.85, Double.longBitsToDouble(var31[9]) * 0.07));
               var31[19] = var32;
               int var10000 = Double.longBitsToDouble(var31[14]) > Double.longBitsToDouble(var31[19]) ? 1 : 0;
               var32 = 7382089354787679912L;
               var31[15] = var32;
               var32 = var31[15] ^ ((long)var10000 ^ var31[15]) & 4294967295L;
               var31[15] = var32;
               var32 = var31[15] ^ ((long)(var31[16] >= this.ow ? 1 : 0) << 32 ^ var31[15]) & -4294967296L;
               var31[15] = var32;
               if (Double.longBitsToDouble(var31[14]) > var8 && ((int)(var31[15] >>> 32) != 0 || (int)var31[15] != 0)) {
                  var32 = Double.doubleToRawLongBits(this.ni.xq().doubleValue());
                  var31[24] = var32;
                  var32 = Double.doubleToRawLongBits(
                     Math.min(0.7, Math.max(0.08, Double.longBitsToDouble(var31[24]) + Double.longBitsToDouble(var31[14]) * 0.32))
                  );
                  var31[27] = var32;
                  var30[23] = ((AxisAlignedBB)var30[3]).af(0.12, 0.12, 0.12);
                  this.os = this.a(this.os.e(((Vector3d)var30[25]).aj(Double.longBitsToDouble(var31[27]))), (AxisAlignedBB)var30[23]);
                  this.ow = var31[16] + this.p(((int)var31[15]) != 0);
               }
            }

            var30[25] = (AxisAlignedBB)var30[3];
            Vec3 var34 = new Vec3(this.os.x, this.os.y, this.os.z);
            var30[1] = ajj.a(this.jF, (AxisAlignedBB)var30[25], var34, this.mj.xq().doubleValue(), this.eo(), this.ep());
            return ajj.h((Vec3)var30[1]);
         } else {
            return ajj.z(this.jF);
         }
      }
   }

   public boolean fa() {
      Object[] var6 = new Object[5];
      if (!this.nH.xq()) {
         return true;
      } else {
         var6[4] = aHu.bki.VW();
         if ((ItemStack)var6[4] == null) {
            return this.nI.xq();
         } else {
            var6[2] = ((ItemStack)var6[4]).bP();
            if ((Item)var6[2] instanceof net.minecraft.item.cp && this.nJ.xq()) {
               return true;
            } else if ((Item)var6[2] instanceof ac && this.nK.xq()) {
               return true;
            } else if (!this.nL.xq() || !((Item)var6[2] instanceof net.minecraft.item.cq) && !((Item)var6[2] instanceof net.minecraft.item.bj)) {
               if (this.nM.xq() && net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, (ItemStack)var6[4]) > 0) {
                  return true;
               } else {
                  return this.nN.xq() && net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctH.ctU, (ItemStack)var6[4]) > 0
                     ? true
                     : this.nO.xq() && net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctI.ctU, (ItemStack)var6[4]) > 0;
               }
            } else {
               return true;
            }
         }
      }
   }

   public boolean fV() {
      return !this.mN.xq().getName().equals("Box");
   }

   public boolean fX() {
      return this.mu.xq() == cb.gG;
   }

   public boolean fJ() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public float eW() {
      return bs.fk != null ? bs.fk.getY() : aHu.bki.po;
   }

   public void eO() {
      Object[] var6 = new Object[5];
      long[] var7 = new long[5];
      var6[3] = this.lX.xq().getName();
      long var8 = -1186039936548750801L;
      var7[1] = var8;
      var8 = var7[1] ^ ((long)-1 << 32 ^ var7[1]) & -4294967296L;
      var7[1] = var8;
      switch (((String)var6[3]).hashCode()) {
         case 609795629:
            if (((String)var6[3]).equals("Watchdog")) {
               var8 = var7[1] ^ (0L ^ var7[1]) & -4294967296L;
               var7[1] = var8;
            }
            break;
         case 1511128849:
            if (((String)var6[3]).equals("Watchdog 1.12")) {
               var8 = var7[1] ^ (8589934592L ^ var7[1]) & -4294967296L;
               var7[1] = var8;
            }
            break;
         case 1594433067:
            if (((String)var6[3]).equals("Universal")) {
               var8 = var7[1] ^ (4294967296L ^ var7[1]) & -4294967296L;
               var7[1] = var8;
            }
      }

      switch ((int)(var7[1] >>> 32)) {
         case 0:
         default:
            break;
         case 1:
            if (this.oa == 2) {
               bm.dispatch();
            }
            break;
         case 2:
            this.oa++;
            if (!nS) {
            }

            if (this.oa > 0
               && !bb.a(false, true, false, false, false, true)
               && !this.e(LongJumpModule.class).isEnabled()
               && !bu.dj
               && (aHu.bki.aUE % 2 == 0 || !this.mx.xq() || aHu.bki.ae < 7 && !this.fb())) {
               this.a(true, false);
            }
      }
   }

   public void eU() {
      if (this.eX() && this.jF != null && this.eV()) {
         this.mF = this.j(this.jF);
      } else {
         this.mF = null;
      }
   }

   public boolean er() {
      if (aHu.bki.cuV == 1) {
         return true;
      } else if (aHu.bki.isSprinting()) {
         aHu.bki.setSprinting(false);
         aHu.aLB.ckQ.az(false);
         this.mE = true;
         return true;
      } else {
         return false;
      }
   }

   public static boolean a(Block var0) {
      return var0 == Blocks.cPt || var0 == Blocks.cOC || var0 == Blocks.cOD;
   }

   public void a(Event_dr var1) {
      if (this.lX.xq().getName().equals("Watchdog") && this.jF != null && this.oa == 2) {
         var1.cF();
      }
   }

   public boolean a(AxisAlignedBB var1, Block var2) {
      return this.a(var1, KillAuraModule::a);
   }

   public boolean eV() {
      return aHu.bki != null && (aHu.bki.isSprinting() || net.minecraft.enchantment.l.I(aHu.bki) > 0);
   }

   public boolean fF() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fW() {
      return !this.mN.xq().getName().equals("Ring");
   }

   public double j(double var1) {
      Object[] var9 = new Object[6];
      long[] var10 = new long[6];
      var9[0] = this.lX.xq().getName();
      long var11 = -1407915725286323375L;
      var10[1] = var11;
      var11 = var10[1] ^ ((long)-1 << 32 ^ var10[1]) & -4294967296L;
      var10[1] = var11;
      switch (((String)var9[0]).hashCode()) {
         case -1336727224:
            if (((String)var9[0]).equals("Watchdog 1.8")) {
               var11 = var10[1] ^ (8589934592L ^ var10[1]) & -4294967296L;
               var10[1] = var11;
            }
            break;
         case 609795629:
            if (((String)var9[0]).equals("Watchdog")) {
               var11 = var10[1] ^ (4294967296L ^ var10[1]) & -4294967296L;
               var10[1] = var11;
            }
            break;
         case 1511128849:
            if (((String)var9[0]).equals("Watchdog 1.12")) {
               var11 = var10[1] ^ (12884901888L ^ var10[1]) & -4294967296L;
               var10[1] = var11;
            }
            break;
         case 1594433067:
            if (((String)var9[0]).equals("Universal")) {
               var11 = var10[1] ^ (0L ^ var10[1]) & -4294967296L;
               var10[1] = var11;
            }
      }

      switch ((int)(var10[1] >>> 32)) {
         case 0:
            var1 = this.oa >= 4 ? -1.0 : 500.0;
            break;
         case 1:
            if (aHu.bki.VW() != null && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
               if (this.oa == 1 && Math.random() > 0.2 || this.oa == 2 || this.mb.xq() && !aHu.aLB.ckS.RQ()) {
                  var1 = -1.0;
                  if (this.mx.xq() && !this.eZ()) {
                     if (aHu.bki.aUE % 2 != 1 && this.mx.xq() && aHu.bki.ae >= 7) {
                        var1 = 500.0;
                     } else {
                        var1 = -1.0;
                     }
                  }
               } else {
                  var1 = 500.0;
               }
            } else if (this.jF != null && aHu.bki.VW() != null) {
               var1 = 0.0;
            }
            break;
         case 2:
            if (aHu.bki.aUE % 2 != 1 && this.mx.xq() && aHu.bki.ae >= 7) {
               var1 = 500.0;
            } else {
               var1 = -1.0;
            }

            if ((aHu.bki.VW() == null || !(aHu.bki.VW().bP() instanceof net.minecraft.item.cp)) && this.jF != null && aHu.bki.VW() != null) {
            }
            break;
         case 3:
            if (aHu.bki.aUE % 2 != 1 && this.mx.xq() && (aHu.bki.ae >= 7 || this.fb())) {
               var1 = 500.0;
            } else {
               var1 = -1.0;
            }

            if ((aHu.bki.VW() == null || !(aHu.bki.VW().bP() instanceof net.minecraft.item.cp))
               && (this.jF != null && aHu.bki.VW() != null || aHu.bki.VW() == null)) {
               this.oa = -1;
            }
      }

      if (this.mg.xq().getName().equals("Normal") && this.mx.xq()) {
         var9[0] = this.c(this.jF);
         if (!this.lX.xq().getName().equals("Watchdog")) {
            if (aHu.bki.aUE % 2 != 1 && this.mx.xq() && aHu.bki.ae >= 7) {
               var1 = 500.0;
            } else {
               var1 = -1.0;
               if (aHu.bki.cuV < 3 && aHu.bki.aO && this.my.xq()) {
                  bs.d(false);
                  var11 = (long)Float.floatToRawIntBits(this.a(this.jF, aHu.bki.pn));
                  var10[4] = var11;
                  bs.a(new Vector2f(aHu.bki.pn, Float.intBitsToFloat((int)var10[4])), 10.0, cb.gH);
               }
            }
         } else if (aHu.bki.cuV < 3 && aHu.bki.aO && this.my.xq() && this.oa == 1 && aHu.bki.ae > 7) {
            bs.d(false);
            var11 = (long)Float.floatToRawIntBits(this.a(this.jF, aHu.bki.pn));
            var10[4] = var11;
            bs.a(new Vector2f(aHu.bki.pn, Float.intBitsToFloat((int)var10[4])), 10.0, cb.gH);
         }
      }

      return var1;
   }

   public boolean a(EntityLivingBase var1, double var2) {
      Object[] var7 = new Object[3];
      long[] var8 = new long[3];
      var7[2] = ajj.z(var1);
      long var9 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var7[2]).x - aHu.bki.pn)));
      var8[1] = var9;
      return (double)Float.intBitsToFloat((int)var8[1]) <= var2;
   }

   public boolean fD() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean et() {
      Object[] var7 = new Object[6];
      long[] var8 = new long[6];
      var7[5] = this.eq();
      int var10000 = !this.nQ.T(this.nV) || !this.nR.T((long)((Double)((net.minecraft.util.cw)var7[5]).wV() * 50.0)) && !(Boolean)((net.minecraft.util.cw)var7[5]).wU()
         ? 0
         : 1;
      long var9 = -5590037869419461371L;
      var8[4] = var9;
      var9 = var8[4] ^ ((long)var10000 << 32 ^ var8[4]) & -4294967296L;
      var8[4] = var9;
      return (int)(var8[4] >>> 32) != 0 && (double)aHu.bki.T((Entity)this.jF) <= this.mj.xq().doubleValue() + Double.longBitsToDouble(4602678819172646912L);
   }

   public boolean eA() {
      return false;
   }

   public boolean fm() {
      return !this.nA.xq();
   }

   public boolean eI() {
      long[] var7 = new long[5];
      byte var10000 = (byte)(aHu.aLB.ckS.RQ() ? 1 : 0);
      long var8 = 6339015034866093275L;
      var7[4] = var8;
      var8 = var7[4] ^ ((long)var10000 << 32 ^ var7[4]) & -4294967296L;
      var7[4] = var8;
      if (!this.eC() || !this.mb.xq()) {
         this.oJ = -1;
         this.oK = ((int)(var7[4] >>> 32)) != 0;
         return false;
      } else if (this.oJ != -1) {
         this.oL = true;
         nT = false;
         if (aHu.bki.aUE != this.oJ) {
            this.r(true);
            this.oJ = -1;
         }

         this.oK = ((int)(var7[4] >>> 32)) != 0;
         return true;
      } else if (this.oK && (int)(var7[4] >>> 32) == 0) {
         this.oJ = aHu.bki.aUE;
         this.oL = true;
         nT = false;
         this.oK = false;
         return true;
      } else {
         this.oK = ((int)(var7[4] >>> 32)) != 0;
         return false;
      }
   }

   public void d(Event_fj var1) {
      Object[] var9 = new Object[7];
      long[] var10 = new long[7];
      var9[6] = var1.ds();
      var9[3] = this.lX.xq().getName();
      long var11 = 6912375576191993631L;
      var10[0] = var11;
      var11 = var10[0] ^ ((long)-1 << 32 ^ var10[0]) & -4294967296L;
      var10[0] = var11;
      switch (((String)var9[3]).hashCode()) {
         case -2099899231:
            if (((String)var9[3]).equals("Intave")) {
               var11 = var10[0] ^ (0L ^ var10[0]) & -4294967296L;
               var10[0] = var11;
            }
         default:
            switch ((int)(var10[0] >>> 32)) {
               case 0:
                  if ((Packet)var9[6] instanceof net.minecraft.network.play.client.e && this.jF != null) {
                     var1.cF();
                     this.q(false);
                     ahu.n((Packet<?>)var9[6]);
                     this.a(false, true);
                     this.q(false);
                  }
            }
      }
   }

   public boolean fC() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fg() {
      return !this.nH.xq();
   }

   public boolean fk() {
      return !this.nA.xq();
   }

   public float ep() {
      return 0.0F;
   }

   public boolean fN() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public gv a(EntityLivingBase var1, AxisAlignedBB var2, double var3, double var5, double var7) {
      Object[] var21 = new Object[12];
      long[] var22 = new long[12];
      var21[6] = var2.ah(0.05, 0.0, 0.05);
      var21[2] = ((AxisAlignedBB)var21[6]).ag(0.0, -0.35, 0.0);
      String var11 = null;
      long var23 = Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY);
      var22[1] = var23;
      if (this.a((AxisAlignedBB)var21[6], Material.bhU) || this.a((AxisAlignedBB)var21[2], Material.bhU)) {
         var11 = "Lava";
         var23 = Double.doubleToRawLongBits(150.0 - var7 * 8.0);
         var22[1] = var23;
      } else if (this.a((AxisAlignedBB)var21[6], BlockWeb.class) || this.a((AxisAlignedBB)var21[2], BlockWeb.class)) {
         var11 = "Web";
         var23 = Double.doubleToRawLongBits(125.0 - var7 * 7.0);
         var22[1] = var23;
      } else if (!this.b((AxisAlignedBB)var21[6]) && !this.b((AxisAlignedBB)var21[2])) {
         if (!this.a((AxisAlignedBB)var21[6], Blocks.cQc) && !this.a((AxisAlignedBB)var21[2], Blocks.cQc)) {
            var23 = Double.doubleToRawLongBits(this.a((AxisAlignedBB)var21[2], 24));
            var22[11] = var23;
            if (Double.longBitsToDouble(var22[11]) < 0.0) {
               var11 = ((AxisAlignedBB)var21[2]).dwY <= 8.0 ? "Void" : "Deep Drop";
               var23 = Double.doubleToRawLongBits((((AxisAlignedBB)var21[2]).dwY <= 8.0 ? 145.0 : 108.0) - var7 * 7.0);
               var22[1] = var23;
            } else if (Double.longBitsToDouble(var22[11]) >= 4.0) {
               var11 = "Ditch";
               var23 = Double.doubleToRawLongBits(88.0 + Math.min(Double.longBitsToDouble(var22[11]), 10.0) * 3.5 - var7 * 6.0);
               var22[1] = var23;
            } else if (this.a((AxisAlignedBB)var21[6], Material.bhT) || this.a((AxisAlignedBB)var21[2], Material.bhT)) {
               var11 = "Water";
               var23 = Double.doubleToRawLongBits(58.0 + Math.max(0.0, Double.longBitsToDouble(var22[11])) * 2.0 - var7 * 5.0);
               var22[1] = var23;
            }
         } else {
            var11 = "Cactus";
            var23 = Double.doubleToRawLongBits(96.0 - var7 * 6.0);
            var22[1] = var23;
         }
      } else {
         var11 = "Fire";
         var23 = Double.doubleToRawLongBits(100.0 - var7 * 7.0);
         var22[1] = var23;
      }

      if (var11 == null) {
         return null;
      } else {
         var23 = (long)Float.floatToRawIntBits(this.d(var3, var5));
         var22[11] = var23;
         var23 = (long)Float.floatToRawIntBits(this.a(var1, Float.intBitsToFloat((int)var22[11])));
         var22[5] = var23;
         return new gv(
            var1.getEntityId(), Float.intBitsToFloat((int)var22[11]), Float.intBitsToFloat((int)var22[5]), var7, Double.longBitsToDouble(var22[1]), var11
         );
      }
   }

   public float b(float var1, float var2) {
      long[] var8 = new long[4];
      if (var1 <= 0.0F) {
         return 0.0F;
      } else {
         long var9 = (long)Float.floatToRawIntBits(Math.max(1.0E-4F, Math.abs(var2)));
         var8[0] = var9;
         var9 = (long)Float.floatToRawIntBits((float)(this.of.nextGaussian() * (double)var1));
         var8[3] = var9;
         if (Float.intBitsToFloat((int)var8[3]) > Float.intBitsToFloat((int)var8[0])) {
            var9 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var8[0]));
            var8[3] = var9;
         }

         if (Float.intBitsToFloat((int)var8[3]) < -Float.intBitsToFloat((int)var8[0])) {
            var9 = (long)Float.floatToRawIntBits(-Float.intBitsToFloat((int)var8[0]));
            var8[3] = var9;
         }

         return Float.intBitsToFloat((int)var8[3]);
      }
   }

   public boolean fj() {
      return !this.nH.xq();
   }

   public gw a(gv var1) {
      long[] var6 = new long[3];
      if (var1 != null && aHu.bki != null) {
         gw var2 = new gw(aHu.bki.pn, aHu.bki.po, aHu.bki.pp, aHu.bki.pq, aHu.bki.pr, aHu.bki.ps, aHu.bki.pt);
         long var7 = (long)Float.floatToRawIntBits(this.eW());
         var6[1] = var7;
         aHu.bki.pn = var1.pi;
         aHu.bki.po = Float.intBitsToFloat((int)var6[1]);
         aHu.bki.pp = var1.pi;
         aHu.bki.pq = Float.intBitsToFloat((int)var6[1]);
         aHu.bki.pr = var1.pi;
         aHu.bki.ps = var1.pi;
         aHu.bki.pt = var1.pi;
         return var2;
      } else {
         return null;
      }
   }

   public boolean fY() {
      return !this.eX();
   }

   public boolean eG() {
      Object[] var4 = new Object[3];
      if (aHu.bki == null) {
         return false;
      } else {
         bu var10000 = this.d(bu.class);
         var4[0] = bu.bO();
         return (ItemStack)var4[0] != null && ((ItemStack)var4[0]).bP() instanceof net.minecraft.item.cp && this.eH();
      }
   }

   public boolean eu() {
      Object[] var9 = new Object[8];
      long[] var10 = new long[8];
      var9[0] = this.eq();
      long var11 = Double.doubleToRawLongBits((Double)((net.minecraft.util.cw)var9[0]).wV());
      var10[3] = var11;
      byte var10000 = (byte)((Boolean)((net.minecraft.util.cw)var9[0]).wU() ? 1 : 0);
      var11 = -3461449775852087755L;
      var10[4] = var11;
      var11 = var10[4] ^ ((long)var10000 << 32 ^ var10[4]) & -1L << 159 + -127;
      var10[4] = var11;
      return this.nQ.T(this.nV - 50L)
         && this.jF != null
         && (this.nR.T((long)(Double.longBitsToDouble(var10[3]) * 50.0) - 50L) || (int)(var10[4] >>> 32) != 0)
         && (!this.mg.xq().getName().equals("Hit Select") || (long)this.jF.cxN <= bl.getPing() / 50L - 1L || aHu.bki.ae <= 11)
         && nT;
   }

   public void ex() {
      long[] var6 = new long[4];
      if (this.eC() && nS) {
         int var10000 = this.eL();
         long var7 = 1349544107048827969L;
         var6[0] = var7;
         var7 = var6[0] ^ ((long)var10000 << 32 ^ var6[0]) & -4294967296L;
         var6[0] = var7;
         if ((int)(var6[0] >>> 32) == -1) {
            nT = false;
         } else {
            bu.b((int)(var6[0] >>> 32), false);
            this.oD = (int)(var6[0] >>> 32);
            nS = false;
         }
      }
   }

   public void e(EntityLivingBase var1) {
      Object[] var10 = new Object[8];
      long[] var11 = new long[8];
      Event_er var2 = new Event_er(var1);
      a.a.e().d(var2);
      if (!var2.isCancelled() && var2.dd() != null) {
         var10[4] = var2.dd();
         gv var4 = this.f((EntityLivingBase)var10[4]) ? this.mF : null;
         int var10000 = var4 != null && this.a((EntityLivingBase)var10[4], var4) ? 1 : 0;
         long var12 = -8918640010752111993L;
         var11[6] = var12;
         var12 = var11[6] ^ ((long)var10000 << 32 ^ var11[6]) & -4294967296L;
         var11[6] = var12;
         gw var6 = (int)(var11[6] >>> 32) != 0 ? this.a(var4) : null;
         if (this.eZ()) {
            this.ex();
         }

         this.mA = Math.max(this.mA, 1);
         mD = true;
         if (!this.nx.xq() && !ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
            aHu.bki.swingItem();
         }

         if ((int)(var11[6] >>> 32) != 0 && !this.mV.xq().getName().equals("Grim")) {
            this.b(var4);
            this.a("forced", var4);
         }

         if (this.mw.xq()
               && (
                  aHu.bki.ae >= 7
                     || !this.e(VelocityModule.class).isEnabled()
                     || !this.e(VelocityModule.class).qR.xq().getName().equals("Grim Reduce")
                     || this.e(VelocityModule.class).qR.xq().getName().equals("Grim Reduce")
                        && !((Velocity_GrimReduceMode)this.e(VelocityModule.class).qR.xq()).tG.xq()
               )
            || !this.lY.xq() && this.mx.xq() && (aHu.bki.ae >= 7 || this.fb()) && var1 != null) {
            aHu.bjS.If();
            ahu.m(new net.minecraft.network.play.client.c((EntityLivingBase)var10[4], net.minecraft.network.play.client.d.dek));
            if (this.eE() && this.eZ()) {
               var10[1] = this.k((EntityLivingBase)var10[4]);
               ahu.m(new net.minecraft.network.play.client.c((EntityLivingBase)var10[4], (Vec3)var10[1]));
               ahu.m(new net.minecraft.network.play.client.c((EntityLivingBase)var10[4], net.minecraft.network.play.client.d.dej));
            }

            if (aHu.bki.cvA > 0.0F
               && !aHu.bki.aO
               && !aHu.bki.isOnLadder()
               && !aHu.bki.isInWater()
               && !aHu.bki.a(net.minecraft.potion.a.dka)
               && aHu.bki.cva == null) {
               aHu.bki.F((EntityLivingBase)var10[4]);
            }
         } else {
            aHu.bjS.a(aHu.bki, (EntityLivingBase)var10[4]);
            if (this.eE() && this.eZ()) {
               var10[1] = this.k((EntityLivingBase)var10[4]);
               ahu.m(new net.minecraft.network.play.client.c((EntityLivingBase)var10[4], (Vec3)var10[1]));
               ahu.m(new net.minecraft.network.play.client.c((EntityLivingBase)var10[4], net.minecraft.network.play.client.d.dej));
            }
         }

         if (this.eC()) {
            this.oF = true;
            this.oE = aHu.bki.aUE;
         }

         if (var6 != null) {
            var6.gj();
         }

         if (!this.nx.xq() && ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
            aHu.bki.swingItem();
         }

         this.nR.aX();
         this.oc = 0;
         this.oN.put((EntityLivingBase)var10[4], aHu.bki.aUE);
      }
   }

   public boolean eT() {
      return this.mV.xq() != null && "Advanced".equals(this.mV.xq().getName());
   }

   public boolean fT() {
      return !this.mQ.xq();
   }

   public void el() {
      this.nX.sort(KillAuraModule::a);
   }

   public boolean fE() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean p(int var1) {
      Object[] var4 = new Object[2];
      if (this.eC() && this.ma.xq()) {
         var4[0] = this.eF();
         return ((int[])var4[0])[1] != -1 && var1 == ((int[])var4[0])[1];
      } else {
         return false;
      }
   }

   public void e(fh var1) {
      this.oD = -1;
      this.oE = -1;
      this.oJ = -1;
      this.oL = false;
      this.eY();
      if (this.ny.xq()) {
         this.toggle();
      }
   }

   public boolean fK() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public long p(boolean var1) {
      long[] var8 = new long[5];
      long var9 = Double.doubleToRawLongBits(this.nr.xq().doubleValue());
      var8[1] = var9;
      var9 = Double.doubleToRawLongBits(this.ns.xq().doubleValue());
      var8[2] = var9;
      if (var1) {
         var9 = Double.doubleToRawLongBits(Double.longBitsToDouble(var8[1]) * 0.6);
         var8[1] = var9;
         var9 = Double.doubleToRawLongBits(Double.longBitsToDouble(var8[2]) * 0.5);
         var8[2] = var9;
      }

      return this.a(Double.longBitsToDouble(var8[1]), Double.longBitsToDouble(var8[2]), 20L, 700L);
   }

   public boolean eM() {
      Object[] var7 = new Object[6];
      long[] var8 = new long[6];
      var7[5] = this.eF();
      if (((int[])var7[5])[1] == -1) {
         return false;
      } else {
         if (this.oD != ((int[])var7[5])[0] && this.oD != ((int[])var7[5])[1]) {
            bu var10000 = this.d(bu.class);
            int var12 = bu.bQ();
            long var9 = -4744604210386591965L;
            var8[2] = var9;
            var9 = var8[2] ^ ((long)var12 << 32 ^ var8[2]) & -4294967296L;
            var8[2] = var9;
            if ((int)(var8[2] >>> 32) != ((int[])var7[5])[0] && (int)(var8[2] >>> 32) != ((int[])var7[5])[1]) {
               return false;
            }

            this.oD = (int)(var8[2] >>> 32);
         }

         bu var13 = this.d(bu.class);
         if (bu.bQ() != this.oD) {
            bu.b(this.oD, false);
         }

         return true;
      }
   }

   public boolean fv() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fx() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fO() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fw() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public boolean fA() {
      return !this.mV.xq().getName().equals("Advanced");
   }

   public static boolean a(Material var0, Block var1) {
      return var1.xO() == var0;
   }

   public void em() {
      Object[] var8 = new Object[7];
      long[] var9 = new long[7];
      var8[0] = this.lX.xq().getName();
      long var10 = 1812766767927047692L;
      var9[1] = var10;
      var10 = var9[1] ^ ((long)-1 << 32 ^ var9[1]) & -4294967296L;
      var9[1] = var10;
      switch (((String)var8[0]).hashCode()) {
         case -1885322919:
            if (((String)var8[0]).equals((String)O00O0oO0O0[-300 ^ -9])) {
               var10 = var9[1] ^ (8589934592L ^ var9[1]) & -4294967296L;
               var9[1] = var10;
            }
            break;
         case 609795629:
            if (((String)var8[0]).equals("Watchdog")) {
               var10 = var9[1] ^ (4294967296L ^ var9[1]) & -4294967296L;
               var9[1] = var10;
            }
            break;
         case 1594433067:
            if (((String)var8[0]).equals("Universal")) {
               var10 = var9[1] ^ (0L ^ var9[1]) & -4294967296L;
               var9[1] = var10;
            }
      }

      switch ((int)(var9[1] >>> 32)) {
         case 0:
            this.oa = -1;
         case 1:
         default:
            break;
         case 2:
            this.r(true);
      }
   }

   public long a(double var1, double var3, long var5, long var7) {
      long[] var14 = new long[4];
      long var15 = Double.doubleToRawLongBits(var1);
      var14[2] = var15;
      if (var3 > 1.0E-4) {
         var15 = Double.doubleToRawLongBits(Double.longBitsToDouble(var14[2]) + this.of.nextGaussian() * var3);
         var14[2] = var15;
      }

      if (Double.longBitsToDouble(var14[2]) < (double)var5) {
         var15 = Double.doubleToRawLongBits((double)var5);
         var14[2] = var15;
      }

      if (Double.longBitsToDouble(var14[2]) > (double)var7) {
         var15 = Double.doubleToRawLongBits((double)var7);
         var14[2] = var15;
      }

      return Math.round(Double.longBitsToDouble(var14[2]));
   }

   public int eL() {
      Object[] var7 = new Object[6];
      long[] var8 = new long[6];
      var7[4] = this.eF();
      if (((int[])var7[4])[1775253149 * -75] == -1) {
         return -1;
      } else {
         long var9 = -1344008054180501409L;
         var8[2] = var9;
         var9 = var8[2] ^ ((long)this.oD << ((-22 ^ 79 ^ 23) - 9 ^ -119) ^ var8[2]) & -4294967296L;
         var8[2] = var9;
         if ((int)(var8[2] >>> 32) != ((int[])var7[4])[0] && (int)(var8[2] >>> 32) != ((int[])var7[4])[1]) {
            bu var10000 = this.d(bu.class);
            var9 = var8[2] ^ ((long)bu.bQ() << 32 ^ var8[2]) & -4294967296L;
            var8[2] = var9;
         }

         if ((int)(var8[2] >>> 32) != ((int[])var7[4])[0] && (int)(var8[2] >>> 32) != ((int[])var7[4])[1]) {
            return -1;
         } else {
            return (int)(var8[2] >>> 32) == ((int[])var7[4])[0] ? ((int[])var7[4])[1] : ((int[])var7[4])[0];
         }
      }
   }

   public boolean gh() {
      return !this.eD();
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
