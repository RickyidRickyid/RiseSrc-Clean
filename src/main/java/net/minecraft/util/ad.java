package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.a;

public class ad {
   public static ad dyr = new ad("inFire").asV();
   public static ad dys = new ad("lightningBolt");
   public static ad dyt = new ad("onFire").asS().asV();
   public static ad dyu = new ad("lava").asV();
   public static ad dyv = new ad("inWall").asS();
   public static ad dyw = new ad("drown").asS();
   public static ad dyx = new ad("starve").asS().asU();
   public static ad dyy = new ad("cactus");
   public static ad dyz = new ad("fall").asS();
   public static ad dyA = new ad("outOfWorld").asS().asT();
   public static ad dyB = new ad("generic").asS();
   public static ad dyC = new ad("magic").asS().atb();
   public static ad dyD = new ad("wither").asS();
   public static ad dyE = new ad("anvil");
   public static ad dyF = new ad("fallingBlock");
   private boolean dyG;
   private boolean dyH;
   private boolean dyI;
   private float dyJ = 0.3F;
   private boolean dyK;
   private boolean dyL;
   private boolean dyM;
   private boolean dyN;
   private boolean dyO;
   public String dyP;

   public static ad ac(EntityLivingBase var0) {
      return new af("mob", var0);
   }

   public static ad L(EntityPlayer var0) {
      return new af("player", var0);
   }

   public static ad a(a var0, Entity var1) {
      return new ag("arrow", var0, var1).asK();
   }

   public static ad a(net.minecraft.entity.projectile.c var0, Entity var1) {
      return var1 == null ? new ag("onFire", var0, var0).asV().asK() : new ag("fireball", var0, var1).asV().asK();
   }

   public static ad c(Entity var0, Entity var1) {
      return new ag("thrown", var0, var1).asK();
   }

   public static ad d(Entity var0, Entity var1) {
      return new ag("indirectMagic", var0, var1).asS().atb();
   }

   public static ad ax(Entity var0) {
      return new af("thorns", var0).atf().atb();
   }

   public static ad b(net.minecraft.world.h var0) {
      return var0 != null && var0.avR() != null ? new af("explosion.player", var0.avR()).asY().asM() : new ad("explosion").asY().asM();
   }

   public boolean asJ() {
      return this.dyL;
   }

   public ad asK() {
      this.dyL = true;
      return this;
   }

   public boolean asL() {
      return this.dyO;
   }

   public ad asM() {
      this.dyO = true;
      return this;
   }

   public boolean asN() {
      return this.dyG;
   }

   public float asO() {
      return this.dyJ;
   }

   public boolean asP() {
      return this.dyH;
   }

   public boolean asQ() {
      return this.dyI;
   }

   protected ad(String var1) {
      this.dyP = var1;
   }

   public Entity asR() {
      return this.dl();
   }

   public Entity dl() {
      return null;
   }

   protected ad asS() {
      this.dyG = true;
      this.dyJ = 0.0F;
      return this;
   }

   protected ad asT() {
      this.dyH = true;
      return this;
   }

   protected ad asU() {
      this.dyI = true;
      this.dyJ = 0.0F;
      return this;
   }

   protected ad asV() {
      this.dyK = true;
      return this;
   }

   public ba ad(EntityLivingBase var1) {
      EntityLivingBase var2 = var1.WE();
      String var3 = "death.attack." + this.dyP;
      String var4 = var3 + ".player";
      return var2 != null && cr.gq(var4) ? new t(var4, var1.yJ(), var2.yJ()) : new t(var3, var1.yJ());
   }

   public boolean asW() {
      return this.dyK;
   }

   public String asX() {
      return this.dyP;
   }

   public ad asY() {
      this.dyM = true;
      return this;
   }

   public boolean asZ() {
      return this.dyM;
   }

   public boolean ata() {
      return this.dyN;
   }

   public ad atb() {
      this.dyN = true;
      return this;
   }

   public boolean atc() {
      Entity var1 = this.dl();
      return var1 instanceof EntityPlayer && ((EntityPlayer)var1).cLJ.cNc;
   }
}
