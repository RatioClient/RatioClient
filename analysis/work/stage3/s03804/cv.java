package net.badlion.a;
import mc.*;

import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cv {
   private static final Logger logger = LogManager.getLogger();
   private final jy hF;
   protected int hG = -1;
   protected boolean hH;
   private boolean hI;
   boolean hJ = false;
   boolean hK = false;
   private ByteBuffer buffer;
   private int width;
   private int height;
   private net.badlion.clientcommon.util.j.a hL = null;

   public cv(jy var1) {
      this.hF = var1;
   }

   public void c(bni var1) {
      InputStream var2 = null;

      try {
         bnh var3 = var1.a(this.hF);
         var2 = var3.b();
         net.badlion.clientcommon.util.bC var4 = new net.badlion.clientcommon.util.bC(var2);
         this.width = var4.getWidth();
         this.height = var4.getHeight();
         this.hL = new net.badlion.clientcommon.util.j.a(this.width, this.height);
         this.buffer = ByteBuffer.allocateDirect(4 * this.width * this.height);
         net.badlion.clientcommon.util.bC.a var5 = var4.a(net.badlion.clientcommon.util.bC.cHQ);
         var4.a(this.buffer, this.width * 4, var5);
         ((Buffer)this.buffer).flip();
         this.hH = false;
         this.hI = false;
         if (var3.c()) {
            try {
               bon var6 = var3.a("texture");
               if (var6 != null) {
                  this.hH = var6.a();
                  this.hI = var6.b();
               }
            } catch (RuntimeException var10) {
               logger.warn("Failed reading metadata of: " + this.hF, var10);
            }
         }

         this.hJ = true;
      } finally {
         if (var2 != null) {
            var2.close();
         }
      }
   }

   public void M(int var1) {
      this.hG = var1;
   }

   public int eD() {
      this.hG = bml.a();
      return this.hG;
   }

   public int eE() {
      if (this.hG == -1) {
         this.hG = bml.a();
      }

      return this.hG;
   }

   public void eF() {
      if (this.hG != -1) {
         bml.a(this.hG);
         this.hG = -1;
         this.cleanup();
      }
   }

   public void cleanup() {
      if (this.hJ) {
         this.buffer = null;
      }
   }

   public boolean eG() {
      return this.hJ;
   }

   public boolean eH() {
      return this.hK;
   }

   public void o(boolean var1) {
      this.hK = var1;
      if (var1) {
         this.cleanup();
      }
   }

   public ByteBuffer getBuffer() {
      return this.buffer;
   }

   public boolean eI() {
      return this.hH;
   }

   public boolean eJ() {
      return this.hI;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public net.badlion.clientcommon.util.j.a eK() {
      return this.hL;
   }
}
