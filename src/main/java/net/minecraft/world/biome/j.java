package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.monster.ap;
import net.minecraft.entity.monster.at;
import net.minecraft.entity.monster.au;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.al;
import net.minecraft.world.gen.feature.ao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class j {
   private static final Logger dJe = LogManager.getLogger();
   protected static final l dJf = new l(0.1F, 0.2F);
   protected static final l dJg = new l(-0.5F, 0.0F);
   protected static final l dJh = new l(-1.0F, 0.1F);
   protected static final l dJi = new l(-1.8F, 0.1F);
   protected static final l dJj = new l(0.125F, 0.05F);
   protected static final l dJk = new l(0.2F, 0.2F);
   protected static final l dJl = new l(0.45F, 0.3F);
   protected static final l dJm = new l(1.5F, 0.025F);
   protected static final l dJn = new l(1.0F, 0.5F);
   protected static final l dJo = new l(0.0F, 0.025F);
   protected static final l dJp = new l(0.1F, 0.8F);
   protected static final l dJq = new l(0.2F, 0.3F);
   protected static final l dJr = new l(-0.2F, 0.1F);
   private static final j[] dJs = new j[256];
   public static final Set<j> dJt = Sets.newHashSet();
   public static final Map<String, j> dJu = Maps.newHashMap();
   public static final j dJv = new aa(0).il(112).gG("Ocean").a(dJh);
   public static final j dJw = new ab(1).il(9286496).gG("Plains");
   public static final j dJx = new p(2).il(16421912).gG("Desert").axG().C(2.0F, 0.0F).a(dJj);
   public static final j dJy = new v(3, false).il(6316128).gG("Extreme Hills").a(dJn).C(0.2F, 0.3F);
   public static final j dJz = new r(4, 0).il(353825).gG("Forest");
   public static final j dJA = new ai(5, 0).il(747097).gG("Taiga").ik(5159473).C(0.25F, 0.8F).a(dJk);
   public static final j dJB = new ah(6).il(522674).gG("Swampland").ik(9154376).a(dJr).C(0.8F, 0.9F);
   public static final j dJC = new ac(7).il(255).gG("River").a(dJg);
   public static final j dJD = new u(8).il(16711680).gG("Hell").axG().C(2.0F, 0.0F);
   public static final j dJE = new q(9).il(8421631).gG("The End").axG();
   public static final j dJF = new aa(10).il(9474208).gG("FrozenOcean").axH().a(dJh).C(0.0F, 0.5F);
   public static final j dJG = new ac(11).il(10526975).gG("FrozenRiver").axH().a(dJg).C(0.0F, 0.5F);
   public static final j dJH = new af(12, false).il(16777215).gG("Ice Plains").axH().C(0.0F, 0.5F).a(dJj);
   public static final j dJI = new af(13, false).il(10526880).gG("Ice Mountains").axH().a(dJl).C(0.0F, 0.5F);
   public static final j dJJ = new y(14).il(16711935).gG("MushroomIsland").C(0.9F, 1.0F).a(dJq);
   public static final j dJK = new y(15).il(10486015).gG("MushroomIslandShore").C(0.9F, 1.0F).a(dJo);
   public static final j dJL = new o(16).il(16440917).gG("Beach").C(0.8F, 0.4F).a(dJo);
   public static final j dJM = new p(17).il(13786898).gG("DesertHills").axG().C(2.0F, 0.0F).a(dJl);
   public static final j dJN = new r(18, 0).il(2250012).gG("ForestHills").a(dJl);
   public static final j dJO = new ai(19, 0).il(1456435).gG("TaigaHills").ik(5159473).C(0.25F, 0.8F).a(dJl);
   public static final j dJP = new v(20, true).il(7501978).gG("Extreme Hills Edge").a(dJn.axT()).C(0.2F, 0.3F);
   public static final j dJQ = new w(21, false).il(5470985).gG("Jungle").ik(5470985).C(0.95F, 0.9F);
   public static final j dJR = new w(22, false).il(2900485).gG("JungleHills").ik(5470985).C(0.95F, 0.9F).a(dJl);
   public static final j dJS = new w(23, true).il(6458135).gG("JungleEdge").ik(5470985).C(0.95F, 0.8F);
   public static final j dJT = new aa(24).il(48).gG("Deep Ocean").a(dJi);
   public static final j dJU = new ag(25).il(10658436).gG("Stone Beach").C(0.2F, 0.3F).a(dJp);
   public static final j dJV = new o(26).il(16445632).gG("Cold Beach").C(0.05F, 0.3F).a(dJo).axH();
   public static final j dJW = new r(27, 2).gG("Birch Forest").il(3175492);
   public static final j dJX = new r(28, 2).gG("Birch Forest Hills").il(2055986).a(dJl);
   public static final j dJY = new r(29, 3).il(4215066).gG("Roofed Forest");
   public static final j dJZ = new ai(30, 0).il(3233098).gG("Cold Taiga").ik(5159473).axH().C(-0.5F, 0.4F).a(dJk).im(16777215);
   public static final j dKa = new ai(31, 0).il(2375478).gG("Cold Taiga Hills").ik(5159473).axH().C(-0.5F, 0.4F).a(dJl).im(16777215);
   public static final j dKb = new ai(32, 1).il(5858897).gG("Mega Taiga").ik(5159473).C(0.3F, 0.8F).a(dJk);
   public static final j dKc = new ai(33, 1).il(4542270).gG("Mega Taiga Hills").ik(5159473).C(0.3F, 0.8F).a(dJl);
   public static final j dKd = new v(34, true).il(5271632).gG("Extreme Hills+").a(dJn).C(0.2F, 0.3F);
   public static final j dKe = new ad(35).il(12431967).gG("Savanna").C(1.2F, 0.0F).axG().a(dJj);
   public static final j dKf = new ad(36).il(10984804).gG("Savanna Plateau").C(1.0F, 0.0F).axG().a(dJm);
   public static final j dKg = new x(37, false, false).il(14238997).gG("Mesa");
   public static final j dKh = new x(38, false, true).il(11573093).gG("Mesa Plateau F").a(dJm);
   public static final j dKi = new x(39, false, false).il(13274213).gG("Mesa Plateau").a(dJm);
   public static final j dKj = dJv;
   protected static final net.minecraft.world.gen.t dKk;
   protected static final net.minecraft.world.gen.t dKl;
   protected static final net.minecraft.world.gen.feature.k dKm;
   public String dKn;
   public int lr;
   public int dKo;
   public IBlockState dKp = Blocks.cOu.yz();
   public IBlockState dKq = Blocks.cOv.yz();
   public int dKr = 5169201;
   public float dKs = dJf.dKJ;
   public float dKt = dJf.dKK;
   public float dKu = 0.5F;
   public float dKv = 0.5F;
   public int dKw = 16777215;
   public h dKx;
   protected List<m> dKy = Lists.newArrayList();
   protected List<m> dKz = Lists.newArrayList();
   protected List<m> dKA = Lists.newArrayList();
   protected List<m> dKB = Lists.newArrayList();
   protected boolean dKC;
   protected boolean dKD = true;
   public final int dKE;
   protected al dKF = new al(false);
   protected net.minecraft.world.gen.feature.c dKG = new net.minecraft.world.gen.feature.c(false);
   protected net.minecraft.world.gen.feature.ah dKH = new net.minecraft.world.gen.feature.ah();

   protected j(int var1) {
      this.dKE = var1;
      dJs[var1] = this;
      this.dKx = this.axF();
      this.dKz.add(new m(net.minecraft.entity.passive.u.class, 12, 4, 4));
      this.dKz.add(new m(net.minecraft.entity.passive.l.class, 10, 3, 3));
      this.dKz.add(new m(net.minecraft.entity.passive.k.class, 10, 4, 4));
      this.dKz.add(new m(net.minecraft.entity.passive.d.class, 10, 4, 4));
      this.dKz.add(new m(net.minecraft.entity.passive.e.class, 8, 4, 4));
      this.dKy.add(new m(ap.class, 100, 4, 4));
      this.dKy.add(new m(au.class, 100, 4, 4));
      this.dKy.add(new m(net.minecraft.entity.monster.ah.class, 100, 4, 4));
      this.dKy.add(new m(net.minecraft.entity.monster.d.class, 100, 4, 4));
      this.dKy.add(new m(net.minecraft.entity.monster.ai.class, 100, 4, 4));
      this.dKy.add(new m(net.minecraft.entity.monster.e.class, 10, 1, 4));
      this.dKy.add(new m(at.class, 5, 1, 1));
      this.dKA.add(new m(net.minecraft.entity.passive.w.class, 10, 4, 4));
      this.dKB.add(new m(net.minecraft.entity.passive.c.class, 10, 8, 8));
   }

   protected h axF() {
      return new h();
   }

   protected j C(float var1, float var2) {
      if (var1 > 0.1F && var1 < 0.2F) {
         throw new IllegalArgumentException("Please avoid temperatures in the range 0.1 - 0.2 because of snow");
      } else {
         this.dKu = var1;
         this.dKv = var2;
         return this;
      }
   }

   protected final j a(l var1) {
      this.dKs = var1.dKJ;
      this.dKt = var1.dKK;
      return this;
   }

   protected j axG() {
      this.dKD = false;
      return this;
   }

   public net.minecraft.world.gen.feature.a j(Random var1) {
      return (net.minecraft.world.gen.feature.a)(var1.nextInt(10) == 0 ? this.dKG : this.dKF);
   }

   public ao k(Random var1) {
      return new net.minecraft.world.gen.feature.ak(BlockTallGrass$EnumType.bfX);
   }

   public BlockFlower$EnumFlowerType a(Random var1, net.minecraft.util.b var2) {
      return var1.nextInt(3) > 0 ? BlockFlower$EnumFlowerType.aYy : BlockFlower$EnumFlowerType.aYz;
   }

   protected j axH() {
      this.dKC = true;
      return this;
   }

   protected j gG(String var1) {
      this.dKn = var1;
      return this;
   }

   protected j ik(int var1) {
      this.dKr = var1;
      return this;
   }

   protected j il(int var1) {
      this.s(var1, false);
      return this;
   }

   protected j im(int var1) {
      this.dKo = var1;
      return this;
   }

   protected j s(int var1, boolean var2) {
      this.lr = var1;
      if (var2) {
         this.dKo = (var1 & 16711422) >> 1;
      } else {
         this.dKo = var1;
      }

      return this;
   }

   public int cc(float var1) {
      var1 /= 3.0F;
      var1 = bt.I(var1, -1.0F, 1.0F);
      return bt.K(0.62222224F - var1 * 0.05F, 0.5F + var1 * 0.1F, 1.0F);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<m> a(net.minecraft.entity.aa var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.util.ConcurrentModificationException
      //   at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
      //   at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.findExprents(SwitchHelper.java:538)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.getAssignmentsOfWithinOneStatement(SwitchHelper.java:512)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:61)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:84)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:348)
      //   at org.jetbrains.java.decompiler.main.ClassesProcessor.writeClass(ClassesProcessor.java:474)
      //   at org.jetbrains.java.decompiler.main.Fernflower.getClassContent(Fernflower.java:191)
      //   at org.jetbrains.java.decompiler.struct.ContextUnit.lambda$save$3(ContextUnit.java:187)
      //
      // Bytecode:
      // 00: getstatic net/minecraft/world/biome/k.dKI [I
      // 03: aload 1
      // 04: invokevirtual net/minecraft/entity/aa.ordinal ()I
      // 07: iaload
      // 08: tableswitch 52 1 4 32 37 42 47
      // 28: aload 0
      // 29: getfield net/minecraft/world/biome/j.dKy Ljava/util/List;
      // 2c: areturn
      // 2d: aload 0
      // 2e: getfield net/minecraft/world/biome/j.dKz Ljava/util/List;
      // 31: areturn
      // 32: aload 0
      // 33: getfield net/minecraft/world/biome/j.dKA Ljava/util/List;
      // 36: areturn
      // 37: aload 0
      // 38: getfield net/minecraft/world/biome/j.dKB Ljava/util/List;
      // 3b: areturn
      // 3c: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 3f: areturn
   }

   public boolean axI() {
      return this.axO();
   }

   public boolean axJ() {
      return !this.axO() && this.dKD;
   }

   public boolean axK() {
      return this.dKv > 0.85F;
   }

   public float axL() {
      return 0.1F;
   }

   public final int axM() {
      return (int)(this.dKv * 65536.0F);
   }

   public final float axN() {
      return this.dKv;
   }

   public final float bi(net.minecraft.util.b var1) {
      if (var1.xg() > 64) {
         float var2 = (float)(dKk.E((double)var1.xf() * 1.0 / 8.0, (double)var1.xj() * 1.0 / 8.0) * 4.0);
         return this.dKu - (var2 + (float)var1.xg() - 64.0F) * 0.05F / 30.0F;
      } else {
         return this.dKu;
      }
   }

   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      this.dKx.a(var1, var2, this, var3);
   }

   public int bj(net.minecraft.util.b var1) {
      double var2 = (double)bt.I(this.bi(var1), 0.0F, 1.0F);
      double var4 = (double)bt.I(this.axN(), 0.0F, 1.0F);
      return net.minecraft.world.d.B(var2, var4);
   }

   public int bk(net.minecraft.util.b var1) {
      double var2 = (double)bt.I(this.bi(var1), 0.0F, 1.0F);
      double var4 = (double)bt.I(this.axN(), 0.0F, 1.0F);
      return net.minecraft.world.c.A(var2, var4);
   }

   public boolean axO() {
      return this.dKC;
   }

   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      this.b(var1, var2, var3, var4, var5, var6);
   }

   public final void b(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      int var8 = var1.awn();
      IBlockState var9 = this.dKp;
      IBlockState var10 = this.dKq;
      int var11 = -1;
      int var12 = (int)(var6 / 3.0 + 3.0 + var2.nextDouble() * 0.25);
      int var13 = var4 & 15;
      int var14 = var5 & 15;
      net.minecraft.util.g var15 = new net.minecraft.util.g();

      for (int var16 = 255; var16 >= 0; var16--) {
         if (var16 <= var2.nextInt(5)) {
            var3.a(var14, var16, var13, Blocks.cOz.yz());
         } else {
            IBlockState var17 = var3.S(var14, var16, var13);
            if (var17.dg().xO() == Material.bhM) {
               var11 = -1;
            } else if (var17.dg() == Blocks.cOt) {
               if (var11 == -1) {
                  if (var12 <= 0) {
                     var9 = null;
                     var10 = Blocks.cOt.yz();
                  } else if (var16 >= var8 - 4 && var16 <= var8 + 1) {
                     var9 = this.dKp;
                     var10 = this.dKq;
                  }

                  if (var16 < var8 && (var9 == null || var9.dg().xO() == Material.bhM)) {
                     if (this.bi(var15.E(var4, var16, var5)) < 0.15F) {
                        var9 = Blocks.cQa.yz();
                     } else {
                        var9 = Blocks.cOB.yz();
                     }
                  }

                  var11 = var12;
                  if (var16 >= var8 - 1) {
                     var3.a(var14, var16, var13, var9);
                  } else if (var16 < var8 - 7 - var12) {
                     var9 = null;
                     var10 = Blocks.cOt.yz();
                     var3.a(var14, var16, var13, Blocks.cOF.yz());
                  } else {
                     var3.a(var14, var16, var13, var10);
                  }
               } else if (var11 > 0) {
                  var11--;
                  var3.a(var14, var16, var13, var10);
                  if (var11 == 0 && var10.dg() == Blocks.cOE) {
                     var11 = var2.nextInt(4) + Math.max(0, var16 - 63);
                     var10 = var10.b(BlockSand.bdz) == BlockSand$EnumType.bdB ? Blocks.cSe.yz() : Blocks.cOS.yz();
                  }
               }
            }
         }
      }
   }

   protected j axP() {
      return this.in(this.dKE + 128);
   }

   protected j in(int var1) {
      return new z(var1, this);
   }

   public Class<? extends j> axQ() {
      return (Class<? extends j>)this.getClass();
   }

   public boolean b(j var1) {
      return var1 == this || var1 != null && this.axQ() == var1.axQ();
   }

   public n axR() {
      return (double)this.dKu < 0.2 ? n.dKO : ((double)this.dKu < 1.0 ? n.dKP : n.dKQ);
   }

   public static j[] axS() {
      return dJs;
   }

   public static j io(int var0) {
      return a(var0, null);
   }

   public static j a(int var0, j var1) {
      if (var0 >= 0 && var0 <= dJs.length) {
         j var2 = dJs[var0];
         return var2 == null ? var1 : var2;
      } else {
         dJe.warn("Biome ID is out of bounds: " + var0 + ", defaulting to 0 (Ocean)");
         return dJv;
      }
   }

   static {
      dJw.axP();
      dJx.axP();
      dJz.axP();
      dJA.axP();
      dJB.axP();
      dJH.axP();
      dJQ.axP();
      dJS.axP();
      dJZ.axP();
      dKe.axP();
      dKf.axP();
      dKg.axP();
      dKh.axP();
      dKi.axP();
      dJW.axP();
      dJX.axP();
      dJY.axP();
      dKb.axP();
      dJy.axP();
      dKd.axP();
      dKb.in(dKc.dKE + 128).gG("Redwood Taiga Hills M");

      for (j var3 : dJs) {
         if (var3 != null) {
            if (dJu.containsKey(var3.dKn)) {
               throw new Error("Biome \"" + var3.dKn + "\" is defined as both ID " + dJu.get(var3.dKn).dKE + " and " + var3.dKE);
            }

            dJu.put(var3.dKn, var3);
            if (var3.dKE < 128) {
               dJt.add(var3);
            }
         }
      }

      dJt.remove(dJD);
      dJt.remove(dJE);
      dJt.remove(dJF);
      dJt.remove(dJP);
      dKk = new net.minecraft.world.gen.t(new Random(1234L), 1);
      dKl = new net.minecraft.world.gen.t(new Random(2345L), 1);
      dKm = new net.minecraft.world.gen.feature.k();
   }
}
