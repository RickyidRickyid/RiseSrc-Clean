package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ac;
import net.minecraft.item.af;
import net.minecraft.item.ai;
import net.minecraft.item.y;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;

@gm(
   aliases = {"module.player.manager.name", "Manager"},
   description = "module.player.manager.description",
   category = Category.PLAYER
)
public class InventoryManagerModule extends gj {
   private final BoundsNumberValue afM = new BoundsNumberValue("Delay", this, 100, 150, 0, 500, 50);
   private final BooleanValue afN = new BooleanValue("Legit", this, false);
   private final BooleanValue afO = new BooleanValue("Drop Custom Items", this, false);
   private final BooleanValue afP = new BooleanValue("Use Custom Items", this, false);
   private final BooleanValue afQ = new BooleanValue("Prioritize Splash Potions", this, false);
   private final BooleanValue afR = new BooleanValue("Gui Detection", this, true);
   private final NumberValue afS = new NumberValue("Block Limit", this, 512, 0, 512, 4);
   private final NumberValue afT = new NumberValue("Arrow Limit", this, 128, 0, 512, 4);
   private final NumberValue afU = new NumberValue("Bucket Limit", this, 1, 0, 4, 1);
   private final NumberValue afV = new NumberValue("Snowball/Egg Limit", this, 16, 0, 64, 1);
   private final NumberValue afW = new NumberValue("Ender Pearl Limit", this, 16, 0, 64, 1);
   private final NumberValue afX = new NumberValue("Sword Slot", this, 1, 0, 9, 1);
   private final NumberValue afY = new NumberValue("Second Sword Slot", this, 2, 0, 9, 1);
   private final NumberValue afZ = new NumberValue("Pickaxe Slot", this, 2, 0, 9, 1);
   private final NumberValue aga = new NumberValue("Axe Slot", this, 3, 0, 9, 1);
   private final NumberValue agb = new NumberValue("Shovel Slot", this, 4, 0, 9, 1);
   private final BoundsNumberValue agc = new BoundsNumberValue("Block Slot", this, 5, 5, 0, 9, 1);
   private final BoundsNumberValue agd = new BoundsNumberValue("Potion Slot", this, 6, 6, 0, 9, 1);
   private final NumberValue age = new NumberValue("Bow Slot", this, 7, 0, 9, 1);
   private final NumberValue agf = new NumberValue("Rod Slot", this, 8, 0, 9, 1);
   private final BoundsNumberValue agg = new BoundsNumberValue("Food Slot", this, 9, 9, 0, 9, 1);
   private static final int agh = 39;
   private static final int agi = 38;
   private static final int agj = 37;
   private static final int agk = 36;
   private int agl = 0;
   private static final int agm = 0;
   private static final int agn = 8;
   private static final int ago = 9;
   private static final int agp = 35;
   private final rip.vantage.commons.util.time.a agq = new rip.vantage.commons.util.time.a();
   private int agr;
   private int BX;
   private int ags;
   private boolean agt;
   private boolean agu;
   private long agv;
   private boolean agw = false;
   private int agx;
   private int agy;
   private boolean agz = false;
   private int agA = 0;
   private int agB = 0;
   @EventLink(
      cH = 2
   )
   public final dk<ej> agC = var1 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         if (aHu.bki.aUE > 40) {
            if (this.s(4.5)) {
               this.agl = 10;
            } else if (this.agl > 0) {
               this.agl--;
            }

            if (this.agw && (!this.afR.xq() || aHu.bkp == null) && this.agu && !bb.a(false, false, false, false, true) && (this.agl == 0 || this.ags >= 10)) {
               ahu.m(new net.minecraft.network.play.client.q(aHu.bki.cLp.cWb));
               this.kD();
               this.agw = false;
               this.agu = false;
            }

            if (this.kB()) {
               this.agr = 0;
            } else {
               this.agr++;
            }

            this.BX++;
            this.ags++;
            if (this.afR.xq() && this.afN.xq() && !(aHu.bkp instanceof net.minecraft.client.gui.inventory.q)) {
               this.agq.aX();
               this.v(false);
            } else if (!this.agq.T(this.agv) || this.agr < 10 || this.BX < 10 || this.ags < 10 || this.e(ScaffoldModule.class).isEnabled()) {
               this.v(false);
            } else if (this.afR.xq() && this.kB()) {
               this.v(false);
            } else if (this.afR.xq() && !this.e(InventoryMoveModule.class).isEnabled() && !(aHu.bkp instanceof net.minecraft.client.gui.inventory.q)) {
               this.v(false);
            } else {
               this.agt = false;
               tz var2 = this.kx();
               boolean var3 = this.a(var2);
               if (!this.agz) {
                  if (!var3) {
                     return;
                  }

                  this.kz();
                  if (this.agA > 0) {
                     this.agA--;
                     return;
                  }
               } else {
                  if (!var3) {
                     this.v(true);
                     return;
                  }

                  if (this.agA > 0) {
                     this.agA--;
                     return;
                  }
               }

               if (this.kC()) {
                  this.kw();
               } else if (this.c(0, var2.agH)) {
                  this.kw();
               } else if (this.c(1, var2.agI)) {
                  this.kw();
               } else if (this.c(2, var2.agJ)) {
                  this.kw();
               } else if (this.c(3, var2.agK)) {
                  this.kw();
               } else if (this.d(var2)) {
                  this.kw();
               } else if (this.e(var2)) {
                  this.kw();
               } else if (this.f(var2)) {
                  this.kw();
               } else if (this.g(var2)) {
                  this.kw();
               } else if (this.b(this::h, this.afS.xq().intValue())) {
                  this.kw();
               } else if (this.b(this::i, this.afT.xq().intValue())) {
                  this.kw();
               } else if (this.b(this::j, this.afU.xq().intValue())) {
                  this.kw();
               } else if (this.b(this::k, this.afV.xq().intValue())) {
                  this.kw();
               } else if (this.b(this::l, this.afW.xq().intValue())) {
                  this.kw();
               } else {
                  int var4 = this.ky();
                  if (var4 != -1 && this.f(var4, true)) {
                     this.G(var4);
                     this.kw();
                  } else {
                     int var5 = this.h(var2);
                     if (var5 != -1 && this.f(var5, true)) {
                        this.G(var5);
                        this.kw();
                     } else {
                        this.kw();
                     }
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_er> agD = var1 -> this.BX = 0;
   @EventLink
   public final dk<Event_eo> agE = var1 -> {
      if (this.kE() && this.agx > 0) {
         this.agy = Math.max(this.agy, this.agx + this.hm());
      }

      this.agx = 0;
      if (this.kE() && this.agy > 0) {
         aHu.bki.setSprinting(false);
         this.agy--;
      } else if (!this.kE()) {
         this.agy = 0;
      }
   };
   @EventLink
   public final dk<Event_fj> agF = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.client.k) {
         net.minecraft.network.play.client.k var2 = (net.minecraft.network.play.client.k)var1.ds();
         if (var2.lN() == null || var2.lN().bP() != Items.cTR) {
            this.ags = 0;
         }
      }
   };

   public boolean kp() {
      return aHu != null
         && aHu.bki != null
         && aHu.bkd != null
         && this.agq.T(this.agv)
         && this.agr >= 10
         && this.BX >= 10
         && this.ags >= 10
         && (this.kA() || aHu.bkp instanceof net.minecraft.client.gui.inventory.q || !this.afR.xq());
   }

   public int kq() {
      return this.afS.xq().intValue();
   }

   public int kr() {
      return this.afT.xq().intValue();
   }

   public int ks() {
      return this.afU.xq().intValue();
   }

   public int kt() {
      return this.afV.xq().intValue();
   }

   public int ku() {
      return this.afW.xq().intValue();
   }

   public boolean kv() {
      return this.afO.xq();
   }

   private boolean s(double var1) {
      if (aHu.bki != null && aHu.bkd != null) {
         net.minecraft.util.ce var3 = aHu.bki.b(var1, 1.0F);
         if (var3 != null && var3.dCK == net.minecraft.util.cf.dCO) {
            net.minecraft.util.b var4 = var3.dh();
            Block var5 = aHu.bkd.L(var4).dg();
            return var5 instanceof BlockChest || var5 instanceof BlockEnderChest || var5 instanceof BlockFurnace || var5 instanceof BlockWorkbench;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void kw() {
      if (this.agt) {
         this.agB = 0;
      } else {
         this.agB++;
         if (this.agB >= 2) {
            this.v(true);
         }
      }
   }

   @Override
   public void onDisable() {
      this.v(false);
      this.agx = 0;
      this.agy = 0;
   }

   private tz kx() {
      tz var1 = new tz();
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      ArrayList var11 = new ArrayList();

      for (int var12 = 0; var12 <= 39; var12++) {
         ItemStack var13 = aHu.bki.cLn.fi(var12);
         if (var13 != null) {
            Item var14 = var13.bP();
            if (!ais.v(var13)) {
               var1.ahf.add(var12);
            } else {
               if (var14 instanceof af) {
                  var1.agS.add(new ua(var12, var13));
               }

               if (var14 instanceof net.minecraft.item.by) {
                  var1.agT.add(new ua(var12, var13));
               }

               if (var14 instanceof net.minecraft.item.bg) {
                  var1.agU.add(new ua(var12, var13));
               }

               if (var14 instanceof y) {
                  switch (((y)var14).cYX) {
                     case 0:
                        var2.add(var12);
                        break;
                     case 1:
                        var3.add(var12);
                        break;
                     case 2:
                        var4.add(var12);
                        break;
                     case 3:
                        var5.add(var12);
                  }
               } else if (var14 instanceof net.minecraft.item.cp) {
                  var6.add(var12);
               } else if (var14 instanceof net.minecraft.item.bw) {
                  var7.add(var12);
               } else if (var14 instanceof ac) {
                  var8.add(var12);
               } else if (var14 instanceof net.minecraft.item.cn) {
                  var9.add(var12);
               } else if (var14 instanceof ai) {
                  var10.add(var12);
               } else if (var14 instanceof net.minecraft.item.be) {
                  var11.add(var12);
               }
            }
         }
      }

      var1.agH = this.a(var2, var1.ahb, this::n);
      var1.agI = this.a(var3, var1.ahc, this::n);
      var1.agJ = this.a(var4, var1.ahd, this::n);
      var1.agK = this.a(var5, var1.ahe, this::n);
      this.a(var6, var1);
      var1.agN = this.a(var7, var1.agW, this::m);
      var1.agO = this.a(var8, var1.agX, this::m);
      var1.agP = this.a(var9, var1.agY, this::m);
      var1.agQ = this.a(var10, var1.agZ, this::l);
      var1.agR = this.b(var11, var1.aha);
      return var1;
   }

   private int a(List<Integer> var1, List<Integer> var2, ub var3) {
      if (var1.isEmpty()) {
         return -1;
      } else {
         int var4 = (Integer)var1.get(0);
         float var5 = var3.score(aHu.bki.cLn.fi(var4));

         for (int var6 = 1; var6 < var1.size(); var6++) {
            int var7 = (Integer)var1.get(var6);
            float var8 = var3.score(aHu.bki.cLn.fi(var7));
            if (var8 > var5) {
               var2.add(var4);
               var4 = var7;
               var5 = var8;
            } else {
               var2.add(var7);
            }
         }

         return var4;
      }
   }

   private void a(List<Integer> var1, tz var2) {
      var1.sort((var1x, var2x) -> Float.compare(this.k(aHu.bki.cLn.fi(var2x)), this.k(aHu.bki.cLn.fi(var1x))));
      if (!var1.isEmpty()) {
         var2.agL = (Integer)var1.get(0);
         boolean var3 = this.afX.xq().intValue() != 0 && this.afY.xq().intValue() != 0 && this.afY.xq().intValue() != this.afX.xq().intValue();
         byte var4 = 1;
         if (var3 && var1.size() > 1) {
            var2.agM = (Integer)var1.get(1);
            var4 = 2;
         }

         for (int var5 = var4; var5 < var1.size(); var5++) {
            var2.agV.add((Integer)var1.get(var5));
         }
      }
   }

   private int b(List<Integer> var1, List<Integer> var2) {
      if (var1.isEmpty()) {
         return -1;
      } else {
         int var3 = (Integer)var1.get(0);

         for (int var4 = 1; var4 < var1.size(); var4++) {
            var2.add((Integer)var1.get(var4));
         }

         return var3;
      }
   }

   private boolean a(tz var1) {
      if (aHu.bki.cLn.bO() != null) {
         return true;
      } else if (this.b(0, var1.agH)) {
         return true;
      } else if (this.b(1, var1.agI)) {
         return true;
      } else if (this.b(2, var1.agJ)) {
         return true;
      } else if (this.b(3, var1.agK)) {
         return true;
      } else if (this.a(var1.agL, this.afX)) {
         return true;
      } else if (this.a(var1.agM, this.afY)) {
         return true;
      } else if (!this.a(var1, this.afZ) && this.a(var1.agN, this.afZ)) {
         return true;
      } else if (!this.a(var1, this.aga) && this.a(var1.agO, this.aga)) {
         return true;
      } else if (!this.a(var1, this.agb) && this.a(var1.agP, this.agb)) {
         return true;
      } else if (!this.a(var1, this.age) && this.a(var1.agQ, this.age)) {
         return true;
      } else {
         int var2 = this.agf.xq().intValue();
         int var3 = this.age.xq().intValue();
         if (!this.a(var1, this.agf) && var2 != 0 && (var3 == 0 || var2 != var3 || var1.agQ == -1) && this.a(var1.agR, this.agf)) {
            return true;
         } else if (this.a(var1.agS, this.agc)) {
            return true;
         } else if (this.b(var1)) {
            return true;
         } else if (this.c(var1)) {
            return true;
         } else if (this.a(this::h, this.afS.xq().intValue())) {
            return true;
         } else if (this.a(this::i, this.afT.xq().intValue())) {
            return true;
         } else if (this.a(this::j, this.afU.xq().intValue())) {
            return true;
         } else if (this.a(this::k, this.afV.xq().intValue())) {
            return true;
         } else if (this.a(this::l, this.afW.xq().intValue())) {
            return true;
         } else {
            return this.ky() != -1
               ? true
               : !var1.agV.isEmpty()
                  || !var1.agW.isEmpty()
                  || !var1.agX.isEmpty()
                  || !var1.agY.isEmpty()
                  || !var1.agZ.isEmpty()
                  || !var1.aha.isEmpty()
                  || !var1.ahb.isEmpty()
                  || !var1.ahc.isEmpty()
                  || !var1.ahd.isEmpty()
                  || !var1.ahe.isEmpty();
         }
      }
   }

   private boolean b(int var1, int var2) {
      if (var2 == -1) {
         return false;
      } else {
         int var3 = this.E(var1);
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         ItemStack var5 = aHu.bki.cLn.fi(var2);
         if (var5 != null && var5.bP() instanceof y) {
            int var6 = this.n(var5);
            int var7 = var4 != null && var4.bP() instanceof y ? this.n(var4) : Integer.MIN_VALUE;
            return var2 == var3 ? false : var6 > var7;
         } else {
            return false;
         }
      }
   }

   private boolean a(Integer var1, NumberValue var2) {
      if (var2.xq().intValue() != 0 && var1 != null && var1 != -1) {
         int var3 = var2.xq().intValue() - 1;
         return !this.f(var1, var3);
      } else {
         return false;
      }
   }

   private boolean a(tz var1, NumberValue var2) {
      int var3 = var2.xq().intValue();
      return var3 != 0 && (var1.agL != -1 && this.afX.xq().intValue() == var3 || var1.agM != -1 && this.afY.xq().intValue() == var3);
   }

   private boolean a(List<ua> var1, BoundsNumberValue var2) {
      int var3 = var2.xq().intValue();
      int var4 = var2.xC().intValue();
      if (var3 == 0 || var3 > var4) {
         return false;
      } else if (var1.isEmpty()) {
         return false;
      } else {
         var1.sort(Comparator.comparingInt(var0 -> -var0.ahh.dap));
         int var5 = var4 - var3 + 1;

         for (int var6 = 0; var6 < var5 && var6 < var1.size(); var6++) {
            int var7 = var3 - 1 + var6;
            int var8 = ((ua)var1.get(var6)).ahg;
            if (!this.f(var8, var7)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean b(tz var1) {
      int var2 = this.agd.xq().intValue();
      int var3 = this.agd.xC().intValue();
      if (var2 != 0 && var2 <= var3) {
         ArrayList<ua> var4 = new ArrayList<>();

         for (ua var6 : var1.agT) {
            List var7 = ((net.minecraft.item.by)var6.ahh.bP()).aH(var6.ahh);
            if (var7 != null && !var7.isEmpty()) {
               var4.add(var6);
            }
         }

         if (var4.isEmpty()) {
            return false;
         } else {
            var4.sort((var1x, var2x) -> {
               boolean var3x = net.minecraft.item.by.gb(var1x.ahh.yP());
               boolean var4x = net.minecraft.item.by.gb(var2x.ahh.yP());
               if (this.afQ.xq()) {
                  if (var3x && !var4x) {
                     return -1;
                  }

                  if (!var3x && var4x) {
                     return 1;
                  }
               }

               int var5 = aiv.ax(((net.minecraft.item.by)var1x.ahh.bP()).aH(var1x.ahh).get(0).ajQ());
               int var6x = aiv.ax(((net.minecraft.item.by)var2x.ahh.bP()).aH(var2x.ahh).get(0).ajQ());
               return Integer.compare(var6x, var5);
            });
            int var9 = var3 - var2 + 1;

            for (int var10 = 0; var10 < var9 && var10 < var4.size(); var10++) {
               int var11 = var2 - 1 + var10;
               int var8 = ((ua)var4.get(var10)).ahg;
               if (!this.f(var8, var11)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private boolean c(tz var1) {
      int var2 = this.agg.xq().intValue();
      int var3 = this.agg.xC().intValue();
      if (var2 == 0 || var2 > var3) {
         return false;
      } else if (var1.agU.isEmpty()) {
         return false;
      } else {
         var1.agU
            .sort((var0, var1x) -> Float.compare(((net.minecraft.item.bg)var1x.ahh.bP()).aF(var1x.ahh), ((net.minecraft.item.bg)var0.ahh.bP()).aF(var0.ahh)));
         int var4 = var3 - var2 + 1;

         for (int var5 = 0; var5 < var4 && var5 < var1.agU.size(); var5++) {
            int var6 = var2 - 1 + var5;
            int var7 = var1.agU.get(var5).ahg;
            if (!this.f(var7, var6)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean a(ty var1, int var2) {
      ArrayList var3 = new ArrayList();
      int var4 = var1.gather(var3);
      return var4 > var2;
   }

   private boolean c(int var1, int var2) {
      if (var2 == -1) {
         return false;
      } else {
         int var3 = this.E(var1);
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         ItemStack var5 = aHu.bki.cLn.fi(var2);
         if (var5 != null && var5.bP() instanceof y) {
            int var6 = this.n(var5);
            int var7 = var4 != null && var4.bP() instanceof y ? this.n(var4) : Integer.MIN_VALUE;
            if (var2 != var3 && var6 > var7) {
               int var8 = aHu.bki.cLp.cWb;
               int var9 = this.I(var2);
               int var10 = this.F(var1);
               if (aHu.bki.cLn.bO() != null) {
                  return false;
               } else {
                  if (ViaLoadingBase.getInstance().getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12)) {
                     this.a(var8, var9, 0, 0);
                     this.a(var8, var10, 0, 0);
                     this.a(var8, var9, 0, 0);
                  } else {
                     this.a(var8, var9, 1, 1);
                     this.a(var8, var10, 1, 1);
                     this.a(var8, var9, 1, 1);
                  }

                  this.kF();
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private int E(int var1) {
      switch (var1) {
         case 0:
            return 39;
         case 1:
            return 38;
         case 2:
            return 37;
         case 3:
            return 36;
         default:
            return 39;
      }
   }

   private int F(int var1) {
      switch (var1) {
         case 0:
            return 5;
         case 1:
            return 6;
         case 2:
            return 7;
         case 3:
            return 8;
         default:
            return 5;
      }
   }

   private boolean d(tz var1) {
      if (this.b(var1.agL, this.afX)) {
         return true;
      } else if (this.b(var1.agM, this.afY)) {
         return true;
      } else if (!this.a(var1, this.afZ) && this.b(var1.agN, this.afZ)) {
         return true;
      } else if (!this.a(var1, this.aga) && this.b(var1.agO, this.aga)) {
         return true;
      } else if (!this.a(var1, this.agb) && this.b(var1.agP, this.agb)) {
         return true;
      } else if (!this.a(var1, this.age) && this.b(var1.agQ, this.age)) {
         return true;
      } else {
         int var2 = this.agf.xq().intValue();
         int var3 = this.age.xq().intValue();
         return !this.a(var1, this.agf) && var2 != 0 && (var3 == 0 || var2 != var3 || var1.agQ == -1) && this.b(var1.agR, this.agf);
      }
   }

   private boolean e(tz var1) {
      int var2 = this.agc.xq().intValue();
      int var3 = this.agc.xC().intValue();
      if (var2 != 0 && var2 <= var3) {
         var1.agS.sort(Comparator.comparingInt(var0 -> -var0.ahh.dap));
         int var4 = var3 - var2 + 1;

         for (int var5 = 0; var5 < var4 && var5 < var1.agS.size(); var5++) {
            int var6 = var2 - 1 + var5;
            int var7 = var1.agS.get(var5).ahg;
            if (!this.f(var7, var6) && this.e(var7, false)) {
               this.e(var7, var6);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean f(tz var1) {
      int var2 = this.agd.xq().intValue();
      int var3 = this.agd.xC().intValue();
      if (var2 != 0 && var2 <= var3) {
         ArrayList<ua> var4 = new ArrayList<>();

         for (ua var6 : var1.agT) {
            List var7 = ((net.minecraft.item.by)var6.ahh.bP()).aH(var6.ahh);
            if (var7 != null && !var7.isEmpty()) {
               var4.add(var6);
            }
         }

         var4.sort((var1x, var2x) -> {
            boolean var3x = net.minecraft.item.by.gb(var1x.ahh.yP());
            boolean var4x = net.minecraft.item.by.gb(var2x.ahh.yP());
            if (this.afQ.xq()) {
               if (var3x && !var4x) {
                  return -1;
               }

               if (!var3x && var4x) {
                  return 1;
               }
            }

            int var5 = aiv.ax(((net.minecraft.item.by)var1x.ahh.bP()).aH(var1x.ahh).get(0).ajQ());
            int var6x = aiv.ax(((net.minecraft.item.by)var2x.ahh.bP()).aH(var2x.ahh).get(0).ajQ());
            return Integer.compare(var6x, var5);
         });
         int var9 = var3 - var2 + 1;

         for (int var10 = 0; var10 < var9 && var10 < var4.size(); var10++) {
            int var11 = var2 - 1 + var10;
            int var8 = ((ua)var4.get(var10)).ahg;
            if (!this.f(var8, var11) && this.e(var8, false)) {
               this.e(var8, var11);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean g(tz var1) {
      int var2 = this.agg.xq().intValue();
      int var3 = this.agg.xC().intValue();
      if (var2 != 0 && var2 <= var3) {
         var1.agU
            .sort((var0, var1x) -> Float.compare(((net.minecraft.item.bg)var1x.ahh.bP()).aF(var1x.ahh), ((net.minecraft.item.bg)var0.ahh.bP()).aF(var0.ahh)));
         int var4 = var3 - var2 + 1;

         for (int var5 = 0; var5 < var4 && var5 < var1.agU.size(); var5++) {
            int var6 = var2 - 1 + var5;
            int var7 = var1.agU.get(var5).ahg;
            if (!this.f(var7, var6) && this.e(var7, false)) {
               this.e(var7, var6);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean b(ty var1, int var2) {
      ArrayList var3 = new ArrayList();
      int var4 = var1.gather(var3);
      if (var4 <= var2) {
         return false;
      } else {
         int var5 = var4 - var2;

         for (int var6 = var3.size() - 1; var6 >= 0; var6--) {
            int var7 = (Integer)var3.get(var6);
            ItemStack var8 = aHu.bki.cLn.fi(var7);
            if (var8 != null) {
               int var9 = var8.dap;
               if (this.f(var7, true)) {
                  if (var5 >= var9) {
                     this.G(var7);
                     return true;
                  }

                  int var10 = var9 - var5;
                  this.d(var7, var10);
                  return true;
               }
            }
         }

         return false;
      }
   }

   private int ky() {
      for (int var1 = 0; var1 <= 39; var1++) {
         ItemStack var2 = aHu.bki.cLn.fi(var1);
         if (var2 != null && !ais.v(var2)) {
            return var1;
         }
      }

      return -1;
   }

   private int h(tz var1) {
      for (int var3 : var1.agV) {
         if (this.f(var3, true)) {
            return var3;
         }
      }

      for (int var13 : var1.agW) {
         if (this.f(var13, true)) {
            return var13;
         }
      }

      for (int var14 : var1.agX) {
         if (this.f(var14, true)) {
            return var14;
         }
      }

      for (int var15 : var1.agY) {
         if (this.f(var15, true)) {
            return var15;
         }
      }

      for (int var16 : var1.agZ) {
         if (this.f(var16, true)) {
            return var16;
         }
      }

      for (int var17 : var1.aha) {
         if (this.f(var17, true)) {
            return var17;
         }
      }

      for (int var18 : var1.ahb) {
         if (this.f(var18, true)) {
            return var18;
         }
      }

      for (int var19 : var1.ahc) {
         if (this.f(var19, true)) {
            return var19;
         }
      }

      for (int var20 : var1.ahd) {
         if (this.f(var20, true)) {
            return var20;
         }
      }

      for (int var21 : var1.ahe) {
         if (this.f(var21, true)) {
            return var21;
         }
      }

      return -1;
   }

   private int h(List<Integer> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null && var4.bP() instanceof af) {
            var1.add(var3);
            var2 += var4.dap;
         }
      }

      return var2;
   }

   private int i(List<Integer> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null && var4.bP() == Items.cSA) {
            var1.add(var3);
            var2 += var4.dap;
         }
      }

      return var2;
   }

   private int j(List<Integer> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null) {
            Item var5 = var4.bP();
            if (var5 == Items.cTQ || var5 == Items.cTR || var5 == Items.cTS || var5 == Items.cUa) {
               var1.add(var3);
               var2 += var4.dap;
            }
         }
      }

      return var2;
   }

   private int k(List<Integer> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null) {
            Item var5 = var4.bP();
            if (var5 == Items.cTX || var5 == Items.cUj) {
               var1.add(var3);
               var2 += var4.dap;
            }
         }
      }

      return var2;
   }

   private int l(List<Integer> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null && var4.bP() == Items.cUO) {
            var1.add(var3);
            var2 += var4.dap;
         }
      }

      return var2;
   }

   private void kz() {
      this.agB = 0;
      if (!this.afR.xq() || !this.kB()) {
         if (aHu.bkp instanceof net.minecraft.client.gui.inventory.q) {
            this.agz = true;
            this.agA = 0;
         } else {
            if (this.kA() && !this.agu && (!this.afR.xq() || aHu.bkp == null) && !bb.a(false, false, false, false, true)) {
               ahu.m(new z(aa.dfh));
               this.kD();
               this.agu = true;
               this.agz = true;
               this.agA = 1;
            }
         }
      }
   }

   private void v(boolean var1) {
      if (this.agz) {
         if (this.agu) {
            if (var1 && (!this.afR.xq() || aHu.bkp == null) && !bb.a(false, false, false, false, true)) {
               this.agu = false;
            } else {
               this.agw = true;
            }
         }

         this.agz = false;
         this.agA = 0;
         this.agB = 0;
      }
   }

   private boolean kA() {
      boolean var1 = this.e(InventoryMoveModule.class).isEnabled();
      boolean var2 = !this.afR.xq() || aHu.bkp == null;
      boolean var3 = this.e(ScaffoldModule.class).isEnabled();
      return var1 && var2 && !var3 && !aHu.aLB.ckU.RQ() && !aHu.aLB.ckS.RQ();
   }

   private boolean kB() {
      return aHu.bkp instanceof net.minecraft.client.gui.inventory.i && !(aHu.bkp instanceof net.minecraft.client.gui.inventory.q);
   }

   private boolean kC() {
      ItemStack var1 = aHu.bki.cLn.bO();
      if (var1 == null) {
         return false;
      } else {
         int var2 = aHu.bki.cLp.cWb;

         for (int var3 = 0; var3 <= 39; var3++) {
            if (var3 != 36 && var3 != 37 && var3 != 38 && var3 != 39 && aHu.bki.cLn.fi(var3) == null) {
               this.a(var2, this.I(var3), 0, 0);
               this.kF();
               return true;
            }
         }

         this.a(var2, -999, 0, 0);
         this.kF();
         return true;
      }
   }

   private void G(int var1) {
      if (this.f(var1, true)) {
         int var2 = aHu.bki.cLp.cWb;
         int var3 = this.I(var1);
         this.a(var2, var3, 1, 4);
         this.kF();
      }
   }

   private void d(int var1, int var2) {
      if (this.f(var1, true) && var2 >= 0) {
         int var3 = aHu.bki.cLp.cWb;
         int var4 = this.I(var1);
         this.a(var3, var4, 0, 0);

         for (int var5 = 0; var5 < var2; var5++) {
            this.a(var3, var4, 1, 0);
         }

         this.a(var3, -999, 0, 0);
         this.kF();
      }
   }

   private void H(int var1) {
      if (this.e(var1, false)) {
         int var2 = aHu.bki.cLp.cWb;
         int var3 = this.I(var1);
         this.a(var2, var3, 0, 1);
         this.kF();
      }
   }

   private void e(int var1, int var2) {
      if (this.e(var1, false) && var2 >= 0 && var2 <= 8) {
         int var3 = aHu.bki.cLp.cWb;
         int var4 = this.I(var1);
         this.a(var3, var4, var2, 2);
         this.kF();
      }
   }

   private boolean b(Integer var1, NumberValue var2) {
      if (var2.xq().intValue() != 0 && var1 != null && var1 != -1) {
         int var3 = var2.xq().intValue() - 1;
         if (this.f(var1, var3)) {
            return false;
         } else if (!this.e(var1, false)) {
            return false;
         } else {
            this.e(var1, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean f(int var1, int var2) {
      return var1 >= 0 && var1 <= 8 && var1 == var2;
   }

   private void a(int var1, int var2, int var3, int var4) {
      aHu.bjS.a(var1, var2, var3, var4, aHu.bki);
      this.kD();
   }

   private void kD() {
      if (this.kE()) {
         this.agx++;
      }
   }

   private boolean kE() {
      InventoryMoveModule var1 = this.e(InventoryMoveModule.class);
      return var1 != null && var1.isEnabled() && var1.hl();
   }

   private int hm() {
      InventoryMoveModule var1 = this.e(InventoryMoveModule.class);
      return var1 == null ? 9 : var1.hm();
   }

   private void kF() {
      this.agv = Math.round(ahr.l((double)this.afM.xq().intValue(), (double)this.afM.xC().intValue()));
      this.agq.aX();
      this.agt = true;
      this.agB = 0;
   }

   private boolean e(int var1, boolean var2) {
      if (this.agt && this.agv > 0L) {
         return false;
      } else {
         boolean var3 = var2 ? !this.afO.xq() : !this.afP.xq();
         return !bt.a(var1, var3);
      }
   }

   private boolean f(int var1, boolean var2) {
      return this.e(var1, true);
   }

   private float k(ItemStack var1) {
      net.minecraft.item.cp var2 = (net.minecraft.item.cp)var1.bP();
      int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, var1);
      int var4 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctI.ctU, var1);
      return (float)((double)var2.aeu() + (double)var3 * 1.25 + (double)var4 * 2.5);
   }

   private float l(ItemStack var1) {
      return (float)net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctO.ctU, var1);
   }

   private float m(ItemStack var1) {
      Item var2 = var1.bP();
      int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctK.ctU, var1);
      float var4 = var3 > 0 ? (float)(var3 * var3 + 1) : 0.0F;
      if (var2 instanceof net.minecraft.item.bw) {
         return ((net.minecraft.item.bw)var2).aeK().aet() + var4;
      } else if (var2 instanceof net.minecraft.item.cn) {
         return ((net.minecraft.item.cn)var2).aeK().aet() + var4;
      } else {
         return var2 instanceof ac ? ((ac)var2).aeK().aet() + var4 : 0.0F;
      }
   }

   private int n(ItemStack var1) {
      y var2 = (y)var1.bP();
      int var3 = var2.cYY;

      byte var4 = switch (tx.agG[var2.aez().ordinal()]) {
         case 1 -> 5;
         case 2 -> 4;
         case 3 -> 3;
         case 4 -> 2;
         case 5 -> 1;
         default -> 0;
      };
      int var5 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctv.ctU, var1);
      int var6 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctz.ctU, var1);
      int var7 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctw.ctU, var1);
      int var8 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.cty.ctU, var1);
      return var3 * 100 + var4 * 10 + var5 * 6 + (var6 + var7 + var8) * 2;
   }

   private int I(int var1) {
      if (var1 >= 0 && var1 <= 8) {
         return 36 + var1;
      } else if (var1 >= 9 && var1 <= 35) {
         return var1;
      } else if (var1 == 39) {
         return 5;
      } else if (var1 == 38) {
         return 6;
      } else if (var1 == 37) {
         return 7;
      } else {
         return var1 == 36 ? 8 : var1;
      }
   }

   @Generated
   public boolean kG() {
      return this.agt;
   }

   @Generated
   public boolean kH() {
      return this.agu;
   }
}
