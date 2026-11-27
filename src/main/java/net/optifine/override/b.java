package net.optifine.override;

import net.minecraft.client.entity.c;
import net.minecraft.client.multiplayer.d;
import net.minecraft.client.multiplayer.j;
import net.minecraft.client.network.h;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class b extends d {
   private boolean epg = false;
   private net.minecraft.util.b eph = null;
   private Entity epi = null;

   public b(net.minecraft.client.d var1, h var2) {
      super(var1, var2);
   }

   @Override
   public boolean e(net.minecraft.util.b var1, ao var2) {
      this.epg = true;
      this.eph = var1;
      boolean var3 = super.e(var1, var2);
      this.epg = false;
      return var3;
   }

   @Override
   public boolean f(net.minecraft.util.b var1, ao var2) {
      this.epg = true;
      this.eph = var1;
      boolean var3 = super.f(var1, var2);
      this.epg = false;
      return var3;
   }

   @Override
   public boolean a(EntityPlayer var1, World var2, ItemStack var3) {
      this.epg = true;
      boolean var4 = super.a(var1, var2, var3);
      this.epg = false;
      return var4;
   }

   @Override
   public boolean a(c var1, j var2, ItemStack var3, net.minecraft.util.b var4, ao var5, Vec3 var6) {
      this.epg = true;
      this.eph = var4;
      boolean var7 = super.a(var1, var2, var3, var4, var5, var6);
      this.epg = false;
      return var7;
   }

   @Override
   public boolean b(EntityPlayer var1, Entity var2) {
      this.epi = var2;
      return super.b(var1, var2);
   }

   @Override
   public boolean a(EntityPlayer var1, Entity var2, ce var3) {
      this.epi = var2;
      return super.a(var1, var2, var3);
   }

   public boolean aEb() {
      return this.epg;
   }

   public net.minecraft.util.b aEc() {
      return this.eph;
   }

   public Entity aEd() {
      return this.epi;
   }
}
