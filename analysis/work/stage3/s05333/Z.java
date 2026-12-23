package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.gy;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class Z extends bF {
   @aBP
   private aCN primaryColor = new aCN(-1);
   @aBP
   private aCN secondaryColor = new aCN(-1);
   @aBP
   private aCN biomeColor = new aCN(-1);
   @aBP
   private aCN directionColor = new aCN(-1);
   @aBP
   private aCN chunksPrimaryColor = new aCN(-1);
   @aBP
   private aCN chunksColor = new aCN(-1);
   @aBP
   private final net.badlion.clientcommon.util.az roundLocation = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az biomeEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az directionEnabled = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az chunksEnabled = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az hideXYZ = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az hideC = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az hideBiome = new net.badlion.clientcommon.util.az(false);
   @aBP
   private net.badlion.a.aui modOrientation = net.badlion.a.aui.VERTICAL;
   @aBP
   private final net.badlion.clientcommon.util.az textModCustomPrefix = new net.badlion.clientcommon.util.az(false);
   @aBP
   private String textModX = "X";
   @aBP
   private String textModY = "Y";
   @aBP
   private String textModZ = "Z";
   @aBP
   private String textModF = "F";
   @aBP
   private String textModBiome = "Biome";
   @aBP
   private String textModChunk = "Chunk";
   @aBP
   private final MutableInt textModDecimal = new MutableInt(0);
   @aBP
   private final net.badlion.clientcommon.util.az textModOneLine = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az textModShowXZ = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az textModShowY = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az textModShowDirection = new net.badlion.clientcommon.util.az(true);
   @aBP
   private final net.badlion.clientcommon.util.az textModShowBiome = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az textModShowChunks = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final net.badlion.clientcommon.util.az biomeColors = new net.badlion.clientcommon.util.az(true);
   private final transient MutableInt[] bEJ = new MutableInt[34];
   private final transient auh aUF;
   private transient LinkedList<gp> caX = new LinkedList<>();
   private final transient MutableInt[] caY = new MutableInt[34];
   private transient boolean caZ = false;
   private final transient net.badlion.clientcommon.util.cx aTQ = new aa(this);

   public Z() {
      super(LC.cW("Coordinates"), LC.cW("Display coordinates and world information"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931660-Coordinates-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(40, 78);
      this.names.addAll(Arrays.asList("Coords", "xyz", "Location"));
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 173.0F, 99.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bEJ.length; var1++) {
         this.bEJ[var1] = new MutableInt(-1);
      }

      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.aUF = new auh(this);
      this.bdW();
      this.bC(160, this.caX.size());

      for (int var2 = 0; var2 < this.caY.length; var2++) {
         this.caY[var2] = new MutableInt(-1);
      }

      this.forceAddMod = true;
   }

   @Override
   public void init() {
      super.init();
      this.aTQ.update("init");
      this.bdW();
      this.bC(160, this.caX.size());
   }

   @Override
   public void reset() {
      this.primaryColor = new aCN(-47872);
      this.secondaryColor = new aCN(-1);
      this.biomeColor = new aCN(-1);
      this.directionColor = new aCN(-47872);
      this.chunksPrimaryColor = new aCN(-47872);
      this.chunksColor = new aCN(-1);
      this.roundLocation.setTrue();
      this.biomeEnabled.setTrue();
      this.directionEnabled.setTrue();
      this.chunksEnabled.setFalse();
      this.hideXYZ.setFalse();
      this.hideC.setFalse();
      this.hideBiome.setFalse();
      this.modOrientation = net.badlion.a.aui.VERTICAL;
      this.textModX = "X";
      this.textModY = "Y";
      this.textModZ = "Z";
      this.textModF = "F";
      this.textModBiome = LC.cW("Biome");
      this.textModChunk = LC.cW("Chunk");
      this.textModShowXZ.setTrue();
      this.textModShowY.setTrue();
      this.textModShowDirection.setTrue();
      this.textModShowBiome.setFalse();
      this.textModShowChunks.setFalse();
      this.textModCustomPrefix.setFalse();
      this.biomeColors.setTrue();
      this.textModOneLine.setFalse();
      this.textModDecimal.setValue(0);
      this.selectedRenderMode = gb.GRAPHICS;
      this.ccT = gb.GRAPHICS;
      this.setChanged(true);
      this.bak();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      YQ var6 = var3.a(YJ.ADVANCED);
      if (this.ccT == gb.TEXT) {
         var4.a(
            new Zl(LC.b("Decimal Count"), new ai(this), this.textModDecimal.floatValue(), 0.0F, 5.0F, 1.0F),
            new Zh(LC.b("XZ"), this.textModShowXZ, this.aTQ),
            new Zh(LC.b("Y"), this.textModShowY, this.aTQ),
            new Zh(LC.b("One Line"), this.textModOneLine, new aj(this))
         );
         if (this.textModeSettings.jP().getValue()) {
            var4.a(new Zh(LC.b("Custom Prefix"), this.textModCustomPrefix, new ak(this)));
            if (this.textModCustomPrefix.getValue()) {
               var4.a(
                  new Zr(LC.b("X:"), this.textModX, new al(this)),
                  new Zr(LC.b("Y:"), this.textModY, new am(this)),
                  new Zr(LC.b("Z:"), this.textModZ, new an(this)),
                  new Zr(LC.b("Direction:"), this.textModF, new ao(this)),
                  new Zr(LC.b("Biome:"), this.textModBiome, new ap(this)),
                  new Zr(LC.b("Chunks:"), this.textModChunk, new ab(this))
               );
            }

            this.bdW();
         }

         this.ccX = true;
         super.a(var3, var2);
         var6.a(
            new Zh(LC.b("Show Biome"), this.textModShowBiome, this.aTQ),
            new Zh(LC.b("Biome Colors"), this.biomeColors, this.aTQ),
            new Zh(LC.b("Show Direction"), this.textModShowDirection, this.aTQ),
            new Zh(LC.b("Show Chunks"), this.textModShowChunks, this.aTQ)
         );
         if (!net.badlion.a.db.eX()) {
            var6.a(new Zh(LC.b("Badlion Font"), this.textModeSettings.iG(), new ac(this)));
            var6.a(new Zh(LC.b("Vanilla Font"), this.textModeSettings.jq(), new ad(this)));
         }
      } else {
         this.ccX = true;
         super.a(var3, var2);
         var5.a(new Zj(LC.b("XYZ"), this.primaryColor), new Zj(LC.b("Coordinates"), this.secondaryColor));
         var6.a(
            new Zh(LC.b("Round Location"), this.roundLocation, this.aTQ),
            new Zh(LC.b("Biome"), this.biomeEnabled, this.aTQ),
            new Zh(LC.b("Hide Biome Prefix"), this.hideBiome, this.aTQ),
            new Zh(LC.b("Vanilla Biome Colors"), this.biomeColors, this.aTQ),
            new Zh(LC.b("Direction"), this.directionEnabled, this.aTQ),
            new Zh(LC.b("Chunks"), this.chunksEnabled, this.aTQ),
            new Zh(LC.b("Hide C (Chunks)"), this.hideC, this.aTQ),
            new Zh(LC.b("Hide XYZ"), this.hideXYZ, this.aTQ),
            new Zj(LC.b("Custom Biome Color"), this.biomeColor, this.aTQ),
            new Zj(LC.b("Direction Color"), this.directionColor, this.aTQ),
            new Zj(LC.b("Chunks Main Color"), this.chunksPrimaryColor, this.aTQ),
            new Zj(LC.b("Chunks Secondary Color"), this.chunksColor, this.aTQ),
            new Ze<>(LC.b("Display Orientation"), this.modOrientation, net.badlion.a.aui.values(), new ae(this))
         );
         if (!net.badlion.a.db.eX()) {
            var6.a(new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG(), new af(this)));
            var6.a(new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new ag(this)));
         }
      }

      this.biomeColor.init();
      this.directionColor.init();
      this.chunksPrimaryColor.init();
      this.chunksColor.init();
      this.primaryColor.init();
      this.secondaryColor.init();
      return var3.r(this);
   }

   @Override
   public void bdq() {
      super.bdq();
      this.box.setSize(190.0F, 109.0F);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void bdV() {
      net.badlion.a.f var1 = this.mz();
      float var2 = var1.getWidth();
      float var3 = var1.getHeight();
      switch (this.modOrientation) {
         case HORIZONTAL:
            double var6 = var1.getWidth() * ((double)this.defaultBox.getWidth() / this.defaultBox.getHeight() / ((double)var1.getWidth() / var1.getHeight()));
            var2 = (int)Math.round(var6);
            break;
         case VERTICAL:
            double var4 = var1.getHeight() / ((double)this.defaultBox.getWidth() / this.defaultBox.getHeight() / ((double)var1.getWidth() / var1.getHeight()));
            var3 = (int)Math.round(var4);
      }

      if (var1.getWidth() != var2 || var1.getHeight() != var3) {
         if (var1 instanceof net.badlion.a.i) {
            gy.a((net.badlion.a.i)var1);
            var1 = this.mz();
         }

         var1.setSize(var2, var3);
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         if (this.caZ) {
            this.caZ = false;
            this.bdV();
         }

         this.biomeColor.awq();
         this.directionColor.awq();
         this.primaryColor.awq();
         this.secondaryColor.awq();
         this.chunksPrimaryColor.awq();
         this.chunksColor.awq();
         if (this.ccT == gb.TEXT) {
            this.bdX();
            this.a(this.ccN, !this.textModOneLine.getValue(), this.caX.toArray(new gp[0]));
            super.onEvent(var1);
            return;
         }

         float var2 = 3.0F;
         float var3 = 1.0F;
         float var4 = 1.0F;
         byte var5 = 0;
         if (this.modOrientation == net.badlion.a.aui.VERTICAL) {
            var5 = 22;
            if (this.biomeEnabled.isTrue()) {
               var5 += 12;
            }

            if (this.chunksEnabled.isTrue()) {
               var5 += 12;
            }
         }

         float var6 = 0.0F;
         float var8 = (8.0F + var2 * 2.0F + var5) * 2.0F + var2;
         if (this.modOrientation == net.badlion.a.aui.HORIZONTAL) {
            var8 -= this.graphicModeSettings.iG().getValue() ? 5.0F : 2.0F;
         }

         Object var12 = "";
         String var13 = "";
         String var14 = "";
         UP var15 = net.badlion.a.db.minecraft.UP();
         String var9;
         String var10;
         String var11;
         if (this.roundLocation.getValue()) {
            if (net.badlion.a.db.getInstance().fD().isOpen()) {
               var9 = "100";
               var10 = "70";
               var11 = "-100";
            } else {
               var9 = String.valueOf((int)var15.lO());
               var10 = String.valueOf((int)var15.getMinY());
               var11 = String.valueOf((int)var15.lQ());
            }
         } else if (net.badlion.a.db.getInstance().fD().isOpen()) {
            var9 = "100.5";
            var10 = "70.2";
            var11 = "-100.5";
         } else {
            var9 = this.h(var15.lO(), 1);
            var10 = this.h(var15.getMinY(), 1);
            var11 = this.h(var15.lQ(), 1);
         }

         var10 = var10 + net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay().beA();
         if (this.biomeEnabled.isTrue()) {
            if (net.badlion.a.db.getInstance().fD().isOpen()) {
               var12 = "Plains";
               var13 = "plains";
            } else {
               var12 = var15.kA().R((int)var15.lO(), (int)var15.lP(), (int)var15.lQ());
               var13 = var15.kA().S((int)var15.lO(), (int)var15.lP(), (int)var15.lQ());
            }
         }

         if (this.chunksEnabled.isTrue()) {
            if (net.badlion.a.db.getInstance().fD().isOpen()) {
               var14 = "54/10000 (s)";
            } else {
               var14 = net.badlion.a.db.minecraft.Vm().substring(3);
            }
         }

         float var16 = 0.0F;
         float var17 = 0.0F;
         float var21 = 0.0F;
         float var22 = 0.0F;
         boolean var24 = this.graphicModeSettings.iG().getValue();
         float var25 = 2.0F * (float)this.getScaleY();
         MT var26 = MT.OPEN_SANS_SEMIBOLD;
         boolean var27 = var24 || !net.badlion.a.db.jn.Mm() || this.ccN;
         float var28;
         if (!var24) {
            var28 = net.badlion.a.db.minecraft.UO().abU();
         } else {
            var28 = var25 * 11.0F;
         }

         float var18;
         float var19;
         float var20;
         float var23;
         if (!var24) {
            var18 = net.badlion.a.db.minecraft.UO().cq("X: " + var9);
            var19 = net.badlion.a.db.minecraft.UO().cq("Y: " + var10);
            var20 = net.badlion.a.db.minecraft.UO().cq("Z: " + var11);
            if (this.biomeEnabled.isTrue()) {
               var21 = net.badlion.a.db.minecraft.UO().cq((String)var12);
               if (this.hideBiome.isFalse()) {
                  var21 += 32.0F;
               }
            }

            if (this.chunksEnabled.isTrue()) {
               String var29 = this.hideC.isTrue() ? "" : "C: ";
               var22 = net.badlion.a.db.minecraft.UO().cq(var29 + var14);
            }

            var23 = net.badlion.a.db.minecraft.UO().cq(" ");
         } else {
            var18 = net.badlion.a.db.customFontManager.a(var26, var28, "X: " + var9) / var25;
            var19 = net.badlion.a.db.customFontManager.a(var26, var28, "Y: " + var10) / var25;
            var20 = net.badlion.a.db.customFontManager.a(var26, var28, "Z: " + var11) / var25;
            if (this.biomeEnabled.isTrue()) {
               var21 = net.badlion.a.db.customFontManager.a(var26, var28, (String)var12) / var25;
               if (this.hideBiome.isFalse()) {
                  var21 += net.badlion.a.db.customFontManager.a(var26, var28, "Biome: ") / var25;
               }
            }

            if (this.chunksEnabled.isTrue()) {
               String var50 = this.hideC.isTrue() ? "" : "C: ";
               var22 = net.badlion.a.db.customFontManager.a(var26, var28, var50 + var14) / var25;
            }

            var23 = net.badlion.a.db.customFontManager.a(var26, var28, " ") / var25;
         }

         if (this.modOrientation.equals(net.badlion.a.aui.VERTICAL)) {
            var16 = Math.max(var18, Math.max(var19, Math.max(var20, Math.max(var21, var22))));
         } else {
            byte var51 = 2;
            if (this.biomeEnabled.isTrue()) {
               var16 += var21;
               var51 += 3;
            }

            if (this.chunksEnabled.isTrue()) {
               var16 += var22;
               var51 += 3;
            }

            var16 += var18 + var19 + var20 + var23 * var51;
         }

         if (this.directionEnabled.isTrue() && !this.modOrientation.equals(net.badlion.a.aui.VERTICAL)) {
            var16 += 32.0F;
         }

         if (this.hideXYZ.isTrue() && this.modOrientation.equals(net.badlion.a.aui.HORIZONTAL)) {
            if (var24) {
               var16 -= 17.0F;
            } else {
               var16 -= 17.0F;
            }
         }

         if (this.chunksEnabled.isTrue() && this.hideC.isTrue() && this.modOrientation.equals(net.badlion.a.aui.HORIZONTAL)) {
            if (var24) {
               var16 -= 6.0F;
            } else {
               var16 -= 7.0F;
            }
         }

         if (!var24) {
            if (this.modOrientation.equals(net.badlion.a.aui.VERTICAL)) {
               var17 = Math.max(var18, Math.max(var19, Math.max(var20, 30.0F)));
               if (this.directionEnabled.isTrue()) {
                  var17 += 45.0F;
                  if (this.chunksEnabled.isTrue() && this.biomeEnabled.isTrue()) {
                     if (var22 > var21) {
                        if (var22 > var17) {
                           var17 = var22;
                        }
                     } else if (var21 > var17) {
                        var17 = var21;
                     }
                  } else if (this.chunksEnabled.isTrue()) {
                     if (var22 > var17) {
                        var17 = var22;
                     }
                  } else if (this.biomeEnabled.isTrue() && var21 > var17) {
                     var17 = var21;
                  }
               }

               var16 = Math.max(var17, var16);
            }

            float var47 = var6 + Math.max((float)this.ayg(), (var16 + var2 * 2.0F) * 2.0F);
            this.c((int)var47, (int)var8, var27);
            this.aUF.c(0.0F, 0.0F, (int)var47, (int)var8, this.graphicModeSettings.jg());
            int var57 = 0;
            var3 = (int)(var3 / this.getScaleX()) + var2;
            var4 = (int)(var4 / this.getScaleY()) + var2;
            switch (this.modOrientation) {
               case HORIZONTAL:
                  String var89 = this.hideXYZ.isTrue() ? "(" : "X:";
                  String var92 = this.hideXYZ.isTrue() ? ", " : "Y:";
                  String var98 = this.hideXYZ.isTrue() ? ", " : "Z:";
                  StringBuilder var105 = new StringBuilder();
                  this.a(this.caY[var57++], var3, var4, var89, this.primaryColor);
                  var105.append(var89);
                  String var107 = this.hideXYZ.isFalse() ? " " + var9 : var9;
                  this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var107, this.secondaryColor);
                  var105.append(var107);
                  var107 = this.hideXYZ.isFalse() ? " " + var92 : var92;
                  this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var107, this.primaryColor);
                  var105.append(var107);
                  var107 = this.hideXYZ.isFalse() ? " " + var10 : var10;
                  this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var107, this.secondaryColor);
                  var105.append(var107);
                  var107 = this.hideXYZ.isFalse() ? " " + var98 : var98;
                  this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var107, this.primaryColor);
                  var105.append(var107);
                  var107 = this.hideXYZ.isFalse() ? " " + var11 : var11;
                  this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var107, this.secondaryColor);
                  var105.append(var107);
                  if (this.hideXYZ.isTrue()) {
                     this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, ")", this.primaryColor);
                     var105.append(")");
                  }

                  if (this.biomeEnabled.isTrue()) {
                     var105.append("  ");
                     if (this.hideBiome.isFalse()) {
                        this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, "Biome: ", this.biomeColor);
                        var105.append("Biome: ");
                     }

                     if (this.biomeColors.isTrue()) {
                        WY var114 = net.badlion.clientcommon.util.A.mm(var13);
                        if (var114 == null) {
                           this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, (String)var12, this.biomeColor);
                        } else {
                           this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, (String)var12, var114.getModColor());
                        }
                     } else {
                        this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, (String)var12, this.biomeColor);
                     }

                     var105.append((String)var12);
                  }

                  if (this.chunksEnabled.isTrue()) {
                     var105.append("  ");
                     if (this.hideC.isFalse()) {
                        var107 = "C: ";
                        this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var107, this.chunksPrimaryColor);
                        var105.append(var107);
                     }

                     this.a(this.caY[var57++], var3 + net.badlion.a.db.minecraft.UO().cq(var105.toString()), var4, var14, this.chunksColor);
                     var105.append(var14);
                  }

                  if (this.directionEnabled.isTrue()) {
                     cz.a var115 = cz.a.values()[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7];
                     this.a(this.caY[var57++], var16 - 10.0F, var4, var115.name(), this.directionColor);
                     byte var43 = 24;
                     if (!var115.first.isEmpty()) {
                        this.a(this.caY[var57++], var16 - var43, var4 - 4.0F, var115.first, this.directionColor);
                     }

                     if (!var115.second.isEmpty()) {
                        this.a(this.caY[var57++], var16 - var43, var4 + 3.0F, var115.second, this.directionColor);
                     }
                  }
                  break;
               case VERTICAL:
                  int var72 = (int)var4;
                  int var76 = 0;
                  int var77 = 0;
                  int var78 = 0;
                  if (this.hideXYZ.isFalse()) {
                     var76 = net.badlion.a.db.minecraft.UO().cq("X: ");
                     this.a(this.caY[var57++], var3, var72, "X: ", this.primaryColor);
                  }

                  this.a(this.caY[var57++], var76 + 2, var72, var9, this.secondaryColor);
                  var72 += 12;
                  if (this.hideXYZ.isFalse()) {
                     var77 = net.badlion.a.db.minecraft.UO().cq("Y: ");
                     this.a(this.caY[var57++], var3, var72, "Y: ", this.primaryColor);
                  }

                  this.a(this.caY[var57++], var77 + 2, var72, var10, this.secondaryColor);
                  var72 += 12;
                  int var83 = var72;
                  if (this.hideXYZ.isFalse()) {
                     var78 = net.badlion.a.db.minecraft.UO().cq("Z: ");
                     this.a(this.caY[var57++], var3, var72, "Z: ", this.primaryColor);
                  }

                  this.a(this.caY[var57++], var78 + 2, var72, var11, this.secondaryColor);
                  if (this.biomeEnabled.isTrue()) {
                     var72 += 12;
                     int var86 = 0;
                     if (this.hideBiome.isFalse()) {
                        this.a(this.caY[var57++], var3, var72, "Biome: ", this.biomeColor);
                        var86 = net.badlion.a.db.minecraft.UO().cq("Biome: ");
                     }

                     if (this.biomeColors.isTrue()) {
                        WY var91 = net.badlion.clientcommon.util.A.mm(var13);
                        if (var91 == null) {
                           this.a(this.caY[var57++], var3 + var86, var72, (String)var12, this.biomeColor);
                        } else {
                           this.a(this.caY[var57++], var3 + var86, var72, (String)var12, var91.getModColor());
                        }
                     } else {
                        this.a(this.caY[var57++], var3 + var86, var72, (String)var12, this.biomeColor);
                     }
                  }

                  if (this.chunksEnabled.isTrue()) {
                     var72 += 12;
                     int var87 = 0;
                     if (this.hideC.isFalse()) {
                        var87 = net.badlion.a.db.minecraft.UO().cq("C: ");
                        this.a(this.caY[var57++], var3, var72, "C: ", this.chunksPrimaryColor);
                     }

                     this.a(this.caY[var57++], var3 + var87, var72, var14, this.chunksColor);
                  }

                  if (this.directionEnabled.isTrue()) {
                     cz.a var88 = cz.a.values()[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7];
                     this.a(this.caY[var57++], var17 - 8.0F, var72, var88.name(), this.directionColor);
                     if (!var88.first.isEmpty()) {
                        this.a(this.caY[var57++], var17 - 8.0F, var72, var88.first, this.directionColor);
                     }

                     if (!var88.second.isEmpty()) {
                        this.a(this.caY[var57++], var17 - 8.0F, var83, var88.second, this.directionColor);
                     }
                  }
            }
         } else {
            if (this.modOrientation.equals(net.badlion.a.aui.VERTICAL)) {
               var17 = Math.max(var18, Math.max(var19, Math.max(var20, 36.0F)));
               if (this.directionEnabled.isTrue()) {
                  var17 += 45.0F;
                  if (this.chunksEnabled.isTrue() && this.biomeEnabled.isTrue()) {
                     if (var22 > var21) {
                        if (var22 > var17) {
                           var17 = var22;
                        }
                     } else if (var21 > var17) {
                        var17 = var21;
                     }
                  } else if (this.chunksEnabled.isTrue()) {
                     if (var22 > var17) {
                        var17 = var22;
                     }
                  } else if (this.biomeEnabled.isTrue() && var21 > var17) {
                     var17 = var21;
                  }

                  if (this.roundLocation.isFalse()) {
                     var17 += 2.0F;
                  }
               }

               var16 = Math.max(var17, var16);
            }

            float var7 = var6 + Math.max((float)this.ayg(), (var16 + var2 * 2.0F) * 2.0F);
            this.bn((int)var7, (int)var8);
            this.aUF.c(0.0F, 0.0F, (int)var7, (int)var8, this.graphicModeSettings.jg());
            var4 = var2 - 2.0F;
            switch (this.modOrientation) {
               case HORIZONTAL:
                  String var82 = this.hideXYZ.isFalse() ? "X:" : "(";
                  String var85 = this.hideXYZ.isFalse() ? "Y:" : ", ";
                  String var90 = this.hideXYZ.isFalse() ? "Z:" : ", ";
                  float var39 = this.a(null, var2, var4, var82, this.primaryColor);
                  String var40 = this.hideXYZ.isFalse() ? " " + var9 : var9;
                  var39 += this.a(null, var2 + var39, var4, var40, this.secondaryColor);
                  var40 = this.hideXYZ.isFalse() ? " " + var85 : var85;
                  var39 += this.a(null, var2 + var39, var4, var40, this.primaryColor);
                  var40 = this.hideXYZ.isFalse() ? " " + var10 : var10;
                  var39 += this.a(null, var2 + var39, var4, var40, this.secondaryColor);
                  var40 = this.hideXYZ.isFalse() ? " " + var90 : var90;
                  var39 += this.a(null, var2 + var39, var4, var40, this.primaryColor);
                  var40 = this.hideXYZ.isFalse() ? " " + var11 : var11;
                  var39 += this.a(null, var2 + var39, var4, var40, this.secondaryColor);
                  if (this.hideXYZ.isTrue()) {
                     var39 += this.a(null, var2 + var39, var4, ")", this.primaryColor);
                  }

                  if (this.biomeEnabled.isTrue()) {
                     if (this.hideBiome.isFalse()) {
                        var39 += this.a(null, var2 + var39, var4, "   Biome: ", this.biomeColor);
                     } else {
                        var39 += this.a(null, var2 + var39, var4, "   ", this.biomeColor);
                     }

                     boolean var41 = this.biomeColors.isFalse();
                     if (this.biomeColors.isTrue()) {
                        WY var42 = net.badlion.clientcommon.util.A.mm(var13);
                        if (var42 == null) {
                           var41 = true;
                        } else {
                           var39 += this.a(null, var2 + var39, var4, var42 + var12, this.biomeColor);
                        }
                     }

                     if (var41) {
                        var39 += this.a(null, var2 + var39, var4, (String)var12, this.biomeColor);
                     }
                  }

                  if (this.chunksEnabled.isTrue()) {
                     if (this.hideC.isFalse()) {
                        var40 = "   C: ";
                        var39 += this.a(null, var2 + var39, var4, var40, this.chunksPrimaryColor);
                     }

                     var40 = (this.hideC.isTrue() ? "   " : "") + var14;
                     this.a(null, var2 + var39, var4, var40, this.chunksColor);
                  }

                  if (this.directionEnabled.isTrue()) {
                     cz.a var106 = cz.a.values()[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7];
                     float var113 = (var106.name().length() == 1 ? var16 - 5.0F : var16 - 10.0F)
                        - net.badlion.a.db.customFontManager
                           .a(MT.OPEN_SANS_SEMIBOLD, this.getGraphicModeSettings().js().getValue() * 2.0F * (float)this.getScaleY(), var106.name());
                     this.a(null, var113, var4, var106.name(), this.directionColor);
                     if (!var106.first.isEmpty()) {
                        this.a(null, var16 - 23.0F + StringUtils.countMatches(var106.first, "-"), var4 - 3.0F, var106.first, this.directionColor);
                     }

                     if (!var106.second.isEmpty()) {
                        this.a(null, var16 - 23.0F + StringUtils.countMatches(var106.second, "-"), var4 + 3.0F, var106.second, this.directionColor);
                     }
                  }
                  break;
               case VERTICAL:
                  boolean var30 = this.hideXYZ.isFalse();
                  this.a(null, var2, var4, var30 ? "X:" : "", this.primaryColor);
                  float var52 = var4 + 12.0F;
                  this.a(null, var2, var52, var30 ? "Y:" : "", this.primaryColor);
                  var52 += 12.0F;
                  this.a(null, var2, var52, var30 ? "Z:" : "", this.primaryColor);
                  float var33 = net.badlion.a.db.customFontManager.a(var26, var28, var30 ? "X: " : "") / var25;
                  this.a(null, var2 + var33, var4, var9, this.secondaryColor);
                  var52 = var4 + 12.0F;
                  float var34 = net.badlion.a.db.customFontManager.a(var26, var28, var30 ? "Y: " : "") / var25;
                  this.a(null, var2 + var34, var52, var10, this.secondaryColor);
                  var52 += 12.0F;
                  float var35 = net.badlion.a.db.customFontManager.a(var26, var28, var30 ? "Z: " : "") / var25;
                  this.a(null, var2 + var35, var52, var11, this.secondaryColor);
                  if (this.biomeEnabled.isTrue()) {
                     var52 += 12.0F;
                     float var36 = 0.0F;
                     if (this.hideBiome.isFalse()) {
                        var36 = this.a(null, var2, var52, "Biome: ", this.biomeColor);
                     }

                     boolean var37 = this.biomeColors.isFalse();
                     if (this.biomeColors.isTrue()) {
                        WY var38 = net.badlion.clientcommon.util.A.mm(var13);
                        if (var38 == null) {
                           var37 = true;
                        } else {
                           this.a(null, var2 + var36, var52, var38 + var12, this.biomeColor);
                        }
                     }

                     if (var37) {
                        this.a(null, var2 + var36, var52, (String)var12, this.biomeColor);
                     }
                  }

                  if (this.chunksEnabled.isTrue()) {
                     var52 += 12.0F;
                     boolean var80 = this.hideC.isFalse();
                     float var84 = this.a(null, var2, var52, var80 ? "C: " : "", this.chunksPrimaryColor);
                     this.a(null, var2 + var84, var52, var14, this.chunksColor);
                  }

                  if (this.directionEnabled.isTrue()) {
                     cz.a var81 = cz.a.values()[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7];
                     this.a(null, var17 - 13.0F, var52, var81.name(), this.directionColor);
                     if (!var81.first.isEmpty()) {
                        this.a(null, var17 - 13.0F, var4, var81.first, this.directionColor);
                     }

                     if (!var81.second.isEmpty()) {
                        this.a(null, var17 - 13.0F, var52, var81.second, this.directionColor);
                     }
                  }
            }
         }

         this.fe(var27);
      }

      super.onEvent(var1);
   }

   @Override
   public void aSx() {
      this.modOrientation = net.badlion.a.aui.VERTICAL;
      this.textModOneLine.setFalse();
      this.aTQ.update(null);
   }

   private void bak() {
      short var1;
      if (this.modOrientation == net.badlion.a.aui.VERTICAL) {
         var1 = 83;
         if (this.roundLocation.isFalse()) {
            var1 += 15;
         }

         if (this.chunksEnabled.isTrue()) {
            var1 += 85;
         }

         if (this.biomeEnabled.isTrue() && this.chunksEnabled.isFalse() && this.hideBiome.isFalse()) {
            var1 += 55;
            if (this.directionEnabled.isTrue()) {
               var1 += 15;
            }
         }

         if (this.directionEnabled.isTrue()) {
            if (var1 < 100) {
               var1 += 90;
            } else {
               var1 += 20;
            }
         }
      } else {
         var1 = 265;
         if (this.roundLocation.isTrue()) {
            if (this.graphicModeSettings.iG().isTrue()) {
               var1 -= 55;
            } else {
               var1 -= 55;
            }
         }

         if (this.biomeEnabled.isTrue()) {
            if (this.graphicModeSettings.iG().isTrue()) {
               var1 += 162;
            } else {
               var1 += 142;
            }

            if (this.hideBiome.getValue()) {
               var1 -= 60;
            }
         }

         if (this.chunksEnabled.isTrue()) {
            if (this.graphicModeSettings.iG().isTrue()) {
               var1 += 174;
            } else {
               var1 += 185;
            }
         }

         if (this.directionEnabled.isTrue()) {
            var1 += 67;
         }

         if (this.hideXYZ.isTrue()) {
            if (this.graphicModeSettings.iG().isTrue()) {
               var1 -= 34;
            } else {
               var1 -= 46;
            }
         }
      }

      byte var2;
      if (this.modOrientation.equals(net.badlion.a.aui.VERTICAL)) {
         var2 = 76;
         if (this.biomeEnabled.isTrue()) {
            var2 += 23;
         }

         if (this.chunksEnabled.isTrue()) {
            var2 += 23;
         }
      } else {
         var2 = 32;
      }

      this.defaultBox.setSize(var1, var2);
      byte var3 = 2;
      byte var4 = 5;
      int var5 = this.modOrientation == net.badlion.a.aui.VERTICAL ? this.caX.size() : 1;
      int var6 = net.badlion.a.db.minecraft.UO().abU() * var3 * var5 + var4 * var5;
      this.ccV.setSize(var1, var6);
   }

   private void bdW() {
      LinkedList var1 = new LinkedList();
      boolean var2 = this.textModeSettings.jP().getValue();
      boolean var3 = this.textModCustomPrefix.getValue();
      if (this.textModShowXZ.getValue()) {
         var1.add(new gp(var2 ? (var3 ? this.textModX : "X") : null));
      }

      if (this.textModShowY.getValue()) {
         var1.add(new gp(var2 ? (var3 ? this.textModY : "Y") : null));
      }

      if (this.textModShowXZ.getValue()) {
         var1.add(new gp(var2 ? (var3 ? this.textModZ : "Z") : null));
      }

      if (this.textModShowDirection.getValue()) {
         var1.add(new gp(var2 ? (var3 ? this.textModF : "F") : null));
      }

      if (this.textModShowBiome.getValue()) {
         var1.add(new gp(var2 ? (var3 ? LC.translate(this.textModBiome) : LC.b("Biome")) : null));
      }

      if (this.textModShowChunks.getValue()) {
         var1.add(new gp(var2 ? (var3 ? LC.translate(this.textModChunk) : LC.b("Chunk")) : null));
      }

      this.caX = var1;
   }

   private void bdX() {
      if (this.caX.size() == 0) {
         this.bdW();
      }

      Iterator var1 = this.caX.iterator();
      UP var2 = net.badlion.a.db.minecraft.UP();
      boolean var3 = this.textModShowXZ.getValue();
      if (var3) {
         String var4 = this.h(var2.lO(), this.textModDecimal.getValue());
         if (this.ccN || net.badlion.a.db.getInstance().fD().isOpen()) {
            var4 = this.roundLocation.getValue() ? "100" : "100.5";
         }

         ((gp)var1.next()).setValue(var4);
      }

      if (this.textModShowY.getValue()) {
         String var8 = this.h(var2.getMinY(), this.textModDecimal.getValue());
         if (this.ccN || net.badlion.a.db.getInstance().fD().isOpen()) {
            var8 = this.roundLocation.getValue() ? "70" : "70.2";
         }

         ((gp)var1.next()).setValue(var8 + net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay().beA());
      }

      if (var3) {
         String var9 = this.h(var2.lQ(), this.textModDecimal.getValue());
         if (this.ccN || net.badlion.a.db.getInstance().fD().isOpen()) {
            var9 = this.roundLocation.getValue() ? "-100" : "-100.5";
         }

         ((gp)var1.next()).setValue(var9);
      }

      try {
         if (this.textModShowDirection.getValue()) {
            cz.a var10 = cz.a.values()[XG.w(net.badlion.a.db.minecraft.UP().WG() * 4.0F / 180.0F + 0.5) & 7];
            if (this.ccN || net.badlion.a.db.getInstance().fD().isOpen()) {
               var10 = cz.a.SW;
            }

            StringBuilder var5 = new StringBuilder(var10.name());

            for (int var6 = 0; var6 < 3 - var10.name().length(); var6++) {
               var5.append(" ");
            }

            var5.append('(');
            if (!var10.first.isEmpty()) {
               var5.append('X').append(var10.first);
               if (!var10.second.isEmpty()) {
                  var5.append("  ");
               }
            }

            if (!var10.second.isEmpty()) {
               var5.append('Z').append(var10.second);
            }

            ((gp)var1.next()).setValue(var5.append(')').toString());
         }
      } catch (Exception var7) {
         System.out.println("Coords crashed");
      }

      if (this.textModShowBiome.getValue()) {
         Object var11;
         String var13;
         if (net.badlion.a.db.getInstance().fD().isOpen()) {
            var11 = "Plains";
            var13 = "plains";
         } else {
            var11 = net.badlion.a.db.minecraft.kA().R((int)var2.lO(), (int)var2.getMinY(), (int)var2.lQ());
            var13 = net.badlion.a.db.minecraft.kA().S((int)var2.lO(), (int)var2.getMinY(), (int)var2.lQ());
         }

         if (this.biomeColors.isTrue()) {
            WY var14 = net.badlion.clientcommon.util.A.mm(var13);
            if (var14 != null) {
               var11 = var14 + var11;
            }
         }

         ((gp)var1.next()).setValue((String)var11);
      }

      if (this.textModShowChunks.getValue()) {
         String var12 = net.badlion.a.db.minecraft.Vm().substring(3);
         ((gp)var1.next()).setValue(var12);
      }
   }

   private String h(double var1, int var3) {
      return String.format(Locale.ROOT, "%." + var3 + "f", var1);
   }
}
