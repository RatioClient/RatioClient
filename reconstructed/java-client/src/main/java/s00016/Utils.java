package com.mlomb.freetypejni;
import mc.*;


import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

public class Utils {
   public static byte[] loadFileToByteArray(String var0) throws IOException {
      Path var1 = FileSystems.getDefault().getPath(var0);
      return Files.readAllBytes(var1);
   }

   public static native ByteBuffer newBuffer(int var0);

   public static native void fillBuffer(byte[] var0, ByteBuffer var1, int var2);

   public static native void deleteBuffer(ByteBuffer var0);

   public static class Pointer {
      protected long pointer;

      public Pointer(long var1) {
         this.pointer = var1;
      }

      public long getPointer() {
         return this.pointer;
      }
   }
}
