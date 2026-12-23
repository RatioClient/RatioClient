package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBR;
import net.badlion.a.aeP;
import net.badlion.a.aeR;
import net.badlion.a.auh;
import net.badlion.a.axJ;
import net.badlion.a.axR;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableInt;

public class cz extends bF {
   private static final WJ cdU = net.badlion.a.db.jd.dY("blc/textures/gui/compass_with_background.png");
   private static final WJ cdV = net.badlion.a.db.jd.dY("blc/textures/gui/compass_with_background.png");
   private static final WJ cdW = net.badlion.a.db.jd.dY("blc/textures/gui/compass_triangle.png");
   private static final WJ cdX = net.badlion.a.db.jd.dY("blc/textures/gui/fancycompass-compass.png");
   private static final WJ cdY = net.badlion.a.db.jd.dY("blc/textures/gui/mc-compass.png");
   private static final WJ cdZ = net.badlion.a.db.jd.dY("blc/textures/gui/round-compass.png");
   private static final WJ cea = net.badlion.a.db.jd.dY("blc/textures/gui/round-compass-pointer.png");
   private transient WJ ceb = net.badlion.a.db.jd.dY("blc/textures/map/dot.png");
   private transient WJ cec = net.badlion.a.db.jd.dY("blc/textures/mod/icon/waypoints.png");
   private transient MutableInt renderStringId = new MutableInt(-1);
   private transient auh aUF;
   private transient gp bYX = new gp("Direction");
   private transient net.badlion.a.b ced = new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.0F, 0.0F, 1.0F, 1.0F, 1, 1);
   @aBP
   private cz.b directionType = cz.b.FANCY_COMPASS;
   @aBP
   private boolean drawBackground = false;

   public cz() {
      super(LC.cW("Direction"), LC.cW("Display your direction"), false, Yv.POPULAR);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931720-DirectionHUD-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(77, 77);
      this.names.addAll(Arrays.asList("Compass", "North", "East", "South", "West"));
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_CENTER, 0.5F, 0.0F, 415.0F, 56.0F, 1920, 1080));
      this.bC(200, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.offsetX = 1;
      super.init();
      this.ccY = this.directionType == cz.b.SIMPLE;
   }

   @Override
   public void reset() {
      this.directionType = cz.b.FANCY_COMPASS;
      this.ccY = false;
      super.reset();
   }

   @Override
   public net.badlion.a.f aDS() {
      if (this.ccT == gb.TEXT) {
         return super.aDS();
      } else {
         short var1 = 0;
         switch (this.directionType) {
            case COMPASS:
               var1 = 300;
               break;
            case SIMPLE:
               var1 = 48;
               break;
            case CLASSIC:
               var1 = 242;
               break;
            case FANCY_COMPASS:
               var1 = 326;
               break;
            case REAL_COMPASS:
               var1 = 150;
         }

         short var2 = 0;
         switch (this.directionType) {
            case COMPASS:
               var2 = 37;
               break;
            case SIMPLE:
               var2 = 37;
               break;
            case CLASSIC:
               var2 = 40;
               break;
            case FANCY_COMPASS:
               var2 = 44;
               break;
            case REAL_COMPASS:
               var2 = 150;
         }

         this.ced.setSize(var1, var2);
         return this.ced;
      }
   }

   public cz.b bge() {
      return this.directionType;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      if (this.ccT == gb.GRAPHICS) {
         var3.a(YJ.GENERAL).a(new Ze<>(LC.b("Display Mode"), this.directionType, cz.b.values(), new cA(this)));
      }

      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         switch (this.ccT) {
            case TEXT:
               cz.a var32 = cz.a.VALUES[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7];
               String var33 = "";
               switch (var32) {
                  case NW:
                  case N:
                     var33 = "Z-";
                     break;
                  case NE:
                  case E:
                     var33 = "X+";
                     break;
                  case SE:
                  case S:
                     var33 = "Z+";
                     break;
                  case SW:
                  case W:
                     var33 = "X-";
               }

               this.bYX.setValue(var32.name() + " [" + var33 + "]");
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               byte var2 = 0;
               byte var3 = 0;
               this.aDY();
               if (this.directionType.equals(cz.b.SIMPLE)) {
                  String var35 = cz.a.VALUES[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7].name();
                  this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var35));
               } else if (!this.directionType.equals(cz.b.REAL_COMPASS)) {
                  net.badlion.a.db.iW.adZ();
                  int var34 = (int)(var2 / this.getScaleX());
                  int var36 = (int)(var3 / this.getScaleY());
                  int var37 = this.ayg();
                  int var7 = this.ayf();
                  net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  if (this.directionType.equals(cz.b.COMPASS)) {
                     if (this.drawBackground) {
                        net.badlion.a.db.jl.a(cdV);
                     } else {
                        net.badlion.a.db.jl.a(cdU);
                     }
                  } else if (this.directionType.equals(cz.b.FANCY_COMPASS)) {
                     net.badlion.a.db.jl.a(cdX);
                  } else if (this.directionType.equals(cz.b.CLASSIC)) {
                     net.badlion.a.db.jl.a(cdY);
                  }

                  float var8 = net.badlion.a.db.minecraft.UP().WG() + 180.0F;
                  net.badlion.a.db.iY.b(var34, var36, var8 * 2.0F - var37 / 2.0F, var7, var37, var7, 720.0F, var7);
                  if (this.directionType.equals(cz.b.CLASSIC)) {
                     int var9 = (var7 / 2 - 2) / 3;
                     int var10 = 0;

                     for (int var11 = 0; var11 < 3; var11++) {
                        net.badlion.a.db.iY.f(var34 + var37 / 2, var10 + var9, var34 + var37 / 2 + 1, var10, -52480);
                        var10 += var9 + 1;
                     }
                  } else {
                     byte var38 = 14;
                     net.badlion.a.db.jl.a(cdW);
                     net.badlion.a.db.iY.b(var34 + var37 / 2 - var38 / 2, var36 - 5, var38, 12.0F, var38, 12, 14.0F, 12.0F);
                  }

                  ArrayList var39 = new ArrayList();
                  double var40 = net.badlion.a.db.minecraft.UP().lO();
                  double var12 = net.badlion.a.db.minecraft.UP().lQ();
                  axJ var14 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getWaypoints();
                  if (var14.isEnabled() && !var14.isForceDisabled()) {
                     var14.blE().forEach(var6x -> {
                        if (var6x.isEnabled()) {
                           for (axR var8x : var6x.bmu()) {
                              if (var8x.h(var6x) && !var8x.g(var6x).bme().isFalse()) {
                                 double var9x = Math.abs(Math.atan2(var8x.getX() - var40, var8x.lg() - var12) / Math.PI * 180.0 - 180.0);
                                 var9x = this.at(var9x);
                                 var39.add(new cz.c(var9x, var8x.g(var6x).bmf().Ay(), var8x.g(var6x).bmg()));
                              }
                           }
                        }
                     });
                  }

                  aeR var15 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers();
                  if (var15.isEnabled() && var15.awv().isTrue()) {
                     synchronized (aeR.baL) {
                        for (aeP var18 : aeR.baL) {
                           double var19 = Math.abs(Math.atan2(var18.getX() - var40, var18.lg() - var12) / Math.PI * 180.0 - 180.0);
                           var19 = this.at(var19);
                           var39.add(new cz.c(var19, var18.Ay(), var15.aww()));
                        }
                     }
                  }

                  if (var39.size() > 0) {
                     double var41 = (net.badlion.a.db.minecraft.UP().WG() + 180.0F) % 360.0F;
                     double var42 = 360.0 * (var37 / 720.0);
                     double var20 = var41 - var42 / 2.0;
                     double var22 = var20 + var42;
                     var20 = this.at(var20);
                     var22 = this.at(var22);

                     for (cz.c var25 : var39) {
                        boolean var26 = false;
                        if (var25.cei > var20 && var25.cei < var22) {
                           var26 = true;
                        } else if (var20 < 0.0) {
                           if (var25.cei > 360.0 + var20 && var25.cei <= 360.0) {
                              var26 = true;
                           }
                        } else if (var22 < var20) {
                           if (var25.cei > var20) {
                              var26 = true;
                           } else if (var25.cei < var22) {
                              var26 = true;
                           }
                        }

                        if (var26) {
                           double var27 = var25.cei - var20;
                           if (var27 < 0.0) {
                              var27 += 360.0;
                           } else if (var27 > 360.0) {
                              var27 -= 360.0;
                           }

                           double var29 = var34 + var27 / var42 * var37;
                           net.badlion.clientcommon.util.W.a(var25.color);
                           switch (var25.cej) {
                              case DOT:
                                 net.badlion.a.db.minecraft.UM().q(this.ceb);
                                 net.badlion.a.db.iY.drawScaledCustomSizeModalRect(var29 - 2.0, var36 + 4, 0.0F, 0.0F, 52.0, 52.0, 4.0, 4.0, 52.0F, 52.0F);
                                 break;
                              case SMALL_DOT:
                                 net.badlion.a.db.minecraft.UM().q(this.ceb);
                                 net.badlion.a.db.iY.drawScaledCustomSizeModalRect(var29 - 1.0, var36 + 5, 0.0F, 0.0F, 52.0, 52.0, 2.0, 2.0, 52.0F, 52.0F);
                                 break;
                              case ICON:
                                 net.badlion.a.db.minecraft.UM().q(this.cec);
                                 net.badlion.a.db.iY.drawScaledCustomSizeModalRect(var29 - 3.0, var36 + 3, 0.0F, 0.0F, 100.0, 131.0, 5.0, 7.0, 100.0F, 131.0F);
                           }
                        }
                     }
                  }

                  net.badlion.a.db.iW.aea();
               } else {
                  int var4 = this.ayg();
                  int var5 = this.ayf();
                  net.badlion.a.db.iW.adZ();
                  net.badlion.a.db.jl.a(cdZ);
                  net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  net.badlion.a.db.iY.c(0, 0, 0.0F, 0.0F, 1255, 1255, var4, var5, 1255.0F, 1255.0F);
                  float var6 = net.badlion.a.db.minecraft.UP().WG();
                  net.badlion.a.db.jl.a(cea);
                  net.badlion.a.db.iW.s(var4 / 2.0F, var5 / 2.0F, 0.0F);
                  net.badlion.a.db.iW.A(var6, 0.0F, 0.0F, 1.0F);
                  net.badlion.a.db.iW.s(-var4 / 2.0F, -var5 / 2.0F, 0.0F);
                  net.badlion.a.db.iY.c(0, 0, 0.0F, 0.0F, 1255, 1255, var4, var5, 1255.0F, 1255.0F);
                  net.badlion.a.db.iW.aea();
               }

               this.aDZ();
         }
      }
   }

   private double at(double var1) {
      if (var1 < 0.0) {
         var1 += 360.0;
      } else if (var1 > 360.0) {
         var1 -= 360.0;
      }

      return var1;
   }

   public static enum a {
      S("", "++"),
      SW("-", "+"),
      W("--", ""),
      NW("-", "-"),
      N("", "--"),
      NE("+", "-"),
      E("++", ""),
      SE("+", "+");

      static final cz.a[] VALUES = values();
      public String first;
      public String second;

      private a(String var3, String var4) {
         this.first = var3;
         this.second = var4;
      }
   }

   public static enum b {
      COMPASS(LC.cW("Compass")),
      SIMPLE(LC.cW("Simple")),
      CLASSIC(LC.cW("Classic")),
      FANCY_COMPASS(LC.cW("Fancy Compass")),
      REAL_COMPASS(LC.cW("Real Compass"));

      private String niceString;

      private b(String var3) {
         this.niceString = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.niceString);
      }
   }

   private static class c {
      private final double cei;
      private final net.badlion.clientcommon.util.U color;
      private final aBR cej;

      public c(double var1, net.badlion.clientcommon.util.U var3, aBR var4) {
         this.cei = var1;
         this.color = var3;
         this.cej = var4;
      }
   }
}
