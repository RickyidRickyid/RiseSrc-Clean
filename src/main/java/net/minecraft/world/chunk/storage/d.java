package net.minecraft.world.chunk.storage;

import java.io.File;
import net.minecraft.nbt.n;
import net.minecraft.world.ac;
import net.minecraft.world.ad;
import net.minecraft.world.ae;
import net.minecraft.world.storage.o;

public class d extends net.minecraft.world.storage.l {
   public d(File var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   @Override
   public h b(ac var1) {
      File var2 = this.aAl();
      if (var1 instanceof ae) {
         File var4 = new File(var2, "DIM-1");
         var4.mkdirs();
         return new a(var4);
      } else if (var1 instanceof ad) {
         File var3 = new File(var2, "DIM1");
         var3.mkdirs();
         return new a(var3);
      } else {
         return new a(var2);
      }
   }

   @Override
   public void a(o var1, n var2) {
      var1.iP(19133);
      super.a(var1, var2);
   }

   @Override
   public void bf() {
      try {
         net.minecraft.world.storage.n.aAu().aAw();
      } catch (InterruptedException var2) {
         var2.printStackTrace();
      }

      l.ayP();
   }
}
