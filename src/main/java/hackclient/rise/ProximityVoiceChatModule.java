package hackclient.rise;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.DataLine.Info;
import org.lwjgl.input.Keyboard;

@gm(
   aliases = {"module.other.proximityvoicechat.name"},
   description = "module.other.proximityvoicechat.description",
   category = Category.PLAYER
)
public class ProximityVoiceChatModule extends gj {
   private final BooleanValue Yd = new BooleanValue("Listen to yourself", this, false);
   private final NumberValue Ye = new NumberValue("Sample Rate", this, 16000, 8000, 192000, 4000);
   private final NumberValue Yf = new NumberValue("Sample Size in bits", this, 16, 8, 32, 1);
   public final BooleanModeValue Yg = new BooleanModeValue("Channel (dont)", this)
      .add(new SubMode("Mono"))
      .add(new SubMode("Stereo"))
      .add(new SubMode("Quadraphonic"))
      .add(new SubMode("Surround Sound"))
      .cr("Mono");
   private Thread Yh;
   private SourceDataLine Yi;
   private TargetDataLine Yj;
   private boolean Yk = false;
   private int Yl = 0;
   @EventLink
   public final dk<Event_ff> Ym = var1 -> {
      if (Keyboard.isKeyDown(45)) {
         if (!this.Yk) {
            this.Yk = true;
            this.Yl = 0;
            this.ii();
            ChatUtil.b("Start Talking");
         } else {
            ChatUtil.b("Talking");
            this.Yl++;
         }
      } else if (this.Yk) {
         ChatUtil.b("Stop talking");
         this.Yk = false;
         this.disable();
      }
   };

   private void ii() {
      if (this.Yh != null) {
         this.Yh.interrupt();
         this.Yj.stop();
         this.Yj.close();
         this.Yi.stop();
         this.Yi.close();
      }

      this.Yh = new Thread(() -> {
         try {
            AudioFormat var1 = this.getAudioFormat();
            Info var2 = new Info(TargetDataLine.class, var1);
            this.Yj = (TargetDataLine)AudioSystem.getLine(var2);
            this.Yj.open(var1);
            this.Yj.start();
            Info var3 = new Info(SourceDataLine.class, var1);
            this.Yi = (SourceDataLine)AudioSystem.getLine(var3);
            this.Yi.open(var1);
            this.Yi.start();
            byte[] var4 = new byte[4096];

            while (true) {
               int var5 = this.Yj.read(var4, 0, var4.length);
               if (this.Yd.xq()) {
                  this.Yi.write(var4, 0, var5);
               }
            }
         } catch (LineUnavailableException var6) {
            var6.printStackTrace();
         }
      });
      this.Yh.start();
   }

   private void disable() {
      if (this.Yh != null) {
         this.Yh.interrupt();
      }

      if (this.Yj != null) {
         this.Yj.stop();
         this.Yj.close();
      }

      if (this.Yi != null) {
         this.Yi.stop();
         this.Yi.close();
      }
   }

   @Override
   public void onDisable() {
      this.disable();
   }

   private AudioFormat getAudioFormat() {
      label41: {
         label42: {
            String var2 = this.Yg.xq().getName();
            byte var3 = -1;
            switch (var2.hashCode()) {
               case -1808497640:
                  if (var2.equals("Stereo")) {
                     boolean var5 = false;
                     break label41;
                  }
                  break;
               case 148446855:
                  if (var2.equals("Quadraphonic")) {
                     boolean var4 = true;
                     break label42;
                  }
                  break;
               case 787330989:
                  if (!var2.equals("Surround Sound")) {
                     break;
                  }

                  var3 = 2;
               default:
                  switch (var3) {
                     case 0:
                        break label41;
                     case 1:
                        break label42;
                     case 2:
                        byte var1 = 6;
                        return new AudioFormat(this.Ye.xq().floatValue(), this.Yf.xq().intValue(), var1, true, false);
                  }
            }

            byte var7 = 1;
            return new AudioFormat(this.Ye.xq().floatValue(), this.Yf.xq().intValue(), var7, true, false);
         }

         byte var6 = 4;
         return new AudioFormat(this.Ye.xq().floatValue(), this.Yf.xq().intValue(), var6, true, false);
      }

      byte var8 = 2;
      return new AudioFormat(this.Ye.xq().floatValue(), this.Yf.xq().intValue(), var8, true, false);
   }
}
