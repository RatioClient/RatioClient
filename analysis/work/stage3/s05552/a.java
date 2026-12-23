package net.badlion.clientcommon.redirect;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

public enum a {
   BYTE(0),
   SHORT(1),
   INT(2),
   FLOAT(2);

   public final int leftShiftMultiplier;
   public static final a[] VALUES = values();

   private a(int var3) {
      this.leftShiftMultiplier = var3;
   }

   public static a getBufferType(Buffer var0) {
      if (var0 instanceof ByteBuffer) {
         return BYTE;
      } else if (var0 instanceof ShortBuffer) {
         return SHORT;
      } else if (var0 instanceof IntBuffer) {
         return INT;
      } else if (var0 instanceof FloatBuffer) {
         return FLOAT;
      } else {
         throw new RuntimeException("Unsupported buffer type: " + var0.getClass());
      }
   }
}
