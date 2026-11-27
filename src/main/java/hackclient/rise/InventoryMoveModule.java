package hackclient.rise;

@gm(
   aliases = {"module.movement.inventorymove.name"},
   description = "module.movement.inventorymove.description",
   category = Category.MOVEMENT
)
public class InventoryMoveModule extends gj {
   private final InventoryMove_GrimMode DA = new InventoryMove_GrimMode("Grim", this);
   private final BooleanModeValue DB = new BooleanModeValue("Bypass Mode", this)
      .add(new InventoryMove_NormalMode("Normal", this))
      .add(new InventoryMove_BufferAbuseMode("Buffer Abuse", this))
      .add(new InventoryMove_CancelMode("Cancel", this))
      .add(this.DA)
      .add(new InventoryMove_Grim2Mode("Grim 2", this))
      .add(new InventoryMove_WatchdogMode("Watchdog", this))
      .cr("Normal");

   public boolean hl() {
      return this.DB.xq() != null && this.DB.xq().getName().equalsIgnoreCase("Grim");
   }

   public int hm() {
      return this.DA.hQ();
   }
}
