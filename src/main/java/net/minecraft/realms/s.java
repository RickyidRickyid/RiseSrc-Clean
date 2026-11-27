package net.minecraft.realms;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.ao;
import net.minecraft.util.ba;
import org.apache.commons.lang3.ArrayUtils;

class s implements net.minecraft.network.status.a {
   private boolean dms;

   s(r var1, q var2, net.minecraft.network.r var3, String var4) {
      this.dmt = var2;
      this.dmu = var3;
      this.dmv = var4;
      this.dms = false;
   }

   @Override
   public void a(net.minecraft.network.status.server.a var1) {
      ao var2 = var1.ajj();
      if (var2.ago() != null) {
         this.dmt.dmo = String.valueOf(var2.ago().ags());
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

            this.dmt.bHm = var3.toString();
         }
      } else {
         this.dmt.bHm = "";
      }

      this.dmu.B(new net.minecraft.network.status.client.b(b.afK()));
      this.dms = true;
   }

   @Override
   public void a(net.minecraft.network.status.server.b var1) {
      this.dmu.i(new net.minecraft.util.s("Finished"));
   }

   @Override
   public void f(ba var1) {
      if (!this.dms) {
         r.dmq.error("Can't ping " + this.dmv + ": " + var1.asc());
      }
   }
}
