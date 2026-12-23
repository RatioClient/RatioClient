package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import org.lwjgl.opengl.GL11;

public class PN {
   private final Map<String, PM> aGx = new HashMap<>();
   private final PL aGy;
   private final int format;
   private final int aaS;
   private int textureWidth;
   private int textureHeight;
   private IntBuffer aGz = IntBuffer.allocate(0);

   public PN(int var1, int var2) {
      this(var1, var2, GL11.glGetInteger(3379));
   }

   public PN(int var1, int var2, int var3) {
      this(var1, var2, var3, 32993);
   }

   public PN(int var1, int var2, int var3, int var4) {
      this.textureWidth = 1 << var1;
      this.textureHeight = 1 << var2;
      this.aGy = new PL(this.textureWidth, this.textureHeight, var3, var3);
      this.format = var4;
      this.aaS = this.Tm();
      this.cw(this.aaS);
      this.Tk();
      this.Tl();
      this.aH(this.textureWidth, this.textureHeight);
      this.cw(0);
   }

   public PM b(String var1, BufferedImage var2) {
      int var3 = var2.getWidth();
      int var4 = var2.getHeight();
      return this.b(var1, net.badlion.clientcommon.hooks.o.getPixelData(var2), var3, var4);
   }

   public PM b(String var1, int[] var2, int var3, int var4) {
      if (var3 == 0 || var4 == 0) {
         throw new IllegalArgumentException();
      } else if (this.aGx.containsKey(var1)) {
         throw new IllegalArgumentException();
      } else if (var2.length != var3 * var4) {
         throw new IllegalArgumentException();
      } else {
         PM var5 = this.aGy.aF(var3, var4);
         if (var5 == null) {
            throw new IllegalStateException();
         } else {
            this.aGx.put(var1, var5);
            this.cw(this.aaS);
            this.Tj();
            this.aGz = this.a(this.aGz, var2.length);
            ((Buffer)this.aGz).clear();
            this.aGz.put(var2);
            ((Buffer)this.aGz).flip();
            this.Tl();
            this.a(var5.getX(), var5.getY(), var3, var4, this.aGz);
            this.cw(0);
            return var5;
         }
      }
   }

   public PM dv(String var1) {
      PM var2 = this.aGx.get(var1);
      return var2 == null ? null : var2;
   }

   public PM a(String var1, ByteBuffer var2, AVIFInfo var3) {
      int var4 = var3.getWidth();
      int var5 = var3.getHeight();
      IntBuffer var6 = var2.order(ByteOrder.nativeOrder()).asIntBuffer();
      int[] var7 = new int[var6.remaining()];
      if (this.format == 32993) {
         for (int var8 = 0; var8 < var7.length; var8++) {
            var7[var8] = net.badlion.clientcommon.util.W.ik(var6.get());
         }
      } else {
         var6.get(var7);
      }

      return this.b(var1, var7, var4, var5);
   }

   public void Ti() {
      db.iW.aem();
      this.cw(this.aaS);
   }

   private void Tj() {
      int var1 = Integer.highestOneBit(this.aGy.getWidth() - 1) << 1;
      int var2 = Integer.highestOneBit(this.aGy.getHeight() - 1) << 1;
      boolean var3 = false;
      if (this.textureWidth < var1) {
         var3 = true;
      } else {
         var1 = this.textureWidth;
      }

      if (this.textureHeight < var2) {
         var3 = true;
      } else {
         var2 = this.textureHeight;
      }

      if (var3) {
         this.aGz = this.a(this.aGz, this.textureWidth * this.textureHeight);
         ((Buffer)this.aGz).clear();
         this.a(this.aGz);
         this.Tl();
         this.aH(var1, var2);
         this.a(0, 0, this.textureWidth, this.textureHeight, this.aGz);
         this.textureWidth = var1;
         this.textureHeight = var2;
      }
   }

   protected void aH(int var1, int var2) {
      GL11.glTexImage2D(3553, 0, 6408, var1, var2, 0, this.format, 33639, (IntBuffer)null);
   }

   protected void a(int var1, int var2, int var3, int var4, IntBuffer var5) {
      GL11.glTexSubImage2D(3553, 0, var1, var2, var3, var4, this.format, 33639, var5);
   }

   protected void a(IntBuffer var1) {
      GL11.glGetTexImage(3553, 0, this.format, 33639, var1);
   }

   protected void Tk() {
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
   }

   protected void Tl() {
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 1);
   }

   protected int Tm() {
      return GL11.glGenTextures();
   }

   protected void cw(int var1) {
      db.iW.cw(var1);
   }

   protected IntBuffer a(IntBuffer var1, int var2) {
      if (var1.capacity() < var2) {
         IntBuffer var3 = db.je.db(Integer.highestOneBit(var2 - 1) << 1);
         var3.put(var1);
         ((Buffer)var3).position(0);
         var1 = var3;
      }

      return var1;
   }

   public void reset() {
      this.aGx.clear();
      this.aGy.reset();
   }

   public int getTextureWidth() {
      return this.textureWidth;
   }

   public int getTextureHeight() {
      return this.textureHeight;
   }
}
