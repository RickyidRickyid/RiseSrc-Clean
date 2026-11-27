package net.minecraft.realms;

import net.minecraft.client.gui.cq;

public class k {
   private final cq dmk;

   public k(int var1, int var2, int var3, int var4, int var5) {
      this.dmk = new cq(var1, net.minecraft.client.d.BL().fontRendererObj, var2, var3, var4, var5);
   }

   public String Tz() {
      return this.dmk.getText();
   }

   public void tick() {
      this.dmk.GN();
   }

   public void bZ(boolean var1) {
      this.dmk.ah(var1);
   }

   public void cs(String var1) {
      this.dmk.bX(var1);
   }

   public void keyPressed(char var1, int var2) {
      this.dmk.f(var1, var2);
   }

   public boolean GV() {
      return this.dmk.GV();
   }

   public void mouseClicked(int var1, int var2, int var3) {
      this.dmk.mouseClicked(var1, var2, var3);
   }

   public void cj() {
      this.dmk.GR();
   }

   public void at(int var1) {
      this.dmk.bV(var1);
   }

   public void ca(boolean var1) {
      this.dmk.setEnabled(var1);
   }
}
