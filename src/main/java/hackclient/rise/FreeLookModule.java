package hackclient.rise;

import org.lwjgl.input.Keyboard;

@gm(
   aliases = {"module.render.freelook.name"},
   description = "module.render.freelook.description",
   category = Category.RENDER
)
public final class FreeLookModule extends gj {
   public BooleanValue aqM = new BooleanValue("Invert Pitch", this, false);
   private int aqN;
   public float aqO;
   public float aqP;
   public float Ku;
   public float Kv;
   @EventLink(
      cH = 1
   )
   public final dk<ft> aqQ = var1 -> {
      if (this.getKey() != 0 && Keyboard.isKeyDown(this.getKey())) {
         aHu.bkC.aug();
         float var2 = aHu.aLB.cjO * 0.6F + 0.2F;
         float var3 = (float)((double)(var2 * var2 * var2) * 1.5);
         this.Ku = this.Ku + (float)aHu.bkC.dCF * var3;
         this.Kv = this.Kv - (float)aHu.bkC.dCG * var3;
         this.Kv = net.minecraft.util.bt.I(this.Kv, -90.0F, 90.0F);
         aHu.aLB.cln = 1;
      } else {
         this.setEnabled(false);
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_fe> aqR = var1 -> {
      this.aqO = var1.getYaw();
      this.aqP = var1.getPitch();
   };

   @Override
   public void onEnable() {
      this.aqN = aHu.aLB.cln;
      this.aqO = this.Ku = aHu.bki.pn;
      this.aqP = this.Kv = aHu.bki.po;
      if (this.aqM.xq()) {
         this.Kv *= -1.0F;
      }

      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void onDisable() {
      aHu.bki.pn = this.aqO;
      aHu.bki.po = this.aqP;
      aHu.aLB.cln = this.aqN;
   }
}
