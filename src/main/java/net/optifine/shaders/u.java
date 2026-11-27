package net.optifine.shaders;

public enum u {
   eze(""),
   ezf("shadow"),
   ezg("gbuffers"),
   ezh("deferred"),
   ezi("composite");

   private final String ezj;

   private u(String var3) {
      this.ezj = var3;
   }

   public String getName() {
      return this.ezj;
   }
}
