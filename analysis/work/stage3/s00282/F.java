package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Cursor;
import org.lwjgl.input.Mouse;

public class F implements gG {
   private Map<gG.a, Cursor> dg = new HashMap<>();
   private gG.a dh = gG.a.NORMAL;
   private boolean di = false;

   public F() {
      int var1 = Cursor.getMinCursorSize();
      int var2 = Cursor.getMaxCursorSize();
      LogManager.getLogger().info("Min Cursor Size: " + var1 + " max: " + var2);
      if (var2 < 24) {
         this.di = true;
      } else {
         this.a(gG.a.MOVE);
         this.a(gG.a.NWSE_RESIZE);
         this.a(gG.a.NESW_RESIZE);
         this.a(gG.a.EDIT_TEXT);
         this.a(gG.a.HAND);
      }
   }

   @Override
   public void a(gG.a var1) {
      try {
         BufferedImage var2 = ImageIO.read(
            this.getClass().getResourceAsStream("/assets/minecraft/blc/textures/mouse/" + var1.name().toLowerCase(Locale.US) + ".png")
         );
         Cursor var3 = this.b(var2);
         this.dg.put(var1, var3);
      } catch (Exception var4) {
         LogManager.getLogger().catching(var4);
      }
   }

   private Cursor b(BufferedImage var1) {
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      int var4 = Math.min(Math.max(var2, Cursor.getMinCursorSize()), Cursor.getMaxCursorSize());
      int[] var5 = new int[var4 * var4];
      int var6 = 0;

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var4; var8++) {
            int var9 = 0;

            try {
               var9 = var1.getRGB(var7, var8);
            } catch (Exception var11) {
            }

            var5[var6++] = var9;
         }
      }

      IntBuffer var12 = BufferUtils.createIntBuffer(var4 * var4);
      var12.put(var5);
      ((Buffer)var12).rewind();
      LogManager.getLogger().info("Loading cursor: w: " + var2 + " h: " + var3);
      return new Cursor(var4, var4, var2 / 2, var3 / 2, 1, var12, null);
   }

   @Override
   public boolean b(gG.a var1) {
      if (this.di) {
         return false;
      } else if (this.dh.equals(var1)) {
         return true;
      } else if (var1.equals(gG.a.NORMAL)) {
         this.cL();
         return true;
      } else {
         try {
            Cursor var2 = this.dg.get(var1);
            if (var2 != null) {
               Mouse.setNativeCursor(var2);
               this.dh = var1;
               return true;
            }
         } catch (Exception var3) {
            LogManager.getLogger().catching(var3);
         }

         return false;
      }
   }

   @Override
   public void cL() {
      if (!this.di) {
         if (this.dh != gG.a.NORMAL) {
            try {
               Mouse.setNativeCursor(null);
               this.dh = gG.a.NORMAL;
            } catch (Exception var2) {
               LogManager.getLogger().catching(var2);
            }
         }
      }
   }
}
