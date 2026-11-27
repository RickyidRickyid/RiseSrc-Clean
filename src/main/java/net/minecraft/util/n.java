package net.minecraft.util;

import net.minecraft.server.MinecraftServer;

public class n extends p {
   private final String dxA;
   private final String dxB;
   private String csT = "";

   public n(String var1, String var2) {
      this.dxA = var1;
      this.dxB = var2;
   }

   public String getName() {
      return this.dxA;
   }

   public String arU() {
      return this.dxB;
   }

   public void cs(String var1) {
      this.csT = var1;
   }

   @Override
   public String arV() {
      MinecraftServer var1 = MinecraftServer.age();
      if (var1 != null && var1.alT() && ct.cX(this.csT)) {
         net.minecraft.scoreboard.i var2 = var1.ha(0).Tp();
         net.minecraft.scoreboard.g var3 = var2.fr(this.dxB);
         if (var2.a(this.dxA, var3)) {
            net.minecraft.scoreboard.d var4 = var2.b(this.dxA, var3);
            this.cs(String.format("%d", var4.akY()));
         } else {
            this.csT = "";
         }
      }

      return this.csT;
   }

   public n arW() {
      n var1 = new n(this.dxA, this.dxB);
      var1.cs(this.csT);
      var1.a(this.asb().ass());

      for (ba var3 : this.asa()) {
         var1.n(var3.arX());
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof n var2) ? false : this.dxA.equals(var2.dxA) && this.dxB.equals(var2.dxB) && super.equals(var1);
      }
   }

   @Override
   public String toString() {
      return "ScoreComponent{name='" + this.dxA + "'objective='" + this.dxB + "', siblings=" + this.dxD + ", style=" + this.asb() + "}";
   }
}
