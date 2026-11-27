package net.minecraft.entity;

import net.minecraft.block.material.Material;
import net.minecraft.entity.monster.aw;
import net.minecraft.entity.passive.ak;

public enum aa {
   czq(aw.class, 70, Material.bhM, false, false),
   czr(net.minecraft.entity.passive.b.class, 10, Material.bhM, true, true),
   czs(net.minecraft.entity.passive.a.class, 15, Material.bhM, true, false),
   czt(net.minecraft.entity.passive.ah.class, 5, Material.bhT, true, false);

   private final Class<? extends ak> czu;
   private final int czv;
   private final Material czw;
   private final boolean czx;
   private final boolean czy;

   private aa(Class<? extends ak> var3, int var4, Material var5, boolean var6, boolean var7) {
      this.czu = var3;
      this.czv = var4;
      this.czw = var5;
      this.czx = var6;
      this.czy = var7;
   }

   public Class<? extends ak> Xg() {
      return this.czu;
   }

   public int Xh() {
      return this.czv;
   }

   public boolean Xi() {
      return this.czx;
   }

   public boolean Xj() {
      return this.czy;
   }
}
