package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.ao;
import net.minecraft.util.an;
import net.minecraft.util.ba;
import org.apache.commons.lang3.ArrayUtils;

class s implements net.minecraft.network.status.a {
   private boolean bIX;
   private boolean bIY;
   private long bIZ;

   s(r var1, net.minecraft.network.r var2, net.minecraft.client.multiplayer.f var3) {
      this.bJc = var1;
      this.bJa = var2;
      this.bJb = var3;
      this.bIX = false;
      this.bIY = false;
      this.bIZ = 0L;
   }

   @Override
   public void a(net.minecraft.network.status.server.a var1) {
      if (this.bIY) {
         this.bJa.i(new net.minecraft.util.s("Received unrequested status"));
      } else {
         this.bIY = true;
         ao var2 = var1.ajj();
         if (var2.agn() != null) {
            this.bJb.bHh = var2.agn().getFormattedText();
         } else {
            this.bJb.bHh = "";
         }

         if (var2.agp() != null) {
            this.bJb.bHk = var2.agp().getName();
            this.bJb.bHj = var2.agp().agr();
         } else {
            this.bJb.bHk = "Old";
            this.bJb.bHj = 0;
         }

         if (var2.ago() == null) {
            this.bJb.bHg = an.dzj + "???";
         } else {
            this.bJb.bHg = "" + an.dzi + var2.ago().ags() + an.dzj + "/" + an.dzi + var2.ago().getMaxPlayers();
            if (ArrayUtils.isNotEmpty(var2.ago().agt())) {
               StringBuilder var3 = new StringBuilder();

               for (GameProfile var7 : var2.ago().agt()) {
                  if (var3.length() > 0) {
                     var3.append("\n");
                  }

                  var3.append(var7.getName());
               }

               if (var2.ago().agt().length < var2.ago().ags()) {
                  if (var3.length() > 0) {
                     var3.append("\n");
                  }

                  var3.append("... and ").append(var2.ago().ags() - var2.ago().agt().length).append(" more ...");
               }

               this.bJb.bHm = var3.toString();
            }
         }

         if (var2.agq() != null) {
            String var8 = var2.agq();
            if (var8.startsWith("data:image/png;base64,")) {
               this.bJb.df(var8.substring("data:image/png;base64,".length()));
            } else {
               r.bIV.error("Invalid server icon (unknown format)");
            }
         } else {
            this.bJb.df(null);
         }

         this.bIZ = net.minecraft.client.d.BV();
         this.bJa.B(new net.minecraft.network.status.client.b(this.bIZ));
         this.bIX = true;
      }
   }

   @Override
   public void a(net.minecraft.network.status.server.b var1) {
      long var2 = this.bIZ;
      long var4 = net.minecraft.client.d.BV();
      this.bJb.bHi = var4 - var2;
      this.bJa.i(new net.minecraft.util.s("Finished"));
   }

   @Override
   public void f(ba var1) {
      if (!this.bIX) {
         r.bIV.error("Can't ping " + this.bJb.bHf + ": " + var1.asc());
         this.bJb.bHh = an.dzf + "Can't connect to server.";
         this.bJb.bHg = "";
         this.bJc.g(this.bJb);
      }
   }
}
