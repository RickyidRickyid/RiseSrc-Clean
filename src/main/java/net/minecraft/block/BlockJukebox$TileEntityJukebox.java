package net.minecraft.block;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.n;
import net.minecraft.tileentity.d;

public class BlockJukebox$TileEntityJukebox extends d {
   private ItemStack aZS;

   @Override
   public void a(n var1) {
      super.a(var1);
      if (var1.C("RecordItem", 10)) {
         this.E(ItemStack.s(var1.eQ("RecordItem")));
      } else if (var1.eJ("Record") > 0) {
         this.E(new ItemStack(Item.fT(var1.eJ("Record")), 1, 0));
      }
   }

   @Override
   public void b(n var1) {
      super.b(var1);
      if (this.zi() != null) {
         var1.b("RecordItem", this.zi().t(new n()));
      }
   }

   public ItemStack zi() {
      return this.aZS;
   }

   public void E(ItemStack var1) {
      this.aZS = var1;
      this.Mi();
   }
}
