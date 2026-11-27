package hackclient.rise;

public final class bi extends am {
   public static String dx;
   public static int dy;
   @EventLink
   public final dk<ChatInputEvent> dz = var0 -> {
      dx = var0.getIp();
      dy = var0.getPort();
   };
}
