package net.minecraft.client.renderer.entity;

import com.google.common.collect.Maps;
import hackclient.rise.RiseFontRenderer;
import java.util.Collections;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.model.ab;
import net.minecraft.client.model.ac;
import net.minecraft.client.model.af;
import net.minecraft.client.model.ai;
import net.minecraft.client.model.an;
import net.minecraft.client.model.aq;
import net.minecraft.client.model.au;
import net.minecraft.client.model.av;
import net.minecraft.client.model.l;
import net.minecraft.client.model.m;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bi;
import net.minecraft.entity.boss.b;
import net.minecraft.entity.item.s;
import net.minecraft.entity.item.t;
import net.minecraft.entity.item.v;
import net.minecraft.entity.monster.ae;
import net.minecraft.entity.monster.ah;
import net.minecraft.entity.monster.ao;
import net.minecraft.entity.monster.ap;
import net.minecraft.entity.monster.at;
import net.minecraft.entity.monster.c;
import net.minecraft.entity.monster.p;
import net.minecraft.entity.monster.r;
import net.minecraft.entity.monster.z;
import net.minecraft.entity.passive.d;
import net.minecraft.entity.passive.e;
import net.minecraft.entity.passive.i;
import net.minecraft.entity.passive.j;
import net.minecraft.entity.passive.k;
import net.minecraft.entity.passive.u;
import net.minecraft.entity.passive.w;
import net.minecraft.entity.projectile.f;
import net.minecraft.entity.projectile.g;
import net.minecraft.entity.projectile.h;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.cl;
import net.minecraft.world.World;

public class RenderManager {
   private Map<Class, Render> bYU = Maps.newHashMap();
   private final Map<String, RenderPlayer> bYV = Maps.newHashMap();
   private final RenderPlayer bYW;
   private RiseFontRenderer bYX;
   public static double bYY;
   public static double bYZ;
   public static double bZa;
   public TextureManager aLn;
   public World bes;
   public Entity bZb;
   public Entity bkk;
   public float bZc;
   public float bZd;
   public a bmY;
   public double bZe;
   public double bZf;
   public double bZg;
   private boolean bZh = false;
   private boolean bZi = true;
   private boolean bZj = false;
   public Render bZk = null;

