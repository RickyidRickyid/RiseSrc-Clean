package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import hackclient.rise.Event_fq;
import hackclient.rise.Vector2f;
import net.minecraft.client.network.o;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.aj;
import net.minecraft.entity.ai.attributes.e;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ct;
import net.minecraft.world.World;
import net.minecraft.world.ao;
import net.optifine.player.g;

public abstract class a extends EntityPlayer {
   private o bno;
   private ResourceLocation bnp = null;
   private long bnq = 0L;
   private boolean bnr = false;
   private String bns = null;
   private static final ResourceLocation bnt = new ResourceLocation("textures/entity/elytra.png");

   public a(World var1, GameProfile var2) {
      super(var1, var2);
      this.bns = var2.getName();
      if (this.bns != null && !this.bns.isEmpty()) {
         this.bns = ct.gu(this.bns);
      }

      net.optifine.player.b.g(this);
      g.i(this);
   }

   @Override
   public boolean DL() {
      o var1 = net.minecraft.client.d.BL().BG().d(this.IQ().getId());
      return var1 != null && var1.IR() == net.minecraft.world.ao.dHQ;
   }

   public boolean DM() {
      return this.DN() != null;
   }

   protected o DN() {
      if (this.bno == null) {
         this.bno = net.minecraft.client.d.BL().BG().d(this.UX());
      }

      return this.bno;
   }

   public boolean DO() {
      o var1 = this.DN();
      return var1 != null && var1.IT();
   }

   public ResourceLocation DP() {
      o var1 = this.DN();
      return var1 == null ? DefaultPlayerSkin.e(this.UX()) : var1.DP();
   }

   public ResourceLocation DQ() {
      if (!net.minecraft.src.a.apl()) {
         return null;
      } else {
         if (this.bnq != 0L && System.currentTimeMillis() > this.bnq) {
            net.optifine.player.b.h(this);
            this.bnq = 0L;
         }

         if (this.bnp != null) {
            return this.bnp;
         } else {
            o var1 = this.DN();
            return var1 == null ? null : var1.DQ();
         }
      }
   }

   public static ThreadDownloadImageData a(ResourceLocation var0, String var1) {
      TextureManager var2 = net.minecraft.client.d.BL().Cc();
      Object var3 = var2.k(var0);
      if (var3 == null) {
         var3 = new ThreadDownloadImageData(
            null, String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", ct.gu(var1)), DefaultPlayerSkin.e(eo(var1)), new ImageBufferDownload()
         );
         var2.a(var0, (ITextureObject)var3);
      }

      return (ThreadDownloadImageData)var3;
   }

   public static ResourceLocation cH(String var0) {
      return new ResourceLocation("skins/" + ct.gu(var0));
   }

   public String DR() {
      o var1 = this.DN();
      return var1 == null ? DefaultPlayerSkin.f(this.UX()) : var1.DR();
   }

   public float DS() {
      float var1 = 1.0F;
      if (this.cLJ.cNa) {
         var1 *= 1.1F;
      }

      e var2 = this.a(aj.czI);
      double var3 = var2.Yn();
      if (this.a(net.minecraft.potion.a.djM)) {
         int var5 = this.b(net.minecraft.potion.a.djM).ajR() + 1;
         var3 /= 1.0 + (double)var5 * 0.2F;
      }

      var1 = (float)((double)var1 * ((var3 / (double)this.cLJ.getWalkSpeed() + 1.0) / 2.0));
      if (this.cLJ.getWalkSpeed() == 0.0F || Float.isNaN(var1) || Float.isInfinite(var1)) {
         var1 = 1.0F;
      }

      if (this.isUsingItem() && this.acr().bP() == Items.cSz) {
         int var8 = this.act();
         float var6 = (float)var8 / 20.0F;
         if (var6 > 1.0F) {
            var6 = 1.0F;
         } else {
            var6 *= var6;
         }

         var1 *= 1.0F - var6 * 0.15F;
      }

      return net.optifine.reflect.g.esu.aEm() ? net.optifine.reflect.g.d(net.optifine.reflect.g.esu, this, var1) : var1;
   }

   public String DT() {
      return this.bns;
   }

   public ResourceLocation DU() {
      return this.bnp;
   }

   public void f(ResourceLocation var1) {
      this.bnp = var1;
   }

   public boolean DV() {
      ResourceLocation var1 = this.DQ();
      return var1 != null && (var1 != this.bnp || this.bnr);
   }

   public void V(boolean var1) {
      this.bnr = var1;
   }

   public boolean DW() {
      return this.bnr;
   }

   public long DX() {
      return this.bnq;
   }

   public void m(long var1) {
      this.bnq = var1;
   }

   @Override
   public Vec3 O(float var1) {
      float var2 = this.pn;
      float var3 = this.po;
      Event_fq var4 = new Event_fq(new Vector2f(var2, var3));
      hackclient.rise.a.a.e().d(var4);
      var2 = var4.dA().x;
      var3 = var4.dA().y;
      return this.t(var3, var2);
   }
}
