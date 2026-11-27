package hackclient.rise;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileWriter;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;

@gm(
   aliases = {"Data"},
   description = "module.other.irc.description",
   category = Category.PLAYER
)
public final class DataModule extends gj {
   private File WJ;
   private FileWriter WK;
   private rip.vantage.commons.util.time.a WL = new rip.vantage.commons.util.time.a();
   private Entity by;
   private Vector3d WM = new Vector3d(0.0, 0.0, 0.0);
   private Vector3d WN = new Vector3d(0.0, 0.0, 0.0);
   private Vector2f WO = new Vector2f(0.0F, 0.0F);
   private Vector2f WP = new Vector2f(0.0F, 0.0F);
   private Vector2f WQ = new Vector2f(0.0F, 0.0F);
   private double WR;
   @EventLink
   public final dk<Event_eh> WS = var1 -> {
      try {
      this.by = bv.e(16.0);
      if (this.by == null) {
         this.WL.aX();
      } else {
         net.minecraft.client.entity.c var2 = aHu.bki;
         JsonObject var3 = new JsonObject();
         Vector2f var4 = this.s(this.by);
         Vector2f var5 = new Vector2f(net.minecraft.util.bt.bN(var4.getX() - aHu.bki.pn), var4.getY() - aHu.bki.po);
         var3.add("playerOffsetYaw", JsonParser.parseString(Double.toString((double)var5.getX())));
         var3.add("playerOffsetPitch", JsonParser.parseString(Double.toString((double)var5.getY())));
         Vector2f var6 = this.a(this.by, var2);
         Vector2f var7 = new Vector2f(net.minecraft.util.bt.bN(var6.getX() - this.by.pn), var6.getY() - this.by.po);
         var3.add("targetOffsetYaw", JsonParser.parseString(Double.toString((double)var7.getX())));
         var3.add("targetOffsetPitch", JsonParser.parseString(Double.toString((double)var7.getY())));
         double var8 = (double)var2.T(this.by);
         var3.add("distance", JsonParser.parseString(Double.toString(var8)));
         double var10 = ahr.d(var2.aTq, var2.gX, var2.aTs, this.by.gW, var2.gX, this.by.gY) - ahr.d(var2.gW, var2.gX, var2.gY, this.by.gW, var2.gX, this.by.gY);
         var3.add("playerDeltaHorizontalDistance", JsonParser.parseString(Double.toString(var10)));
         System.out.println("Data " + var10);
         double var12 = var2.aTr - this.by.gX - (var2.gX - this.by.gX);
         var3.add("playerDeltaVerticalDistance", JsonParser.parseString(Double.toString(var12)));
         double var14 = ahr.d(this.WM.getX(), this.by.gX, this.WM.getZ(), var2.gW, this.by.gX, var2.gY)
            - ahr.d(this.by.gW, this.by.gX, this.by.gY, var2.gW, this.by.gX, var2.gY);
         var3.add("enemyDeltaHorizontalDistance", JsonParser.parseString(Double.toString(var14)));
         double var16 = this.WM.getY() - var2.gX - (this.by.gX - var2.gX);
         var3.add("enemyDeltaVerticalDistance", JsonParser.parseString(Double.toString(var16)));
         double var18 = Math.sqrt(Math.pow(var14, 2.0) + Math.pow(var16, 2.0));
         var3.add("enemyOffsetDistance", JsonParser.parseString(Double.toString(var18)));
         double var20 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2((double)var5.getX(), (double)var5.getY())));
         var3.add("twoDimensionalAngleToTarget", JsonParser.parseString(Double.toString(var20)));
         double var10000 = this.by.gW - var2.gW;
         double var24 = this.by.gX - var2.gX;
         var3.add("distancey", JsonParser.parseString(Double.toString(var24)));
         var10000 = this.by.gY - var2.gY;
         double var28 = var2.gW - this.WN.getX();
         double var30 = var2.gX - this.WN.getY();
         double var32 = var2.gY - this.WN.getZ();
         Math.sqrt(var28 * var28 + var30 * var30 + var32 * var32);
         double var36 = this.by.gW - this.WM.getX();
         double var38 = this.by.gX - this.WM.getY();
         double var40 = this.by.gY - this.WM.getZ();
         Math.sqrt(var36 * var36 + var38 * var38 + var40 * var40);
         double var44 = (double)ajj.a(this.s(this.by), new Vector2f(this.WO.getX(), 0.0F), 999999.0).getX();
         var44 = Double.isNaN(var44) ? 0.0 : var44;
         var3.add("deltaHorizontalAngle", JsonParser.parseString(Double.toString(var44)));
         double var46 = (double)(this.s(this.by).getY() - this.WO.getY());
         var3.add("deltaVerticalAngle", JsonParser.parseString(Double.toString(var46)));
         double var48 = (double)(net.minecraft.util.bt.bN((float)(360.0 - Math.atan2(var28, var32) * (180.0 / Math.PI) - 180.0)) + 180.0F);
         var10000 = Math.atan2(var38, ait.speed()) * (180.0 / Math.PI);
         double var52 = net.minecraft.util.bt.aM(360.0 - Math.atan2(var36, var40) * (180.0 / Math.PI) - 180.0) + 180.0;
         double var54 = net.minecraft.util.bt.aM((double)var2.pn - var48);
         double var56 = net.minecraft.util.bt.aM((double)this.by.pn - var52);
         double var58 = Math.abs(var54) > 90.0 ? 90.0 - Math.abs(var54) % 90.0 : Math.abs(var54) % 90.0;
         double var60 = (1.0 - net.minecraft.util.bt.aj(var58 / 90.0, 0.0, 1.0)) * (double)(Math.abs(var54) > 90.0 ? -1 : 1);
         double var62 = ait.speed() * var60;
         double var64 = ait.speed() * (1.0 - Math.abs(var60)) * (double)(var54 < 0.0 ? -1 : 1);
         var3.add("forwardVelocityPlayer", JsonParser.parseString(Double.toString(var62)));
         var3.add("lateralVelocityPlayer", JsonParser.parseString(Double.toString(var64)));
         var3.add("verticalVelocityPlayer", JsonParser.parseString(Double.toString(var30)));
         var3.add("verticalVelocityTarget", JsonParser.parseString(Double.toString(var38)));
         double var66 = Math.sqrt(var36 * var36 + var40 * var40);
         double var68 = Math.abs(var56) > 90.0 ? 90.0 - Math.abs(var56) % 90.0 : Math.abs(var56) % 90.0;
         double var70 = (1.0 - net.minecraft.util.bt.aj(var68 / 90.0, 0.0, 1.0)) * (double)(Math.abs(var56) > 90.0 ? -1 : 1);
         double var72 = var66 * var70;
         double var74 = var66 * (1.0 - Math.abs(var70)) * (double)(var56 < 0.0 ? -1 : 1);
         var3.add("forwardVelocityTarget", JsonParser.parseString(Double.toString(var72)));
         var3.add("lateralVelocityTarget", JsonParser.parseString(Double.toString(var74)));
         double var76 = net.minecraft.util.bt.aM(
            (double)(
               ajj.c(new Vector3d(var2.gW, var2.gX, var2.gY), new Vector3d(this.by.gW, var2.gX, this.by.gY)).getX()
                  - ajj.c(new Vector3d(var2.aTq, var2.gX, var2.aTs), new Vector3d(this.by.gW, var2.gX, this.by.gY)).getX()
            )
         );
         var3.add("playerDeltaHorizontalMovementAngle", JsonParser.parseString(Double.toString(var76)));
         double var78 = (double)(
            ajj.c(new Vector3d(var2.gW, var2.gX, var2.gY), new Vector3d(this.by.gW, this.by.gX, this.by.gY)).getY()
               - ajj.c(new Vector3d(var2.gW, var2.aTr, var2.gY), new Vector3d(this.by.gW, this.by.gX, this.by.gY)).getY()
         );
         var3.add("playerDeltaVerticalMovementAngle", JsonParser.parseString(Double.toString(var78)));
         double var80 = net.minecraft.util.bt.aM(
            (double)(
               ajj.c(new Vector3d(this.by.gW, this.by.gX, this.by.gY), new Vector3d(var2.gW, this.by.gX, var2.gY)).getX()
                  - ajj.c(new Vector3d(this.WM.getX(), this.by.gX, this.WM.getZ()), new Vector3d(var2.gW, this.by.gX, var2.gY)).getX()
            )
         );
         var3.add("targetDeltaHorizontalMovementAngle", JsonParser.parseString(Double.toString(var80)));
         double var82 = (double)(
            ajj.c(new Vector3d(var2.gW, var2.gX, var2.gY), new Vector3d(this.by.gW, this.by.gX, this.by.gY)).getY()
               - ajj.c(new Vector3d(var2.gW, var2.gX, var2.gY), new Vector3d(this.by.gW, this.WM.getY(), this.by.gY)).getY()
         );
         var3.add("targetDeltaVerticalMovementAngle", JsonParser.parseString(Double.toString(var82)));
         double var84 = this.WR - Math.sqrt(Math.pow((double)var5.getX(), 2.0) + Math.pow((double)var5.getY(), 2.0));
         var3.add("deltaPlayerOffsetDistance", JsonParser.parseString(Double.toString(var84)));
         this.WR = Math.sqrt(Math.pow((double)var5.getX(), 2.0) + Math.pow((double)var5.getY(), 2.0));
         var3.add("playerOffsetDistance", JsonParser.parseString(Double.toString(this.WR)));
         double var86 = Math.sqrt(Math.pow((double)(var2.pn - this.WP.getX()), 2.0) + Math.pow((double)(var2.po - this.WP.getY()), 2.0));
         var3.add("deltaRotation", JsonParser.parseString(Double.toString(var86)));
         double var88 = Math.sqrt(Math.pow((double)(this.by.pn - this.WQ.getX()), 2.0) + Math.pow((double)(this.by.po - this.WQ.getY()), 2.0));
         var3.add("targetDeltaRotation", JsonParser.parseString(Double.toString(var88)));
         double var90 = (double)net.minecraft.util.bt.bN(this.WP.getX() - var2.pn);
         var3.add("playerDeltaYaw", JsonParser.parseString(Double.toString(var90)));
         double var92 = (double)(this.WP.getY() - var2.po);
         var3.add("playerDeltaPitch", JsonParser.parseString(Double.toString(var92)));
         double var94 = (double)net.minecraft.util.bt.bN(this.WQ.getX() - this.by.pn);
         var3.add("targetDeltaYaw", JsonParser.parseString(Double.toString(var94)));
         double var96 = (double)(this.WQ.getY() - this.by.po);
         var3.add("targetDeltaPitch", JsonParser.parseString(Double.toString(var96)));
         this.WO = this.s(this.by);
         this.WN = new Vector3d(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
         this.WM = new Vector3d(this.by.gW, this.by.gX, this.by.gY);
         Vector2f var98 = new Vector2f(net.minecraft.util.bt.bN(var4.getX() - var5.getX()), var4.getY() - var5.getY());
         new Vector2f(net.minecraft.util.bt.bN(var98.getX() - this.WP.getX()), var98.getY() - this.WP.getY());
         new Vector2f(net.minecraft.util.bt.bN(aHu.bki.pn - this.WP.getX()), aHu.bki.po - this.WP.getY());
         if (this.WL.T(1000L)) {
            for (Entry var102 : var3.entrySet()) {
               this.WK.write(((JsonElement)var102.getValue()).getAsString() + "\t");
            }

            this.WK.write("\n");
         }

         this.WP = new Vector2f(aHu.bki.pn, aHu.bki.po);
         this.WQ = new Vector2f(this.by.pn, this.by.po);
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   };

   @Override
   public void onEnable() {
      try {
         this.WJ = new File("C:\\Users\\alanw\\OneDrive\\Desktop\\data.txt");
         this.WJ.delete();
         this.WJ.createNewFile();
         this.WK = new FileWriter("C:\\Users\\alanw\\OneDrive\\Desktop\\data.txt");
         ChatUtil.b("Started writing to file");
      } catch (Exception var2) {
         var2.printStackTrace();
         ChatUtil.b("Failed To Write File");
      }

      this.WL.aX();
   }

   @Override
   public void onDisable() {
      try {
         this.WK.close();
         ChatUtil.b("Finished writing to file");
      } catch (Exception var2) {
         var2.printStackTrace();
         ChatUtil.b("Failed to write file");
      }
   }

   public Vector2f s(Entity var1) {
      return this.a(aHu.bki, var1);
   }

   public Vector2f a(Entity var1, Entity var2) {
      Vector2f var3 = ajj.c(var1.Uz().x(0.0, (double)var1.getEyeHeight(), 0.0), var2.Uz().x(0.0, (double)aHu.bki.getEyeHeight(), 0.0));
      if (var3.y == 0.0F) {
         var3.y = Math.abs(var3.getY());
      }

      return var3;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
