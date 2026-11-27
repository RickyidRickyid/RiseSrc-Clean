package com.alan.clients.script.api.wrapper.impl;

import com.alan.clients.script.api.wrapper.ScriptWrapper;
import net.minecraft.block.Block;

public class ScriptBlock extends ScriptWrapper<Block> {
   public ScriptBlock(Block var1) {
      super(var1);
   }

   public int getId() {
      return Block.i(this.wrapped);
   }

   public String getName() {
      return this.wrapped.yn();
   }

   public boolean isOpaque() {
      return this.wrapped.xX();
   }

   public boolean isFullBlock() {
      return this.wrapped.isFullBlock();
   }
}
