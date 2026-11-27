package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import org.apache.commons.lang3.StringUtils;

public final class aec extends ado {
   private final Pattern aFY = Pattern.compile(
      "((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))"
   );
   private final Pattern aFZ = Pattern.compile("([1-9][0-9]{0,3}|[1-5][0-9]{4}|6[0-4][0-9]{3}|65[0-4][0-9]{2}|655[0-2][0-9]|6553[0-5])");
   private final List<net.minecraft.client.multiplayer.f> aGa = new ArrayList<>();
   private ThreadPoolExecutor aGb = null;
   private boolean LN;
   private net.minecraft.client.gui.cq aGc;
   private net.minecraft.client.gui.cq aGd;
   private net.minecraft.client.gui.cq aGe;

   private void kw_if() {
      this.buttonList.get(0).displayString = "Stop";
      String[] var3 = this.aGc.getText().split("-");
      if (this.aFY.matcher(var3[0]).matches()) {
         aed var1 = new aed(var3[0]);
         aed var2 = new aed(var3[0]);
         if (var3.length > 1) {
            Matcher var4 = this.aFY.matcher(var3[1]);
            if (!var4.matches()) {
               this.stop();
               return;
            }

            var2 = new aed(var3[1]);
         }

         String[] var6 = this.aGd.getText().split("-");
         Matcher var7 = this.aFZ.matcher(var6[0]);
         if (var7.matches()) {
            int var10 = Integer.parseInt(var6[0]);
            int var5 = Integer.parseInt(var6[0]);
            if (var6.length > 1) {
               Matcher var8 = this.aFZ.matcher(var6[1]);
               if (!var8.matches()) {
                  this.stop();
                  return;
               }

               var5 = Integer.parseInt(var6[1]);
            }

            String var11 = this.aGe.getText();
            if (!StringUtils.isNumeric(var11)) {
               this.stop();
            } else {
               int var9 = Integer.parseInt(var11);
               this.aGb = (ThreadPoolExecutor)Executors.newFixedThreadPool(var9);
               System.out.println("Started with " + var9 + " threads");
               this.aGa.clear();
               this.LN = false;
               this.a(aed.a(var1, var2), aed.b(var1, var2), Math.min(var10, var5), Math.max(var10, var5));
            }
         } else {
            this.stop();
         }
      } else {
         this.stop();
      }
   }

   private void a(aed var1, aed var2, int var3, int var4) {
      aed var5 = new aed(var1.se(), var1.sf(), var1.sg(), var1.sh());

      for (int var6 = 0; var6 < 4; var6++) {
         for (int var7 = var1.ai(var6); var7 <= var2.ai(var6); var7++) {
            var5.l(var6, var7);
            aed var8 = new aed(var5.ai(0), var5.ai(1), var5.ai(2), var5.ai(3));

            for (int var9 = var3; var9 <= var4; var9++) {
               int var10 = var9;
               this.aGb.execute(() -> {
                  if (!this.LN) {
                     System.out.println("CHECKING " + var8 + ":" + var10);
                     net.minecraft.client.multiplayer.f var5x = ahm.d(var8.toString(), var10, 500);
                     if (var5x != null) {
                        this.aGa.add(var5x);
                     }

                     if (var8.toString().equals(var2.toString()) && var10 == var4) {
                        this.stop();
                     }
                  }
               });
            }
         }
      }
   }

   private void stop() {
      this.aGa.removeIf(var0 -> var0.bHg == null);
      System.out.println(this.aGa.size() + " servers found");

      for (net.minecraft.client.multiplayer.f var2 : this.aGa) {
         net.minecraft.client.gui.aq.bts = true;
         net.minecraft.client.gui.aq.btf.Iv();
         net.minecraft.client.gui.aq.btf.e(var2);
         net.minecraft.client.gui.aq.btf.Iw();
      }

      this.buttonList.get(0).displayString = "Start";
      this.LN = true;
   }

   @Override
   public void updateScreen() {
      this.aGc.GN();
      this.aGd.GN();
      this.aGe.GN();
   }

   @Override
   public void initGui() {
      this.aGc = new net.minecraft.client.gui.cq(0, this.fontRendererObj, this.width / 2 - 100, 56, 200, 20);
      this.aGc.bV(31);
      this.aGc.ah(true);
      this.aGc.bX("1.1.1.1-255.255.255.255");
      this.aGd = new net.minecraft.client.gui.cq(1, this.fontRendererObj, this.width / 2 - 100, 96, 200, 20);
      this.aGd.bV(11);
      this.aGd.bX("1-25565");
      this.aGe = new net.minecraft.client.gui.cq(2, this.fontRendererObj, this.width / 2 - 100, 136, 200, 20);
      this.aGe.bV(4);
      this.aGe.bX("128");
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + 12, "Start"));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 96 + 12 + 20 + 4, I18n.b("gui.done")));
      super.initGui();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      switch (var1.id) {
         case 0:
            String var2 = this.buttonList.get(0).displayString;
            byte var3 = -1;
            label24:
            switch (var2.hashCode()) {
               case 2587682:
                  if (!var2.equals("Stop")) {
                     return;
                  }

                  var3 = 1;
               default:
                  switch (var3) {
                     case 0:
                        break label24;
                     case 1:
                        this.stop();
                        return;
                     default:
                        return;
                  }
               case 80204866:
                  if (!var2.equals("Start")) {
                     return;
                  }

                  boolean var4 = false;
            }

            this.kw_if();
            break;
         case 1:
            aHu.a(new net.minecraft.client.gui.aq(new aeb()));
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      this.aGc.f(var1, var2);
      this.aGd.f(var1, var2);
      this.aGe.f(var1, var2);
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.aGc.mouseClicked(var1, var2, var3);
      this.aGd.mouseClicked(var1, var2, var3);
      this.aGe.mouseClicked(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawString(this.fontRendererObj, "IP Range", this.width / 2 - 100, 40, 10526880);
      this.drawString(this.fontRendererObj, "Port Range", this.width / 2 - 100, 82, 10526880);
      this.drawString(this.fontRendererObj, "Threads", this.width / 2 - 100, 122, 10526880);
      this.aGc.GR();
      this.aGd.GR();
      this.aGe.GR();
      super.drawScreen(var1, var2, var3);
   }
}
