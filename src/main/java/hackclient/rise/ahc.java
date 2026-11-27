package hackclient.rise;

import java.awt.Rectangle;
import java.awt.font.TextHitInfo;
import java.awt.im.InputMethodRequests;
import java.text.AttributedCharacterIterator;
import java.text.AttributedCharacterIterator.Attribute;

class ahc implements InputMethodRequests {
   final ahb aMX;

   ahc(ahb var1) {
      this.aMX = var1;
   }

   public Rectangle a(TextHitInfo var1) {
      return new Rectangle(this.aMX.aMV.getX(), this.aMX.aMV.getY(), 1, Math.max(1, this.aMX.aMW.aMQ));
   }

   public TextHitInfo n(int var1, int var2) {
      return null;
   }

   public int uT() {
      return 0;
   }

   public AttributedCharacterIterator a(int var1, int var2, Attribute[] var3) {
      return null;
   }

   public int uU() {
      return 0;
   }

   public AttributedCharacterIterator a(Attribute[] var1) {
      return null;
   }

   public AttributedCharacterIterator b(Attribute[] var1) {
      return null;
   }

   @Override
   public Rectangle getTextLocation(TextHitInfo var1) {
      return this.a(var1);
   }

   @Override
   public TextHitInfo getLocationOffset(int var1, int var2) {
      return this.n(var1, var2);
   }

   @Override
   public int getInsertPositionOffset() {
      return this.uT();
   }

   @Override
   public AttributedCharacterIterator getCommittedText(int var1, int var2, Attribute[] var3) {
      return this.a(var1, var2, var3);
   }

   @Override
   public int getCommittedTextLength() {
      return this.uU();
   }

   @Override
   public AttributedCharacterIterator cancelLatestCommittedText(Attribute[] var1) {
      return this.a(var1);
   }

   @Override
   public AttributedCharacterIterator getSelectedText(Attribute[] var1) {
      return this.b(var1);
   }
}
