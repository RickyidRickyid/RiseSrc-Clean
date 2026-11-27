package hackclient.rise;

import java.net.URLEncoder;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.minecraft.util.s;
import net.minecraft.util.v;
import org.json.JSONArray;

@gm(
   aliases = {"module.other.translator.name"},
   description = "Translates your chat, might not work with some VPNs",
   category = Category.RENDER
)
public class TranslatorModule extends gj {
   Executor acg = Executors.newFixedThreadPool(1);
   private final BooleanModeValue ach = new BooleanModeValue("Mode", this).add(new SubMode("Delay")).add(new SubMode("Resend")).cr("Delay");
   @EventLink
   public final dk<Event_fi> aci = var1 -> {
      if (aHu.bkd != null && aHu.bki != null) {
         if (var1.ds() instanceof net.minecraft.network.play.server.c var3) {
            net.minecraft.util.ba var4 = var3.Ey();
            String var5 = var4.getFormattedText();
            if (var5.contains("\n")) {
               return;
            }

            String var6 = this.ach.xq().getName();
            byte var7 = -1;
            label28:
            switch (var6.hashCode()) {
               case -1850574757:
                  if (!var6.equals("Resend")) {
                     return;
                  }

                  var7 = 1;
               default:
                  switch (var7) {
                     case 0:
                        break label28;
                     case 1:
                        this.U(var5);
                        return;
                     default:
                        return;
                  }
               case 65915235:
                  if (!var6.equals("Delay")) {
                     return;
                  }

                  boolean var8 = false;
            }

            var1.cF();
            this.U(var5);
         }
      }
   };

   public void U(String var1) {
      this.acg
         .execute(
            () -> {
               JSONArray var2 = new JSONArray(
                  aem.t("https://translate.googleapis.com/translate_a/single?client=gtx&sl=auto&tl=en&dt=t&q=" + URLEncoder.encode(var1), "GET")
               );
               String var3 = var2.getJSONArray(0).getJSONArray(0).getString(0);
               s var4 = new s(var3);
               String var5 = new Locale(var2.getString(2)).getDisplayLanguage(Locale.ENGLISH);
               if (!var3.equals(var1)) {
                  var4.gc(" ");
                  s var6 = new s(this.sj().sr() + "[T]");
                  v var7 = new v();
                  var7.a(new net.minecraft.event.c(net.minecraft.event.d.cOk, new s("Translated from " + var5 + "\n" + var1)));
                  var6.a(var7);
                  var4.n(var6);
               }

               aHu.bki.a(var4);
            }
         );
   }
}
