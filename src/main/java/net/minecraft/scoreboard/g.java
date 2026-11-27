package net.minecraft.scoreboard;

public class g {
   private final i dnb;
   private final String dnc;
   private final b dnd;
   private c dne;
   private String awz;

   public g(i var1, String var2, b var3) {
      this.dnb = var1;
      this.dnc = var2;
      this.dnd = var3;
      this.awz = var2;
      this.dne = var3.akU();
   }

   public i Tp() {
      return this.dnb;
   }

   public String getName() {
      return this.dnc;
   }

   public b alb() {
      return this.dnd;
   }

   public String getDisplayName() {
      return this.awz;
   }

   public void ap(String var1) {
      this.awz = var1;
      this.dnb.e(this);
   }

   public c akU() {
      return this.dne;
   }

   public void a(c var1) {
      this.dne = var1;
      this.dnb.e(this);
   }
}
