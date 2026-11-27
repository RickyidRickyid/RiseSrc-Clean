package net.optifine.shaders;

import java.util.ArrayDeque;
import java.util.Deque;

public class t {
   private final Deque<s> ezd = new ArrayDeque<>();

   public void b(s var1) {
      this.ezd.addLast(var1);
   }

   public s aFA() {
      return this.ezd.isEmpty() ? ah.eFl : this.ezd.pollLast();
   }
}
