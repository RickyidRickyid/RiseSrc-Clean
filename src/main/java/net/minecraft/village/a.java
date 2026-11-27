package net.minecraft.village;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.n;

public class a {
   private ItemStack dEo;
   private ItemStack dEp;
   private ItemStack dEq;
   private int dEr;
   private int dEs;
   private boolean dEt;

   public a(n var1) {
      this.G(var1);
   }

   public a(ItemStack var1, ItemStack var2, ItemStack var3) {
      this(var1, var2, var3, 0, 7);
   }

   public a(ItemStack var1, ItemStack var2, ItemStack var3, int var4, int var5) {
      this.dEo = var1;
      this.dEp = var2;
      this.dEq = var3;
      this.dEr = var4;
      this.dEs = var5;
      this.dEt = true;
   }

   public a(ItemStack var1, ItemStack var2) {
      this(var1, null, var2);
   }

   public a(ItemStack var1, Item var2) {
      this(var1, new ItemStack(var2));
   }

   public ItemStack auK() {
      return this.dEo;
   }

   public ItemStack auL() {
      return this.dEp;
   }

   public boolean auM() {
      return this.dEp != null;
   }

   public ItemStack auN() {
      return this.dEq;
   }

   public int auO() {
      return this.dEr;
   }

   public int auP() {
      return this.dEs;
   }

   public void auQ() {
      this.dEr++;
   }

   public void hW(int var1) {
      this.dEs += var1;
   }

   public boolean auR() {
      return this.dEr >= this.dEs;
   }

   public void auS() {
      this.dEr = this.dEs;
   }

   public boolean auT() {
      return this.dEt;
   }

   public void G(n var1) {
      n var2 = var1.eQ("buy");
      this.dEo = ItemStack.s(var2);
      n var3 = var1.eQ("sell");
      this.dEq = ItemStack.s(var3);
      if (var1.C("buyB", 10)) {
         this.dEp = ItemStack.s(var1.eQ("buyB"));
      }

      if (var1.C("uses", 99)) {
         this.dEr = var1.eJ("uses");
      }

      if (var1.C("maxUses", 99)) {
         this.dEs = var1.eJ("maxUses");
      } else {
         this.dEs = 7;
      }

      if (var1.C("rewardExp", 1)) {
         this.dEt = var1.eR("rewardExp");
      } else {
         this.dEt = true;
      }
   }

   public n auU() {
      n var1 = new n();
      var1.b("buy", this.dEo.t(new n()));
      var1.b("sell", this.dEq.t(new n()));
      if (this.dEp != null) {
         var1.b("buyB", this.dEp.t(new n()));
      }

      var1.B("uses", this.dEr);
      var1.B("maxUses", this.dEs);
      var1.o("rewardExp", this.dEt);
      return var1;
   }
}
