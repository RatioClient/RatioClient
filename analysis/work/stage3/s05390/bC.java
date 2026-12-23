package net.badlion.clientcommon.mods.render;
import mc.*;

import java.text.DecimalFormat;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UO;
import net.badlion.a.Xi;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.asy;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.eK;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class bC extends bF {
   private transient double ccC = 0.0;
   private transient long ccD = 0L;
   private transient bC.a ccE = bC.a.HAS_NOT_ATTACKED;
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private final transient auh aUF;
   private final transient DecimalFormat ccF = new DecimalFormat("#0.00");
   private final transient gp bYX = new gp(LC.cW("Reach"), true);
   @aBP
   private final MutableBoolean reversed = new MutableBoolean(true);
   @aBP
   private final MutableBoolean show0Blocks = new MutableBoolean(true);
   @aBX(
      bpW = "4.3.2"
   )
   @aBP
   private final aCN playerHighlightColor = new aCN(536879820);
   @aBX(
      bpW = "4.3.2"
   )
   @aBP
   private final MutableBoolean highlightPlayerInRange = new MutableBoolean(false);
   private transient String ccG = "0.00";

   public bC() {
      super(LC.cW("Reach Display"), LC.cW("Display distance to target hit for attacks"), false, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931100-Reach-Display-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(78, 78);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 0.9953125F, 0.013888889F, 130.0F, 30.0F, 1920, 1080));
      this.bC(200, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.REACH, new bD(this));
      super.init();
      this.r(this.reversed.booleanValue(), false);
      this.registerEvent(net.badlion.clientcommon.event.a.ATTACK_ENTITY);
   }

   @Override
   public void reset() {
      this.r(true, true);
      this.show0Blocks.setValue(true);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.playerHighlightColor.setColor(536879820);
      this.playerHighlightColor.d(aCN.a.STATIC);
      this.highlightPlayerInRange.setFalse();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      this.ccX = true;
      super.a(var3, var2);
      var3.a(YJ.GENERAL)
         .a(new Zh(LC.b("Reversed Order"), this.reversed, var1x -> this.r(var1x.booleanValue(), true)), new Zh(LC.b("Show 0 Blocks"), this.show0Blocks));
      var3.fg(LC.b("Visual"))
         .a(new Zh(LC.b("Highlight Players In Range"), this.highlightPlayerInRange), new Zj(LC.b("Highlight"), this.playerHighlightColor).aoK());
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      if (var1 instanceof fq && this.ccC != 0.0 && System.currentTimeMillis() > this.ccD + 2000L) {
         this.ccE = bC.a.HAS_NOT_ATTACKED;
      }

      if (var1 instanceof eK) {
         eK var2 = (eK)var1;
         Xw var3 = this.gameInstance.UU();
         if (var3 != null && var3.ajU() == Xw.a.ENTITY && var3.ajV().Wy() == var2.kw().Wy()) {
            Vector3dc var4 = this.gameInstance.Vj().bU(1.0F);
            double var5 = this.gameInstance.UP() != null && this.gameInstance.UP().YN() ? 6.0 : 3.0;
            this.ccC = Math.min(var3.ajW().distance(var4), var5);
            this.ccE = bC.a.ATTACKING;
         } else {
            this.ccE = bC.a.NOT_ON_TARGET;
         }

         this.ccD = System.currentTimeMillis();
      }

      super.onEvent(var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         boolean var3 = net.badlion.a.db.getInstance().fD().isOpen();
         bC.a var4 = var3 ? bC.a.ATTACKING : this.ccE;
         String var2;
         switch (var4) {
            case NOT_ON_TARGET:
               var2 = LC.b("Not on target?");
               this.ccG = var2;
               break;
            case HAS_NOT_ATTACKED:
               if (!this.show0Blocks.isTrue()) {
                  var2 = LC.b("No Target");
                  this.ccG = var2;
                  break;
               } else {
                  this.ccC = 0.0;
               }
            case ATTACKING:
            default:
               String var5;
               if (var3) {
                  var5 = "2.50";
               } else {
                  var5 = this.ccF.format(this.ccC).replace(',', '.');
               }

               if (this.customModText.bia()) {
                  this.ccG = var5;
               }

               var2 = this.reversed.isTrue() ? LC.b("{0} blocks", var5) : LC.b("Blocks: {0}", var5);
         }

         switch (this.ccT) {
            case TEXT:
               this.bYX.setValue(var2);
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var11 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var11);
                  this.customModText.a(this.aUF, var1);
                  this.fe(var11);
               } else {
                  boolean var6 = net.badlion.a.db.getInstance().fD().isOpen();
                  int var7 = this.ayg();
                  int var8 = this.ayf();
                  if (!var6) {
                     float var9 = this.graphicModeSettings.js().getValue();
                     if (var9 > 1.0F) {
                        float var10 = (float)Math.pow(var9 * 2.0F, 2.0);
                        var7 = (int)(var7 + 10.0F * var10);
                     }

                     if (this.bfE()) {
                        var7 += 8;
                     }
                  } else {
                     var2 = "0 blocks";
                  }

                  this.c((int)(var7 * (this.getScaleY() / this.getScaleX())), var8, var11);
                  this.aUF.c(0.0F, 0.0F, var7, var8, this.graphicModeSettings.jg());
                  this.a(
                     0,
                     0,
                     (int)(var7 * this.getScaleX()),
                     this.getHeight(),
                     new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, var2)}
                  );
                  this.fe(var11);
               }
         }
      }
   }

   private void r(boolean var1, boolean var2) {
      this.reversed.setValue(var1);
      if (this.customModText.bic() != null) {
         this.customModText.bic().clear();
      }

      if (var1) {
         this.customModText.bhM().a(auf.REACH, this.graphicModeSettings.ji().bBe()).d(" " + LC.b("blocks"), this.graphicModeSettings.ji().bBe());
      } else {
         this.customModText.bhM().d(LC.b("Blocks:") + " ", this.graphicModeSettings.ji().bBe()).a(auf.REACH, this.graphicModeSettings.ji().bBe());
      }

      if (var2) {
         this.customModText.aE(null);
      }
   }

   public aCN Ie() {
      return this.playerHighlightColor;
   }

   public boolean c(UO var1) {
      if (!asy.aa(var1)) {
         return false;
      } else {
         double var2 = this.gameInstance.UP().YN() ? 6.0 : 3.0;
         Vector3dc var4 = this.gameInstance.Vj().bU(1.0F);
         double var5 = a(var1.XC(), var4);
         return this.isEnabled() && this.highlightPlayerInRange.isTrue() && var5 <= var2;
      }
   }

   private static double a(Xi var0, Vector3dc var1) {
      double var2 = Math.max(Math.max(var0.aje() - var1.x(), 0.0), var1.x() - var0.ajh());
      double var4 = Math.max(Math.max(var0.ajf() - var1.y(), 0.0), var1.y() - var0.aji());
      double var6 = Math.max(Math.max(var0.ajg() - var1.z(), 0.0), var1.z() - var0.ajj());
      double var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      double var10 = Math.max(var0.aje() - var1.x(), var1.x() - var0.ajh());
      double var12 = Math.max(var0.ajf() - var1.y(), var1.y() - var0.aji());
      double var14 = Math.max(var0.ajg() - var1.z(), var1.z() - var0.ajj());
      double var16 = -Math.max(var10, Math.max(var12, var14));
      return Math.max(var16, var8);
   }

   private static enum a {
      HAS_NOT_ATTACKED,
      NOT_ON_TARGET,
      ATTACKING;
   }
}
