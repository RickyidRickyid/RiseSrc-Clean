package net.minecraft.network.play.server;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;

public class ba implements Packet<net.minecraft.network.play.a> {
   private int cWb;
   private ItemStack[] dhy;

   public ba() {
   }

   public ba(int var1, List<ItemStack> var2) {
      this.cWb = var1;
      this.dhy = new ItemStack[var2.size()];

      for (int var3 = 0; var3 < this.dhy.length; var3++) {
         ItemStack var4 = (ItemStack)var2.get(var3);
         this.dhy[var3] = var4 == null ? null : var4.aeS();
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cWb = var1.readUnsignedByte();
      short var2 = var1.readShort();
      this.dhy = new ItemStack[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.dhy[var3] = var1.agm();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cWb);
      var1.writeShort(this.dhy.length);

      for (ItemStack var5 : this.dhy) {
         var1.aO(var5);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int air() {
      return this.cWb;
   }

   public ItemStack[] ais() {
      return this.dhy;
   }
}
