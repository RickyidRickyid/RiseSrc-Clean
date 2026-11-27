package hackclient.rise;

import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class ce extends am {
   public static HashMap<String, String[]> hb = new HashMap<>();

   public static void cg() {
      for (Entry var1 : bf.dc.entrySet()) {
         by var2 = (by)var1.getValue();
         if (var2.bT() && var2.bZ() != null) {
            var2.j(var2.cb() + 1);
            if (var2.cb() >= var2.bZ().length) {
               var2.j(0);
            }
         }
      }
   }

   public static void ch() {
      if (!hb.isEmpty()) {
         for (Entry var1 : hb.entrySet()) {
            String var2 = (String)var1.getKey();
            String[] var3 = (String[])var1.getValue();
            by var4 = bf.dc.get(var2);
            ResourceLocation[] var5 = new ResourceLocation[var3.length];
            if (!var4.ca()) {
               var4.e(true);

               for (int var6 = 0; var6 < var3.length; var6++) {
                  int var7 = var6;
                  String var8 = var3[var6];
                  ResourceLocation var9 = new ResourceLocation("capes/" + var2 + "/" + var7);
                  TextureManager var10 = net.minecraft.client.d.BL().Cc();
                  Thread var11 = new Thread(() -> {
                     try {
                        Thread.sleep(100L);
                        ThreadDownloadImageData var5x = new ThreadDownloadImageData(null, var8, null, null);
                        var10.a(var9, var5x);
                        var5[var7] = var9;
                     } catch (InterruptedException var6x) {
                        var6x.printStackTrace();
                     }
                  });
                  var11.start();
               }

               var4.a(var5);
               hb.remove(var2);
            }
         }
      }
   }
}
