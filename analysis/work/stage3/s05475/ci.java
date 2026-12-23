package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.WA;
import net.badlion.a.WY;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.afn;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class ci extends bF {
   private static final Pattern cdw = Pattern.compile("[0-2][0-9]/[0-3][0-9]/[0-9][0-9]\\ +(L|l|m|M)[0-9§!]+[a-zA-Z]+\\ ?");
   private static final Pattern cdx = Pattern.compile("§[a-zA-Z]");
   @aBP
   private net.badlion.clientcommon.util.az showNumbers = new net.badlion.clientcommon.util.az(true);
   @aBP
   private net.badlion.clientcommon.util.az removeNumberOffset = new net.badlion.clientcommon.util.az(false);
   @aBP
   protected MutableBoolean defaultRendering = new MutableBoolean(true);
   @aBP
   private aCN topBackground = new aCN(1610612736);
   @aBP
   @aBX(
      bpW = "3.11"
   )
   private gm toggleKeybind = new gm();
   @aBP
   private boolean resetComplete = false;
   private final transient Deque<Ww> cdy = new ArrayDeque<>();
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private final transient net.badlion.clientcommon.util.bU cdz = new net.badlion.clientcommon.util.bU(40);
   protected transient auh cdA = new auh(this);
   protected transient auh cdB = new auh(this);
   private transient Wy cdC;
   private transient Wx cdD;
   private transient boolean Sb = false;

   public ci() {
      super(LC.cW("Scoreboard"), LC.cW("Display scoreboard (sidebar)"), true, Yv.POPULAR);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991159-Scoreboard-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(84, 60);
      this.names.add("Sidebar");
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 1.0F, 0.5F, 200.0F, 200.0F, 1920, 1080));
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
      if (this.defaultRendering.getValue()) {
         this.bfr();
      }

      this.getGraphicModeSettings().jg().P(new aCN(1342177280));
      Xl var1 = net.badlion.clientcommon.util.ab.a("SAMPLE", WY.GREEN);
      Wy var2 = net.badlion.a.db.jd.abQ();
      Wx var3 = var2.a(var1, net.badlion.a.db.jd.abR().age(), var1, WA.INTEGER);
      var2.a(1, var3);
      Wz var4 = var2.er("Example");
      var4.m(net.badlion.clientcommon.util.ab.bBa().e(WY.YELLOW));
      Xl var5 = net.badlion.clientcommon.util.ab.mp("Example score   ");
      var2.a(var5, var4);
      var2.b(var5, var3).setValue(5);
      a(var2, var4, var3, WY.AQUA, 1);
      a(var2, var4, var3, WY.BLACK, 2);
      a(var2, var4, var3, WY.BOLD, 3);
      a(var2, var4, var3, WY.DARK_BLUE, 4);
      a(var2, var4, var3, WY.BLUE, 6);
      a(var2, var4, var3, WY.DARK_GRAY, 7);
      a(var2, var4, var3, WY.DARK_BLUE, 8);
      a(var2, var4, var3, WY.DARK_GREEN, 9);
      a(var2, var4, var3, WY.DARK_PURPLE, 10);
      this.cdC = var2;
      this.cdD = var3;
      super.init();
   }

   protected static void a(Wy var0, Wz var1, Wx var2, WY var3, int var4) {
      Xl var5 = net.badlion.clientcommon.util.ab.mp(var3.getFriendlyName()).e(var3);
      var0.a(var5, var1);
      var0.b(var5, var2).setValue(var4);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Default Position"), this.defaultRendering, var1x -> {
               Yl var2x = net.badlion.a.db.getInstance().getActiveModProfile();
               if (this.box == null) {
                  this.box = this.defaultBox.clone();
                  this.box.setIdentifier(this.getBoxId());
               }

               if (var1x.isFalse()) {
                  var2x.registerBox(this.box);
               } else {
                  var2x.unregisterBox(this.box);
                  var2x.removeBox(this.box);
               }
            }),
            new Zh(LC.b("Show Numbers"), this.showNumbers),
            new Zh(
               LC.b("Remove Number Width"), LC.b("Remove the extra length on the scoreboard, whenever \"Show Numbers\" is disabled."), this.removeNumberOffset
            ),
            new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jl(), new cj(this)),
            new Zh(LC.b("Badlion Font"), this.graphicModeSettings.jm(), new ck(this)),
            new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jn(), new cl(this)),
            new Zl(LC.b("Border Width"), new net.badlion.clientcommon.mods.render.cm(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F),
            new Zp(LC.b("Toggle Scoreboard"), this.toggleKeybind),
            new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo())
         );
      var3.a(YJ.COLOR)
         .a(
            new Zs(LC.b("Background"), this.graphicModeSettings.jg()).aoL(),
            new Zs(LC.b("Header"), this.topBackground).aoL(),
            new Zs(LC.b("Border"), this.bfA()).aoL()
         );
      this.topBackground.init();
      return var3.r(this);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Scoreboard"), LC.b("Toggle Scoreboard"), this.toggleKeybind, var1x -> {
         if (var1x && net.badlion.a.db.minecraft.US() == null) {
            this.toggle();
            return true;
         } else {
            return false;
         }
      }, false));
   }

   @Override
   public void reset() {
      this.showNumbers.setValue(true);
      this.getGraphicModeSettings().iG().setValue(false);
      this.defaultRendering.setValue(true);
      this.bfr();
      this.offsetX = 0;
      this.offsetY = 0;
      this.getGraphicModeSettings().jg().bBf();
      this.topBackground.setColor(1610612736);
      this.topBackground.setEnabled(true);
      this.topBackground.d(aCN.a.STATIC);
      this.toggleKeybind.reset();
      this.removeNumberOffset.setValue(false);
      super.reset();
      this.getGraphicModeSettings().jg().setColor(1342177280);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         this.getGraphicModeSettings().jg().awq();
         this.topBackground.awq();
         if (net.badlion.a.db.getInstance().fI().Aa()) {
            try {
               this.Sb = true;
               this.bfQ();
            } finally {
               this.Sb = false;
            }
         }
      }

      if (!this.resetComplete) {
         this.reset();
         this.resetComplete = true;
         net.badlion.a.db.getInstance().getModProfileManager().aoe();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean apH() {
      return !this.defaultRendering.booleanValue();
   }

   public boolean bfO() {
      boolean var1 = this.bfQ();
      net.badlion.a.db.jn.b(net.badlion.clientcommon.util.bk.b.SCOREBOARD);
      return var1;
   }

   public boolean bfP() {
      if (this.isEnabled() && (this.Sb || !net.badlion.a.db.getInstance().fI().Aa())) {
         UP var1 = net.badlion.a.db.minecraft.UP();
         if (var1 == null) {
            return false;
         } else {
            boolean var2 = net.badlion.a.db.jn.Mm();
            boolean var3 = net.badlion.a.db.getInstance().fD().isOpen();
            var2 &= !var3;
            net.badlion.clientcommon.util.h.cCx = var2;
            Wx var4 = null;
            Wy var5 = var1.YV();
            Wz var6 = var5.eq(var1.getName());
            if (var6 != null) {
               int var7 = var6.getColor().getColorIndex();
               if (var7 >= 0) {
                  var4 = var5.dr(3 + var7);
               }
            }

            if (var4 == null) {
               var4 = var5.dr(1);
            }

            if (var4 == null && var3) {
               var5 = this.cdC;
               var4 = this.cdD;
            }

            if (var4 == null) {
               return false;
            } else {
               List var20 = var5.a(var4);
               if (var20.isEmpty()) {
                  return false;
               } else {
                  Optional var8 = aiP.getSkyblockAddons().skyblockScoreboard.aUH();
                  boolean var9 = var8.isPresent();
                  Deque var10 = this.cdy;
                  var10.clear();

                  for (Ww var12 : var20) {
                     if (!var12.getPlayerName().startsWith("#")) {
                        var10.add(var12);
                     }
                  }

                  int var21 = var10.size();
                  int var22 = var9 ? 16 : 15;
                  if (var21 > var22) {
                     int var13 = var21 - var22;

                     while (var13-- != 0) {
                        var10.removeFirst();
                     }
                  }

                  Xl var23 = var4.agi();
                  if (var23.ajG()) {
                     return true;
                  } else {
                     for (Ww var15 : var10) {
                        String var16 = var15.getPlayerName();
                        Wz var17 = var5.eq(var16);
                        Xl var18 = net.badlion.clientcommon.util.ab.mp(var15.agh());
                        if (var17 != null) {
                           var18 = var17.l(var18);
                        }

                        if (var18.ajG()) {
                           return true;
                        }
                     }

                     return false;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean bfQ() {
      if (this.isEnabled() && (this.Sb || !net.badlion.a.db.getInstance().fI().Aa())) {
         UP var1 = net.badlion.a.db.minecraft.UP();
         if (var1 == null) {
            return false;
         } else {
            boolean var2 = net.badlion.clientcommon.util.h.cCx;
            boolean var3 = net.badlion.a.db.jn.Mm();
            boolean var4 = net.badlion.a.db.getInstance().fD().isOpen();
            var3 &= !var4;
            net.badlion.clientcommon.util.h.cCx = var3;

            try {
               Wx var5 = null;
               Wy var6 = var1.YV();
               Wz var7 = var6.eq(var1.getName());
               if (var7 != null) {
                  int var8 = var7.getColor().getColorIndex();
                  if (var8 >= 0) {
                     var5 = var6.dr(3 + var8);
                  }
               }

               if (var5 == null) {
                  var5 = var6.dr(1);
               }

               if (var5 == null && var4) {
                  var6 = this.cdC;
                  var5 = this.cdD;
               }

               if (var5 == null) {
                  return false;
               } else {
                  List var46 = var6.a(var5);
                  if (var46.isEmpty()) {
                     return false;
                  } else {
                     Optional var9 = aiP.getSkyblockAddons().skyblockScoreboard.aUH();
                     boolean var10 = var9.isPresent();
                     Deque var11 = this.cdy;
                     var11.clear();
                     int var12 = 0;

                     for (int var13 = var46.size(); var12 < var13; var12++) {
                        Ww var14 = (Ww)var46.get(var12);
                        if (!var14.getPlayerName().startsWith("#")) {
                           var11.add(var14);
                        }
                     }

                     var12 = var11.size();
                     int var51 = var10 ? 16 : 15;
                     if (var12 > var51) {
                        int var52 = var12 - var51;

                        while (var52-- != 0) {
                           var11.removeFirst();
                        }

                        var12 = var11.size();
                     }

                     var12 += var10 ? 1 : 0;
                     Vt var53 = net.badlion.a.db.minecraft.UO();
                     Xl var15 = var5.agi();
                     if (var15.ajG()) {
                        return true;
                     } else {
                        int var16 = this.g(var15);
                        int var17 = var16;

                        for (Ww var19 : var11) {
                           String var20 = var19.getPlayerName();
                           Wz var21 = var6.eq(var20);
                           Xl var22 = net.badlion.clientcommon.util.ab.mp(var19.agh());
                           if (var21 != null) {
                              var22 = var21.l(var22);
                           }

                           if (var22.ajG()) {
                              return true;
                           }

                           Xl var23 = net.badlion.clientcommon.util.ab.a(
                              var22, net.badlion.clientcommon.util.ab.mp(" "), net.badlion.clientcommon.util.ab.a(Integer.toString(var19.getValue()), WY.RED)
                           );
                           var17 = Math.max(var17, this.g(var23));
                        }

                        double var56 = this.getScaleX();
                        double var57 = this.getScaleY();
                        byte var58 = 0;
                        int var60 = var17 + 4;
                        int var24 = var53.h(' ');
                        if (this.bfS()) {
                           var60 -= var24;
                        }

                        var16 += var24 >> 1;
                        byte var25 = 0;
                        int var26 = (var12 + 1) * var53.abU();
                        int var27 = var25 + var26;
                        int var28 = (int)(net.badlion.clientcommon.util.cb.bCU() * var56 - (var60 + 1) * var56);
                        int var29 = (int)(
                           net.badlion.clientcommon.util.cb.bCW() * var56 / 2.0 + (var12 * var53.abU() - 1) * var57 / 3.0 - (var27 * var57 + 2.0)
                        );
                        if (this.defaultRendering.getValue()) {
                           net.badlion.clientcommon.util.aF.glPushMatrix();
                           net.badlion.clientcommon.util.aF.glTranslated(var28 / var56, var29 / var57, 0.0);
                        } else {
                           this.bn(var60 * 2, var26 * 2);
                           net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
                        }

                        if (this.bfA().isEnabled()) {
                           int var30 = this.getGraphicModeSettings().jt();
                           net.badlion.a.db.iY.e(var58 - 1, var25 - 1, var60 + 1, var27 + 2.0F, var30 / 10.0F, this.bfA());
                        }

                        if (this.Ic().isEnabled()) {
                           if (this.graphicModeSettings.jo().getValue()) {
                              gI.c(var58, var25 + var53.abU(), var60, var53.abU() * var12 + 1, 0.0F, 2.0F, 0.0F, 2.0F, this.Ic());
                              net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                           } else {
                              net.badlion.a.db.iY.a(var58, var25 + var53.abU(), var60, var25 + var53.abU() * (var12 + 1) + 1, this.Ic());
                           }
                        }

                        int var61 = var27;
                        int var31 = 0;
                        int var32 = 0;
                        boolean var33 = this.bfR();
                        afn var34 = net.badlion.a.db.getInstance().getActiveModProfile().getNickHider();
                        boolean var35 = var34.isEnabled() && var34.hideLobbyID.isTrue();

                        for (Ww var37 : var11) {
                           var32++;
                           String var38 = var37.getPlayerName();
                           Wz var39 = var6.eq(var38);
                           Xl var40 = net.badlion.clientcommon.util.ab.mp(var37.agh());
                           if (var39 != null) {
                              var40 = var39.l(var40);
                           }

                           if (var35) {
                              var40 = this.D(var40);
                           }

                           if (var34.isEnabled() && var34.hideOwnName.isTrue()) {
                              var40 = afn.nickManager.apply(var40);
                           }

                           Xl var41 = null;
                           if (var33) {
                              var41 = net.badlion.clientcommon.util.ab.a(Integer.toString(var37.getValue()), WY.RED);
                           }

                           var61 -= var53.abU();
                           this.a(var60, var58, var61, var40, var41, var31++);
                           if (this.showNumbers.isTrue()) {
                              var31++;
                           }

                           if (var10 && WY.getTextWithoutFormattingCodes(var40.ajo()).startsWith("Bits: ")) {
                              var61 -= var53.abU();
                              var32++;
                              this.a(
                                 var60,
                                 var58,
                                 var61,
                                 net.badlion.clientcommon.util.ab.mp(aiP.getSkyblockAddons().skyblockScoreboard.aUH().get()),
                                 var41,
                                 var31++
                              );
                              var31++;
                           }

                           if (var32 == var12) {
                              if (this.bfU().isEnabled()) {
                                 if (this.graphicModeSettings.jo().getValue()) {
                                    gI.c(var58, var25, var60, var53.abU() - var25, 2.0F, 0.0F, 2.0F, 0.0F, this.bfU());
                                    net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                                 } else {
                                    net.badlion.a.db.iY.a(var58, var25, var60, var53.abU(), this.bfU());
                                 }
                              }

                              if (this.bfN()) {
                                 this.a(var58 + 2 + var60 / 2.0F - this.C(var15) / 2.0F, var25 - 2, var15);
                              } else if (var3) {
                                 this.a(this.stringRenderId, var15, var58 + 2 + var60 / 2 - var16 / 2, var25 + 1, -1);
                              } else {
                                 this.b(var15, var58 + 2 + var60 / 2 - var16 / 2, var25 + 1, -1);
                              }
                           }
                        }

                        this.aDZ();
                        return false;
                     }
                  }
               }
            } finally {
               net.badlion.clientcommon.util.h.cCx = var2;
            }
         }
      } else {
         return false;
      }
   }

   private void a(int var1, int var2, int var3, Xl var4, Xl var5, int var6) {
      boolean var7 = this.bfR();
      boolean var8 = net.badlion.a.db.jn.Mm() && !net.badlion.a.db.getInstance().fD().isOpen();
      if (this.bfN()) {
         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.a(var2 + 2, var3 - 2, var4);
         if (var7) {
            this.a(var1 - this.C(var5) - 2.0F, var3 - 2, var5);
         }
      } else if (var8) {
         MutableInt var9 = this.ha(var6);
         if (var9 != null) {
            this.a(var9, var4, var2 + 2, var3 + 1, -1);
         }

         if (var7) {
            MutableInt var10 = this.ha(var6 + 1);
            if (var10 != null) {
               this.a(var10, var5, var1 - this.g(var5), var3 + 1, -1);
            }
         }
      } else {
         this.b(var4, var2 + 2, var3 + 1, -1);
         if (var7) {
            this.b(var5, var1 - this.g(var5), var3 + 1, -1);
         }
      }
   }

   public boolean bfR() {
      return this.showNumbers.booleanValue();
   }

   public boolean bfS() {
      return this.showNumbers.isFalse() && this.removeNumberOffset.isTrue();
   }

   public boolean awH() {
      return this.graphicModeSettings.jl().booleanValue();
   }

   public boolean bfN() {
      return this.graphicModeSettings.jm().booleanValue();
   }

   public boolean bfT() {
      return this.graphicModeSettings.jq().booleanValue();
   }

   protected void a(float var1, float var2, Xl var3) {
      float var4 = 2.0F * (float)this.getScaleY();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glScalef(1.0F / var4, 1.0F / var4, 1.0F);
      net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_REGULAR, var1 * var4, var2 * var4, 9.0F * var4, var3, this.awH());
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   protected float kB(String var1) {
      float var2 = 2.0F * (float)this.getScaleY();
      return net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_REGULAR, 9.0F * var2, var1) / var2;
   }

   protected float C(Xl var1) {
      float var2 = 2.0F * (float)this.getScaleY();
      return net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_REGULAR, 9.0F * var2, var1) / var2;
   }

   protected void a(MutableInt var1, Xl var2, int var3, int var4, int var5) {
      boolean var6 = net.badlion.a.db.minecraft.UO().ace();

      try {
         net.badlion.a.db.minecraft.UO().dF(this.bfT() && !var2.ajE() && !var2.ajG());
         net.badlion.a.db.jn.a(net.badlion.clientcommon.util.bk.b.SCOREBOARD, var1, var2, var3, var4, var5, this.awH());
      } finally {
         net.badlion.a.db.minecraft.UO().dF(var6);
      }
   }

   protected void b(Xl var1, int var2, int var3, int var4) {
      boolean var5 = net.badlion.a.db.minecraft.UO().ace();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, net.badlion.a.db.minecraft.Va().adN());

      try {
         net.badlion.a.db.minecraft.UO().dF(this.bfT() && !var1.ajE() && !var1.ajG());
         net.badlion.a.db.minecraft.UO().a(var1, var2, var3, var4, this.awH());
      } finally {
         net.badlion.a.db.minecraft.UO().dF(var5);
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private int g(Xl var1) {
      boolean var2 = net.badlion.a.db.minecraft.UO().ace();

      int var3;
      try {
         net.badlion.a.db.minecraft.UO().dF(this.bfT() && !var1.ajE() && !var1.ajG());
         var3 = net.badlion.a.db.minecraft.UO().g(var1);
      } finally {
         net.badlion.a.db.minecraft.UO().dF(var2);
      }

      return var3;
   }

   public aCN bfU() {
      return this.topBackground;
   }

   @Override
   public aCN Ic() {
      return this.getGraphicModeSettings().jg();
   }

   public MutableInt bfV() {
      return this.stringRenderId;
   }

   protected Xl D(Xl var1) {
      String var2 = var1.ajq();
      if (cdw.matcher(cdx.matcher(ais.bgP.matcher(WY.getTextWithoutFormattingCodes(var2)).replaceAll("")).replaceAll("")).matches()
         && var1.ajr() != null
         && !var1.ajr().isEmpty()) {
         Xl var3 = var1.ajr().get(0);
         return net.badlion.a.db.getInstance().fr().is1_14AndUp() && var3.ajr() != null && !var3.ajr().isEmpty() ? var3.ajr().get(0) : var3;
      } else {
         return var1;
      }
   }

   protected String kC(String var1) {
      return cdw.matcher(cdx.matcher(ais.bgP.matcher(WY.getTextWithoutFormattingCodes(var1)).replaceAll("")).replaceAll("")).matches()
         ? var1.split(" ")[0]
         : var1;
   }

   @Override
   public double getScaleX() {
      return this.defaultRendering.getValue() ? new net.badlion.clientcommon.util.cb().getScaleFactor() : super.getScaleX();
   }

   @Override
   public double getScaleY() {
      return this.getScaleX();
   }

   protected MutableInt ha(int var1) {
      return this.cdz.iC(var1);
   }

   private static class a {
   }
}
