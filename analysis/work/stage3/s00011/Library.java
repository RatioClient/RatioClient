package com.mlomb.freetypejni;
import mc.*;


import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Library extends Utils.Pointer {
   public Library(long var1) {
      super(var1);
   }

   public boolean delete() {
      return FreeType.FT_Done_FreeType(this.pointer);
   }

   public Face newFace(String var1, int var2) {
      try {
         return this.newFace(Utils.loadFileToByteArray(var1), var2);
      } catch (IOException var4) {
         return null;
      }
   }

   public Face newFace(byte[] var1, int var2) {
      ByteBuffer var3 = Utils.newBuffer(var1.length);
      var3.order(ByteOrder.nativeOrder());
      ((Buffer)var3).limit(var3.position() + var1.length);
      Utils.fillBuffer(var1, var3, var1.length);
      return this.newFace(var3, var2);
   }

   public Face newFace(ByteBuffer var1, int var2) {
      long var3 = FreeType.FT_New_Memory_Face(this.pointer, var1, var1.remaining(), var2);
      if (var3 <= 0L) {
         Utils.deleteBuffer(var1);
         return null;
      } else {
         return new Face(var3, var1);
      }
   }

   public LibraryVersion getVersion() {
      return FreeType.FT_Library_Version(this.pointer);
   }
}
