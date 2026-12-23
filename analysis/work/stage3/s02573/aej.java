package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;

public enum aej {
   BYTE(1, 5121, -128),
   SHORT(2, 5123, -32768),
   INTEGER(4, 5125, Integer.MIN_VALUE);

   private static final aej[] VALUES = values();
   private final int bytes;
   private final int glType;
   private final int unsignedOffset;

   private aej(int var3, int var4, int var5) {
      this.bytes = var3;
      this.glType = var4;
      this.unsignedOffset = var5;
   }

   public static aej minContaining(int var0) {
      if (var0 <= 127 && var0 >= -128) {
         return BYTE;
      } else {
         return var0 <= 32767 && var0 >= -32768 ? SHORT : INTEGER;
      }
   }

   public static aej minUnsignedContaining(int var0) {
      if (var0 < 0) {
         throw new IndexOutOfBoundsException();
      } else if (var0 <= 255) {
         return BYTE;
      } else {
         return var0 <= 65535 ? SHORT : INTEGER;
      }
   }

   public static aej read(DataInputStream var0) {
      return VALUES[var0.readByte()];
   }

   public void write(DataOutputStream var1) {
      var1.writeByte(this.ordinal());
   }

   public void writeTo(int var1, DataOutputStream var2) {
      switch (this) {
         case BYTE:
            var2.writeByte(var1);
            return;
         case SHORT:
            var2.writeShort(var1);
            return;
         case INTEGER:
            var2.writeInt(var1);
            return;
         default:
            throw new IllegalStateException();
      }
   }

   public int readFrom(DataInputStream var1) {
      switch (this) {
         case BYTE:
            return var1.readByte();
         case SHORT:
            return var1.readShort();
         case INTEGER:
            return var1.readInt();
         default:
            throw new IllegalStateException();
      }
   }

   public void writeToUnsigned(int var1, DataOutputStream var2) {
      switch (this) {
         case BYTE:
            var2.writeByte(var1 + this.unsignedOffset);
            return;
         case SHORT:
            var2.writeShort(var1 + this.unsignedOffset);
            return;
         case INTEGER:
            var2.writeInt(var1 + this.unsignedOffset);
            return;
         default:
            throw new IllegalStateException();
      }
   }

   public int readFromUnsigned(DataInputStream var1) {
      switch (this) {
         case BYTE:
            return var1.readByte() - this.unsignedOffset;
         case SHORT:
            return var1.readShort() - this.unsignedOffset;
         case INTEGER:
            return var1.readInt() - this.unsignedOffset;
         default:
            throw new IllegalStateException();
      }
   }

   public int getBytes() {
      return this.bytes;
   }

   public void put(ByteBuffer var1, int var2) {
      switch (this) {
         case BYTE:
            var1.put((byte)var2);
            return;
         case SHORT:
            var1.putShort((short)var2);
            return;
         case INTEGER:
            var1.putInt(var2);
            return;
         default:
            throw new IllegalStateException();
      }
   }

   public int get(ByteBuffer var1, int var2) {
      switch (this) {
         case BYTE:
            return var1.get(var2);
         case SHORT:
            return var1.getShort(var2);
         case INTEGER:
            return var1.getInt(var2);
         default:
            throw new IllegalStateException();
      }
   }

   public void putUnsigned(ByteBuffer var1, int var2) {
      switch (this) {
         case BYTE:
            var1.put((byte)(var2 + this.unsignedOffset));
            return;
         case SHORT:
            var1.putShort((short)(var2 + this.unsignedOffset));
            return;
         case INTEGER:
            var1.putInt(var2);
            return;
         default:
            throw new IllegalStateException();
      }
   }

   public int getUnsigned(ByteBuffer var1, int var2) {
      switch (this) {
         case BYTE:
            return var1.get(var2) - this.unsignedOffset;
         case SHORT:
            return var1.getShort(var2) - this.unsignedOffset;
         case INTEGER:
            return var1.getInt(var2);
         default:
            throw new IllegalStateException();
      }
   }

   public int getGlType() {
      return this.glType;
   }

   public int unsignedOffset() {
      return this.unsignedOffset;
   }
}