   public RenderManager(TextureManager var1, RenderItem var2) {
      this.aLn = var1;
      this.bYU.put(c.class, new RenderCaveSpider(this));
      this.bYU.put(ap.class, new RenderSpider(this));
      this.bYU.put(k.class, new RenderPig(this, new ac(), 0.7F));
      this.bYU.put(u.class, new RenderSheep(this, new ai(), 0.7F));
      this.bYU.put(e.class, new RenderCow(this, new m(), 0.7F));
      this.bYU.put(i.class, new RenderMooshroom(this, new m(), 0.7F));
      this.bYU.put(net.minecraft.entity.passive.ai.class, new RenderWolf(this, new au(), 0.5F));
      this.bYU.put(d.class, new RenderChicken(this, new l(), 0.3F));
      this.bYU.put(j.class, new RenderOcelot(this, new ab(), 0.4F));
      this.bYU.put(net.minecraft.entity.passive.l.class, new RenderRabbit(this, new af(), 0.3F));
      this.bYU.put(ae.class, new RenderSilverfish(this));
      this.bYU.put(net.minecraft.entity.monster.j.class, new RenderEndermite(this));
      this.bYU.put(net.minecraft.entity.monster.d.class, new RenderCreeper(this));
      this.bYU.put(net.minecraft.entity.monster.e.class, new RenderEnderman(this));
      this.bYU.put(ao.class, new RenderSnowMan(this));
      this.bYU.put(ah.class, new RenderSkeleton(this));
      this.bYU.put(at.class, new RenderWitch(this));
      this.bYU.put(net.minecraft.entity.monster.a.class, new RenderBlaze(this));
      this.bYU.put(net.minecraft.entity.monster.ab.class, new RenderPigZombie(this));
      this.bYU.put(net.minecraft.entity.monster.au.class, new RenderZombie(this));
      this.bYU.put(net.minecraft.entity.monster.ai.class, new RenderSlime(this, new an(16), 0.25F));
      this.bYU.put(z.class, new RenderMagmaCube(this));
      this.bYU.put(p.class, new RenderGiantZombie(this, new av(), 0.5F, 6.0F));
      this.bYU.put(net.minecraft.entity.monster.k.class, new RenderGhast(this));
      this.bYU.put(w.class, new RenderSquid(this, new aq(), 0.7F));
      this.bYU.put(net.minecraft.entity.passive.z.class, new RenderVillager(this));
      this.bYU.put(net.minecraft.entity.monster.w.class, new RenderIronGolem(this));
      this.bYU.put(net.minecraft.entity.passive.c.class, new RenderBat(this));
      this.bYU.put(r.class, new RenderGuardian(this));
      this.bYU.put(b.class, new RenderDragon(this));
      this.bYU.put(net.minecraft.entity.item.c.class, new RenderEnderCrystal(this));
      this.bYU.put(net.minecraft.entity.boss.d.class, new RenderWither(this));
      this.bYU.put(Entity.class, new RenderEntity(this));
      this.bYU.put(t.class, new RenderPainting(this));
      this.bYU.put(net.minecraft.entity.item.j.class, new RenderItemFrame(this, var2));
      this.bYU.put(net.minecraft.entity.m.class, new RenderLeashKnot(this));
      this.bYU.put(net.minecraft.entity.projectile.a.class, new RenderArrow(this));
      this.bYU.put(h.class, new RenderSnowball(this, Items.cTX, var2));
      this.bYU.put(net.minecraft.entity.item.e.class, new RenderSnowball(this, Items.cUO, var2));
      this.bYU.put(net.minecraft.entity.item.d.class, new RenderSnowball(this, Items.cVb, var2));
      this.bYU.put(net.minecraft.entity.projectile.b.class, new RenderSnowball(this, Items.cUj, var2));
      this.bYU.put(f.class, new RenderPotion(this, var2));
      this.bYU.put(net.minecraft.entity.item.f.class, new RenderSnowball(this, Items.cVe, var2));
      this.bYU.put(net.minecraft.entity.item.h.class, new RenderSnowball(this, Items.cVv, var2));
      this.bYU.put(net.minecraft.entity.projectile.e.class, new RenderFireball(this, 2.0F));
      this.bYU.put(g.class, new RenderFireball(this, 0.5F));
      this.bYU.put(net.minecraft.entity.projectile.j.class, new RenderWitherSkull(this));
      this.bYU.put(net.minecraft.entity.item.i.class, new RenderEntityItem(this, var2));
      this.bYU.put(net.minecraft.entity.item.w.class, new RenderXPOrb(this));
      this.bYU.put(v.class, new RenderTNTPrimed(this));
      this.bYU.put(net.minecraft.entity.item.g.class, new RenderFallingBlock(this));
      this.bYU.put(net.minecraft.entity.item.a.class, new ArmorStandRenderer(this));
      this.bYU.put(s.class, new RenderTntMinecart(this));
      this.bYU.put(bi.class, new RenderMinecartMobSpawner(this));
      this.bYU.put(net.minecraft.entity.item.k.class, new RenderMinecart(this));
      this.bYU.put(net.minecraft.entity.item.b.class, new RenderBoat(this));
      this.bYU.put(net.minecraft.entity.projectile.d.class, new RenderFish(this));
      this.bYU.put(net.minecraft.entity.passive.f.class, new RenderHorse(this, new net.minecraft.client.model.u(), 0.75F));
      this.bYU.put(net.minecraft.entity.effect.a.class, new RenderLightningBolt(this));
      this.bYW = new RenderPlayer(this);
      this.bYV.put("default", this.bYW);
      this.bYV.put("slim", new RenderPlayer(this, true));
      net.optifine.player.k.t(this.bYV);
      if (net.optifine.reflect.g.etV.aEm()) {
         net.optifine.reflect.g.g(net.optifine.reflect.g.etV, this, this.bYU);
      }
   }

   public void K(double var1, double var3, double var5) {
      bYY = var1;
      bYZ = var3;
      bZa = var5;
   }

   public <T extends Entity> Render<T> g(Class<? extends Entity> var1) {
      Render var2 = this.bYU.get(var1);
      if (var2 == null && var1 != Entity.class) {
         var2 = this.g(var1.getSuperclass());
         this.bYU.put(var1, var2);
      }

      return var2;
   }

