package hackclient.rise;

import org.lwjgl.input.Mouse;

@gm(
   aliases = {"module.ghost.guiclicker.name"},
   description = "module.ghost.guiclicker.description",
   category = Category.GHOST
)
public class GuiClickerModule extends gj {
   public int Bj;
   @EventLink
   public final dk<ej> Bk = var1 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.i var2) {
         int var3 = Mouse.getEventX() * var2.width / aHu.bjX;
         int var4 = var2.height - Mouse.getEventY() * var2.height / aHu.bjY - 1;

         try {
            if (Mouse.isButtonDown(0)) {
               this.Bj++;
               if (this.Bj > 2 && Math.random() > 0.1) {
                  var2.mouseClicked(var3, var4, 0);
               }
            } else if (Mouse.isButtonDown(1)) {
               this.Bj++;
               if (this.Bj > 2 && Math.random() > 0.1) {
                  var2.mouseClicked(var3, var4, 1);
               }
            } else {
               this.Bj = 0;
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   };
}
