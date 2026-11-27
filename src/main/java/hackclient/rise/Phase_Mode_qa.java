package hackclient.rise;

public class Phase_Mode_qa extends aks<PhaseModule> {
   public Phase_Mode_qa(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      if (aHu.bki != null && aHu.bkd != null) {
         net.minecraft.util.b var1 = new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX - 1.0, aHu.bki.gY);
         ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var1, net.minecraft.util.ao.dzG));
         aHu.bki.swingItem();
         ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.der, var1, net.minecraft.util.ao.dzG));
         aHu.bjS.d(var1, net.minecraft.util.ao.dzG);
         double var2 = (double)var1.xf() + 0.5;
         double var4 = (double)var1.xj() + 0.5;
         aHu.bki.setPosition(var2, aHu.bki.gX, var4);
      } else {
         this.toggle();
      }
   }

   @Override
   public void onDisable() {
   }
}
