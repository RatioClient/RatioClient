package net.badlion.clientcommon.mods.render;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.VJ;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class cn extends bF {
   @aBP
   private net.badlion.clientcommon.util.az showIcon = new net.badlion.clientcommon.util.az(true);
   private transient auh aUF;
   private transient gp bYX = new gp("IP");
   private transient MutableInt bIW = new MutableInt(-1);
   private transient boolean cdF;
   private transient String cdG;
   private transient VJ cdH;
   private transient long cdI = -1L;
   private transient int cdJ = 0;
   @aBP
   private boolean useNewSize = false;

   public cn() {
      super(LC.cW("Server Address"), LC.cW("Shows the current server address"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(98, 46);
      this.names.addAll(Arrays.asList("IP Address", "IP Display"));
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_LEFT, 0.0F, 0.96666664F, 200.0F, 30.0F, 1920, 1080));
      this.bC(170, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
   }

   @Override
   public void setEnabled(boolean var1) {
      boolean var2 = this.isEnabled();
      super.setEnabled(var1);
      if (var1 && !var2) {
         this.cdF = true;
         this.cdI = System.currentTimeMillis();
      } else if (!var1 && var2) {
         this.bfY();
         this.cdI = -1L;
      }

      this.cdJ = 0;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      this.customModText.b(this);
      auf.registerCallback(this, auf.SERVER_IP, new co(this));
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         this.defaultBox.setSize(this.defaultBox.getWidth(), 30.0F);
      } else {
         this.defaultBox.setSize(this.defaultBox.getWidth(), 37.0F);
      }

      super.init();
      this.customModText.bhM().a(auf.SERVER_IP, this.graphicModeSettings.ji().bBe());
   }

   @Override
   public void reset() {
      this.showIcon.setValue(true);
      this.customModText.bhU();
      this.useNewSize = true;
      this.defaultBox.setSize(200.0F, 30.0F);
      super.reset();
   }

   public String bfW() {
      return net.badlion.a.db.minecraft.Vy();
   }

   public String bfX() {
      return this.bfW();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      if (this.ccT == gb.GRAPHICS) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Icon"), this.showIcon));
      }

      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      } else if (var1 instanceof fJ) {
         this.cdF = true;
      } else if (var1 instanceof fM) {
         this.cdI = -1L;
         this.cdJ = 0;
         this.bfY();
      } else if (var1 instanceof fq) {
         if (this.cdF) {
            if (!"Not Connected".equals(this.bfW()) && !"Singleplayer".equals(this.bfW())) {
               this.cdF = false;
               this.bfY();
               this.cdI = System.currentTimeMillis();
               this.cdJ = 0;
               BufferedImage var2 = net.badlion.a.db.jf.ei(this.bfW());
               if (var2 != null) {
                  this.cdG = net.badlion.a.db.jl.bAb();
                  net.badlion.a.db.jl.e(this.cdG, var2);
               } else {
                  VJ var3 = null;

                  for (VJ var5 : net.badlion.a.db.jf.adq()) {
                     if (var5.Vy().equals(this.bfW())) {
                        var3 = var5;
                        break;
                     }
                  }

                  if (var3 == null) {
                     var3 = net.badlion.a.db.jf.o("Server", this.bfW());
                  }

                  this.cdH = var3;
                  net.badlion.a.db.jf.c(var3);
               }
            }
         } else if (this.cdG == null && this.cdH != null) {
            BufferedImage var6 = this.cdH.adf();
            if (var6 == null) {
               var6 = net.badlion.a.db.jf.ei(this.bfW());
            }

            if (var6 != null) {
               this.cdG = net.badlion.a.db.jl.bAb();
               net.badlion.a.db.jl.e(this.cdG, var6);
            } else if (this.cdJ != 3) {
               long var7 = System.currentTimeMillis();
               if (this.cdI != -1L && var7 - this.cdI >= 1500L) {
                  net.badlion.a.db.jf.c(this.cdH);
                  this.cdI = var7;
                  this.cdJ++;
               }
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         boolean var2 = net.badlion.a.db.getInstance().fD().isOpen();
         switch (this.ccT) {
            case TEXT:
               if (var2) {
                  this.bYX.setValue("Server IP");
               } else {
                  this.bYX.setValue(this.bfX());
               }

               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var3 = this.showIcon.isTrue() && this.cdG != null;
               boolean var4 = this.graphicModeSettings.iG().getValue();
               String var6 = this.bfX();
               int var5;
               if (var2) {
                  var3 = false;
                  var5 = this.ayg();
                  var6 = "Server IP";
               } else {
                  if (!var4) {
                     var5 = net.badlion.a.db.minecraft.UO().cq(var6);
                  } else {
                     float var7 = 2.0F * (float)this.getScaleY();
                     var5 = (int)(net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var7, var6) / var7);
                  }

                  var5 = var5 * 2 + 13;
                  var5 += var3 ? this.ayf() : 0;
                  if (this.bfE()) {
                     var5 += 9;
                  }
               }

               boolean var18 = !this.graphicModeSettings.iG().isFalse() || !net.badlion.a.db.jn.Mm() || var1 || var3;
               this.c((int)(var5 * (this.getScaleY() / this.getScaleX())), this.ayf(), var18);
               if (this.customModText.bia()) {
                  this.customModText.hg(var3 ? 14 : 0);
                  this.customModText.bhR();
                  this.customModText.hf(var3 ? 5 : 0);
                  this.customModText.a(this.aUF, var1, var3 ? 13 : 0, var3 ? -3 : 0);
               } else {
                  this.aUF.c(0.0F, 0.0F, var5, this.ayf(), this.graphicModeSettings.jg());
                  int var8 = var3 ? 7 : 0;
                  this.a(
                     var8,
                     0,
                     (int)(var5 * this.getScaleX()),
                     this.getHeight(),
                     new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bIW, var6)}
                  );
               }

               if (var3 && net.badlion.a.db.jl.lZ(this.cdG)) {
                  double var19 = this.graphicModeSettings.jh().isEnabled()
                     ? this.graphicModeSettings.jt() / ((this.getScaleX() + this.getScaleY()) / 2.0)
                     : 0.0;
                  double var10 = var19 - 0.5;
                  double var12 = (this.customModText.bia() ? this.customModText.bhS() : this.ayf()) / 2.0 - this.ayf() / 2.0 + var19;
                  double var14 = this.ayf() - var19 * 2.0;
                  net.badlion.a.db.iW.adZ();
                  net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  net.badlion.a.db.iY.a(var10, var12, 0.0, 0.0, var14, var14, var14, var14);
                  net.badlion.a.db.iW.aea();
               }

               this.fe(var18);
         }
      }
   }

   private void bfY() {
      this.cdH = null;
      if (this.cdG != null) {
         net.badlion.a.db.jl.mg(this.cdG);
         this.cdG = null;
      }
   }
}