   public <T extends Entity> Render<T> P(Entity var1) {
      if (var1.cwt == null) {
         if (var1 instanceof net.minecraft.client.entity.a) {
            String var2 = ((net.minecraft.client.entity.a)var1).DR();
            RenderPlayer var3 = this.bYV.get(var2);
            var1.cwt = var3 != null ? var3 : this.bYW;
         } else {
            var1.cwt = this.g((Class<? extends Entity>)var1.getClass());
         }
      }

      return (Render<T>)var1.cwt;
   }

   public void a(World var1, RiseFontRenderer var2, Entity var3, Entity var4, a var5, float var6) {
      this.bes = var1;
      this.bmY = var5;
      this.bZb = var3;
      this.bkk = var4;
      this.bYX = var2;
      if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).WS()) {
         IBlockState var7 = var1.L(new net.minecraft.util.b(var3));
         Block var8 = var7.dg();
         if (net.optifine.reflect.g.b(var8, net.optifine.reflect.g.erH, var7, var1, new net.minecraft.util.b(var3), var3)) {
            net.minecraft.util.ao var9 = (net.minecraft.util.ao)net.optifine.reflect.g.g(
               var8, net.optifine.reflect.g.erB, var7, var1, new net.minecraft.util.b(var3)
            );
            int var10 = var9.atm();
            this.bZc = (float)(var10 * 90 + 180);
            this.bZd = 0.0F;
         } else if (var8 == Blocks.cOU) {
            int var11 = var7.b(BlockBed.aWZ).atm();
            this.bZc = (float)(var11 * 90 + 180);
            this.bZd = 0.0F;
         }
      } else {
         this.bZc = var3.cvh + (var3.pn - var3.cvh) * var6;
         this.bZd = var3.cvj + (var3.po - var3.cvj) * var6;
      }

      if (var5.cln == 2) {
         this.bZc += 180.0F;
      }

      this.bZe = var3.cvC + (var3.gW - var3.cvC) * (double)var6;
      this.bZf = var3.cvD + (var3.gX - var3.cvD) * (double)var6;
      this.bZg = var3.cvE + (var3.gY - var3.cvE) * (double)var6;
   }

   public void aC(float var1) {
      this.bZc = var1;
   }

   public boolean Oh() {
      return this.bZi;
   }

   public void at(boolean var1) {
      this.bZi = var1;
   }

   public void au(boolean var1) {
      this.bZj = var1;
   }

   public boolean Oi() {
      return this.bZj;
   }

   public boolean e(Entity var1, float var2) {
      return this.a(var1, var2, false);
   }

   public boolean a(Entity var1, ICamera var2, double var3, double var5, double var7) {
      Render var9 = this.P(var1);
      return var9 != null && var9.a(var1, var2, var3, var5, var7);
   }

   public boolean a(Entity var1, float var2, boolean var3) {
      if (var1.aUE == 0) {
         var1.cvC = var1.gW;
         var1.cvD = var1.gX;
         var1.cvE = var1.gY;
      }

      double var4 = var1.cvC + (var1.gW - var1.cvC) * (double)var2;
      double var6 = var1.cvD + (var1.gX - var1.cvD) * (double)var2;
      double var8 = var1.cvE + (var1.gY - var1.cvE) * (double)var2;
      float var10 = var1.cvh + (var1.pn - var1.cvh) * var2;
      int var11 = var1.af(var2);
      if (var1.isBurning()) {
         var11 = 15728880;
      }

      int var12 = var11 % 65536;
      int var13 = var11 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var12, (float)var13);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      return this.a(var1, var4 - bYY, var6 - bYZ, var8 - bZa, var10, var2, var3);
   }

   public void f(Entity var1, float var2) {
      double var3 = var1.cvC + (var1.gW - var1.cvC) * (double)var2;
      double var5 = var1.cvD + (var1.gX - var1.cvD) * (double)var2;
      double var7 = var1.cvE + (var1.gY - var1.cvE) * (double)var2;
      Render var9 = this.P(var1);
      if (var9 != null && this.aLn != null) {
         int var10 = var1.af(var2);
         int var11 = var10 % 65536;
         int var12 = var10 / 65536;
         OpenGlHelper.a(OpenGlHelper.bQh, (float)var11 / 1.0F, (float)var12 / 1.0F);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         var9.a(var1, var3 - bYY, var5 - bYZ, var7 - bZa);
      }
   }

   public boolean e(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      return this.a(var1, var2, var4, var6, var8, var9, false);
   }

   public boolean a(Entity var1, double var2, double var4, double var6, float var8, float var9, boolean var10) {
      if (!var1.fX) {
         return false;
      } else {
         Render var11 = null;

         try {
            var11 = this.P(var1);
            if (var11 != null && this.aLn != null) {
               try {
                  if (net.optifine.entity.model.c.bd()) {
                     this.bZk = var11;
                  }

                  var11.a(var1, var2, var4, var6, var8, var9);
               } catch (Throwable var17) {
                  throw new cl(net.minecraft.crash.a.a(var17, "Rendering entity in world"));
               }

               if (this.bZj && !var1.isInvisible() && !var10) {
                  try {
                     this.f(var1, var2, var4, var6, var8, var9);
                  } catch (Throwable var16) {
                     throw new cl(net.minecraft.crash.a.a(var16, "Rendering entity hitbox in world"));
                  }
               }

               return true;
            } else {
               return this.aLn == null;
            }
         } catch (Throwable var18) {
            net.minecraft.crash.a var13 = net.minecraft.crash.a.a(var18, "Rendering entity in world");
            net.minecraft.crash.i var14 = var13.eb("Entity being rendered");
            var1.a(var14);
            net.minecraft.crash.i var15 = var13.eb("Renderer details");
            var15.b("Assigned renderer", var11);
            var15.b("Location", net.minecraft.crash.i.M(var2, var4, var6));
            var15.b("Rotation", var8);
            var15.b("Delta", var9);
            throw new cl(var13);
         }
      }
   }

   private void f(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.ao(false);
      GlStateManager.KA();
      GlStateManager.Km();
      GlStateManager.Ku();
      GlStateManager.ul();
      float var10 = var1.width / 2.0F;
      AxisAlignedBB var11 = var1.Ve();
      AxisAlignedBB var12 = new AxisAlignedBB(
         var11.dwX - var1.gW + var2,
         var11.dwY - var1.gX + var4,
         var11.dwZ - var1.gY + var6,
         var11.dxa - var1.gW + var2,
         var11.dxb - var1.gX + var4,
         var11.dxc - var1.gY + var6
      );
      RenderGlobal.a(var12, 255, 255, 255, 255);
      if (var1 instanceof EntityLivingBase) {
         float var13 = 0.01F;
         RenderGlobal.a(
            new AxisAlignedBB(
               var2 - (double)var10,
               var4 + (double)var1.getEyeHeight() - 0.01F,
               var6 - (double)var10,
               var2 + (double)var10,
               var4 + (double)var1.getEyeHeight() + 0.01F,
               var6 + (double)var10
            ),
            255,
            0,
            0,
            255
         );
      }

      Tessellator var16 = Tessellator.LU();
      WorldRenderer var14 = var16.LV();
      Vec3 var15 = var1.O(var9);
      var14.a(3, DefaultVertexFormats.cfd);
      var14.H(var2, var4 + (double)var1.getEyeHeight(), var6).s(0, 0, 255, 255).Mj();
      var14.H(var2 + var15.dDW * 2.0, var4 + (double)var1.getEyeHeight() + var15.dDX * 2.0, var6 + var15.dDY * 2.0).s(0, 0, 255, 255).Mj();
      var16.qu();
      GlStateManager.Kz();
      GlStateManager.Kl();
      GlStateManager.Kt();
      GlStateManager.ul();
      GlStateManager.ao(true);
   }

   public void e(World var1) {
      this.bes = var1;
   }

   public double L(double var1, double var3, double var5) {
      double var7 = var1 - this.bZe;
      double var9 = var3 - this.bZf;
      double var11 = var5 - this.bZg;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public RiseFontRenderer Fm() {
      return this.bYX;
   }

   public void av(boolean var1) {
      this.bZh = var1;
   }

   public Map<Class, Render> Oj() {
      return this.bYU;
   }

   public void h(Map var1) {
      this.bYU = var1;
   }

   public Map<String, RenderPlayer> Ok() {
      return Collections.unmodifiableMap(this.bYV);
   }
}
