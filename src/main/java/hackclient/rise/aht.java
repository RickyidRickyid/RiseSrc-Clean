package hackclient.rise;

import java.awt.TrayIcon.MessageType;
import lombok.Generated;

public enum aht {
   aQw(MessageType.NONE),
   aQx(MessageType.WARNING),
   aQy(MessageType.INFO),
   aQz(MessageType.ERROR);

   private final MessageType aQA;
   private static final aht[] aQB = vs();

   @Generated
   private aht(MessageType var3) {
      this.aQA = var3;
   }

   @Generated
   public MessageType vr() {
      return this.aQA;
   }

   private static aht[] vs() {
      return new aht[]{aQw, aQx, aQy, aQz};
   }
}
