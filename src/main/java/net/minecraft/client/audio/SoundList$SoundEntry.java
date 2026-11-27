package net.minecraft.client.audio;

public class SoundList$SoundEntry {
   private String gK;
   private float aWm = 1.0F;
   private float ha = 1.0F;
   private int bmu = 1;
   private SoundList$SoundEntry$Type bmP = SoundList$SoundEntry$Type.bmR;
   private boolean bmQ = false;

   public String Dr() {
      return this.gK;
   }

   public void cF(String var1) {
      this.gK = var1;
   }

   public float Ds() {
      return this.aWm;
   }

   public void M(float var1) {
      this.aWm = var1;
   }

   public float Dt() {
      return this.ha;
   }

   public void N(float var1) {
      this.ha = var1;
   }

   public int Du() {
      return this.bmu;
   }

   public void by(int var1) {
      this.bmu = var1;
   }

   public SoundList$SoundEntry$Type Dv() {
      return this.bmP;
   }

   public void a(SoundList$SoundEntry$Type var1) {
      this.bmP = var1;
   }

   public boolean Dw() {
      return this.bmQ;
   }

   public void U(boolean var1) {
      this.bmQ = var1;
   }
}
