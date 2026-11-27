package hackclient.rise;

public final class ScreenResizeEvent implements Event {
   private final int width;
   private final int height;

   public ScreenResizeEvent(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }
}
