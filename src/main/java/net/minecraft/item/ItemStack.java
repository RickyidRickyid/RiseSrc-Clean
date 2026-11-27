package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.d;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class ItemStack {
   public static final DecimalFormat dao = new DecimalFormat("#.###");
   public int dap;
   public int daq;
   public int dar = 9999999;
   public int das;
   private Item dat;
   private net.minecraft.nbt.n dau;
   private int dav;
   private net.minecraft.entity.item.j daw;
   private Block dax = null;
   private boolean day = false;
   private Block daz = null;
   private boolean daA = false;

   public ItemStack(Block var1) {
      this(var1, 1);
   }

   public ItemStack(Block var1, int var2) {
      this(var1, var2, 0);
   }

   public ItemStack(Block var1, int var2, int var3) {
      this(Item.I(var1), var2, var3);
   }

   public ItemStack(Item var1) {
      this(var1, 1);
   }

   public ItemStack(Item var1, int var2) {
      this(var1, var2, 0);
   }

   public ItemStack(Item var1, int var2, int var3) {
      this.dat = var1;
      this.dap = var2;
      this.dav = var3;
      if (this.dav < 0) {
         this.dav = 0;
      }
   }

   public static ItemStack s(net.minecraft.nbt.n var0) {
      ItemStack var1 = new ItemStack();
      var1.a(var0);
      return var1.bP() != null ? var1 : null;
   }

   public int ko() {
      return this.dap;
   }

   public ItemStack() {
   }

   public ItemStack ge(int var1) {
      ItemStack var2 = new ItemStack(this.dat, var1, this.dav);
      if (this.dau != null) {
         var2.dau = (net.minecraft.nbt.n)this.dau.afs();
      }

      this.dap -= var1;
      return var2;
   }

   public Item bP() {
      return this.dat;
   }

   public boolean a(EntityPlayer var1, World var2, net.minecraft.util.b var3, net.minecraft.util.ao var4, float var5, float var6, float var7) {
      boolean var8 = this.bP().a(this, var1, var2, var3, var4, var5, var6, var7);
      if (var8) {
         var1.a(net.minecraft.stats.n.dtU[Item.p(this.dat)]);
      }

      return var8;
   }

   public float G(Block var1) {
      return this.bP().a(this, var1);
   }

   public ItemStack a(World var1, EntityPlayer var2) {
      return this.bP().a(this, var1, var2);
   }

   public ItemStack b(World var1, EntityPlayer var2) {
      return this.bP().b(this, var1, var2);
   }

   public net.minecraft.nbt.n t(net.minecraft.nbt.n var1) {
      ResourceLocation var2 = Item.cYy.y(this.dat);
      var1.R("id", var2 == null ? "minecraft:air" : var2.toString());
      var1.a("Count", (byte)this.dap);
      var1.a("Damage", (short)this.dav);
      if (this.dau != null) {
         var1.b("tag", this.dau);
      }

      return var1;
   }

   public void a(net.minecraft.nbt.n var1) {
      if (var1.C("id", 8)) {
         this.dat = Item.ew(var1.eN("id"));
      } else {
         this.dat = Item.fT(var1.eI("id"));
      }

      this.dap = var1.eH("Count");
      this.dav = var1.eI("Damage");
      if (this.dav < 0) {
         this.dav = 0;
      }

      if (var1.C("tag", 10)) {
         this.dau = var1.eQ("tag");
         if (this.dat != null) {
            this.dat.q(this.dau);
         }
      }
   }

   public int aeN() {
      return this.bP().aed();
   }

   public boolean aeO() {
      return this.aeN() > 1 && (!this.aeP() || !this.aeQ());
   }

   public boolean aeP() {
      return this.dat != null && this.dat.aef() > 0 && (!this.aeV() || !this.aeW().eR("Unbreakable"));
   }

   public boolean aee() {
      return this.dat.aee();
   }

   public boolean aeQ() {
      return this.aeP() && this.dav > 0;
   }

   public int aeR() {
      return this.dav;
   }

   public int yP() {
      return this.dav;
   }

   public void gf(int var1) {
      this.dav = var1;
      if (this.dav < 0) {
         this.dav = 0;
      }
   }

   public int aef() {
      return this.dat.aef();
   }

   public boolean d(int var1, Random var2) {
      if (!this.aeP()) {
         return false;
      } else {
         if (var1 > 0) {
            int var3 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctM.ctU, this);
            int var4 = 0;

            for (int var5 = 0; var3 > 0 && var5 < var1; var5++) {
               if (net.minecraft.enchantment.i.a(this, var3, var2)) {
                  var4++;
               }
            }

            var1 -= var4;
            if (var1 <= 0) {
               return false;
            }
         }

         this.dav += var1;
         return this.dav > this.aef();
      }
   }

   public void b(int var1, EntityLivingBase var2) {
      if ((!(var2 instanceof EntityPlayer) || !((EntityPlayer)var2).cLJ.cNc) && this.aeP() && this.d(var1, var2.Wn())) {
         var2.X(this);
         this.dap--;
         if (var2 instanceof EntityPlayer var3) {
            var3.a(net.minecraft.stats.n.dtV[Item.p(this.dat)]);
            if (this.dap == 0 && this.bP() instanceof ai) {
               var3.acB();
            }
         }

         if (this.dap < 0) {
            this.dap = 0;
         }

         this.dav = 0;
      }
   }

   public void a(EntityLivingBase var1, EntityPlayer var2) {
      boolean var3 = this.dat.a(this, var1, var2);
      if (var3) {
         var2.a(net.minecraft.stats.n.dtU[Item.p(this.dat)]);
      }
   }

   public void a(World var1, Block var2, net.minecraft.util.b var3, EntityPlayer var4) {
      boolean var5 = this.dat.a(this, var1, var2, var3, var4);
      if (var5) {
         var4.a(net.minecraft.stats.n.dtU[Item.p(this.dat)]);
      }
   }

   public boolean F(Block var1) {
      return this.dat.F(var1);
   }

   public boolean a(EntityPlayer var1, EntityLivingBase var2) {
      return this.dat.a(this, var1, var2);
   }

   public ItemStack aeS() {
      ItemStack var1 = new ItemStack(this.dat, this.dap, this.dav);
      if (this.dau != null) {
         var1.dau = (net.minecraft.nbt.n)this.dau.afs();
      }

      return var1;
   }

   public static boolean c(ItemStack var0, ItemStack var1) {
      return var0 == null && var1 == null
         || var0 != null && var1 != null && (var0.dau != null || var1.dau == null) && (var0.dau == null || var0.dau.equals(var1.dau));
   }

   public static boolean d(ItemStack var0, ItemStack var1) {
      return var0 == null && var1 == null || var0 != null && var1 != null && var0.aI(var1);
   }

   private boolean aI(ItemStack var1) {
      return this.dap == var1.dap
         && this.dat == var1.dat
         && this.dav == var1.dav
         && (this.dau != null || var1.dau == null)
         && (this.dau == null || this.dau.equals(var1.dau));
   }

   public static boolean e(ItemStack var0, ItemStack var1) {
      return var0 == null && var1 == null || var0 != null && var1 != null && var0.aJ(var1);
   }

   public boolean aJ(ItemStack var1) {
      return var1 != null && this.dat == var1.dat && this.dav == var1.dav;
   }

   public String yo() {
      return this.dat.ao(this);
   }

   public static ItemStack aK(ItemStack var0) {
      return var0 == null ? null : var0.aeS();
   }

   @Override
   public String toString() {
      return this.dap + "x" + this.dat.yo() + "@" + this.dav;
   }

   public void a(World var1, Entity var2, int var3, boolean var4) {
      if (this.das > 0) {
         this.das--;
      }

      this.dar++;
      if (this.dar >= 20) {
         this.daq = this.dap;
      }

      if (this.dat != null) {
         this.dat.a(this, var1, var2, var3, var4);
      }
   }

   public void a(World var1, EntityPlayer var2, int var3) {
      var2.a(net.minecraft.stats.n.dtT[Item.p(this.dat)], var3);
      this.dat.c(this, var1, var2);
   }

   public boolean aL(ItemStack var1) {
      return this.aI(var1);
   }

   public int aeT() {
      return this.bP().aq(this);
   }

   public a aeU() {
      return this.bP().ap(this);
   }

   public void b(World var1, EntityPlayer var2, int var3) {
      this.bP().a(this, var1, var2, var3);
   }

   public boolean aeV() {
      return this.dau != null;
   }

   public net.minecraft.nbt.n aeW() {
      return this.dau;
   }

   public net.minecraft.nbt.n j(String var1, boolean var2) {
      if (this.dau != null && this.dau.C(var1, 10)) {
         return this.dau.eQ(var1);
      } else if (var2) {
         net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
         this.a(var1, var3);
         return var3;
      } else {
         return null;
      }
   }

   public net.minecraft.nbt.v aeX() {
      return this.dau == null ? null : this.dau.D("ench", 10);
   }

   public void u(net.minecraft.nbt.n var1) {
      this.dau = var1;
   }

   public String getDisplayName() {
      String var1 = this.bP() != null ? this.bP().at(this) : "";
      if (this.dau != null && this.dau.C("display", 10)) {
         net.minecraft.nbt.n var2 = this.dau.eQ("display");
         if (var2.C("Name", 8)) {
            var1 = var2.eN("Name");
         }
      }

      return var1;
   }

   public ItemStack eB(String var1) {
      if (this.dau == null) {
         this.dau = new net.minecraft.nbt.n();
      }

      if (!this.dau.C("display", 10)) {
         this.dau.b("display", new net.minecraft.nbt.n());
      }

      this.dau.eQ("display").R("Name", var1);
      return this;
   }

   public void aeY() {
      if (this.dau != null && this.dau.C("display", 10)) {
         net.minecraft.nbt.n var1 = this.dau.eQ("display");
         var1.eS("Name");
         if (var1.aft()) {
            this.dau.eS("display");
            if (this.dau.aft()) {
               this.u(null);
            }
         }
      }
   }

   public boolean aeZ() {
      return this.dau != null && this.dau.C("display", 10) && this.dau.eQ("display").C("Name", 8);
   }

   public List<String> d(EntityPlayer var1, boolean var2) {
      ArrayList var3 = Lists.newArrayList();
      Object var4 = this.getDisplayName();
      if (this.aeZ()) {
         var4 = net.minecraft.util.an.dzw + var4;
      }

      var4 = var4 + net.minecraft.util.an.dzx;
      if (var2) {
         String var5 = "";
         if (var4.length() > 0) {
            var4 = var4 + " (";
            var5 = ")";
         }

         int var6 = Item.p(this.dat);
         if (this.aee()) {
            var4 = var4 + String.format("#%04d/%d%s", var6, this.dav, var5);
         } else {
            var4 = var4 + String.format("#%04d%s", var6, var5);
         }
      } else if (!this.aeZ() && this.dat == Items.cUx) {
         var4 = var4 + " #" + this.dav;
      }

      var3.add(var4);
      int var15 = 0;
      if (this.aeV() && this.dau.C("HideFlags", 99)) {
         var15 = this.dau.eJ("HideFlags");
      }

      if ((var15 & 32) == 0) {
         this.dat.a(this, var1, var3, var2);
      }

      if (this.aeV()) {
         if ((var15 & 1) == 0) {
            net.minecraft.nbt.v var16 = this.aeX();
            if (var16 != null) {
               for (int var7 = 0; var7 < var16.afE(); var7++) {
                  short var8 = var16.gi(var7).eI("id");
                  short var9 = var16.gi(var7).eI("lvl");
                  if (net.minecraft.enchantment.a.eh(var8) != null) {
                     var3.add(net.minecraft.enchantment.a.eh(var8).ek(var9));
                  }
               }
            }
         }

         if (this.dau.C("display", 10)) {
            net.minecraft.nbt.n var17 = this.dau.eQ("display");
            if (var17.C("color", 3)) {
               if (var2) {
                  var3.add("Color: #" + Integer.toHexString(var17.eJ("color")).toUpperCase());
               } else {
                  var3.add(net.minecraft.util.an.dzw + net.minecraft.util.cr.go("item.dyed"));
               }
            }

            if (var17.eF("Lore") == 9) {
               net.minecraft.nbt.v var19 = var17.D("Lore", 8);
               if (var19.afE() > 0) {
                  for (int var23 = 0; var23 < var19.afE(); var23++) {
                     var3.add("" + net.minecraft.util.an.dzg + net.minecraft.util.an.dzw + var19.gm(var23));
                  }
               }
            }
         }
      }

      Multimap var18 = this.afi();
      if (!var18.isEmpty() && (var15 & 2) == 0) {
         var3.add("");

         for (Entry var24 : var18.entries()) {
            net.minecraft.entity.ai.attributes.a var27 = (net.minecraft.entity.ai.attributes.a)var24.getValue();
            double var10 = var27.Yc();
            if (var27.Ya() == Item.cYA) {
               var10 += (double)net.minecraft.enchantment.l.b(this, net.minecraft.entity.z.czm);
            }

            double var12;
            if (var27.Yb() != 1 && var27.Yb() != 2) {
               var12 = var10;
            } else {
               var12 = var10 * 100.0;
            }

            if (var10 > 0.0) {
               var3.add(
                  net.minecraft.util.an.dzk
                     + net.minecraft.util.cr.d(
                        "attribute.modifier.plus." + var27.Yb(), dao.format(var12), net.minecraft.util.cr.go("attribute.name." + (String)var24.getKey())
                     )
               );
            } else if (var10 < 0.0) {
               var12 *= -1.0;
               var3.add(
                  net.minecraft.util.an.dzn
                     + net.minecraft.util.cr.d(
                        "attribute.modifier.take." + var27.Yb(), dao.format(var12), net.minecraft.util.cr.go("attribute.name." + (String)var24.getKey())
                     )
               );
            }
         }
      }

      if (this.aeV() && this.aeW().eR("Unbreakable") && (var15 & 4) == 0) {
         var3.add(net.minecraft.util.an.dzk + net.minecraft.util.cr.go("item.unbreakable"));
      }

      if (this.aeV() && this.dau.C("CanDestroy", 9) && (var15 & 8) == 0) {
         net.minecraft.nbt.v var21 = this.dau.D("CanDestroy", 8);
         if (var21.afE() > 0) {
            var3.add("");
            var3.add(net.minecraft.util.an.dzi + net.minecraft.util.cr.go("item.canBreak"));

            for (int var25 = 0; var25 < var21.afE(); var25++) {
               Block var28 = Block.ct(var21.gm(var25));
               if (var28 != null) {
                  var3.add(net.minecraft.util.an.dzj + var28.yn());
               } else {
                  var3.add(net.minecraft.util.an.dzj + "missingno");
               }
            }
         }
      }

      if (this.aeV() && this.dau.C("CanPlaceOn", 9) && (var15 & 16) == 0) {
         net.minecraft.nbt.v var22 = this.dau.D("CanPlaceOn", 8);
         if (var22.afE() > 0) {
            var3.add("");
            var3.add(net.minecraft.util.an.dzi + net.minecraft.util.cr.go("item.canPlace"));

            for (int var26 = 0; var26 < var22.afE(); var26++) {
               Block var29 = Block.ct(var22.gm(var26));
               if (var29 != null) {
                  var3.add(net.minecraft.util.an.dzj + var29.yn());
               } else {
                  var3.add(net.minecraft.util.an.dzj + "missingno");
               }
            }
         }
      }

      if (var2) {
         if (this.aeQ()) {
            var3.add("Durability: " + (this.aef() - this.aeR()) + " / " + this.aef());
         }

         var3.add(net.minecraft.util.an.dzj + Item.cYy.y(this.dat).toString());
         if (this.aeV()) {
            var3.add(net.minecraft.util.an.dzj + "NBT: " + this.aeW().afC().size() + " tag(s)");
         }
      }

      return var3;
   }

   public boolean afa() {
      return this.bP() != null && this.bP().au(this);
   }

   public c afb() {
      return this.bP().av(this);
   }

   public boolean afc() {
      return this.bP().aw(this) && !this.afd();
   }

   public void b(net.minecraft.enchantment.a var1, int var2) {
      if (this.dau == null) {
         this.u(new net.minecraft.nbt.n());
      }

      if (!this.dau.C("ench", 9)) {
         this.dau.b("ench", new net.minecraft.nbt.v());
      }

      net.minecraft.nbt.v var3 = this.dau.D("ench", 10);
      net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
      var4.a("id", (short)var1.ctU);
      var4.a("lvl", (short)((byte)var2));
      var3.a(var4);
   }

   public boolean afd() {
      return this.dau != null && this.dau.C("ench", 9);
   }

   public void a(String var1, net.minecraft.nbt.g var2) {
      if (this.dau == null) {
         this.u(new net.minecraft.nbt.n());
      }

      this.dau.b(var1, var2);
   }

   public boolean afe() {
      return this.bP().aeq();
   }

   public boolean aff() {
      return this.daw != null;
   }

   public void d(net.minecraft.entity.item.j var1) {
      this.daw = var1;
   }

   public net.minecraft.entity.item.j afg() {
      return this.daw;
   }

   public int afh() {
      return this.aeV() && this.dau.C("RepairCost", 3) ? this.dau.eJ("RepairCost") : 0;
   }

   public void gg(int var1) {
      if (!this.aeV()) {
         this.dau = new net.minecraft.nbt.n();
      }

      this.dau.B("RepairCost", var1);
   }

   public Multimap<String, net.minecraft.entity.ai.attributes.a> afi() {
      Object var1;
      if (this.aeV() && this.dau.C("AttributeModifiers", 9)) {
         var1 = HashMultimap.create();
         net.minecraft.nbt.v var2 = this.dau.D("AttributeModifiers", 10);

         for (int var3 = 0; var3 < var2.afE(); var3++) {
            net.minecraft.nbt.n var4 = var2.gi(var3);
            net.minecraft.entity.ai.attributes.a var5 = net.minecraft.entity.aj.m(var4);
            if (var5 != null && var5.Ya().getLeastSignificantBits() != 0L && var5.Ya().getMostSignificantBits() != 0L) {
               var1.put(var4.eN("AttributeName"), var5);
            }
         }
      } else {
         var1 = this.bP().aer();
      }

      return (Multimap<String, net.minecraft.entity.ai.attributes.a>)var1;
   }

   public void r(Item var1) {
      this.dat = var1;
   }

   public net.minecraft.util.ba Ey() {
      net.minecraft.util.s var1 = new net.minecraft.util.s(this.getDisplayName());
      if (this.aeZ()) {
         var1.asb().g(true);
      }

      net.minecraft.util.ba var2 = new net.minecraft.util.s("[").n(var1).gc("]");
      if (this.dat != null) {
         net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
         this.t(var3);
         var2.asb().a(new net.minecraft.event.c(d.cOm, new net.minecraft.util.s(var3.toString())));
         var2.asb().b(this.afb().cYv);
      }

      return var2;
   }

   public boolean K(Block var1) {
      if (var1 == this.dax) {
         return this.day;
      } else {
         this.dax = var1;
         if (this.aeV() && this.dau.C("CanDestroy", 9)) {
            net.minecraft.nbt.v var2 = this.dau.D("CanDestroy", 8);

            for (int var3 = 0; var3 < var2.afE(); var3++) {
               Block var4 = Block.ct(var2.gm(var3));
               if (var4 == var1) {
                  this.day = true;
                  return true;
               }
            }
         }

         this.day = false;
         return false;
      }
   }

   public boolean w(Block var1) {
      if (var1 == this.daz) {
         return this.daA;
      } else {
         this.daz = var1;
         if (this.aeV() && this.dau.C("CanPlaceOn", 9)) {
            net.minecraft.nbt.v var2 = this.dau.D("CanPlaceOn", 8);

            for (int var3 = 0; var3 < var2.afE(); var3++) {
               Block var4 = Block.ct(var2.gm(var3));
               if (var4 == var1) {
                  this.daA = true;
                  return true;
               }
            }
         }

         this.daA = false;
         return false;
      }
   }
}
