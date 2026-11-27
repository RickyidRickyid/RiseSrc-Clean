package hackclient.rise;

import lombok.Generated;

public enum Category {
   lf("category.search", gc.kx.o(17), "U", 1, new acp()),
   lg("category.combat", gc.kw.o(17), "a", 2, new acj()),
   lh("category.movement", gc.kw.o(17), "b", 3, new acj()),
   li("category.player", gc.kw.o(17), "c", 4, new acj()),
   lj("category.render", gc.kw.o(17), "g", 5, new acj()),
   lk("category.exploit", gc.kw.o(17), "a", 6, new acj()),
   ll("category.ghost", gc.kw.o(17), "f", 7, new acj()),
   lm("category.script", gc.kx.o(17), "m", 7, new ack()),
   ln("category.themes", gc.kx.o(17), "U", 10, new acq()),
   lo("category.language", gc.kx.o(17), "U", 10, new aco());

   private final String lp;
   private final String lq;
   private final int lr;
   private final agm ls;
   public final ach lt;
   private static final Category[] lu = eg();

   private Category(String var3, agm var4, String var5, int var6, ach var7) {
      this.lp = var3;
      this.lq = var5;
      this.lr = var6;
      this.lt = var7;
      this.ls = var4;
   }

   @Generated
   public String ec() {
      return this.lq;
   }

   @Generated
   public agm ed() {
      return this.ls;
   }

   @Generated
   public ach ee() {
      return this.lt;
   }

   @Generated
   public String getName() {
      return this.lp;
   }

   @Generated
   public int ef() {
      return this.lr;
   }

   private static Category[] eg() {
      return new Category[]{lf, lg, lh, li, lj, lk, ll, lm, ln, lo};
   }
}
