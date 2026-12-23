package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

public class Fe extends Ab<Fe> {
   public static boolean afA = false;
   private static final List<Xv.a> afB = Arrays.asList(
      Xv.a.KEY_F1,
      Xv.a.KEY_F2,
      Xv.a.KEY_F3,
      Xv.a.KEY_F4,
      Xv.a.KEY_F4,
      Xv.a.KEY_F5,
      Xv.a.KEY_F6,
      Xv.a.KEY_F7,
      Xv.a.KEY_F8,
      Xv.a.KEY_F9,
      Xv.a.KEY_F10,
      Xv.a.KEY_F11,
      Xv.a.KEY_F12,
      Xv.a.KEY_UNKNOWN,
      Xv.a.KEY_ESCAPE,
      Xv.a.KEY_CAPS_LOCK,
      Xv.a.KEY_SCROLL_LOCK,
      Xv.a.KEY_POWER
   );
   private final II SL;
   private final MutableInt renderStringId = new MutableInt(-1);
   private final String category;
   private gm afC;
   private boolean Hx = false;
   private net.badlion.clientcommon.util.cx<gm> Pk;
   private boolean afD = false;
   private int afE = -1;
   private int afF = -1;
   private int afG = -1;
   private int afH = -1;

   public Fe(gm var1, String var2) {
      if (var1 == null) {
         throw new IllegalArgumentException("MultiKeybind element created with null keybind!");
      } else {
         this.afC = var1;
         this.category = var2;
         this.a(new Kc[]{Kc.RENDER, Kc.KEY_PRESS, Kc.KEY_RELEASE, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER, Kc.CURSOR_TYPE});
         this.bT("keybind");
         this.y(this.SL = new II(this.Ew()).a(IJ.a.LEFT).cC(true));
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      yQ var4 = db.getInstance().fI();
      if (!this.afD) {
         if (var3 == 0 && this.H(var1, var2) && !var4.Ah()) {
            this.afC.G(true);
            yQ.bc(true);
            this.afD = true;
            var4.q(this);
            this.SL.cA("");
            this.SL.cD(true);
            return true;
         } else {
            return false;
         }
      } else {
         int var5 = -100 + var3;
         return this.bm(var5);
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width, this.height) ? gG.a.HAND : super.B(var1, var2);
   }

   @Override
   public boolean d(char var1, int var2) {
      if (var2 <= -98) {
         return false;
      } else {
         return this.afD ? this.bm(var2) : false;
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         return false;
      } else {
         this.Hx = this.H(var1, var2);
         return this.Hx;
      }
   }

   private boolean bm(int var1) {
      if (var1 == db.jG.j(Xv.a.KEY_ESCAPE)) {
         this.afE = 0;
         this.afF = -1;
         this.afG = -1;
         this.afH = -1;
         this.save();
         return true;
      } else {
         Xv.a var2 = db.jG.dL(var1);
         if (this.afC.ml()) {
            if (db.jG.l(var2)) {
               if (!this.aa(this.afG, this.afH)) {
                  this.cancel();
                  return true;
               }

               this.afF = var1;
            } else if (db.jG.m(var2)) {
               if (!this.aa(this.afF, this.afH)) {
                  this.cancel();
                  return true;
               }

               this.afG = var1;
            } else {
               if (!db.jG.n(var2)) {
                  if ((this.afF >= 0 || this.afG >= 0 || this.afH >= 0) && afB.contains(var2)) {
                     db.getInstance()
                        .fI()
                        .b(
                           new qk(LC.b("Keybind"), LC.b("You are not allowed to combine keys with {0}", db.minecraft.getKeyName(var1)), LC.b("Ok"), null, null),
                           true
                        );
                     this.cancel();
                     return true;
                  }

                  this.afE = var1;
                  this.save();
                  return true;
               }

               if (!this.aa(this.afF, this.afG)) {
                  this.cancel();
                  return true;
               }

               this.afH = var1;
            }
         }

         if (this.afE == -1) {
            this.afE = var1;
         }

         if (!this.afC.ml()) {
            this.save();
         }

         return true;
      }
   }

   @Override
   public boolean e(char var1, int var2) {
      if (this.afD) {
         this.save();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      Jm var3 = var2.om();
      db.iW.aem();
      db.iW.adZ();
      String var4 = "";
      if (this.afD) {
         if (this.afC.ml()) {
            if (this.afF >= 0) {
               var4 = var4 + "CTRL + ";
            } else if (this.afG >= 0) {
               var4 = var4 + "ALT + ";
            } else if (this.afH >= 0) {
               var4 = var4 + "SHIFT + ";
            }
         }

         if (System.currentTimeMillis() % 1000L > 500L) {
            var4 = var4 + "";
         } else {
            var4 = var4 + "____";
         }
      } else {
         var4 = this.afC.getName();
      }

      float var5 = var3.Ji();
      float var6 = this.width - 2.0F;
      String var7 = net.badlion.clientcommon.util.aQ.a(var4, var6, new Ff(this, var5));
      float var8;
      if (var7 != null) {
         var8 = db.customFontManager.a(MT.OPEN_SANS_BOLD, var5, var7);
      } else {
         var8 = db.customFontManager.a(MT.OPEN_SANS_BOLD, var5, var4);
         var7 = var4;
      }

      float var9 = this.x + (this.width - var8) * 0.5F;
      float var10 = this.y + this.height * 0.5F;
      boolean var11 = db.jI.c(this.afC, this.category);
      short var12 = 255;
      if (var11 && !this.afD) {
         var12 = 0;
      }

      net.badlion.clientcommon.util.U var13 = var3.getTextColor().Ay();
      db.customFontManager
         .a(
            this.Hv,
            this.Wf,
            this.renderStringId,
            var1.om().Jj(),
            var9,
            var10,
            var5,
            var7,
            MO.DESCENT,
            MO.ASCENT,
            var13.getRed(),
            var13.getGreen() & var12,
            var13.getBlue() & var12,
            var13.getAlpha()
         );
   }

   @Override
   protected aCN d(gM<?> var1) {
      return this.Hx && var1.oh() != null ? var1.oh() : super.d(var1);
   }

   private boolean aa(int var1, int var2) {
      if (var1 == -1 && var2 == -1) {
         return true;
      } else {
         db.getInstance()
            .fI()
            .b(
               new qk(LC.b("Keybind"), LC.b("You can only use CTRL + ?, ALT + ? or SHIFT + ? and no CTRL + SHIFT + ? combination"), LC.b("Ok"), null, null),
               true
            );
         return false;
      }
   }

   private void cancel() {
      this.afE = -1;
      this.afF = -1;
      this.afG = -1;
      this.afH = -1;
      yQ.bc(false);
      this.afC.G(false);
      this.afD = false;
      db.getInstance().fI().q(null);
      this.SL.cA(this.Ew());
   }

   private void save() {
      this.afC.reset();
      if (this.afE != -1) {
         this.afC.mi().setValue(this.afF >= 0 && this.afF != this.afE);
         this.afC.mj().setValue(this.afG >= 0 && this.afG != this.afE);
         this.afC.mk().setValue(this.afH >= 0 && this.afH != this.afE);
         this.afC.b(db.jG.dL(this.afE));
      }

      this.cancel();
      if (this.Pk != null) {
         this.Pk.update(this.afC);
      }

      db.getInstance().getModProfileManager().aoe();
   }

   public Fe C(net.badlion.clientcommon.util.cx<gm> var1) {
      this.Pk = var1;
      return this;
   }

   public Fe e(gm var1) {
      if (var1 == null) {
         throw new RuntimeException("MultiKeybind element received update with null keybind!");
      } else {
         this.afC = var1;
         return this;
      }
   }

   private String Ew() {
      String var1 = db.jI.a(this.afC, this.category);
      return var1 != null ? LC.b("Overridden by: {0}", var1) : "";
   }
}
