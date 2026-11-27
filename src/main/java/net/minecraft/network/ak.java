package net.minecraft.network;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufProcessor;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.UUID;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;
import net.minecraft.util.bb;

public class ak extends ByteBuf {
   private final ByteBuf ddI;

   public ak(ByteBuf var1) {
      this.ddI = var1;
   }

   public static int gq(int var0) {
      for (int var1 = 1; var1 < 5; var1++) {
         if ((var0 & -1 << var1 * 7) == 0) {
            return var1;
         }
      }

      return 5;
   }

   public void k(byte[] var1) {
      this.gr(var1.length);
      this.writeBytes(var1);
   }

   public byte[] agf() {
      byte[] var1 = new byte[this.agi()];
      this.readBytes(var1);
      return var1;
   }

   public net.minecraft.util.b agg() {
      return net.minecraft.util.b.x(this.readLong());
   }

   public void ak(net.minecraft.util.b var1) {
      this.writeLong(var1.arP());
   }

   public ba agh() {
      return bb.gk(this.gs(32767));
   }

   public void j(ba var1) {
      this.eV(bb.q(var1));
   }

   public <T extends Enum<T>> T k(Class<T> var1) {
      return (T)var1.getEnumConstants()[this.agi()];
   }

   public void b(Enum<?> var1) {
      this.gr(var1.ordinal());
   }

