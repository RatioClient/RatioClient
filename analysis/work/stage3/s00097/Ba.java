package net.badlion.a;
import mc.*;

import java.awt.Color;

class Ba implements net.badlion.clientcommon.util.cx<String> {
   Ba(AZ var1) {
      this.Zz = var1;
   }

   public void av(String var1) {
      if (var1.length() < AZ.a(this.Zz).getMaxLength()) {
         if (!AZ.a(this.Zz).getClasses().contains("color-picker-popup-effect-input-max")) {
            AZ.a(this.Zz).bT("color-picker-popup-effect-input-max");
         }
      } else {
         Color var2 = net.badlion.clientcommon.util.W.mo(var1);
         float[] var3 = new float[3];
         float[] var4 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), var3);
         AZ.a(this.Zz, var4[0]);
         AZ.b(this.Zz, var4[1]);
         AZ.c(this.Zz, var4[2]);
         this.Zz.Cp();
         AZ.b(this.Zz);
         if (AZ.a(this.Zz).getClasses().contains("color-picker-popup-effect-input-max")) {
            AZ.a(this.Zz).bU("color-picker-popup-effect-input-max");
         }
      }
   }
}
