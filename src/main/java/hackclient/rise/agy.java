package hackclient.rise;

import com.google.common.hash.HashCode;
import com.google.common.hash.Hashing;
import com.google.common.io.ByteSource;
import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;

public class agy {
   public static String uI() {
      try {
         File var0 = new File(aeq.sH());
         ByteSource var1 = Files.asByteSource(var0);
         HashCode var2 = var1.hash(Hashing.md5());
         return var2.toString();
      } catch (IOException var4) {
         var4.printStackTrace();
         return "";
      } catch (Exception var5) {
         throw new RuntimeException(var5);
      }
   }
}
