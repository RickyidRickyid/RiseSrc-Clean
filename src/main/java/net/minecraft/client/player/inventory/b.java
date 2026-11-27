package net.minecraft.client.player.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.g;
import net.minecraft.util.ba;
import net.minecraft.world.m;

public class b implements m {
   private final String bKH;
   private final ba bKI;

   public b(String var1, ba var2) {
      this.bKH = var1;
      this.bKI = var2;
   }

   @Override
   public net.minecraft.inventory.b a(g var1, EntityPlayer var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String yH() {
      return this.bKI.asc();
   }

   @Override
   public boolean yI() {
      return true;
   }

   @Override
   public String yK() {
      return this.bKH;
   }

   @Override
   public ba yJ() {
      return this.bKI;
   }
}
