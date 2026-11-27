package net.minecraft.tileentity;

import net.minecraft.item.Item;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bf;
import net.minecraft.util.ResourceLocation;

public class x extends d {
   private Item dwn;
   private int dwo;

   public x() {
   }

   public x(Item var1, int var2) {
      this.dwn = var1;
      this.dwo = var2;
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      ResourceLocation var2 = Item.cYy.y(this.dwn);
      var1.R("Item", var2 == null ? "" : var2.toString());
      var1.B("Data", this.dwo);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      if (var1.C("Item", 8)) {
         this.dwn = Item.ew(var1.eN("Item"));
      } else {
         this.dwn = Item.fT(var1.eJ("Item"));
      }

      this.dwo = var1.eJ("Data");
   }

   @Override
   public Packet aqC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.b(var1);
      var1.eS("Item");
      var1.B("Item", Item.p(this.dwn));
      return new bf(this.bcD, 5, var1);
   }

   public void f(Item var1, int var2) {
      this.dwn = var1;
      this.dwo = var2;
   }

   public Item arl() {
      return this.dwn;
   }

   public int arm() {
      return this.dwo;
   }
}
