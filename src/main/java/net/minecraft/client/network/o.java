package net.minecraft.client.network;

import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.play.server.bk;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ba;
import net.minecraft.world.ao;

public class o {
   private final GameProfile bIF;
   private ao bIG;
   private int bIH;
   private boolean bII = false;
   public ResourceLocation bIJ;
   public ResourceLocation bIK;
   String bIL;
   private ba bIM;
   private int bIN = 0;
   private int bIO = 0;
   private long bIP = 0L;
   private long bIQ = 0L;
   private long bIR = 0L;

   public o(GameProfile var1) {
      this.bIF = var1;
   }

   public o(bk var1) {
      this.bIF = var1.agw();
      this.bIG = var1.aiC();
      this.bIH = var1.aG();
      this.bIM = var1.yJ();
   }

   public GameProfile IQ() {
      return this.bIF;
   }

   public ao IR() {
      return this.bIG;
   }

   public int IS() {
      return this.bIH;
   }

   protected void a(ao var1) {
      this.bIG = var1;
   }

   protected void cp(int var1) {
      this.bIH = var1;
   }

   public boolean IT() {
      return this.bIJ != null;
   }

   public String DR() {
      return this.bIL == null ? DefaultPlayerSkin.f(this.bIF.getId()) : this.bIL;
   }

   public ResourceLocation DP() {
      if (this.bIJ == null) {
         this.IV();
      }

      return (ResourceLocation)Objects.firstNonNull(this.bIJ, DefaultPlayerSkin.e(this.bIF.getId()));
   }

   public ResourceLocation DQ() {
      if (this.bIK == null) {
         this.IV();
      }

      return this.bIK;
   }

   public net.minecraft.scoreboard.h IU() {
      return net.minecraft.client.d.BL().bkd.Tp().fv(this.IQ().getName());
   }

   public void IV() {
      synchronized (this) {
         if (!this.bII) {
            this.bII = true;
            net.minecraft.client.d.BL().Cn().a(this.bIF, new p(this), true);
         }
      }
   }

   public void g(ba var1) {
      this.bIM = var1;
   }

   public ba yJ() {
      return this.bIM;
   }

   public int IW() {
      return this.bIN;
   }

   public void cq(int var1) {
      this.bIN = var1;
   }

   public int IX() {
      return this.bIO;
   }

   public void cr(int var1) {
      this.bIO = var1;
   }

   public long IY() {
      return this.bIP;
   }

   public void p(long var1) {
      this.bIP = var1;
   }

   public long IZ() {
      return this.bIQ;
   }

   public void q(long var1) {
      this.bIQ = var1;
   }

   public long Ja() {
      return this.bIR;
   }

   public void r(long var1) {
      this.bIR = var1;
   }
}
