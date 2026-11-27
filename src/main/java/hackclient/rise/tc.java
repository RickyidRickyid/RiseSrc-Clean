package hackclient.rise;

import java.util.Optional;
import java.util.function.Supplier;

public enum tc {
   acu(() -> (double)sz.acm.jN().getId()),
   acv(() -> sz.acm.jN().iE()),
   acw(() -> sz.acm.jN().iF()),
   acx(() -> sz.acm.jN().iG()),
   acy(() -> sz.acm.jN().iH()),
   acz(() -> sz.acm.jN().iI()),
   acA(() -> sz.acn.jN().iE()),
   acB(() -> sz.acn.jN().iF()),
   acC(() -> sz.acn.jN().iG()),
   acD(() -> sz.acn.jN().iH()),
   acE(() -> sz.acn.jN().iI()),
   acF(() -> tb.acp.a(sz.acm.jN().iE(), sz.acn.jN().iE())),
   acG(() -> tb.acp.a(sz.acm.jN().iF(), sz.acn.jN().iF())),
   acH(() -> tb.acp.a(sz.acm.jN().iG(), sz.acn.jN().iG())),
   acI(() -> (double)ajj.c(new Vector3d(sz.acm.jN().iE(), 0.0, sz.acm.jN().iG()), new Vector3d(sz.acn.jN().iE(), 0.0, sz.acn.jN().iG())).getX()),
   acJ(
      () -> (double)ajj.c(
               new Vector3d(sz.acm.jN().iE(), sz.acm.jN().iF(), sz.acm.jN().iG()), new Vector3d(sz.acn.jN().iE(), sz.acn.jN().iF(), sz.acn.jN().iG())
            )
            .getY()
   ),
   acK(() -> sz.acm.jN().iE() - sz.acm.get(1).iE()),
   acL(() -> sz.acm.jN().iF() - sz.acm.get(1).iF()),
   acM(() -> sz.acm.jN().iG() - sz.acm.get(1).iG()),
   acN(() -> tb.acr.a(sz.acm.jN().iH(), sz.acm.get(1).iH())),
   acO(() -> tb.acp.a(sz.acm.jN().iI(), sz.acm.get(1).iI())),
   acP(() -> tb.acr.a(sz.acm.jN().iH(), acI.iL())),
   acQ(() -> acP.u(true)),
   acR(() -> tb.acp.a(sz.acm.jN().iI(), acJ.iL())),
   acS(() -> acR.u(true)),
   acT(() -> tb.acq.a(sz.acn.jN().iE() - sz.acm.jN().iE(), sz.acn.jN().iG() - sz.acm.jN().iG())),
   acU(() -> tb.acp.a(sz.acn.jN().iF(), sz.acm.jN().iF())),
   acV(() -> acT.iL() - tb.acq.a(sz.acn.jN().iE() - sz.acm.get(1).iE(), sz.acn.jN().iG() - sz.acm.get(1).iG())),
   acW(() -> acV.u(true)),
   acX(() -> tb.acp.a(tb.acp.a(sz.acn.jN().iF(), sz.acm.get(1).iF()), acU.iL())),
   acY(() -> acX.u(true)),
   acZ(() -> net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(acP.iL(), acR.iL())))),
   ada(() -> tb.acr.a(acI.iL(), acI.C(1))),
   adb(() -> tb.acp.a(acJ.iL(), acJ.C(1))),
   adc(() -> tb.acq.a(tb.acp.a(sz.acm.jN().iE(), sz.acm.get(1).iE()), tb.acp.a(sz.acm.jN().iG(), sz.acm.get(1).iG()))),
   add(() -> (double)(net.minecraft.util.bt.bN((float)(360.0 - Math.atan2(acK.iL(), acM.iL()) * (180.0 / Math.PI) - 180.0)) + 180.0F)),
   ade(() -> Math.min(Math.abs(tb.acr.a(sz.acm.jN().iH(), add.iL() - 90.0)), Math.abs(tb.acr.a(sz.acm.jN().iH(), add.iL() + 90.0))) / 90.0 * 100.0),
   adf(() -> adc.iL() * ade.iL() / 100.0 * (double)(Math.abs(tb.acr.a(sz.acm.jN().iH(), add.iL())) > 90.0 ? -1 : 1)),
   adg(() -> adc.iL() * (1.0 - ade.iL() / 100.0) * (double)(Math.abs(tb.acr.a(sz.acm.jN().iH() + 90.0, add.iL())) > 90.0 ? -1 : 1)),
   adh(() -> adf.u(true)),
   adi(() -> adg.u(true)),
   adj(
      () -> tb.acr
            .a(
               acI.iL(),
               (double)ajj.c(
                     new Vector3d(sz.acm.get(1).iE(), sz.acm.get(1).iF(), sz.acm.get(1).iG()),
                     new Vector3d(sz.acn.jN().iE(), sz.acn.jN().iF(), sz.acn.jN().iG())
                  )
                  .getX()
            )
   ),
   adk(() -> adj.u(true)),
   adl(
      () -> tb.acp
            .a(
               acJ.iL(),
               (double)ajj.c(
                     new Vector3d(sz.acm.get(1).iE(), sz.acm.get(1).iF(), sz.acm.get(1).iG()),
                     new Vector3d(sz.acn.jN().iE(), sz.acn.jN().iF(), sz.acn.jN().iG())
                  )
                  .getY()
            )
   ),
   adm(() -> adl.u(true) * -1.0),
   adn(() -> tb.acq.a(acN.iL(), acO.iL())),
   ado(() -> tb.acq.a(acP.iL(), acR.iL())),
   adp(() -> tb.acp.a(ado.iL(), ado.C(1))),
   adq(
      () -> tb.acp
            .a(
               ado.iL(),
               tb.acq
                  .a(
                     tb.acr
                        .a(
                           sz.acm.get(1).iH(),
                           (double)ajj.c(new Vector3d(sz.acm.get(1).iE(), 0.0, sz.acm.get(1).iG()), new Vector3d(sz.acn.jN().iE(), 0.0, sz.acn.jN().iG()))
                              .getX()
                        ),
                     tb.acp
                        .a(
                           sz.acm.get(1).iI(),
                           (double)ajj.c(
                                 new Vector3d(sz.acm.get(1).iE(), sz.acm.get(1).iF(), sz.acm.get(1).iG()),
                                 new Vector3d(sz.acn.jN().iE(), sz.acn.jN().iF(), sz.acn.jN().iG())
                              )
                              .getY()
                        )
                  )
            )
   ),
   adr(() -> adq.u(true) * -1.0),
   ads(() -> (double)(sz.acm.jN().iJ() ? 1 : 0)),
   adt(() -> {
      var var0 = sz.acm.stream().filter(var0x -> var0x.iJ()).findFirst();
      return (double)var0.<Integer>map(var0x -> sz.acm.size() - sz.acm.indexOf(var0x) - 1).orElse(sz.acm.sC()).intValue();
   });

   private final Supplier<Double> adu;
   private static final tc[] adv = jM();

   private tc(Supplier<Double> var3) {
      this.adu = var3;
   }

   public Double iL() {
      return this.adu.get();
   }

   public Double C(int var1) {
      return this.d(var1, false);
   }

   public Double u(boolean var1) {
      return this.d(0, var1);
   }

   public Double d(int var1, boolean var2) {
      td var3 = sz.acm.jO();
      td var4 = sz.acn.jO();
      if (var2) {
         sz.acm = var4;
         sz.acn = var3;
      }

      for (int var5 = 0; var5 < var1; var5++) {
         sz.acm.removeLast();
         sz.acn.removeLast();
      }

      Double var6 = this.adu.get();
      sz.acm = var3;
      sz.acn = var4;
      return var6;
   }

   private static tc[] jM() {
      return new tc[]{
         acu,
         acv,
         acw,
         acx,
         acy,
         acz,
         acA,
         acB,
         acC,
         acD,
         acE,
         acF,
         acG,
         acH,
         acI,
         acJ,
         acK,
         acL,
         acM,
         acN,
         acO,
         acP,
         acQ,
         acR,
         acS,
         acT,
         acU,
         acV,
         acW,
         acX,
         acY,
         acZ,
         ada,
         adb,
         adc,
         add,
         ade,
         adf,
         adg,
         adh,
         adi,
         adj,
         adk,
         adl,
         adm,
         adn,
         ado,
         adp,
         adq,
         adr,
         ads,
         adt
      };
   }
}
