package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLUtil;

public class cS extends OutputStream {
   private static final Logger LOGGER = LogManager.getLogger(cS.class);
   private final StringBuilder buffer = new StringBuilder();
   private boolean iB = LWJGLUtil.DEBUG;

   public cS() throws Exception {
      this.p(true);
   }

   private void p(boolean var1) throws Exception {
      try {
         Class var2 = Class.forName("jdk.internal.misc.Unsafe");
         Field var13 = var2.getDeclaredField("theUnsafe");
         AccessController.doPrivileged(new cT(this, var13));
         Object var14 = var13.get(null);
         Field var5 = LWJGLUtil.class.getDeclaredField("DEBUG");
         Method var6 = var2.getDeclaredMethod("staticFieldBase", Field.class);
         Object var7 = var6.invoke(var14, var5);
         Method var8 = var2.getDeclaredMethod("staticFieldOffset", Field.class);
         long var9 = (Long)var8.invoke(var14, var5);
         Method var11 = var2.getDeclaredMethod("putObject", Object.class, long.class, Object.class);
         var11.invoke(var14, var7, var9, var1);
      } catch (Exception var12) {
         LOGGER.info("Unsafe class not accessible (" + var12.getMessage() + "), trying legacy method");
         Field var3 = LWJGLUtil.class.getDeclaredField("DEBUG");
         Field var4 = Field.class.getDeclaredField("modifiers");
         AccessController.doPrivileged(new cU(this, var4, var3));
         var4.setInt(var3, var3.getModifiers() & -17);
         var3.setBoolean(null, var1);
      }
   }

   @Override
   public void write(int var1) {
      this.buffer.append((char)var1);
      if (var1 == 10) {
         String var2 = this.buffer.toString();
         if (var2.startsWith("[LWJGL] ")) {
            db.jZ = db.jZ + var2;
         }

         this.buffer.setLength(0);
      }
   }

   @Override
   public void close() throws IOException {
      super.close();

      try {
         this.p(this.iB);
      } catch (Exception var2) {
      }
   }
}
