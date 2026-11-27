package net.minecraft.realms;

import java.lang.reflect.Constructor;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.ca;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class d extends n {
   private static final Logger dlI = LogManager.getLogger();
   private bp dlJ;

   public void b(bp var1) {
      this.dlJ = var1;

      try {
         Class var2 = Class.forName("com.mojang.realmsclient.RealmsMainScreen");
         Constructor var3 = var2.getDeclaredConstructor(n.class);
         var3.setAccessible(true);
         Object var4 = var3.newInstance(this);
         net.minecraft.client.d.BL().a(((n)var4).getProxy());
      } catch (Exception var5) {
         dlI.error("Realms module missing", (Throwable)var5);
      }
   }

   public ca c(bp var1) {
      try {
         this.dlJ = var1;
         Class var2 = Class.forName("com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen");
         Constructor var3 = var2.getDeclaredConstructor(n.class);
         var3.setAccessible(true);
         Object var4 = var3.newInstance(this);
         return ((n)var4).getProxy();
      } catch (Exception var5) {
         dlI.error("Realms module missing", (Throwable)var5);
         return null;
      }
   }

   @Override
   public void init() {
      net.minecraft.client.d.BL().a(this.dlJ);
   }
}
