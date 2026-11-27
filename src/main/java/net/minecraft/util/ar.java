package net.minecraft.util;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.Random;

public enum ar implements Predicate<ao>, Iterable<ao> {
   dAj,
   dAk;

   public ao[] atG() {
      switch (this) {
         case dAj:
            return new ao[]{ao.dzI, ao.dzL, ao.dzJ, ao.dzK};
         case dAk:
            return new ao[]{ao.dzH, ao.dzG};
         default:
            throw new Error("Someone's been tampering with the universe!");
      }
   }

   public ao g(Random var1) {
      ao[] var2 = this.atG();
      return var2[var1.nextInt(var2.length)];
   }

   public boolean b(ao var1) {
      return var1 != null && var1.atx().atC() == this;
   }

   @Override
   public Iterator<ao> iterator() {
      return Iterators.forArray(this.atG());
   }
}
