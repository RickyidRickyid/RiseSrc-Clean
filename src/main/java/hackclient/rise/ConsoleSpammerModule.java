package hackclient.rise;

@gm(
   aliases = {"module.combat.consolespammer.name"},
   description = "module.exploit.consolespammer.description",
   category = Category.EXPLOIT
)
public class ConsoleSpammerModule extends gj {
   private final BooleanModeValue wj = new BooleanModeValue("Mode", this).add(new ConsoleSpammer_ChannelMode("Channel", this)).cr("Channel");
}
