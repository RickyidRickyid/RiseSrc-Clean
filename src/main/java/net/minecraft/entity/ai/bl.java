package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;

public class bl {
   net.minecraft.entity.p cDN;
   List<Entity> cDO = Lists.newArrayList();
   List<Entity> cDP = Lists.newArrayList();

   public bl(net.minecraft.entity.p var1) {
      this.cDN = var1;
   }

   public void XZ() {
      this.cDO.clear();
      this.cDP.clear();
   }

   public boolean am(Entity var1) {
      if (this.cDO.contains(var1)) {
         return true;
      } else if (this.cDP.contains(var1)) {
         return false;
      } else {
         this.cDN.bes.dGJ.fb("canSee");
         boolean var2 = this.cDN.aj(var1);
         this.cDN.bes.dGJ.akh();
         if (var2) {
            this.cDO.add(var1);
         } else {
            this.cDP.add(var1);
         }

         return var2;
      }
   }
}
