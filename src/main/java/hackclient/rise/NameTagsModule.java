package hackclient.rise;

import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

@gm(
   aliases = {"module.render.nametags.name"},
   description = "module.render.nametags.description",
   category = Category.RENDER
)
public final class NameTagsModule extends gj {
   public final Map<String, Integer> asj = new HashMap<>();
   private final BooleanModeValue ask = new BooleanModeValue("Mode", this)
      .add(new NameTags_ModernMode("Modern", this))
      .add(new NameTags_VanillaMode("Vanilla", this))
      .add(new NameTags_ClassicMode("Classic", this))
      .cr("Modern");
   private final BooleanValue asl = new BooleanValue("Targets", this, false);
   public final BooleanValue asm = new BooleanValue("Player", this, true, () -> !this.asl.xq());
   public final BooleanValue asn = new BooleanValue("Invisibles", this, false, () -> !this.asl.xq());
   public final BooleanValue aso = new BooleanValue("Animals", this, false, () -> !this.asl.xq());
   public final BooleanValue asp = new BooleanValue("Mobs", this, false, () -> !this.asl.xq());
   public final BooleanValue asq = new BooleanValue("Player Teammates", this, true, () -> !this.asl.xq());
   public final dk<fh> asr = var1 -> this.asj.clear();

   public float a(String var1, agm var2) {
      String var3 = var1 + var2.hashCode();
      if (!this.asj.containsKey(var3)) {
         this.asj.put(var3, var2.bQ(var1));
      }

      return (float)this.asj.get(var3).intValue();
   }

   @Generated
   public Map<String, Integer> mP() {
      return this.asj;
   }
}
