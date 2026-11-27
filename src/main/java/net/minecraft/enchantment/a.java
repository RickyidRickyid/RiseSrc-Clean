package net.minecraft.enchantment;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ad;
import net.minecraft.util.cr;

public abstract class a {
   private static final a[] cts = new a[256];
   public static final a[] ctt;
   private static final Map<ResourceLocation, a> ctu = Maps.newHashMap();
   public static final a ctv = new u(0, new ResourceLocation("protection"), 10, 0);
   public static final a ctw = new u(1, new ResourceLocation("fire_protection"), 5, 1);
   public static final a ctx = new u(2, new ResourceLocation("feather_falling"), 5, 2);
   public static final a cty = new u(3, new ResourceLocation("blast_protection"), 2, 3);
   public static final a ctz = new u(4, new ResourceLocation("projectile_protection"), 5, 4);
   public static final a ctA = new t(5, new ResourceLocation("respiration"), 2);
   public static final a ctB = new y(6, new ResourceLocation("aqua_affinity"), 2);
   public static final a ctC = new v(7, new ResourceLocation("thorns"), 1);
   public static final a ctD = new x(8, new ResourceLocation("depth_strider"), 2);
   public static final a ctE = new f(16, new ResourceLocation("sharpness"), 10, 0);
   public static final a ctF = new f(17, new ResourceLocation("smite"), 5, 1);
   public static final a ctG = new f(18, new ResourceLocation("bane_of_arthropods"), 5, 2);
   public static final a ctH = new r(19, new ResourceLocation("knockback"), 5);
   public static final a ctI = new j(20, new ResourceLocation("fire_aspect"), 2);
   public static final a ctJ = new s(21, new ResourceLocation("looting"), 2, z.cuA);
   public static final a ctK = new h(32, new ResourceLocation("efficiency"), 10);
   public static final a ctL = new w(33, new ResourceLocation("silk_touch"), 1);
   public static final a ctM = new i(34, new ResourceLocation("unbreaking"), 5);
   public static final a ctN = new s(35, new ResourceLocation("fortune"), 2, z.cuB);
   public static final a ctO = new b(48, new ResourceLocation("power"), 10);
   public static final a ctP = new e(49, new ResourceLocation("punch"), 2);
   public static final a ctQ = new c(50, new ResourceLocation("flame"), 2);
   public static final a ctR = new d(51, new ResourceLocation("infinity"), 1);
   public static final a ctS = new s(61, new ResourceLocation("luck_of_the_sea"), 2, z.cuC);
   public static final a ctT = new k(62, new ResourceLocation("lure"), 2, z.cuC);
   public final int ctU;
   private final int ctV;
   public z ctW;
   protected String gK;

   public static a eh(int var0) {
      return var0 >= 0 && var0 < cts.length ? cts[var0] : null;
   }

   protected a(int var1, ResourceLocation var2, int var3, z var4) {
      this.ctU = var1;
      this.ctV = var3;
      this.ctW = var4;
      if (cts[var1] != null) {
         throw new IllegalArgumentException("Duplicate enchantment id!");
      } else {
         cts[var1] = this;
         ctu.put(var2, this);
      }
   }

   public static a ed(String var0) {
      return ctu.get(new ResourceLocation(var0));
   }

   public static Set<ResourceLocation> TO() {
      return ctu.keySet();
   }

   public int CX() {
      return this.ctV;
   }

   public int TP() {
      return 1;
   }

   public int TQ() {
      return 1;
   }

   public int ei(int var1) {
      return 1 + var1 * 10;
   }

   public int ej(int var1) {
      return this.ei(var1) + 5;
   }

   public int a(int var1, ad var2) {
      return 0;
   }

   public float a(int var1, net.minecraft.entity.z var2) {
      return 0.0F;
   }

   public boolean a(a var1) {
      return this != var1;
   }

   public a ee(String var1) {
      this.gK = var1;
      return this;
   }

   public String getName() {
      return "enchantment." + this.gK;
   }

   public String ek(int var1) {
      String var2 = cr.go(this.getName());
      return var2 + " " + cr.go("enchantment.level." + var1);
   }

   public boolean T(ItemStack var1) {
      return this.ctW.i(var1.bP());
   }

   public void a(EntityLivingBase var1, Entity var2, int var3) {
   }

   public void b(EntityLivingBase var1, Entity var2, int var3) {
   }

   static {
      ArrayList var0 = Lists.newArrayList();

      for (a var4 : cts) {
         if (var4 != null) {
            var0.add(var4);
         }
      }

      ctt = var0.toArray(new a[var0.size()]);
   }
}
