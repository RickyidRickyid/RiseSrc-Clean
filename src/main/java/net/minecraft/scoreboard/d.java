package net.minecraft.scoreboard;

import java.util.Comparator;
import java.util.List;
import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;

public class d {
   public static final Comparator<d> dmT = (var0, var1) -> -(
         var0.akY() > var1.akY() ? 1 : (var0.akY() < var1.akY() ? -1 : var1.getPlayerName().compareToIgnoreCase(var0.getPlayerName()))
      );
   private final i dmU;
   private final g dmV;
   private String dmW;
   private int dmX;
   private boolean dmY;
   private boolean dmZ;

   public d(i var1, g var2, String var3) {
      this.dmU = var1;
      this.dmV = var2;
      this.dmW = var3;
      this.dmZ = true;
   }

   public void gU(int var1) {
      if (this.dmV.alb().akT()) {
         throw new IllegalStateException("Cannot modify read-only score");
      } else {
         this.gW(this.akY() + var1);
      }
   }

   public void gV(int var1) {
      if (this.dmV.alb().akT()) {
         throw new IllegalStateException("Cannot modify read-only score");
      } else {
         this.gW(this.akY() - var1);
      }
   }

   public void akX() {
      if (this.dmV.alb().akT()) {
         throw new IllegalStateException("Cannot modify read-only score");
      } else {
         this.gU(1);
      }
   }

   public int akY() {
      return this.dmX;
   }

   public void gW(int var1) {
      int var2 = this.dmX;
      this.dmX = var1;
      if (var2 != var1 || this.dmZ) {
         this.dmZ = false;
         this.ala().e(this);
      }
   }

   public g akZ() {
      return this.dmV;
   }

   public String getPlayerName() {
      return this.dmW;
   }

   public i ala() {
      return this.dmU;
   }

   public boolean Jt() {
      return this.dmY;
   }

   public void cb(boolean var1) {
      this.dmY = var1;
   }

   public void I(List<EntityPlayer> var1) {
      this.gW(this.dmV.alb().H(var1));
   }

   @Generated
   public void fn(String var1) {
      this.dmW = var1;
   }
}