   public int agi() {
      int var1 = 0;
      int var2 = 0;

      byte var3;
      do {
         var3 = this.readByte();
         var1 |= (var3 & 127) << var2++ * 7;
         if (var2 > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((var3 & 128) == 128);

      return var1;
   }

   public long agj() {
      long var1 = 0L;
      int var3 = 0;

      byte var4;
      do {
         var4 = this.readByte();
         var1 |= (long)(var4 & 127) << var3++ * 7;
         if (var3 > 10) {
            throw new RuntimeException("VarLong too big");
         }
      } while ((var4 & 128) == 128);

      return var1;
   }

   public void i(UUID var1) {
      this.writeLong(var1.getMostSignificantBits());
      this.writeLong(var1.getLeastSignificantBits());
   }

   public UUID agk() {
      return new UUID(this.readLong(), this.readLong());
   }

   public void gr(int var1) {
      while ((var1 & -128) != 0) {
         this.writeByte(var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.writeByte(var1);
   }

   public void w(long var1) {
      while ((var1 & -128L) != 0L) {
         this.writeByte((int)(var1 & 127L) | 128);
         var1 >>>= 7;
      }

      this.writeByte((int)var1);
   }

   public void y(net.minecraft.nbt.n var1) {
      if (var1 == null) {
         this.writeByte(0);
      } else {
         try {
            net.minecraft.nbt.a.a(var1, new ByteBufOutputStream(this));
         } catch (IOException var3) {
            throw new EncoderException(var3);
         }
      }
   }

   public net.minecraft.nbt.n agl() {
      int var1 = this.readerIndex();
      byte var2 = this.readByte();
      if (var2 == 0) {
         return null;
      } else {
         this.readerIndex(var1);
         return net.minecraft.nbt.a.a(new ByteBufInputStream(this), new net.minecraft.nbt.j(2097152L));
      }
   }

   public void aO(ItemStack var1) {
      if (var1 == null) {
         this.writeShort(-1);
      } else {
         this.writeShort(Item.p(var1.bP()));
         this.writeByte(var1.dap);
         this.writeShort(var1.yP());
         net.minecraft.nbt.n var2 = null;
         if (var1.bP().aeg() || var1.bP().aek()) {
            var2 = var1.aeW();
         }

         this.y(var2);
      }
   }

   public ItemStack agm() {
      ItemStack var1 = null;
      short var2 = this.readShort();
      if (var2 >= 0) {
         byte var3 = this.readByte();
         short var4 = this.readShort();
         var1 = new ItemStack(Item.fT(var2), var3, var4);
         var1.u(this.agl());
      }

      return var1;
   }

   public String gs(int var1) {
      int var2 = this.agi();
      if (var2 > var1 * 4) {
         throw new DecoderException("The received encoded string buffer length is longer than maximum allowed (" + var2 + " > " + var1 * 4 + ")");
      } else if (var2 < 0) {
         throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
      } else {
         String var3 = new String(this.readBytes(var2).array(), Charsets.UTF_8);
         if (var3.length() > var1) {
            throw new DecoderException("The received string length is longer than maximum allowed (" + var2 + " > " + var1 + ")");
         } else {
            return var3;
         }
      }
   }

   public ak eV(String var1) {
      byte[] var2 = var1.getBytes(Charsets.UTF_8);
      if (var2.length > 32767) {
         throw new EncoderException("String too big (was " + var1.length() + " bytes encoded, max 32767)");
      } else {
         this.gr(var2.length);
         this.writeBytes(var2);
         return this;
      }
   }

   public int capacity() {
      return this.ddI.capacity();
   }

   public ByteBuf capacity(int var1) {
      return this.ddI.capacity(var1);
   }

   public int maxCapacity() {
      return this.ddI.maxCapacity();
   }

   public ByteBufAllocator alloc() {
      return this.ddI.alloc();
   }

   public ByteOrder order() {
      return this.ddI.order();
   }

   public ByteBuf order(ByteOrder var1) {
      return this.ddI.order(var1);
   }

   public ByteBuf unwrap() {
      return this.ddI.unwrap();
   }

   public boolean isDirect() {
      return this.ddI.isDirect();
   }

   public int readerIndex() {
      return this.ddI.readerIndex();
   }

   public ByteBuf readerIndex(int var1) {
      return this.ddI.readerIndex(var1);
   }

   public int writerIndex() {
      return this.ddI.writerIndex();
   }

   public ByteBuf writerIndex(int var1) {
      return this.ddI.writerIndex(var1);
   }

   public ByteBuf setIndex(int var1, int var2) {
      return this.ddI.setIndex(var1, var2);
   }

   public int readableBytes() {
      return this.ddI.readableBytes();
   }

   public int writableBytes() {
      return this.ddI.writableBytes();
   }

   public int maxWritableBytes() {
      return this.ddI.maxWritableBytes();
   }

   public boolean isReadable() {
      return this.ddI.isReadable();
   }

   public boolean isReadable(int var1) {
      return this.ddI.isReadable(var1);
   }

   public boolean isWritable() {
      return this.ddI.isWritable();
   }

   public boolean isWritable(int var1) {
      return this.ddI.isWritable(var1);
   }

   public ByteBuf clear() {
      return this.ddI.clear();
   }

   public ByteBuf markReaderIndex() {
      return this.ddI.markReaderIndex();
   }

   public ByteBuf resetReaderIndex() {
      return this.ddI.resetReaderIndex();
   }

   public ByteBuf markWriterIndex() {
      return this.ddI.markWriterIndex();
   }

   public ByteBuf resetWriterIndex() {
      return this.ddI.resetWriterIndex();
   }

   public ByteBuf discardReadBytes() {
      return this.ddI.discardReadBytes();
   }

   public ByteBuf discardSomeReadBytes() {
      return this.ddI.discardSomeReadBytes();
   }

   public ByteBuf ensureWritable(int var1) {
      return this.ddI.ensureWritable(var1);
   }

   public int ensureWritable(int var1, boolean var2) {
      return this.ddI.ensureWritable(var1, var2);
   }

   public boolean getBoolean(int var1) {
      return this.ddI.getBoolean(var1);
   }

   public byte getByte(int var1) {
      return this.ddI.getByte(var1);
   }

   public short getUnsignedByte(int var1) {
      return this.ddI.getUnsignedByte(var1);
   }

   public short getShort(int var1) {
      return this.ddI.getShort(var1);
   }

   public int getUnsignedShort(int var1) {
      return this.ddI.getUnsignedShort(var1);
   }

   public int getMedium(int var1) {
      return this.ddI.getMedium(var1);
   }

   public int getUnsignedMedium(int var1) {
      return this.ddI.getUnsignedMedium(var1);
   }

   public int getInt(int var1) {
      return this.ddI.getInt(var1);
   }

   public long getUnsignedInt(int var1) {
      return this.ddI.getUnsignedInt(var1);
   }

   public long getLong(int var1) {
      return this.ddI.getLong(var1);
   }

   public char getChar(int var1) {
      return this.ddI.getChar(var1);
   }

   public float getFloat(int var1) {
      return this.ddI.getFloat(var1);
   }

   public double getDouble(int var1) {
      return this.ddI.getDouble(var1);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2) {
      return this.ddI.getBytes(var1, var2);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3) {
      return this.ddI.getBytes(var1, var2, var3);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.ddI.getBytes(var1, var2, var3, var4);
   }

   public ByteBuf getBytes(int var1, byte[] var2) {
      return this.ddI.getBytes(var1, var2);
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      return this.ddI.getBytes(var1, var2, var3, var4);
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      return this.ddI.getBytes(var1, var2);
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) {
      return this.ddI.getBytes(var1, var2, var3);
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) {
      return this.ddI.getBytes(var1, var2, var3);
   }

   public ByteBuf setBoolean(int var1, boolean var2) {
      return this.ddI.setBoolean(var1, var2);
   }

   public ByteBuf setByte(int var1, int var2) {
      return this.ddI.setByte(var1, var2);
   }

   public ByteBuf setShort(int var1, int var2) {
      return this.ddI.setShort(var1, var2);
   }

   public ByteBuf setMedium(int var1, int var2) {
      return this.ddI.setMedium(var1, var2);
   }

   public ByteBuf setInt(int var1, int var2) {
      return this.ddI.setInt(var1, var2);
   }

   public ByteBuf setLong(int var1, long var2) {
      return this.ddI.setLong(var1, var2);
   }

   public ByteBuf setChar(int var1, int var2) {
      return this.ddI.setChar(var1, var2);
   }

   public ByteBuf setFloat(int var1, float var2) {
      return this.ddI.setFloat(var1, var2);
   }

   public ByteBuf setDouble(int var1, double var2) {
      return this.ddI.setDouble(var1, var2);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2) {
      return this.ddI.setBytes(var1, var2);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3) {
      return this.ddI.setBytes(var1, var2, var3);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.ddI.setBytes(var1, var2, var3, var4);
   }

   public ByteBuf setBytes(int var1, byte[] var2) {
      return this.ddI.setBytes(var1, var2);
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      return this.ddI.setBytes(var1, var2, var3, var4);
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      return this.ddI.setBytes(var1, var2);
   }

   public int setBytes(int var1, InputStream var2, int var3) {
      return this.ddI.setBytes(var1, var2, var3);
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) {
      return this.ddI.setBytes(var1, var2, var3);
   }

   public ByteBuf setZero(int var1, int var2) {
      return this.ddI.setZero(var1, var2);
   }

   public boolean readBoolean() {
      return this.ddI.readBoolean();
   }

   public byte readByte() {
      return this.ddI.readByte();
   }

   public short readUnsignedByte() {
      return this.ddI.readUnsignedByte();
   }

   public short readShort() {
      return this.ddI.readShort();
   }

   public int readUnsignedShort() {
      return this.ddI.readUnsignedShort();
   }

   public int readMedium() {
      return this.ddI.readMedium();
   }

   public int readUnsignedMedium() {
      return this.ddI.readUnsignedMedium();
   }

   public int readInt() {
      return this.ddI.readInt();
   }

   public long readUnsignedInt() {
      return this.ddI.readUnsignedInt();
   }

   public long readLong() {
      return this.ddI.readLong();
   }

   public char readChar() {
      return this.ddI.readChar();
   }

   public float readFloat() {
      return this.ddI.readFloat();
   }

   public double readDouble() {
      return this.ddI.readDouble();
   }

   public ByteBuf readBytes(int var1) {
      return this.ddI.readBytes(var1);
   }

   public ByteBuf readSlice(int var1) {
      return this.ddI.readSlice(var1);
   }

   public ByteBuf readBytes(ByteBuf var1) {
      return this.ddI.readBytes(var1);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2) {
      return this.ddI.readBytes(var1, var2);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2, int var3) {
      return this.ddI.readBytes(var1, var2, var3);
   }

   public ByteBuf readBytes(byte[] var1) {
      return this.ddI.readBytes(var1);
   }

   public ByteBuf readBytes(byte[] var1, int var2, int var3) {
      return this.ddI.readBytes(var1, var2, var3);
   }

   public ByteBuf readBytes(ByteBuffer var1) {
      return this.ddI.readBytes(var1);
   }

   public ByteBuf readBytes(OutputStream var1, int var2) {
      return this.ddI.readBytes(var1, var2);
   }

   public int readBytes(GatheringByteChannel var1, int var2) {
      return this.ddI.readBytes(var1, var2);
   }

   public ByteBuf skipBytes(int var1) {
      return this.ddI.skipBytes(var1);
   }

   public ByteBuf writeBoolean(boolean var1) {
      return this.ddI.writeBoolean(var1);
   }

   public ByteBuf writeByte(int var1) {
      return this.ddI.writeByte(var1);
   }

   public ByteBuf writeShort(int var1) {
      return this.ddI.writeShort(var1);
   }

   public ByteBuf writeMedium(int var1) {
      return this.ddI.writeMedium(var1);
   }

   public ByteBuf writeInt(int var1) {
      return this.ddI.writeInt(var1);
   }

   public ByteBuf writeLong(long var1) {
      return this.ddI.writeLong(var1);
   }

   public ByteBuf writeChar(int var1) {
      return this.ddI.writeChar(var1);
   }

   public ByteBuf writeFloat(float var1) {
      return this.ddI.writeFloat(var1);
   }

   public ByteBuf writeDouble(double var1) {
      return this.ddI.writeDouble(var1);
   }

   public ByteBuf writeBytes(ByteBuf var1) {
      return this.ddI.writeBytes(var1);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2) {
      return this.ddI.writeBytes(var1, var2);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2, int var3) {
      return this.ddI.writeBytes(var1, var2, var3);
   }

   public ByteBuf writeBytes(byte[] var1) {
      return this.ddI.writeBytes(var1);
   }

   public ByteBuf writeBytes(byte[] var1, int var2, int var3) {
      return this.ddI.writeBytes(var1, var2, var3);
   }

   public ByteBuf writeBytes(ByteBuffer var1) {
      return this.ddI.writeBytes(var1);
   }

   public int writeBytes(InputStream var1, int var2) {
      return this.ddI.writeBytes(var1, var2);
   }

   public int writeBytes(ScatteringByteChannel var1, int var2) {
      return this.ddI.writeBytes(var1, var2);
   }

   public ByteBuf writeZero(int var1) {
      return this.ddI.writeZero(var1);
   }

   public int indexOf(int var1, int var2, byte var3) {
      return this.ddI.indexOf(var1, var2, var3);
   }

   public int bytesBefore(byte var1) {
      return this.ddI.bytesBefore(var1);
   }

   public int bytesBefore(int var1, byte var2) {
      return this.ddI.bytesBefore(var1, var2);
   }

   public int bytesBefore(int var1, int var2, byte var3) {
      return this.ddI.bytesBefore(var1, var2, var3);
   }

   public int forEachByte(ByteBufProcessor var1) {
      return this.ddI.forEachByte(var1);
   }

   public int forEachByte(int var1, int var2, ByteBufProcessor var3) {
      return this.ddI.forEachByte(var1, var2, var3);
   }

   public int forEachByteDesc(ByteBufProcessor var1) {
      return this.ddI.forEachByteDesc(var1);
   }

   public int forEachByteDesc(int var1, int var2, ByteBufProcessor var3) {
      return this.ddI.forEachByteDesc(var1, var2, var3);
   }

   public ByteBuf copy() {
      return this.ddI.copy();
   }

   public ByteBuf copy(int var1, int var2) {
      return this.ddI.copy(var1, var2);
   }

   public ByteBuf slice() {
      return this.ddI.slice();
   }

   public ByteBuf slice(int var1, int var2) {
      return this.ddI.slice(var1, var2);
   }

   public ByteBuf duplicate() {
      return this.ddI.duplicate();
   }

   public int nioBufferCount() {
      return this.ddI.nioBufferCount();
   }

   public ByteBuffer nioBuffer() {
      return this.ddI.nioBuffer();
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      return this.ddI.nioBuffer(var1, var2);
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      return this.ddI.internalNioBuffer(var1, var2);
   }

   public ByteBuffer[] nioBuffers() {
      return this.ddI.nioBuffers();
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      return this.ddI.nioBuffers(var1, var2);
   }

   public boolean hasArray() {
      return this.ddI.hasArray();
   }

   public byte[] array() {
      return this.ddI.array();
   }

   public int arrayOffset() {
      return this.ddI.arrayOffset();
   }

   public boolean hasMemoryAddress() {
      return this.ddI.hasMemoryAddress();
   }

   public long memoryAddress() {
      return this.ddI.memoryAddress();
   }

   public String toString(Charset var1) {
      return this.ddI.toString(var1);
   }

   public String toString(int var1, int var2, Charset var3) {
      return this.ddI.toString(var1, var2, var3);
   }

   public int hashCode() {
      return this.ddI.hashCode();
   }

   public boolean equals(Object var1) {
      return this.ddI.equals(var1);
   }

   public int compareTo(ByteBuf var1) {
      return this.ddI.compareTo(var1);
   }

   public String toString() {
      return this.ddI.toString();
   }

   public ByteBuf retain(int var1) {
      return this.ddI.retain(var1);
   }

   public ByteBuf retain() {
      return this.ddI.retain();
   }

   public int refCnt() {
      return this.ddI.refCnt();
   }

   public boolean release() {
      return this.ddI.release();
   }

   public boolean release(int var1) {
      return this.ddI.release(var1);
   }
}
