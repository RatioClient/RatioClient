package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class aFE implements aFD {
   private final ExecutorService cyH = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("saturation-rgb-hsv-conversion-thread").build());
   private final net.badlion.clientcommon.util.aJ ask = new net.badlion.clientcommon.util.aJ();

   @Override
   public void a(int var1, aFB var2) {
      var2.bwg();
      int var3 = var2.getWidth() * var2.getHeight() * 4;
      int var4 = GL15.glGenBuffers();
      GL15.glBindBuffer(35051, var4);
      GL15.glBufferData(35051, var3, 35041);
      GL11.glPixelStorei(3330, 0);
      GL11.glPixelStorei(3332, 0);
      GL11.glPixelStorei(3331, 0);
      GL11.glPixelStorei(3333, 4);
      db.iW.cw(var1);
      GL11.glGetTexImage(3553, 0, 6408, 5121, 0L);
      ByteBuffer var5 = GL15.glMapBuffer(35051, 35000, var3, null);
      this.cyH.execute(() -> this.a(var4, var5, var2));
      GL11.glPixelStorei(3330, 0);
      GL11.glPixelStorei(3332, 0);
      GL11.glPixelStorei(3331, 0);
      GL11.glPixelStorei(3333, 1);
      db.iW.cw(db.iW.aeP());
      GL15.glBindBuffer(35051, 0);
   }

   @Override
   public void cleanUp() {
      this.ask.clear();
   }

   private void a(int var1, ByteBuffer var2, aFB var3) {
      int var4 = 0;
      byte[] var5 = new byte[var3.getWidth() * var3.getHeight() * 4];

      while (var2.hasRemaining()) {
         byte var6 = var2.get();
         byte var7 = var2.get();
         byte var8 = var2.get();
         byte var9 = var2.get();
         net.badlion.clientcommon.util.U var10 = new net.badlion.clientcommon.util.U(var6, var7, var8, var9);
         float[] var11 = new float[3];
         var11 = var10.toHSB(var11);
         var10.fromHSB(var11[0], var11[1] * var3.Cv(), var11[2]);
         var5[var4++] = var10.getRedByte();
         var5[var4++] = var10.getGreenByte();
         var5[var4++] = var10.getBlueByte();
         var5[var4++] = var10.getAlphaByte();
      }

      db.minecraft.q(() -> this.a(var1, var5, var3));
   }

   private void a(int var1, byte[] var2, aFB var3) {
      GL15.glBindBuffer(35051, var1);
      GL15.glUnmapBuffer(35051);
      GL15.glBindBuffer(35051, 0);
      GL15.glDeleteBuffers(var1);
      this.ask.clear();
      this.ask.h(var2);
      this.ask.flip();
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 4);
      db.iW.cw(var3.Da());
      GL11.glTexSubImage2D(3553, 0, 0, 0, var3.getWidth(), var3.getHeight(), 6408, 5121, this.ask.getByteBuffer());
      db.iW.cw(db.iW.aeP());
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 1);
      var3.complete();
   }
}
