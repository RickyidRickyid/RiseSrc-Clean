package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;

public class ag<T extends EntityLivingBase> extends av {
   protected final Class<T> cCl;
   private final int cCm;
   protected final ai cCn;
   protected Predicate<? super T> cCo;
   protected EntityLivingBase qZ;

   public ag(net.minecraft.entity.j var1, Class<T> var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   public ag(net.minecraft.entity.j var1, Class<T> var2, boolean var3, boolean var4) {
      this(var1, var2, 10, var3, var4, null);
   }

   public ag(net.minecraft.entity.j var1, Class<T> var2, int var3, boolean var4, boolean var5, Predicate<? super T> var6) {
      super(var1, var4, var5);
      this.cCl = var2;
      this.cCm = var3;
      this.cCn = new ai(var1);
      this.eO(1);
      this.cCo = new ah(this, var6);
   }

   @Override
   public boolean Xo() {
      if (this.cCm > 0 && this.cCS.Wn().nextInt(this.cCm) != 0) {
         return false;
      } else {
         double var1 = this.XH();
         List var3 = this.cCS.bes.a(this.cCl, this.cCS.Ve().af(var1, 4.0, var1), Predicates.and(this.cCo, net.minecraft.util.ah.dyZ));
         Collections.sort(var3, this.cCn);
         if (var3.isEmpty()) {
            return false;
         } else {
            this.qZ = (EntityLivingBase)var3.get(0);
            return true;
         }
      }
   }

   @Override
   public void Xs() {
      this.cCS.S(this.qZ);
      super.Xs();
   }
}
