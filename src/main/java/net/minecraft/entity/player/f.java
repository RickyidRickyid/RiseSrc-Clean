package net.minecraft.entity.player;

import net.minecraft.util.ba;
import net.minecraft.util.t;

public enum f {
   cMG(0, "cape"),
   cMH(1, "jacket"),
   cMI(2, "left_sleeve"),
   cMJ(3, "right_sleeve"),
   cMK(4, "left_pants_leg"),
   cML(5, "right_pants_leg"),
   cMM(6, "hat");

   private final int cMN;
   private final int cMO;
   private final String cMP;
   private final ba cMQ;

   private f(int var3, String var4) {
      this.cMN = var3;
      this.cMO = 1 << var3;
      this.cMP = var4;
      this.cMQ = new t("options.modelPart." + var4);
   }

   public int adl() {
      return this.cMO;
   }

   public int adm() {
      return this.cMN;
   }

   public String adn() {
      return this.cMP;
   }

   public ba ado() {
      return this.cMQ;
   }
}
