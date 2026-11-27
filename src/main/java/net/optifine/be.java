package net.optifine;

import java.util.UUID;
import net.minecraft.entity.Entity;

public class be implements at {
   private Entity jN;

   @Override
   public int getId() {
      UUID var1 = this.jN.UX();
      long var2 = var1.getLeastSignificantBits();
      return (int)(var2 & 2147483647L);
   }

   @Override
   public net.minecraft.util.b aCf() {
      return this.jN.Ub().cuN;
   }

   @Override
   public net.minecraft.world.biome.j aCg() {
      return this.jN.Ub().cuM;
   }

   @Override
   public String getName() {
      return this.jN.yI() ? this.jN.UZ() : null;
   }

   @Override
   public int aCh() {
      return !(this.jN instanceof net.minecraft.entity.p var1) ? 0 : (int)var1.getHealth();
   }

   @Override
   public int aCi() {
      return !(this.jN instanceof net.minecraft.entity.p var1) ? 0 : (int)var1.getMaxHealth();
   }

   public Entity dl() {
      return this.jN;
   }

   public void aI(Entity var1) {
      this.jN = var1;
   }
}
