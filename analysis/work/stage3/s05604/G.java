package net.badlion.clientcommon.util;
import mc.*;

import java.awt.Rectangle;
import java.nio.ByteBuffer;
import net.badlion.a.IP;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class G {
   public static void a(Rectangle[] var0, ByteBuffer var1, int var2, int var3, IP var4) {
      int var5 = var4.Da();
      if (var5 != -1) {
         int var6 = var4.getWidth();
         int var7 = var4.getHeight();
         db.iW.cw(var5);
         if (var6 == var2 && var7 == var3) {
            GL11.glPixelStorei(3314, var2);

            for (Rectangle var11 : var0) {
               GL11.glPixelStorei(3315, var11.y);
               GL11.glPixelStorei(3316, var11.x);
               GL11.glTexSubImage2D(3553, 0, var11.x, var11.y, var11.width, var11.height, 32993, 33639, var1);
            }

            GL11.glPixelStorei(3315, 0);
            GL11.glPixelStorei(3316, 0);
            GL11.glPixelStorei(3314, 0);
         } else {
            GL11.glPixelStorei(3315, 0);
            GL11.glPixelStorei(3316, 0);
            GL11.glPixelStorei(3314, 0);
            var4.setWidth(var2);
            var4.setHeight(var3);
            GL11.glTexImage2D(3553, 0, 32856, var2, var3, 0, 32993, 33639, var1);
         }

         db.iW.cw(0);
      }
   }
}
