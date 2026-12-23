package net.badlion.clientcommon.util;
import mc.*;

import java.awt.image.BufferedImage;

public class aT {
   private BufferedImage cqj;
   private int[] cqs;

   public aT(BufferedImage var1) {
      this.cqj = var1;
   }

   public BufferedImage bBK() {
      return net.badlion.clientcommon.hooks.o.copyImage(this.cqj);
   }

   public BufferedImage getImage() {
      return this.cqj;
   }

   public void t(BufferedImage var1) {
      this.cqj = var1;
      this.cqs = null;
   }

   public int getWidth() {
      return this.cqj.getWidth();
   }

   public int getHeight() {
      return this.cqj.getHeight();
   }

   public int[] bBL() {
      int[] var1 = this.cqs;
      return var1 == null ? (this.cqs = net.badlion.clientcommon.hooks.o.getPixelData(this.cqj)) : var1;
   }
}
