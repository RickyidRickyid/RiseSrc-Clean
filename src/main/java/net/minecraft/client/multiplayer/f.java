package net.minecraft.client.multiplayer;

public class f {
   public String fc;
   public String bHf;
   public String bHg;
   public String bHh;
   public long bHi;
   public int bHj = 47;
   public String bHk = "1.8.9";
   public boolean bHl;
   public String bHm;
   private g bHn = g.bHs;
   private String bHo;
   private boolean bHp;

   public f(String var1, String var2, boolean var3) {
      this.fc = var1;
      this.bHf = var2;
      this.bHp = var3;
   }

   public net.minecraft.nbt.n Ip() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      var1.R("name", this.fc);
      var1.R("ip", this.bHf);
      if (this.bHo != null) {
         var1.R("icon", this.bHo);
      }

      if (this.bHn == g.bHq) {
         var1.o("acceptTextures", true);
      } else if (this.bHn == g.bHr) {
         var1.o("acceptTextures", false);
      }

      return var1;
   }

   public g Iq() {
      return this.bHn;
   }

   public void a(g var1) {
      this.bHn = var1;
   }

   public static f c(net.minecraft.nbt.n var0) {
      f var1 = new f(var0.eN("name"), var0.eN("ip"), false);
      if (var0.C("icon", 8)) {
         var1.df(var0.eN("icon"));
      }

      if (var0.C("acceptTextures", 1)) {
         if (var0.eR("acceptTextures")) {
            var1.a(g.bHq);
         } else {
            var1.a(g.bHr);
         }
      } else {
         var1.a(g.bHs);
      }

      return var1;
   }

   public String Ir() {
      return this.bHo;
   }

   public void df(String var1) {
      this.bHo = var1;
   }

   public boolean Is() {
      return this.bHp;
   }

   public void d(f var1) {
      this.bHf = var1.bHf;
      this.fc = var1.fc;
      this.a(var1.Iq());
      this.bHo = var1.bHo;
      this.bHp = var1.bHp;
   }
}
