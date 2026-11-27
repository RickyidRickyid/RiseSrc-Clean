package net.minecraft.realms;

import com.google.common.collect.Lists;
import java.net.InetAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class r {
   static final Logger dmq = LogManager.getLogger();
   private final List<net.minecraft.network.r> dmr = Collections.synchronizedList(Lists.newArrayList());

   public void a(String var1, q var2) {
      if (var1 != null && !var1.startsWith("0.0.0.0") && !var1.isEmpty()) {
         p var3 = p.fl(var1);
         net.minecraft.network.r var4 = net.minecraft.network.r.a(InetAddress.getByName(var3.akL()), var3.getPort(), false);
         this.dmr.add(var4);
         var4.b(new s(this, var2, var4, var1));

         try {
            var4.B(new net.minecraft.network.handshake.client.a(t.dmw, var3.akL(), var3.getPort(), net.minecraft.network.a.dbX));
            var4.B(new net.minecraft.network.status.client.a());
         } catch (Throwable var6) {
            dmq.error(var6);
         }
      }
   }

   public void tick() {
      synchronized (this.dmr) {
         Iterator var2 = this.dmr.iterator();

         while (var2.hasNext()) {
            net.minecraft.network.r var3 = (net.minecraft.network.r)var2.next();
            if (var3.afQ()) {
               var3.afM();
            } else {
               var2.remove();
               var3.afV();
            }
         }
      }
   }

   public void akM() {
      synchronized (this.dmr) {
         Iterator var2 = this.dmr.iterator();

         while (var2.hasNext()) {
            net.minecraft.network.r var3 = (net.minecraft.network.r)var2.next();
            if (var3.afQ()) {
               var2.remove();
               var3.i(new net.minecraft.util.s("Cancelled"));
            }
         }
      }
   }
}
