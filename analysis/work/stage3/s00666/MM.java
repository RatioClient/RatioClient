package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class MM {
   private static final Logger LOGGER = LogManager.getLogger(MM.class);
   private final int width;
   private final int height;
   private int aaS = -1;
   private final byte[] data;
   private final ByteBuffer ayP;
   private final boolean ayQ = SystemUtils.IS_OS_MAC_OSX || db.iW.aeC() && !db.iW.aeD() || db.getInstance().fr().is1_17AndUp();

   public MM(int var1, int var2) {
      this.data = new byte[var1 * var2 * (this.ayQ ? 4 : 1)];
      this.ayP = ByteBuffer.allocateDirect(this.data.length);
      this.width = var1;
      this.height = var2;
      if (this.ayQ) {
         for (int var3 = 0; var3 < this.data.length; var3++) {
            if (var3 % 4 != 3) {
               this.data[var3] = -1;
            }
         }
      }
   }

   public MM(MM var1, int var2, int var3) {
      this(var2, var3);
      int var4 = 0;
      byte[] var5 = var1.data;
      int var6 = 0;

      for (int var7 = var5.length; var6 < var7; var6++) {
         byte var8 = var5[var6];
         if (!this.ayQ || var6 % 4 == 3) {
            this.a(var4 % var1.width, var4 / var1.height, var8);
            var4++;
         }
      }
   }

   public void Pv() {
      if (this.aaS == -1) {
         this.aaS = GL11.glGenTextures();
      }

      db.iW.cw(this.aaS);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 1);
      ((Buffer)this.ayP).clear();
      this.ayP.put(this.data);
      ((Buffer)this.ayP).flip();
      if (this.ayQ) {
         GL11.glTexImage2D(3553, 0, 6408, this.width, this.height, 0, 6408, 5121, this.ayP);
      } else if (db.iW.aeD()) {
         GL11.glTexParameteri(3553, 36418, 1);
         GL11.glTexParameteri(3553, 36419, 1);
         GL11.glTexParameteri(3553, 36420, 1);
         GL11.glTexImage2D(3553, 0, 6406, this.width, this.height, 0, 6406, 5121, this.ayP);
      } else {
         GL11.glTexImage2D(3553, 0, 6406, this.width, this.height, 0, 6406, 5121, this.ayP);
      }

      db.iW.cw(0);
   }

   public void ka() {
      if (this.aaS != -1) {
         db.iW.cw(this.aaS);
      }
   }

   public void a(int var1, int var2, byte var3) {
      if (var1 < this.width && var2 < this.height) {
         this.data[this.ap(var1, var2)] = var3;
      } else {
         LOGGER.info("Pixel Out Of Bounds: x: " + var1 + " y: " + var2 + " val: " + var3 + " w: " + this.width + " h: " + this.height);
      }
   }

   private int ap(int var1, int var2) {
      int var3 = var1 + var2 * this.height;
      return this.ayQ ? var3 * 4 + 3 : var3;
   }

   public int Da() {
      return this.aaS;
   }
}
