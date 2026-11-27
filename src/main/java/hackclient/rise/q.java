package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.lwjgl.input.Keyboard;

public class q {
   @EventLink(
      cH = 0
   )
   public final dk<Event_dx> bl = var1 -> {
      if (!var1.isCancelled()) {
         if (var1.cO() == 25 && net.minecraft.client.gui.bp.isCtrlKeyDown() && net.minecraft.client.gui.bp.isShiftKeyDown()) {
            if (Keyboard.isRepeatEvent()) {
               var1.cF();
            } else {
               boolean var2 = ahh.vk();
               if (net.minecraft.client.d.BL() != null && net.minecraft.client.d.BL().bkd != null && net.minecraft.client.d.BL().bki != null) {
                  cg.a(aho.cf("module.render.chat.pinyin_ime"), aho.cf(var2 ? "ui.chat.pinyin_ime.hint.on" : "ui.chat.pinyin_ime.hint.off"), 1500);
               }

               var1.cF();
            }
         } else if (var1.cQ() == null) {
            this.aP().stream().filter(var1x -> var1x.getKey() == var1.cO()).forEach(p::onKey);
         }
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_dy> bm = var1 -> {
      if (net.minecraft.client.d.BL().bkp == null) {
         int var2 = var1.cW() - 100;
         this.aP().stream().filter(var1x -> var1x.getKey() == var2).forEach(p::onKey);
      }
   };

   public void init() {
      a.a.e().b(this);
   }

   public List<p> aP() {
      ArrayList var1 = new ArrayList();
      var1.addAll(a.a.g().eh());
      var1.addAll(a.a.p());
      return var1;
   }

   public <T extends p> T a(String var1) {
      return (T)this.aP()
         .stream()
         .filter(var1x -> Arrays.stream(var1x.getAliases()).anyMatch(var1xx -> var1xx.replace(" ", "").equalsIgnoreCase(var1.replace(" ", ""))))
         .findAny()
         .orElse(null);
   }
}
