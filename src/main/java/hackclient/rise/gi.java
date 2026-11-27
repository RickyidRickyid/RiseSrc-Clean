package hackclient.rise;

import lombok.Generated;

public enum gi {
   la(null),
   lb(ajs.class),
   lc(aju.class);

   private final Class<?> ld;
   private static final gi[] le = eb();

   @Generated
   private gi(Class<?> var3) {
      this.ld = var3;
   }

   @Generated
   public Class<?> ea() {
      return this.ld;
   }

   private static gi[] eb() {
      return new gi[]{la, lb, lc};
   }
}
