package hackclient.rise;

public class hi {
   public final aej<net.minecraft.util.cw<Vector2f, Vector3d>> rj = new aej<>(10);

   public void a(Vector2f var1, Vector3d var2, int var3) {
      if (var3 >= this.rj.size()) {
         for (int var4 = 0; var4 < var3 - this.rj.size(); var4++) {
            this.rj.add(null);
         }

         this.rj.add(new net.minecraft.util.cw<>(var1, var2));
      }
   }

   public Vector2f gA() {
      net.minecraft.client.d var1 = net.minecraft.client.d.BL();
      net.minecraft.util.cw var2 = this.rj.getFirst();
      this.rj.removeFirst();
      Vector2f var3 = (Vector2f)var2.wU();
      Vector3d var4 = (Vector3d)var2.wV();
      double var5 = Math.hypot(var4.getX(), var4.getZ());
      float var7 = (float)(net.minecraft.util.bt.z(var4.getZ(), var4.getX()) * 180.0F / (float)Math.PI) - 90.0F;
      float var8 = (float)(-(net.minecraft.util.bt.z(var4.getY(), var5) * 180.0F / (float)Math.PI));
      Vector2f var9 = new Vector2f(var7, var8);
      Vector2f var10 = new Vector2f(var9.getX() + var3.getX(), net.minecraft.util.bt.I(var9.getY(), -90.0F, 90.0F));
      return new Vector2f(net.minecraft.util.bt.bN(var10.getX() - var1.bki.pn), var10.getY() - var1.bki.po);
   }
}
