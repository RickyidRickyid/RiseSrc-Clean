package net.minecraft.realms;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldRenderer$State;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class e {
   private WorldRenderer dlK;

   public e(WorldRenderer var1) {
      this.dlK = var1;
   }

   public e c(WorldRenderer var1) {
      this.dlK = var1;
      return this;
   }

   public void z(float var1, float var2, float var3) {
      this.dlK.l(var1, var2, var3);
   }

   public void gM(int var1) {
      this.dlK.dm(var1);
   }

   public ByteBuffer akz() {
      return this.dlK.Mm();
   }

   public void A(float var1, float var2, float var3) {
      this.dlK.m(var1, var2, var3);
   }

   public int Mp() {
      return this.dlK.Mp();
   }

   public void Y(double var1, double var3, double var5) {
      this.dlK.I(var1, var3, var5);
   }

   public void c(WorldRenderer$State var1) {
      this.dlK.a(var1);
   }

   public void Mj() {
      this.dlK.Mj();
   }

   public e B(float var1, float var2, float var3) {
      return this.c(this.dlK.n(var1, var2, var3));
   }

   public void wJ() {
      this.dlK.Ml();
   }

   public void a(int var1, VertexFormat var2) {
      this.dlK.a(var1, var2);
   }

   public e v(int var1, int var2, int var3, int var4) {
      return this.c(this.dlK.s(var1, var2, var3, var4));
   }

   public void w(int var1, int var2, int var3, int var4) {
      this.dlK.q(var1, var2, var3, var4);
   }

   public void Z(double var1, double var3, double var5) {
      this.dlK.G(var1, var3, var5);
   }

   public void c(float var1, float var2, float var3, int var4) {
      this.dlK.b(var1, var2, var3, var4);
   }

   public e m(float var1, float var2, float var3, float var4) {
      return this.c(this.dlK.g(var1, var2, var3, var4));
   }

   public w akA() {
      return new w(this.dlK.Mn());
   }

   public void d(float var1, float var2, float var3, int var4) {
      this.dlK.a(var1, var2, var3, var4);
   }

   public e aA(int var1, int var2) {
      return this.c(this.dlK.ac(var1, var2));
   }

   public void j(int[] var1) {
      this.dlK.c(var1);
   }

   public e v(double var1, double var3) {
      return this.c(this.dlK.s(var1, var3));
   }

   public int Mo() {
      return this.dlK.Mo();
   }

   public void clear() {
      this.dlK.aX();
   }

   public e aa(double var1, double var3, double var5) {
      return this.c(this.dlK.H(var1, var3, var5));
   }

   public void C(float var1, float var2, float var3) {
      this.dlK.o(var1, var2, var3);
   }

   public void akB() {
      this.dlK.Mi();
   }
}
