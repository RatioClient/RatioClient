package mc;
import mc.et.a;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class avj {
   private static Class<?> configClass;
   private static final Logger a;
   private static final DateFormat b;
   private static IntBuffer c;
   private static int[] d;

   public static eu a(File var0, int var1, int var2, bfw var3) {
      return a(var0, (String)null, var1, var2, var3);
   }

   public static eu a(File var0, String var1, int var2, int var3, bfw var4) {
      return saveScreenshot(var0, var1, var2, var3, var4, true);
   }

   public static eu saveScreenshot(File var0, String var1, int var2, int var3, bfw var4, boolean var5) {
      try {
         File var6 = new File(var0, "screenshots");
         var6.mkdir();
         ave var7 = ave.A();
         avr var8 = new avr(var7);
         int var9 = var8.e();
         int var10;
         int var11;
         if (!Launch.OPTIFINE_LOADED || !Launch.OPTIFINE_VERSION.equals("L5") && !Launch.OPTIFINE_VERSION.equals("M5")) {
            var10 = 1;
            var11 = var9;
         } else {
            Method var12 = configClass.getDeclaredMethod("getScreenshotSize");
            var10 = (Integer)var12.invoke(null);
            var11 = getOptifineGuiScale();
         }

         boolean var19 = bqs.i() && var10 > 1;
         if (var19) {
            setOptifineGuiScale(var9 * var10);
            var7.frameResize(var2 * var10, var3 * var10);
            bfl.E();
            bfl.m(16640);
            var7.b().a(true);
            Field var13 = configClass.getDeclaredField("renderPartialTicks");
            float var14 = (Float)var13.get(null);
            var7.o.a(var14, System.nanoTime());
         }

         if (bqs.i()) {
            var2 = var4.a;
            var3 = var4.b;
         }

         int var20 = var2 * var3;
         if (c == null || c.capacity() < var20) {
            c = BufferUtils.createIntBuffer(var20);
            d = new int[var20];
         }

         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3317, 1);
         ((Buffer)c).clear();
         if (bqs.i()) {
            bfl.i(var4.g);
            GL11.glGetTexImage(3553, 0, 32993, 33639, c);
         } else {
            GL11.glReadPixels(0, 0, var2, var3, 32993, 33639, c);
         }

         c.get(d);
         bml.a(d, var2, var3);
         BufferedImage var21 = null;
         if (bqs.i()) {
            var21 = new BufferedImage(var4.c, var4.d, 1);
            int var15 = var4.b - var4.d;

            for (int var16 = var15; var16 < var4.b; var16++) {
               for (int var17 = 0; var17 < var4.c; var17++) {
                  var21.setRGB(var17, var16 - var15, d[var16 * var4.a + var17]);
               }
            }
         } else {
            var21 = new BufferedImage(var2, var3, 1);
            var21.setRGB(0, 0, var2, var3, d, 0, var2);
         }

         if (var19) {
            var7.b().e();
            bfl.F();
            setOptifineGuiScale(var11);
            var7.frameReset();
         }

         File var23;
         if (var1 == null) {
            var23 = a(var6);
         } else {
            var23 = new File(var6, var1);
         }

         ImageIO.write(var21, "png", var23);
         fa var24 = new fa(var23.getName());
         var24.b().a(new et(et.a.b, var23.getAbsolutePath()));
         var24.b().d(true);
         return new fb("screenshot.success", var24);
      } catch (Exception var18) {
         a.warn("Couldn't save screenshot", var18);
         return new fb("screenshot.failure", var18.getMessage());
      }
   }

   public static String getHexString(byte[] var0) {
      String var1 = "";

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1 = var1 + Integer.toString((var0[var2] & 255) + 256, 16).substring(1);
      }

      return var1;
   }

   private static File a(File var0) {
      String var1 = b.format(new Date()).toString();
      int var2 = 1;

      while (true) {
         File var3 = new File(var0, var1 + (var2 == 1 ? "" : "_" + var2) + ".png");
         if (!var3.exists()) {
            return var3;
         }

         var2++;
      }
   }

   private static int getOptifineGuiScale() throws NoSuchMethodException, IllegalAccessException, NoSuchFieldException, InvocationTargetException {
      Method var0 = configClass.getDeclaredMethod("getGameSettings");
      Object var1 = var0.invoke(null);
      return (Integer)var1.getClass().getDeclaredField("aL").get(var1);
   }

   private static void setOptifineGuiScale(int var0) throws NoSuchMethodException, IllegalAccessException, NoSuchFieldException, InvocationTargetException {
      Method var1 = configClass.getDeclaredMethod("getGameSettings");
      Object var2 = var1.invoke(null);
      Field var3 = var2.getClass().getDeclaredField("aL");
      var3.set(var2, var0);
   }

   static {
      if (Launch.OPTIFINE_LOADED) {
         try {
            configClass = Class.forName("Config");
         } catch (Exception var1) {
            var1.printStackTrace();
         }
      }

      a = LogManager.getLogger();
      b = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
   }
}
