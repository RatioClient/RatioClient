package net.badlion.clientcommon.util;
import mc.*;

import java.util.Iterator;
import net.badlion.a.WF;
import net.badlion.a.WL;
import net.badlion.a.Yl;
import net.badlion.a.aBS;
import net.badlion.a.awt;
import net.badlion.a.db;

public class E {
   public static final String caM = "blc_blur_v2.0";
   public static final String cDC = "blc_blur_v2.0-new";
   public static final String cDD = "blc_blur_v2.0-1.21.6";

   public static void bAB() {
      boolean var0 = bAC();
      boolean var1 = isRunning();
      if (var0 && !var1) {
         bAD();
      } else if (!var0 && var1) {
         bAE();
      }
   }

   public static boolean bAC() {
      if (WF.aic()) {
         return false;
      } else if (db.iW.aeu() && db.minecraft.Vf()) {
         Yl var0 = db.getInstance().getWrapper().getActiveModProfile();
         return var0.getMotionBlur().isEnabled() && var0.getMotionBlur().bkr()
            || var0.getInventoryBlur().beU()
            || var0.getColorSaturation().isEnabled() && var0.getColorSaturation().bdT().isTrue();
      } else {
         return false;
      }
   }

   public static boolean a(String var0, String var1, float... var2) {
      int var3 = 0;

      for (WL var5 : db.minecraft.Va().adI()) {
         if (var5.getProgramFilename().equals(var0) && var5.ew(var1)) {
            if (var2.length == 3) {
               var5.a(var1, var2[0], var2[1], var2[2]);
            } else if (var2.length == 2) {
               var5.c(var1, var2[0], var2[1]);
            } else if (var2.length == 1) {
               var5.d(var1, var2[0]);
            }

            var3++;
         }
      }

      return var3 > 0;
   }

   public static boolean isRunning() {
      Iterator var0 = db.minecraft.Va().adI().iterator();
      if (!var0.hasNext()) {
         return false;
      } else {
         WL var1 = (WL)var0.next();
         String var2 = var1.getProgramFilename();
         return awt.caM.equals(var2) || net.badlion.clientcommon.mods.render.aZ.cbS.contains(var2) || net.badlion.clientcommon.mods.render.T.caM.equals(var2);
      }
   }

   public static void bdQ() {
      if (!isRunning() && bAC()) {
         bAD();
      }
   }

   public static void bAD() {
      if (!isRunning()) {
         db.iW.aem();
         db.getInstance().getWrapper().setShaderIndex(21);
         if (db.getInstance().fr().is1_21_6AndUp()) {
            db.getInstance().getWrapper().loadShader(db.jd.dY("blc_blur_v2.0-1.21.6"));
         } else if (db.getInstance().fr().ordinal() >= aBS.v1_21_2.ordinal()) {
            db.getInstance().getWrapper().loadShader(db.jd.dY("blc_blur_v2.0-new"));
         } else {
            db.getInstance().getWrapper().loadShader(db.jd.dY("shaders/post/blc_blur_v2.0.json"));
         }

         Yl var0 = db.getInstance().getWrapper().getActiveModProfile();
         if (var0.getMotionBlur().isEnabled() && !var0.getInventoryBlur().beU()) {
            var0.getMotionBlur().gk(true);
         }

         if (var0.getInventoryBlur().isEnabled()) {
            var0.getInventoryBlur().gk(true);
         }

         if (var0.getColorSaturation().isEnabled() && var0.getColorSaturation().bdT().isTrue()) {
            var0.getColorSaturation().gk(true);
         }

         db.iW.aen();
      }
   }

   public static void bAE() {
      if (isRunning()) {
         db.minecraft.Va().adH();
         Yl var0 = db.getInstance().getWrapper().getActiveModProfile();
         if (!var0.getMotionBlur().isEnabled()) {
            var0.getMotionBlur().bdS();
         }

         if (!var0.getInventoryBlur().isEnabled()) {
            var0.getInventoryBlur().bdS();
         }

         if (!var0.getColorSaturation().isEnabled()) {
            var0.getColorSaturation().bdS();
         }
      }
   }
}
