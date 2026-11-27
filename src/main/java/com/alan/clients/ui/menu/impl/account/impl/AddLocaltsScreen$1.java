package com.alan.clients.ui.menu.impl.account.impl;

import hackclient.rise.afg;
import java.util.Comparator;

class AddLocaltsScreen$1 implements Comparator<afg> {
   public int compare(afg var1, afg var2) {
      int var3 = AddLocaltsScreen.productPriority(var1) - AddLocaltsScreen.productPriority(var2);
      return var3 != 0 ? var3 : var1.aIR.compareToIgnoreCase(var2.aIR);
   }
}
