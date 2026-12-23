package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

public class aBn implements aBo {
   private final BufferedImage cqj;

   public aBn(BufferedImage var1) {
      this.cqj = var1;
   }

   @Override
   public int getWidth() {
      return this.cqj.getWidth();
   }

   @Override
   public int getHeight() {
      return this.cqj.getHeight();
   }

   @Override
   public int bN(int var1, int var2) {
      return this.cqj.getRGB(var1, var2);
   }

   @Override
   public void cleanUp() {
   }
}
