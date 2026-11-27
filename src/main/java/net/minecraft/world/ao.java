package net.minecraft.world;

public enum ao {
   dHM(-1, ""),
   dHN(0, "survival"),
   dHO(1, "creative"),
   dHP(2, "adventure"),
   dHQ(3, "spectator");

   int id;
   String gK;

   private ao(int var3, String var4) {
      this.id = var3;
      this.gK = var4;
   }

   public int axq() {
      return this.id;
   }

   public String getName() {
      return this.gK;
   }

   public void a(net.minecraft.entity.player.i var1) {
      if (this == dHO) {
         var1.cNb = true;
         var1.cNc = true;
         var1.cMZ = true;
      } else if (this == dHQ) {
         var1.cNb = true;
         var1.cNc = false;
         var1.cMZ = true;
         var1.cNa = true;
      } else {
         var1.cNb = false;
         var1.cNc = false;
         var1.cMZ = false;
         var1.cNa = false;
      }

      var1.cNd = !this.axr();
   }

   public boolean axr() {
      return this == dHP || this == dHQ;
   }

   public boolean amT() {
      return this == dHO;
   }

   public boolean axs() {
      return this == dHN || this == dHP;
   }

   public static ao ii(int var0) {
      for (ao var4 : values()) {
         if (var4.id == var0) {
            return var4;
         }
      }

      return dHN;
   }

   public static ao gE(String var0) {
      for (ao var4 : values()) {
         if (var4.gK.equals(var0)) {
            return var4;
         }
      }

      return dHN;
   }
}
