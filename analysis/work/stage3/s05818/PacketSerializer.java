package net.hypixel.modapi.serializer;
import mc.*;

import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.handler.codec.DecoderException;
import mc.io.netty.handler.codec.EncoderException;
import mc.io.netty.util.CharsetUtil;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class PacketSerializer {
   private static final int MAX_BYTES_PER_CHAR_UTF8 = (int)CharsetUtil.getEncoder(CharsetUtil.UTF_8).maxBytesPerChar();
   private static final int MAX_STRING_LENGTH = 32767;
   private final ByteBuf buf;

   public PacketSerializer(ByteBuf var1) {
      this.buf = var1;
   }

   public boolean readBoolean() {
      return this.buf.readBoolean();
   }

   public PacketSerializer writeBoolean(boolean var1) {
      this.buf.writeBoolean(var1);
      return this;
   }

   public int readVarInt() {
      int var1 = 0;
      int var2 = 0;

      byte var3;
      do {
         var3 = this.buf.readByte();
         var1 |= (var3 & 127) << var2++ * 7;
         if (var2 > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((var3 & 128) == 128);

      return var1;
   }

   public PacketSerializer writeVarInt(int var1) {
      if ((var1 & -128) == 0) {
         this.buf.writeByte(var1);
      } else if ((var1 & -16384) == 0) {
         this.buf.writeShort((var1 & 127 | 128) << 8 | var1 >>> 7 & 127);
      } else if ((var1 & -2097152) == 0) {
         this.buf.writeMedium((var1 & 127 | 128) << 16 | (var1 >>> 7 & 127 | 128) << 8 | var1 >>> 14 & 127);
      } else if ((var1 & -268435456) == 0) {
         this.buf.writeInt((var1 & 127 | 128) << 24 | (var1 >>> 7 & 127 | 128) << 16 | (var1 >>> 14 & 127 | 128) << 8 | var1 >>> 21 & 127);
      } else {
         this.buf.writeInt((var1 & 127 | 128) << 24 | (var1 >>> 7 & 127 | 128) << 16 | (var1 >>> 14 & 127 | 128) << 8 | var1 >>> 21 & 127 | 128);
         this.buf.writeByte(var1 >>> 28);
      }

      return this;
   }

   public long readLong() {
      return this.buf.readLong();
   }

   public PacketSerializer writeLong(long var1) {
      this.buf.writeLong(var1);
      return this;
   }

   public double readDouble() {
      return this.buf.readDouble();
   }

   public PacketSerializer writeDouble(double var1) {
      this.buf.writeDouble(var1);
      return this;
   }

   public String readString() {
      return this.readString(32767);
   }

   public String readString(int var1) {
      int var2 = var1 * MAX_BYTES_PER_CHAR_UTF8;
      int var3 = this.readVarInt();
      if (var3 > var2) {
         throw new DecoderException("String too long (length " + var3 + ", max " + var2 + ")");
      } else if (var3 < 0) {
         throw new DecoderException("String length is less than zero!");
      } else {
         int var4 = this.buf.readableBytes();
         if (var3 > var4) {
            throw new DecoderException("Not enough readable bytes - bytes: " + var4 + " length: " + var3);
         } else {
            String var5 = this.buf.toString(this.buf.readerIndex(), var3, CharsetUtil.UTF_8);
            this.buf.readerIndex(this.buf.readerIndex() + var3);
            if (var5.length() > var1) {
               throw new DecoderException("String length " + var5.length() + " is longer than maximum allowed " + var1);
            } else {
               return var5;
            }
         }
      }
   }

   public PacketSerializer writeString(String var1) {
      return this.writeString(var1, 32767);
   }

   public PacketSerializer writeString(String var1, int var2) {
      if (var1.length() > var2) {
         throw new EncoderException("String too long (length " + var1.length() + ", max " + var2 + ")");
      } else {
         int var3 = var2 * MAX_BYTES_PER_CHAR_UTF8;
         byte[] var4 = var1.getBytes(CharsetUtil.UTF_8);
         if (var4.length > var3) {
            throw new EncoderException("String too long (bytes " + var4.length + ", max " + var3 + ")");
         } else {
            this.writeVarInt(var4.length);
            this.buf.writeBytes(var4);
            return this;
         }
      }
   }

   public UUID readUuid() {
      return new UUID(this.buf.readLong(), this.buf.readLong());
   }

   public PacketSerializer writeUuid(UUID var1) {
      this.buf.writeLong(var1.getMostSignificantBits());
      this.buf.writeLong(var1.getLeastSignificantBits());
      return this;
   }

   public <T> Optional<T> readOptional(Function<PacketSerializer, T> var1) {
      return this.readBoolean() ? Optional.of((T)var1.apply(this)) : Optional.empty();
   }

   @Nullable
   public <T> T readOptionally(Function<PacketSerializer, T> var1) {
      return (T)(this.readBoolean() ? var1.apply(this) : null);
   }

   public <T> PacketSerializer writeOptional(Optional<T> var1, BiConsumer<PacketSerializer, T> var2) {
      return this.writeOptionally(var1.orElse(null), var2);
   }

   public <T> PacketSerializer writeOptionally(@Nullable T var1, BiConsumer<PacketSerializer, T> var2) {
      this.writeBoolean(var1 != null);
      if (var1 != null) {
         var2.accept(this, var1);
      }

      return this;
   }

   public void discardRemaining() {
      this.buf.readerIndex(this.buf.writerIndex());
   }
}
