package hackclient.rise;

import java.io.File;
import java.nio.file.Files;
import java.util.Locale;

public final class abd extends aau {
   private final File aAn = new File(aen.sF() == aeo.aHA ? System.getenv("WinDir") + "\\System32\\drivers\\etc\\hosts" : "/etc/hosts");

   public abd() {
      super(aav.aAb, false);
   }

   @Override
   public boolean oI() {
      new Thread(() -> {
         try {
            while (true) {
               if (!this.aAn.exists() || !this.aAn.canRead() || !this.aAn.isFile()) {
                  a.a.f().oN();
               }

               for (String var2 : Files.readAllLines(this.aAn.toPath())) {
                  String var3 = var2.toLowerCase(Locale.ENGLISH).trim();
                  if (var3.contains("riseclient.com") || var3.contains("vantage")) {
                     a.a.f().oN();
                  }
               }

               Thread.sleep(5000L);
            }
         } catch (Throwable var4) {
            a.a.f().oN();
         }
      }).start();
      return false;
   }
}
