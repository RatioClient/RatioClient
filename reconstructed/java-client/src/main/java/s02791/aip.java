package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class aip {
   public static int readInt(InputStream var0) throws IOException {
      int var1 = var0.read();
      int var2 = var0.read();
      int var3 = var0.read();
      int var4 = var0.read();
      return (var1 | var2 | var3 | var4) < 0 ? -1 : var1 << 24 | var2 << 16 | var3 << 8 | var4;
   }

   public static void a(OutputStream var0, int var1) throws IOException {
      var0.write(var1 >>> 24 & 0xFF);
      var0.write(var1 >>> 16 & 0xFF);
      var0.write(var1 >>> 8 & 0xFF);
      var0.write(var1 & 0xFF);
   }

   public static boolean j(Object[] var0) {
      for (Object var4 : var0) {
         if (var4 != null) {
            return false;
         }
      }

      return true;
   }

   public static long b(long var0, long var2, long var4) {
      if (var0 > var4) {
         return var4;
      } else {
         return var0 < var2 ? var2 : var0;
      }
   }

   public static InputStream g(InputStream var0) {
      return new aiq(var0);
   }

   public static void a(InputStream var0, OutputStream var1) throws IOException {
      byte[] var2 = new byte[1024];

      int var3;
      while ((var3 = var0.read(var2)) > -1) {
         var1.write(var2, 0, var3);
      }

      var0.close();
   }

   public static void aCt() {
      agB var0 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      net.badlion.a.aid var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
      if (var1 != null && var0 != null && var1.isRecording()) {
         int var2 = var0.frames;
         int var3 = var2 % var0.bdS;
         db.minecraft.UR().cw((float)var3 / var0.bdS);
      }
   }

   public static float cW(float var0) {
      agB var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      net.badlion.a.aid var2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
      if (var2 != null && var1 != null && var2.isRecording()) {
         int var3 = var1.frames;
         int var4 = var3 % var1.bdS;
         return (float)var4 / var1.bdS;
      } else {
         return var0;
      }
   }
}
