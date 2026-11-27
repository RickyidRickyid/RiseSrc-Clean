package net.minecraft.client.renderer.block.model;

import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.ao;
import org.lwjgl.util.vector.Vector3f;

public class BlockPart {
   public final Vector3f bTY;
   public final Vector3f bTZ;
   public final Map<ao, BlockPartFace> bUa;
   public final BlockPartRotation bUb;
   public final boolean bUc;

   public BlockPart(Vector3f var1, Vector3f var2, Map<ao, BlockPartFace> var3, BlockPartRotation var4, boolean var5) {
      this.bTY = var1;
      this.bTZ = var2;
      this.bUa = var3;
      this.bUb = var4;
      this.bUc = var5;
      this.MP();
   }

   private void MP() {
      for (Entry var2 : this.bUa.entrySet()) {
         float[] var3 = this.j((ao)var2.getKey());
         ((BlockPartFace)var2.getValue()).bUi.b(var3);
      }
   }

   private float[] j(ao var1) {
      return switch (var1) {
         case dzG, dzH -> new float[]{this.bTY.x, this.bTY.z, this.bTZ.x, this.bTZ.z};
         case dzI, dzJ -> new float[]{this.bTY.x, 16.0F - this.bTZ.y, this.bTZ.x, 16.0F - this.bTY.y};
         case dzK, dzL -> new float[]{this.bTY.z, 16.0F - this.bTZ.y, this.bTZ.z, 16.0F - this.bTY.y};
         default -> throw new NullPointerException();
      };
   }
}
