package hackclient.rise;

public final class ahh {
   private static volatile boolean aNo = false;
   private static volatile boolean enabled = false;
   private static volatile int aNp = 0;

   private ahh() {
   }

   public static boolean isEnabled() {
      return aNo && enabled;
   }

   public static int vj() {
      return aNp;
   }

   public static void L(boolean var0) {
      aNo = var0;
      if (!var0) {
         enabled = false;
         aNp++;
      }
   }

   public static void setEnabled(boolean var0) {
      if (!aNo) {
         enabled = false;
         aNp++;
      } else {
         if (enabled != var0) {
            enabled = var0;
            aNp++;
         }
      }
   }

   public static boolean vk() {
      if (!aNo) {
         setEnabled(false);
         return false;
      } else {
         setEnabled(!enabled);
         return isEnabled();
      }
   }
}
