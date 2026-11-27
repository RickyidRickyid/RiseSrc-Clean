package net.minecraft.client.gui;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;

class bj implements Comparator<net.minecraft.client.network.o> {
   bj() {
   }

   public int a(net.minecraft.client.network.o var1, net.minecraft.client.network.o var2) {
      net.minecraft.scoreboard.h var3 = var1.IU();
      net.minecraft.scoreboard.h var4 = var2.IU();
      return ComparisonChain.start()
         .compareTrueFirst(var1.IR() != net.minecraft.world.ao.dHQ, var2.IR() != net.minecraft.world.ao.dHQ)
         .compare(var3 != null ? var3.alc() : "", var4 != null ? var4.alc() : "")
         .compare(var1.IQ().getName(), var2.IQ().getName())
         .result();
   }
}
