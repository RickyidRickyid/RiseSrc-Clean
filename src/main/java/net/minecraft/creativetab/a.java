package net.minecraft.creativetab;

import java.util.List;
import net.minecraft.enchantment.z;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class a {
   public static final a[] csU = new a[13];
   public static final a csV = new b(0, "buildingBlocks");
   public static final a csW = new f(1, "decorations");
   public static final a csX = new g(2, "redstone");
   public static final a csY = new h(3, "transportation");
   public static final a csZ = new i(4, "misc").a(new z[]{z.cuu});
   public static final a cta = new j(5, "search").ec("item_search.png");
   public static final a ctb = new k(6, "food");
   public static final a ctc = new l(7, "tools").a(new z[]{z.cuB, z.cuC, z.cuD});
   public static final a ctd = new m(8, "combat").a(new z[]{z.cuv, z.cuw, z.cuz, z.cux, z.cuy, z.cuE, z.cuA});
   public static final a cte = new c(9, "brewing");
   public static final a ctf = new d(10, "materials");
   public static final a ctg = new e(11, "inventory").ec("inventory.png").TI().TG();
   private final int cth;
   private final String cti;
   private String ctj = "items.png";
   private boolean ctk = true;
   private boolean ctl = true;
   private z[] ctm;
   private ItemStack ctn;

   public a(int var1, String var2) {
      this.cth = var1;
      this.cti = var2;
      csU[var1] = this;
   }

   public int TA() {
      return this.cth;
   }

   public String TB() {
      return this.cti;
   }

   public String cD() {
      return "itemGroup." + this.TB();
   }

   public ItemStack TC() {
      if (this.ctn == null) {
         this.ctn = new ItemStack(this.cE(), 1, this.TD());
      }

      return this.ctn;
   }

   public abstract Item cE();

   public int TD() {
      return 0;
   }

   public String TE() {
      return this.ctj;
   }

   public a ec(String var1) {
      this.ctj = var1;
      return this;
   }

   public boolean TF() {
      return this.ctl;
   }

   public a TG() {
      this.ctl = false;
      return this;
   }

   public boolean TH() {
      return this.ctk;
   }

   public a TI() {
      this.ctk = false;
      return this;
   }

   public int TJ() {
      return this.cth % 6;
   }

   public boolean TK() {
      return this.cth < 6;
   }

   public z[] TL() {
      return this.ctm;
   }

   public a a(z... var1) {
      this.ctm = var1;
      return this;
   }

   public boolean a(z var1) {
      if (this.ctm == null) {
         return false;
      } else {
         for (z var5 : this.ctm) {
            if (var5 == var1) {
               return true;
            }
         }

         return false;
      }
   }

   public void c(List<ItemStack> var1) {
      for (Item var3 : Item.cYy) {
         if (var3 != null && var3.aep() == this) {
            var3.b(var3, this, var1);
         }
      }

      if (this.TL() != null) {
         this.a(var1, this.TL());
      }
   }

   public void a(List<ItemStack> var1, z... var2) {
      for (net.minecraft.enchantment.a var6 : net.minecraft.enchantment.a.ctt) {
         if (var6 != null && var6.ctW != null) {
            boolean var7 = false;

            for (z var11 : var2) {
               if (var6.ctW == var11) {
                  var7 = true;
                  break;
               }
            }

            if (var7) {
               var1.add(Items.cVx.a(new net.minecraft.enchantment.g(var6, var6.TQ())));
            }
         }
      }
   }
}
