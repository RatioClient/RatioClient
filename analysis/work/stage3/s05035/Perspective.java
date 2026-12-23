package net.badlion.client.mods.misc;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.XG;
import net.badlion.a.aBP;
import net.badlion.a.aar;
import net.badlion.a.ahU;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.aF;

@aBP
public class Perspective extends aar {
   @aBP
   public static float getPitch() {
      if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
         return unlockedPitch;
      } else {
         UI var0 = db.minecraft.Vj();
         return var0 == null ? 0.0F : var0.WH();
      }
   }

   @aBP
   public static float getYaw() {
      if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
         return unlockedYaw;
      } else {
         UI var0 = db.minecraft.Vj();
         return var0 == null ? 0.0F : var0.WG();
      }
   }

   @aBP
   public static void rotatePitch(float var0, float var1, float var2, float var3) {
      ahU.aBJ();
      if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
         db.iW.A(unlockedPitch, var1, var2, var3);
         aF.glRotatef(unlockedPitch, var1, var2, var3, false);
      } else {
         db.iW.A(var0, var1, var2, var3);
         aF.glRotatef(var0, var1, var2, var3, false);
      }
   }

   @aBP
   public static void rotateYaw(float var0, float var1, float var2, float var3) {
      if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
         db.iW.A(unlockedYaw + 180.0F, var1, var2, var3);
         aF.glRotatef(unlockedYaw + 180.0F, var1, var2, var3, false);
      } else {
         db.iW.A(var0, var1, var2, var3);
         aF.glRotatef(var0, var1, var2, var3, false);
      }
   }

   @aBP
   public static void setAngles(float var0, float var1) {
      if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
         prevUnlockedYaw = unlockedYaw;
         prevUnlockedPitch = unlockedPitch;
         unlockedYaw = (float)(unlockedYaw + var0 * 0.15);
         unlockedPitch = (float)(unlockedPitch - var1 * 0.15);
         unlockedPitch = XG.v(unlockedPitch, -90.0F, 90.0F);
         if (unlockedYaw != prevUnlockedYaw || unlockedPitch != prevUnlockedPitch) {
            db.minecraft.Vk();
         }
      } else if (db.minecraft.UP() != null) {
         db.minecraft.UP().setAngles(var0, var1);
      }
   }
}
