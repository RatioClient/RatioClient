package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fR extends Event {
   private final String rC;
   private final double rD;
   private final double rE;
   private final double rF;
   private float rG;
   private final float rH;

   public fR(String var1, double var2, double var4, double var6, float var8, float var9) {
      super(net.badlion.clientcommon.event.a.SOUND_EVENT);
      this.rC = var1;
      this.rD = var2;
      this.rE = var4;
      this.rF = var6;
      this.rG = var8;
      this.rH = var9;
   }

   public String lM() {
      return this.rC;
   }

   public String lN() {
      return asK.getUniversalNameForSound(this.rC);
   }

   public double lO() {
      return this.rD;
   }

   public double lP() {
      return this.rE;
   }

   public double lQ() {
      return this.rF;
   }

   public float lR() {
      return this.rG;
   }

   public void w(float var1) {
      this.rG = var1;
   }

   public float lS() {
      return this.rH;
   }
}
