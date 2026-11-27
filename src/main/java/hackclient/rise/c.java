package hackclient.rise;

import java.util.HashMap;
import net.minecraft.init.Items;
import net.minecraft.util.s;
import net.minecraft.util.v;

public final class c implements ahk {
   private final net.minecraft.client.d P = net.minecraft.client.d.BL();
   private final HashMap<String, s> Q = new HashMap<>();

   public void a(d var1) {
      aQf.execute(
         () -> {
            String var4 = var1.N().Y().yH();
            String var5 = var4 + var1.O().R() + var1.O().S();
            String var6 = "§cRise §c» §c%player%§7 has failed §c%check% §7(§c%type%§7)%dev% (Violations: §c%vl%§7)"
               .replaceAll("%player%", var4)
               .replaceAll("%check%", var1.O().R())
               .replaceAll("%type%", var1.O().S())
               .replaceAll("%dev%", "")
               .replaceAll("%vl%", String.valueOf(var1.P()));
            net.minecraft.client.network.o var7 = this.P.BG().d(this.P.bki.UX());
            net.minecraft.client.network.o var8 = this.P.BG().d(var1.N().Y().UX());
            int var9 = var7 != null && !this.P.isSingleplayer() ? var7.IS() : 0;
            int var10 = var8 != null && !this.P.isSingleplayer() ? var8.IS() : 0;
            String var11 = "§dDescription: §f"
               + var1.O().description().concat("\n").concat("§dYour Ping: " + var9).concat("\n").concat("§dTheir Ping: " + var10);
            v var12 = new v().a(new net.minecraft.event.c(net.minecraft.event.d.cOk, new s(var11)));
            if (!"Flight".equalsIgnoreCase(var1.O().R()) && (this.P.bki.cLn.fi(0) == null || this.P.bki.cLn.fi(0).bP() != Items.cUk)) {
               String var13 = ".target add " + var4;
               if (var13.startsWith("/")) {
                  var13 = var13.substring(1);
               }

               s var14 = new s("§7[§cTarget Player§7]");
               var14.a(
                  new v()
                     .a(new net.minecraft.event.a(net.minecraft.event.b.cOa, var13))
                     .a(new net.minecraft.event.c(net.minecraft.event.d.cOk, new s("Click to run: " + var13)))
               );
               s var15 = new s(var6);
               var15.a(var12);
               var15.n(var14);
               synchronized (this.Q) {
                  if (this.Q.containsKey(var5)) {
                     s var17 = this.Q.get(var5);
                     var17.a(var12);
                     var17.asa().clear();
                     var17.n(var14);
                  } else {
                     this.Q.put(var5, var15);
                     this.P.f(() -> this.P.bki.a(var15));
                  }
               }
            }
         }
      );
   }
}
