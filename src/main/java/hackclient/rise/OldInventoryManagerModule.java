package hackclient.rise;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTNT;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ac;
import net.minecraft.item.af;
import net.minecraft.item.ai;
import net.minecraft.item.y;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;
import net.minecraft.util.ad;

@gm(
   aliases = {"module.player.oldmanager.name", "old manager"},
   description = "module.player.manager.description",
   category = Category.PLAYER
)
public class OldInventoryManagerModule extends gj {
   private final BoundsNumberValue ahZ = new BoundsNumberValue("Delay", this, 100, 150, 0, 500, 50);
   private final BooleanValue aia = new BooleanValue("Legit", this, false);
   private final BooleanValue aib = new BooleanValue("Drop Custom Items", this, false);
   private final BooleanValue aic = new BooleanValue("Use Custom Items", this, false);
   private final BooleanValue aid = new BooleanValue("Prioritize Splash Potions", this, false);
   private final NumberValue aie = new NumberValue("Block Limit", this, 512, 0, 512, 4);
   private final NumberValue aif = new NumberValue("Arrow Limit", this, 128, 0, 512, 4);
   private final NumberValue aig = new NumberValue("Bucket Limit", this, 1, 0, 4, 1);
   private final NumberValue aih = new NumberValue("Snowball/Egg Limit", this, 16, 0, 64, 1);
   private final NumberValue aii = new NumberValue("Ender Pearl Limit", this, 16, 0, 64, 1);
   private final NumberValue aij = new NumberValue("Fire Charge Limit", this, 16, 0, 64, 1);
   private final NumberValue aik = new NumberValue("TNT Limit", this, 16, 0, 64, 1);
   private final NumberValue ail = new NumberValue("Sword Slot", this, 1, 0, 9, 1);
   private final NumberValue aim = new NumberValue("Second Sword Slot", this, 2, 0, 9, 1);
   private final NumberValue ain = new NumberValue("Pickaxe Slot", this, 2, 0, 9, 1);
   private final NumberValue aio = new NumberValue("Axe Slot", this, 3, 0, 9, 1);
   private final NumberValue aip = new NumberValue("Shovel Slot", this, 4, 0, 9, 1);
   private final BoundsNumberValue aiq = new BoundsNumberValue("Block Slot", this, 5, 5, 0, 9, 1);
   private final BoundsNumberValue air = new BoundsNumberValue("Potion Slot", this, 6, 6, 0, 9, 1);
   private final NumberValue ais = new NumberValue("Bow Slot", this, 7, 0, 9, 1);
   private final NumberValue ait = new NumberValue("Rod Slot", this, 8, 0, 9, 1);
   private final BoundsNumberValue aiu = new BoundsNumberValue("Food Slot", this, 9, 9, 0, 9, 1);
   private final int aiv = 4;
   private final int aiw = 9;
   private final int aix = 4;
   private final int aiy = 40;
   private final rip.vantage.commons.util.time.a aiz = new rip.vantage.commons.util.time.a();
   private int agr;
   private int BX;
   private int ags;
   private boolean agt;
   private boolean agu;
   private long agv;
   private int agx;
   private int agy;
   @EventLink(
      cH = 1
   )
   public final dk<ej> aiA = var1 -> {
      if (aHu.bki.aUE > 40) {
         if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
            this.agr = 0;
         } else {
            this.agr++;
         }

         this.BX++;
         this.ags++;
         if (this.aia.xq() && !(aHu.bkp instanceof net.minecraft.client.gui.inventory.q)) {
            this.aiz.aX();
         } else if (this.aiz.T(this.agv) && this.agr >= 10 && this.BX >= 10 && this.ags >= 10 && !this.e(ScaffoldModule.class).isEnabled()) {
            if (this.e(InventoryMoveModule.class).isEnabled() || aHu.bkp instanceof net.minecraft.client.gui.inventory.q) {
               this.agt = false;
               int var2 = -1;
               int var3 = -1;
               int var4 = -1;
               int var5 = -1;
               int var6 = -1;
               int var7 = -1;
               int var8 = -1;
               int var9 = -1;
               int var10 = -1;
               ArrayList var11 = new ArrayList();
               ArrayList<tv> var12 = new ArrayList<>();
               int var13 = -1;
               int var14 = -1;
               ArrayList<tv> var15 = new ArrayList<>();
               int var16 = 0;
               int var17 = 0;
               int var18 = 0;
               int var19 = 0;
               int var20 = 0;
               int var21 = 0;
               int var22 = 0;
               ArrayList<Integer> var23 = new ArrayList<>();
               ArrayList<Integer> var24 = new ArrayList<>();
               ArrayList<Integer> var25 = new ArrayList<>();
               ArrayList<Integer> var26 = new ArrayList<>();
               ArrayList<Integer> var27 = new ArrayList<>();
               ArrayList<Integer> var28 = new ArrayList<>();
               ArrayList<Integer> var29 = new ArrayList<>();
               boolean var30 = this.ail.xq().intValue() != 0 && this.aim.xq().intValue() != 0 && this.aim.xq().intValue() != this.ail.xq().intValue();

               for (int var31 = 0; var31 < 40; var31++) {
                  ItemStack var32 = aHu.bki.cLn.fi(var31);
                  if (var32 != null) {
                     Item var33 = var32.bP();
                     if (!hackclient.rise.ais.v(var32)) {
                        this.J(var31);
                     }

                     if (var33 == Items.cSA) {
                        var17 += var32.dap;
                        var24.add(var31);
                     } else if (var33 == Items.cTQ || var33 == Items.cTR) {
                        var18 += var32.dap;
                        var25.add(var31);
                     } else if (var33 == Items.cTX || var33 == Items.cUj) {
                        var19 += var32.dap;
                        var26.add(var31);
                     } else if (var33 == Items.cUO) {
                        var20 += var32.dap;
                        var27.add(var31);
                     } else if (var33 == Items.cVf) {
                        var21 += var32.dap;
                        var28.add(var31);
                     }

                     if (var33 instanceof af) {
                        Block var34 = ((af)var33).dg();
                        if (var34 instanceof BlockTNT) {
                           var22 += var32.dap;
                           var29.add(var31);
                        }
                     }

                     if (var33 instanceof y) {
                        y var75 = (y)var33;
                        int var35 = this.n(var32);
                        switch (var75.cYX) {
                           case 0:
                              if (var2 == -1 || var35 > this.n(aHu.bki.cLn.fi(var2))) {
                                 var2 = var31;
                              }
                              break;
                           case 1:
                              if (var3 == -1 || var35 > this.n(aHu.bki.cLn.fi(var3))) {
                                 var3 = var31;
                              }
                              break;
                           case 2:
                              if (var4 == -1 || var35 > this.n(aHu.bki.cLn.fi(var4))) {
                                 var4 = var31;
                              }
                              break;
                           case 3:
                              if (var5 == -1 || var35 > this.n(aHu.bki.cLn.fi(var5))) {
                                 var5 = var31;
                              }
                        }
                     }

                     if (var33 instanceof net.minecraft.item.cp && this.ail.xq().intValue() != 0) {
                        if (var6 == -1) {
                           var6 = var31;
                        } else if (this.o(var32) > this.o(aHu.bki.cLn.fi(var6))) {
                           if (var30) {
                              var7 = var6;
                           }

                           var6 = var31;
                        } else if (var30 && (var7 == -1 || this.o(var32) > this.o(aHu.bki.cLn.fi(var7)))) {
                           var7 = var31;
                        }
                     }

                     if (var33 instanceof net.minecraft.item.bw) {
                        if (var8 == -1) {
                           var8 = var31;
                        } else if (this.q(var32) > this.q(aHu.bki.cLn.fi(var8))) {
                           var8 = var31;
                        }

                        if (var31 != var8) {
                           this.J(var31);
                        }
                     }

                     if (var33 instanceof ac) {
                        if (var9 == -1) {
                           var9 = var31;
                        } else if (this.q(var32) > this.q(aHu.bki.cLn.fi(var9))) {
                           var9 = var31;
                        }

                        if (var31 != var9) {
                           this.J(var31);
                        }
                     }

                     if (var33 instanceof net.minecraft.item.cn) {
                        if (var10 == -1) {
                           var10 = var31;
                        } else if (this.q(var32) > this.q(aHu.bki.cLn.fi(var10))) {
                           var10 = var31;
                        }

                        if (var31 != var10) {
                           this.J(var31);
                        }
                     }

                     if (var33 instanceof af) {
                        var16 += var32.dap;
                        var23.add(var31);
                        var11.add(new tv(var32, var31));
                     }

                     if (var33 instanceof net.minecraft.item.by) {
                        var12.add(new tv(var32, var31));
                     }

                     if (var33 instanceof ai) {
                        if (var13 == -1) {
                           var13 = var31;
                        } else if (this.p(var32) > this.p(aHu.bki.cLn.fi(var13))) {
                           var13 = var31;
                        }

                        if (var31 != var13) {
                           this.J(var31);
                        }
                     }

                     if (var33 instanceof net.minecraft.item.bg && this.aiu.xq().intValue() != 0) {
                        var15.add(new tv(var32, var31));
                     }

                     if (var33 instanceof net.minecraft.item.be) {
                        if (var14 == -1) {
                           var14 = var31;
                        }

                        if (var31 != var14) {
                           this.J(var31);
                        }
                     }
                  }
               }

               for (int var45 = 0; var45 < 40; var45++) {
                  ItemStack var55 = aHu.bki.cLn.fi(var45);
                  if (var55 != null) {
                     Item var65 = var55.bP();
                     if (var65 instanceof y) {
                        y var76 = (y)var65;
                        switch (var76.cYX) {
                           case 0:
                              if (var45 != var2) {
                                 this.J(var45);
                              }
                              break;
                           case 1:
                              if (var45 != var3) {
                                 this.J(var45);
                              }
                              break;
                           case 2:
                              if (var45 != var4) {
                                 this.J(var45);
                              }
                              break;
                           case 3:
                              if (var45 != var5) {
                                 this.J(var45);
                              }
                        }
                     }

                     if (this.ail.xq().intValue() != 0 && var65 instanceof net.minecraft.item.cp && var45 != var6 && (!var30 || var45 != var7)) {
                        this.J(var45);
                     }
                  }
               }

               if (var2 != -1 && var2 != 39) {
                  this.H(var2);
               }

               if (var3 != -1 && var3 != 38) {
                  this.H(var3);
               }

               if (var4 != -1 && var4 != 37) {
                  this.H(var4);
               }

               if (var5 != -1 && var5 != 36) {
                  this.H(var5);
               }

               if (this.aiq.xq().intValue() != 0 && this.aiq.xC().intValue() != 0) {
                  int var46 = Math.min(this.aiq.xq().intValue(), this.aiq.xC().intValue());
                  int var56 = Math.max(this.aiq.xq().intValue(), this.aiq.xC().intValue());
                  int var66 = var56 - var46 + 1;
                  var11.sort(Comparator.comparingInt(tv::ko).reversed());

                  for (int var77 = 0; var77 < var66 && var11.size() > var77; var77++) {
                     int var86 = var46 - 1 + var77;
                     int var36 = ((tv)var11.get(var77)).kn();
                     if (!this.f(var36, var86)) {
                        this.h(var36, var86);
                     }
                  }
               }

               if (var16 > this.aie.xq().intValue()) {
                  int var47 = var16 - this.aie.xq().intValue();

                  for (int var67 : var23.reversed()) {
                     if (var47 <= 0) {
                        break;
                     }

                     ItemStack var78 = aHu.bki.cLn.fi(var67);
                     int var87 = var78.dap;
                     if (var47 >= var87) {
                        this.J(var67);
                        var47 -= var87;
                     } else {
                        this.g(var67, var87 - var47);
                        var47 = 0;
                     }
                  }
               }

               if (var17 > this.aif.xq().intValue()) {
                  int var48 = var17 - this.aif.xq().intValue();

                  for (int var68 : var24) {
                     if (var48 <= 0) {
                        break;
                     }

                     ItemStack var79 = aHu.bki.cLn.fi(var68);
                     int var88 = var79.dap;
                     if (var48 >= var88) {
                        this.J(var68);
                        var48 -= var88;
                     } else {
                        this.g(var68, var88 - var48);
                        var48 = 0;
                     }
                  }
               }

               if (var18 > this.aig.xq().intValue()) {
                  int var49 = var18 - this.aig.xq().intValue();

                  for (int var69 : var25) {
                     if (var49 <= 0) {
                        break;
                     }

                     ItemStack var80 = aHu.bki.cLn.fi(var69);
                     int var89 = var80.dap;
                     if (var49 >= var89) {
                        this.J(var69);
                        var49 -= var89;
                     } else {
                        this.g(var69, var89 - var49);
                        var49 = 0;
                     }
                  }
               }

               if (var19 > this.aih.xq().intValue()) {
                  int var50 = var19 - this.aih.xq().intValue();

                  for (int var70 : var26) {
                     if (var50 <= 0) {
                        break;
                     }

                     ItemStack var81 = aHu.bki.cLn.fi(var70);
                     int var90 = var81.dap;
                     if (var50 >= var90) {
                        this.J(var70);
                        var50 -= var90;
                     } else {
                        this.g(var70, var90 - var50);
                        var50 = 0;
                     }
                  }
               }

               if (var20 > this.aii.xq().intValue()) {
                  int var51 = var20 - this.aii.xq().intValue();

                  for (int var71 : var27) {
                     if (var51 <= 0) {
                        break;
                     }

                     ItemStack var82 = aHu.bki.cLn.fi(var71);
                     int var91 = var82.dap;
                     if (var51 >= var91) {
                        this.J(var71);
                        var51 -= var91;
                     } else {
                        this.g(var71, var91 - var51);
                        var51 = 0;
                     }
                  }
               }

               if (var21 > this.aij.xq().intValue()) {
                  int var52 = var21 - this.aij.xq().intValue();

                  for (int var72 : var28) {
                     if (var52 <= 0) {
                        break;
                     }

                     ItemStack var83 = aHu.bki.cLn.fi(var72);
                     int var92 = var83.dap;
                     if (var52 >= var92) {
                        this.J(var72);
                        var52 -= var92;
                     } else {
                        this.g(var72, var92 - var52);
                        var52 = 0;
                     }
                  }
               }

               if (var22 > this.aik.xq().intValue()) {
                  int var53 = var22 - this.aik.xq().intValue();

                  for (int var73 : var29) {
                     if (var53 <= 0) {
                        break;
                     }

                     ItemStack var84 = aHu.bki.cLn.fi(var73);
                     int var93 = var84.dap;
                     if (var53 >= var93) {
                        this.J(var73);
                        var53 -= var93;
                     } else {
                        this.g(var73, var93 - var53);
                        var53 = 0;
                     }
                  }
               }

               int var54 = this.ail.xq().intValue() - 1;
               if (this.ail.xq().intValue() != 0 && var6 != -1 && !this.f(var6, var54)) {
                  this.h(var6, var54);
               }

               int var64 = this.aim.xq().intValue() - 1;
               if (var30 && var7 != -1 && !this.f(var7, var64)) {
                  this.h(var7, var64);
               }

               int var74 = this.ain.xq().intValue() - 1;
               if (!this.a(this.ain, var6, var7) && this.ain.xq().intValue() != 0 && var8 != -1 && !this.f(var8, var74)) {
                  this.h(var8, var74);
               }

               int var85 = this.aio.xq().intValue() - 1;
               if (!this.a(this.aio, var6, var7) && this.aio.xq().intValue() != 0 && var9 != -1 && !this.f(var9, var85)) {
                  this.h(var9, var85);
               }

               int var94 = this.aip.xq().intValue() - 1;
               if (!this.a(this.aip, var6, var7) && this.aip.xq().intValue() != 0 && var10 != -1 && !this.f(var10, var94)) {
                  this.h(var10, var94);
               }

               int var95 = this.ais.xq().intValue() - 1;
               if (!this.a(this.ais, var6, var7) && this.ais.xq().intValue() != 0 && var13 != -1 && !this.f(var13, var95)) {
                  this.h(var13, var95);
               }

               int var37 = this.ait.xq().intValue() - 1;
               boolean var38 = var13 != -1 && this.ait.xq().intValue() == this.ais.xq().intValue();
               if (!this.a(this.ait, var6, var7) && this.ait.xq().intValue() != 0 && var14 != -1 && !this.f(var14, var37) && !var38) {
                  this.h(var14, var37);
               }

               if (this.air.xq().intValue() != 0 && this.air.xC().intValue() != 0) {
                  int var39 = Math.min(this.air.xq().intValue(), this.air.xC().intValue());
                  int var40 = Math.max(this.air.xq().intValue(), this.air.xC().intValue());
                  int var41 = var40 - var39 + 1;
                  var12.sort(
                     (var1x, var2x) -> {
                        net.minecraft.item.by var3x = (net.minecraft.item.by)var1x.bO().bP();
                        net.minecraft.item.by var4x = (net.minecraft.item.by)var2x.bO().bP();
                        if (this.aid.xq()) {
                           boolean var5x = net.minecraft.item.by.gb(var1x.bO().yP());
                           boolean var6x = net.minecraft.item.by.gb(var2x.bO().yP());
                           if (var5x && !var6x) {
                              return -1;
                           }

                           if (!var5x && var6x) {
                              return 1;
                           }
                        }

                        List var7x = var3x.aH(var1x.bO());
                        List var8x = var4x.aH(var2x.bO());
                        if (var7x.isEmpty() && var8x.isEmpty()) {
                           return 0;
                        } else if (var7x.isEmpty()) {
                           return 1;
                        } else {
                           return var8x.isEmpty()
                              ? -1
                              : Integer.compare(
                                 hackclient.rise.aiv.ax(var4x.aH(var2x.bO()).get(0).ajQ()), hackclient.rise.aiv.ax(var3x.aH(var1x.bO()).get(0).ajQ())
                              );
                        }
                     }
                  );

                  for (int var42 = 0; var42 < var41 && var12.size() > var42; var42++) {
                     int var43 = var39 - 1 + var42;
                     int var44 = ((tv)var12.get(var42)).kn();
                     if (!this.f(var44, var43)) {
                        this.h(var44, var43);
                     }
                  }
               }

               if (this.aiu.xq().intValue() != 0 && this.aiu.xC().intValue() != 0) {
                  int var96 = Math.min(this.aiu.xq().intValue(), this.aiu.xC().intValue());
                  int var97 = Math.max(this.aiu.xq().intValue(), this.aiu.xC().intValue());
                  int var98 = var97 - var96 + 1;
                  var15.sort((var0, var1x) -> {
                     net.minecraft.item.bg var2x = (net.minecraft.item.bg)var0.bO().bP();
                     net.minecraft.item.bg var3x = (net.minecraft.item.bg)var1x.bO().bP();
                     return Float.compare(var3x.aF(var1x.bO()), var2x.aF(var0.bO()));
                  });

                  for (int var99 = 0; var99 < var98 && var15.size() > var99; var99++) {
                     int var100 = var96 - 1 + var99;
                     int var101 = ((tv)var15.get(var99)).kn();
                     if (!this.f(var101, var100)) {
                        this.h(var101, var100);
                     }
                  }
               }

               if (this.kM() && !this.agt) {
                  this.kL();
               }
            }
         } else {
            this.kL();
         }
      }
   };
   @EventLink
   public final dk<Event_er> aiB = var1 -> this.BX = 0;
   @EventLink
   public final dk<Event_eo> aiC = var1 -> {
      if (this.kE() && this.agx > 0) {
         this.agy = Math.max(this.agy, this.hm());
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
   public final dk<Event_fj> aiD = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.client.k) {
         net.minecraft.network.play.client.k var2 = (net.minecraft.network.play.client.k)var1.ds();
         if (var2.lN() == null || var2.lN().bP() != Items.cTR) {
            this.ags = 0;
         }
      }
   };

   @Override
   public void onDisable() {
      if (this.kM()) {
         this.kL();
      }

      this.agx = 0;
      this.agy = 0;
   }

   private void kK() {
      if (!this.agu) {
         ahu.m(new z(aa.dfh));
         this.agu = true;
         this.kD();
      }
   }

   private void kL() {
      if (this.agu) {
         ahu.m(new net.minecraft.network.play.client.q(aHu.bki.cLp.cWb));
         this.agu = false;
         this.kD();
      }
   }

   private boolean kM() {
      boolean var1 = this.e(InventoryMoveModule.class).isEnabled();
      boolean var2 = !(aHu.bkp instanceof net.minecraft.client.gui.inventory.q);
      boolean var3 = this.e(ScaffoldModule.class).isEnabled();
      return var1 && var2 && !var3;
   }

   private void J(int var1) {
      if ((!this.agt || this.agv <= 0L) && !bt.a(var1, !this.aib.xq())) {
         if (this.kM()) {
            this.kK();
         }

         aHu.bjS.a(aHu.bki.cLp.cWb, this.I(var1), 1, 4, aHu.bki);
         this.kD();
         this.agv = Math.round(ahr.l((double)this.ahZ.xq().intValue(), (double)this.ahZ.xC().intValue()));
         this.aiz.aX();
         this.agt = true;
      }
   }

   private void g(int var1, int var2) {
      if ((!this.agt || this.agv <= 0L) && !bt.a(var1, !this.aib.xq())) {
         if (this.kM()) {
            this.kK();
         }

         aHu.bjS.a(aHu.bki.cLp.cWb, this.I(var1), 0, 0, aHu.bki);
         System.out.println(var2);

         for (int var3 = 0; var3 < var2; var3++) {
            aHu.bjS.a(aHu.bki.cLp.cWb, this.I(var1), 1, 0, aHu.bki);
         }

         this.kD();
         this.agv = Math.round(ahr.l((double)this.ahZ.xq().intValue(), (double)this.ahZ.xC().intValue()));
         this.aiz.aX();
         this.agt = true;
      }
   }

   private void h(int var1, int var2) {
      if ((!this.agt || this.agv <= 0L) && !bt.a(var1, !this.aic.xq())) {
         if (this.kM()) {
            this.kK();
         }

         if (var2 < 0 || var2 > 8) {
            return;
         }

         aHu.bjS.a(aHu.bki.cLp.cWb, this.I(var1), var2, 2, aHu.bki);
         this.kD();
         this.agv = Math.round(ahr.l((double)this.ahZ.xq().intValue(), (double)this.ahZ.xC().intValue()));
         this.aiz.aX();
         this.agt = true;
      }
   }

   private void H(int var1) {
      if ((!this.agt || this.agv <= 0L) && !bt.a(var1, !this.aic.xq())) {
         if (this.kM()) {
            this.kK();
         }

         aHu.bjS.a(aHu.bki.cLp.cWb, this.I(var1), 0, 1, aHu.bki);
         this.kD();
         this.agv = Math.round(ahr.l((double)this.ahZ.xq().intValue(), (double)this.ahZ.xC().intValue()));
         this.aiz.aX();
         this.agt = true;
      }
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

   public boolean kp() {
      return this.aiz.T(this.agv)
         && this.agr >= 10
         && this.BX >= 10
         && this.ags >= 10
         && (this.kM() || aHu.bkp instanceof net.minecraft.client.gui.inventory.q);
   }

   private boolean a(NumberValue var1, int var2, int var3) {
      int var4 = var1.xq().intValue();
      return var4 != 0 && (var2 != -1 && this.ail.xq().intValue() == var4 || var3 != -1 && this.aim.xq().intValue() == var4);
   }

   private float o(ItemStack var1) {
      net.minecraft.item.cp var2 = (net.minecraft.item.cp)var1.bP();
      int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, var1);
      int var4 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctI.ctU, var1);
      return (float)((double)var2.aeu() + (double)var3 * 1.25 + (double)var4 * 2.5);
   }

   private float p(ItemStack var1) {
      ai var10000 = (ai)var1.bP();
      int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, var1);
      return (float)var3;
   }

   private float q(ItemStack var1) {
      Item var2 = var1.bP();
      int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctK.ctU, var1);

      short var5 = switch (var3) {
         case 1 -> 30;
         case 2 -> 69;
         case 3 -> 120;
         case 4 -> 186;
         case 5 -> 271;
         default -> 0;
      };
      if (var2 instanceof net.minecraft.item.bw var7) {
         return var7.aeK().aet() + (float)var5;
      } else if (var2 instanceof net.minecraft.item.cn var6) {
         return var6.aeK().aet() + (float)var5;
      } else {
         return var2 instanceof ac var4 ? var4.aeK().aet() + (float)var5 : 0.0F;
      }
   }

   private int n(ItemStack var1) {
      y var2 = (y)var1.bP();
      int var3 = var2.cYY;

      byte var4 = switch (uh.aiE[var2.aez().ordinal()]) {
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

   private int r(ItemStack var1) {
      y var2 = (y)var1.bP();
      return var2.cYY + net.minecraft.enchantment.l.a(new ItemStack[]{var1}, ad.dyB);
   }

   private boolean f(int var1, int var2) {
      return var2 >= 0 && var2 <= 8 && var1 >= 0 && var1 <= 8 && var1 == var2;
   }

   private int I(int var1) {
      if (var1 >= 0 && var1 <= 8) {
         return var1 + 36;
      } else if (var1 >= 9 && var1 <= 35) {
         return var1;
      } else if (var1 == 36) {
         return 8;
      } else if (var1 == 37) {
         return 7;
      } else if (var1 == 38) {
         return 6;
      } else {
         return var1 == 39 ? 5 : var1;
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
