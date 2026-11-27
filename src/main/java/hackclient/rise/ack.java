package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.stream.Collectors;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import rip.vantage.commons.packet.impl.client.community.c;
import rip.vantage.commons.packet.impl.client.protection.e;
import rip.vantage.commons.packet.impl.server.community.a;
import rise.local.config.ConfigRuntime;

public final class ack implements ach, aeh {
   public agu scrollUtil = new agu();
   public static int axw = 10;
   public static boolean aCS;
   private act aCT = new act(Arrays.asList(new acs("", "Loading"), new acs("", "Loading"), new acs("", "Loading")), "Featured Configs");
   private act aCU = new act(Arrays.asList(new acs("", "Loading"), new acs("", "Loading"), new acs("", "Loading")), "Community Configs");
   private act aCV = new act(Arrays.asList(new acs("", ""), new acs("", ""), new acs("", "")), "Your Configs");
   private ArrayList<abn> aCW = new ArrayList<>();
   public act[] aCX = new act[]{this.aCT, this.aCV};
   private boolean aCY;
   private afq animation = new afq(afr.aJQ, 400L);
   @EventLink
   public final dk<es> aCZ = var1 -> {
      if (var1.de() instanceof a) {
         a var2 = (a)var1.de();
         JSONArray var3 = var2.aKN();
         this.aCU.clear();

         for (int var4 = 0; var4 < var3.length(); var4++) {
            JSONObject var5 = var3.getJSONObject(var4);
            String var6 = StringUtils.capitalize(var5.getString("a"));
            var5.getString("b");
            String var8 = var5.getString("c");
            this.aCU.add(new acs("Click to load", var6, () -> rip.vantage.network.core.a.aLC().aLL().sendMessage(new c(var8).aKl())));
         }
      }
   };

   public void b(int var1, int var2, float var3) {
      if (!this.aCY) {
         hackclient.rise.a.a.e().b(this);
         this.aCY = true;
      }

      ClickGUI var4 = this.v();
      Vector2f var5 = new Vector2f(this.v().pH().x, this.v().pH().y);
      Vector2f var6 = new Vector2f(this.v().pI().x, this.v().pI().y);
      if (var4.aBg > 0.99) {
      }

      aCS = true;

      for (act var10 : this.aCX) {
         var10.rq();
      }

      this.scrollUtil.F(aCS);
      var5.x = (float)((double)var5.x + var4.aAX.aBA + (double)axw);
      var5.y = (float)((double)var5.y + this.scrollUtil.un() + (double)axw);
      var6.x = (float)((double)var6.x + ((double)(-axw * 2) - var4.aAX.aBA));
      Vector2f var15 = new Vector2f(var6.x, 110.0F);
      RenderUtil.c((double)var5.x, (double)var5.y, (double)var15.x, (double)var15.y, 10.0, acg.aCI.Y(acg.aCI.qG().getAlpha() * 2));
      var5.y = var5.y + var15.y + (float)(axw * 2);

      for (act var11 : this.aCX) {
         try {
            var11.j(var5);
            var5.y = var5.y + (float)(axw * 2 + var11.getHeight());
         } catch (ConcurrentModificationException var14) {
         }
      }

      gc.ku.a(18, ge.kI).a("Your Scripts", (double)var5.x, (double)var5.y, Color.WHITE.getRGB());
      var5.y = var5.y + (float)axw + gc.ku.a(18, ge.kI).tZ();

      for (abn var20 : this.aCW) {
         var20.a(new Vector2d((double)var4.aAW.x + var4.aAX.aBA + 8.0, (double)var5.y), var1, var2, var3);
         var5.y = var5.y + var20.aoq.y + 7.0F;
      }

      double var18 = 7.0;
      double var22 = (double)(var4.pH().getX() + var4.pI().getX() - 4.0F);
      double var12 = (double)var4.pH().getY() + var18;
      this.scrollUtil.a(new Vector2d(var22, var12), (double)this.v().aoq.y - var18 * 2.0);
      this.scrollUtil.X(-((double)var5.y - this.scrollUtil.un() - (double)var4.aAW.y) + (double)var4.aoq.y - 7.0);
      if (var4.aBg > 0.99) {
      }
   }

