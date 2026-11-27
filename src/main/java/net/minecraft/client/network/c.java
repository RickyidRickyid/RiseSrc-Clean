package net.minecraft.client.network;

import com.google.common.collect.Lists;
import java.net.InetAddress;
import java.util.Collections;
import java.util.List;

public class c {
   private final List<b> bHU = Lists.newArrayList();
   boolean bHV;

   public synchronized boolean IL() {
      return this.bHV;
   }

   public synchronized void IM() {
      this.bHV = false;
   }

   public synchronized List<b> IN() {
      return Collections.unmodifiableList(this.bHU);
   }

   public synchronized void a(String var1, InetAddress var2) {
      String var3 = net.minecraft.client.multiplayer.i.dg(var1);
      String var4 = net.minecraft.client.multiplayer.i.dh(var1);
      if (var4 != null) {
         var4 = var2.getHostAddress() + ":" + var4;
         boolean var5 = false;

         for (b var7 : this.bHU) {
            if (var7.IJ().equals(var4)) {
               var7.IK();
               var5 = true;
               break;
            }
         }

         if (!var5) {
            this.bHU.add(new b(var3, var4));
            this.bHV = true;
         }
      }
   }
}
