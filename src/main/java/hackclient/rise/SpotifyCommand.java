package hackclient.rise;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SpotifyCommand extends Command {
   public final File bv = new File(agb.aKM, "data");
   private static final String bw = "spotify.json";

   public SpotifyCommand() {
      super("set Spotify API secret & ID", "spotify", "music");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length >= 3) {
         Map var4;
         label25: {
            String var2 = var1[1];
            String var3 = var1[2];
            var4 = this.aS();
            byte var6 = -1;
            switch (var2.hashCode()) {
               case -530776517:
                  if (!var2.equals("clientsecret")) {
                     break label25;
                  }

                  boolean var7 = false;
                  break;
               case 908409382:
                  if (!var2.equals("clientid")) {
                     break label25;
                  }

                  var6 = 1;
               default:
                  switch (var6) {
                     case 0:
                        break;
                     case 1:
                        var4.remove("client_id");
                        var4.put("client_id", var3);
                        ChatUtil.b("Successfully Set clientid");
                     default:
                        break label25;
                  }
            }

            var4.remove("client_secret");
            var4.put("client_secret", var3);
            ChatUtil.b("Successfully Set clientsecret");
         }

         this.a(var4);
      } else {
         ChatUtil.b("command.spotify.usage");
      }
   }

   private Map<String, String> aS() {
      File var1 = new File(this.bv, "spotify.json");
      Object var2 = new HashMap();
      if (var1.exists()) {
         try (FileReader var3 = new FileReader(var1)) {
            Gson var4 = new Gson();
            var2 = (Map)var4.fromJson(var3, Map.class);
         } catch (IOException var8) {
            var8.printStackTrace();
         }
      }

      return (Map<String, String>)var2;
   }

   private void a(Map<String, String> var1) {
      File var2 = new File(this.bv, "spotify.json");

      try (FileWriter var3 = new FileWriter(var2)) {
         Gson var4 = new GsonBuilder().setPrettyPrinting().create();
         var4.toJson(var1, var3);
      } catch (IOException var8) {
         var8.printStackTrace();
      }
   }
}