   public void a(char var1, int var2) {
      for (abn var4 : this.aCW) {
         var4.b(var1, var2);
      }
   }

   public void f(int var1, int var2, int var3) {
      for (act var7 : this.aCX) {
         try {
            var7.f(var1, var2, var3);
         } catch (ConcurrentModificationException var9) {
            var9.printStackTrace();
         }
      }

      for (abn var11 : this.aCW) {
         var11.d(var1, var2, var3);
      }
   }

   public void pr() {
      for (abn var2 : this.aCW) {
         var2.qk();
      }
   }

   public void qJ() {
      for (abn var2 : this.aCW) {
         var2.ci();
      }
   }

   public void aT() {
      if (!this.aCY) {
         hackclient.rise.a.a.e().b(this);
         this.aCY = true;
      }

      for (act var4 : this.aCX) {
         var4.init();
      }

      hackclient.rise.a.a.p().update();
      this.aCV.clear();
      hackclient.rise.a.a.p().forEach(var1 -> this.aCV.add(new acs("Click to load", var1.getName(), var1::tN)));
      this.aCW = hackclient.rise.a.a
         .v()
         .pR()
         .stream()
         .filter(var0 -> var0.dm().getModuleInfo().category() == Category.lm)
         .collect(Collectors.toCollection(ArrayList::new));
      rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.a().aKl());
      new Thread(
            () -> {
               var var1 = this.qT();
               this.aCT.clear();
               var1.forEach(
                  var1x -> this.aCT
                        .add(
                           new acs(
                              "Click to load",
                              (String)var1x.wU(),
                              () -> rip.vantage.network.core.a.aLC()
                                    .aLL()
                                    .sendMessage(
                                       new e(
                                             ConfigRuntime.fetchUrl(
                                                "https://raw.githubusercontent.com/risellc/RiseOnlineConfigs/main/"
                                                   + ((String)var1x.wU()).toLowerCase()
                                                   + ".json"
                                             )
                                          )
                                          .aKl()
                                    )
                           )
                        )
               );
            }
         )
         .start();
   }

   @SuppressWarnings("unchecked")
   public ArrayList<aki<String, String, String>> qT() {
      return (ArrayList<aki<String, String, String>>)(ArrayList<?>)ConfigRuntime.featuredTuples();
   }

   @Generated
   public agu qP() {
      return this.scrollUtil;
   }

   @Generated
   public act qU() {
      return this.aCT;
   }

   @Generated
   public act qV() {
      return this.aCU;
   }

   @Generated
   public act qW() {
      return this.aCV;
   }

   @Generated
   public ArrayList<abn> qX() {
      return this.aCW;
   }

   @Generated
   public act[] qY() {
      return this.aCX;
   }

   @Generated
   public boolean qZ() {
      return this.aCY;
   }

   @Generated
   public afq nn() {
      return this.animation;
   }

   @Generated
   public dk<es> ra() {
      return this.aCZ;
   }

   @Generated
   public void a(agu var1) {
      this.scrollUtil = var1;
   }

   @Generated
   public void a(act var1) {
      this.aCT = var1;
   }

   @Generated
   public void b(act var1) {
      this.aCU = var1;
   }

   @Generated
   public void c(act var1) {
      this.aCV = var1;
   }

   @Generated
   public void c(ArrayList<abn> var1) {
      this.aCW = var1;
   }

   @Generated
   public void a(act[] var1) {
      this.aCX = var1;
   }

   @Generated
   public void A(boolean var1) {
      this.aCY = var1;
   }

   @Generated
   public void a(afq var1) {
      this.animation = var1;
   }
}
