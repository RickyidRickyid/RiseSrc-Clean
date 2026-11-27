package hackclient.rise;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Objects;

public final class abc extends aau {
   @EventLink
   public final dk<Event_ek> aAm = var0 -> {
      if (net.minecraft.client.d.BL().bki != null && net.minecraft.client.d.BL().bki.aUE > 2400) {
         bs.a(new Vector2f(net.minecraft.client.d.BL().bki.UR() - 180.0F, 4.235E-5F), 1.0E-4, cb.gI);
      }
   };

   public abc() {
      super(aav.aAb, true);
   }

   @Override
   public boolean oI() {
      new Thread(() -> {
         String var1 = "https://raw.githubusercontent.com/risellc/Signatures/main/list";
         String var2 = agy.uI();
         if (Objects.equals(System.getProperty("user.name"), "alanw")) {
            System.out.println("h: " + var2);
         }

         ArrayList<String> var3 = new ArrayList<>();

         URL var4;
         try {
            var4 = new URL(var1);
         } catch (MalformedURLException var11) {
            throw new RuntimeException(var11);
         }

         BufferedReader var5;
         try {
            var5 = new BufferedReader(new InputStreamReader(var4.openStream()));
         } catch (IOException var10) {
            throw new RuntimeException(var10);
         }

         while (true) {
            String var6;
            try {
               if ((var6 = var5.readLine()) == null) {
                  break;
               }
            } catch (IOException var12) {
               throw new RuntimeException(var12);
            }

            var3.add(var6);
         }

         try {
            var5.close();
         } catch (IOException var9) {
            throw new RuntimeException(var9);
         }

         for (String var8 : var3) {
            System.out.println(var8);
         }

         if (!var3.contains(var2)) {
            a.a.e().b(this);
         }
      }).start();
      return false;
   }
}
