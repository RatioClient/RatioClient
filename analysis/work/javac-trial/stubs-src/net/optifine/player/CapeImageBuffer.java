package net.optifine.player;

import java.awt.image.BufferedImage;
import mc.bet;
import mc.bfm;
import mc.jy;

public class CapeImageBuffer implements bfm {
   public CapeImageBuffer(bet playerInfo, jy resourceLocation) {}
   public CapeImageBuffer(Object image, String url) {}
   public boolean isElytraOfCape() { return false; }
   public void close() {}
   public void cleanup() {}
   public BufferedImage a(BufferedImage image) { return image; }
   public void a() { this.cleanup(); }
}
