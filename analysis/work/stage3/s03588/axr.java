package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import net.badlion.clientcommon.event.Event;

public class axr extends net.badlion.clientcommon.mods.render.bF {
   private transient int clL = net.badlion.clientcommon.util.W.S(255, 95, 99, 110);
   private transient int clM = net.badlion.clientcommon.util.W.S(255, 255, 255, 255);
   private transient int clN = net.badlion.clientcommon.util.W.S(255, 30, 215, 96);
   private transient net.badlion.a.axs clO;
   private transient BufferedImage clP;
   private transient auh aUF = new auh(this);
   private transient boolean clQ = false;
   private transient boolean clR = false;
   private static boolean eP = false;
   private transient net.badlion.a.axv clS;
   private transient axy clT;
   private transient net.badlion.a.axu clU;
   private transient axx clV;
   @aBP
   private aCN backgroundColor = new aCN(net.badlion.clientcommon.util.W.S(159, 29, 29, 29));
   @aBP
   private net.badlion.clientcommon.util.az fancyFont = new net.badlion.clientcommon.util.az(true);

   public axr() {
      super(LC.cW("Music"), LC.cW("Play your music through the Badlion Client!"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(51, 60);
      this.clU = new net.badlion.a.axu();
      this.clV = new axx();
      this.clS = new net.badlion.a.axv(this);
      this.clT = new axy();
   }

   @Override
   public void init() {
      this.setShowInModslist(false);
   }

   @Override
   public void reset() {
      this.backgroundColor = new aCN(net.badlion.clientcommon.util.W.S(159, 29, 29, 29));
      this.fancyFont.setValue(true);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
   }

   public axx blp() {
      return this.clV;
   }

   public net.badlion.a.axu blq() {
      return this.clU;
   }

   public axy blr() {
      return this.clT;
   }

   public boolean bls() {
      return this.clQ;
   }

   public boolean blt() {
      return this.clR;
   }

   public void k(BufferedImage var1) {
      if (var1 == null) {
         this.clO = null;
         this.clP = null;
      } else {
         this.clP = var1;
      }
   }

   private String aw(double var1) {
      int var3 = (int)var1;
      var3 /= 1000;
      int var4 = var3 % 60;
      var3 /= 60;
      int var5 = var3 % 60;
      var3 /= 60;
      if (var3 == 0) {
         return var5 + ":" + (var4 < 10 ? "0" + var4 : var4);
      } else {
         int var6 = var3 % 60;
         return var6 + ":" + (var5 < 10 ? "0" + var5 : var5) + ":" + (var4 < 10 ? "0" + var4 : var4);
      }
   }

   private String B(String var1, int var2) {
      if (var1 == null) {
         return "";
      } else {
         String var3 = var1.substring(0, var2);
         if (var1.charAt(var2) != ' ') {
            int var4 = var3.lastIndexOf(" ");
            if (var4 != -1) {
               var3 = var3.substring(0, var4);
            }
         }

         if (var1.length() != var3.length()) {
            var3 = var3 + "...";
         }

         return var3;
      }
   }

   private boolean l(int var1, int var2, int var3, int var4, int var5, int var6) {
      var3 = (int)(var3 * this.getScaleX());
      var4 = (int)(var4 * this.getScaleY());
      var5 = (int)(var5 * this.getScaleX());
      var6 = (int)(var6 * this.getScaleY());
      var3 += this.getX();
      var4 += this.getY();
      return net.badlion.clientcommon.util.ap.l(var1, var2, var3, var4, var5, var6);
   }

   private boolean bL(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.l(var1, var2, this.getX(), this.getY(), (int)(457.0 * this.getScaleX()), (int)(80.0 * this.getScaleY()));
   }

   private boolean blu() {
      return this.clV.premium && this.clV.cmB;
   }

   public static void a(WJ var0, int var1, int var2, int var3, int var4) {
      db.minecraft.UM().q(var0);
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iY.b(var1, var2, var3, var4, var3, var4, var3, var4);
   }

   public static void a(WJ var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      db.jl.a(var0);
      db.iW.adZ();
      db.iW.aW(776, 1);
      db.iY.c(var1, var2, 0.0F, 0.0F, var5, var6, var3, var4, var5, var6);
   }

   public static boolean isDragging() {
      return eP;
   }
}
