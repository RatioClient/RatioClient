package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.Wy;
import net.badlion.a.Xk;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yt;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.auh;
import net.badlion.a.ayT;
import net.badlion.a.fY;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.text.WordUtils;

public class aQ extends bF implements Yt {
   private static final String link = "https://assets.badlion.net/mods/blockheightv3.json";
   private static final WJ cbD = net.badlion.a.db.jd.dY("minecraft:blc/heightoverlay/barrier.png");
   private transient Map<String, Map<String, Integer>> cbE = new HashMap<>();
   private final transient MutableInt[] caY = new MutableInt[3];
   @aBP
   private final MutableDouble gradientHeight = new MutableDouble(0.0);
   @aBP
   private final aCN redClayTint = new aCN(-16776961);
   @aBP
   private final aCN blueClayTint = new aCN(-65536);
   @aBP
   private final aCN bedwarsTint = new aCN(-65536);
   @aBP
   private final MutableBoolean showMapName = new MutableBoolean(true);
   @aBP
   private final MutableBoolean heightLimitCoordinates = new MutableBoolean(false);
   @aBP
   private final aCN[] woolColors = new aCN[8];
   @aBP
   private final MutableBoolean[] woolColorsCheckBoxes = new MutableBoolean[8];
   @aBP
   private final MutableBoolean showWoolColors = new MutableBoolean(true);
   @aBP
   private final aCN skywarsTint = new aCN(-65536);
   @aBP
   private final MutableBoolean showBarrierOnLimit = new MutableBoolean(false);
   @aBP
   private final MutableBoolean topFaceOnly = new MutableBoolean(false);
   @aBP
   private final aCN barrierTint = new aCN(-65536);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   private final MutableBoolean allowModApi = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   private final aCN otherTint = new aCN(-65536);
   private final transient gp cbF = new gp(LC.cW("Map"), true);
   private final transient gp cbG = new gp("Y");
   private final transient float[] cbH = new float[3];
   private final transient auh aUF = new auh(this);
   private final transient String[] cbI = new String[]{"white", "yellow", "lime", "pink", "gray", "cyan", "blue", "red"};
   private final transient int[] cbJ = new int[]{-3095613, -5132032, -16346101, -5634949, -8027261, -16755613, -16121676, -6024686};
   private transient boolean cbK = false;
   private transient boolean cbL = false;
   private transient String cbM = null;
   private transient int cbN = -1;
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> Pk = new aR(this);
   private final transient net.badlion.clientcommon.util.cx<aCN> cbO = new aS(this);

   public aQ() {
      super(LC.cW("Height Overlay"), LC.cW("Changes block color when near the height limit"), false, Yv.HYPIXEL);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.547F, 0.562F, 180.0F, 45.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.caY.length; var1++) {
         this.caY[var1] = new MutableInt(-1);
      }

      this.iconDimension = new net.badlion.clientcommon.util.aU(232, 158);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.bC(230, 2);

      for (int var2 = 0; var2 < this.woolColors.length; var2++) {
         this.woolColorsCheckBoxes[var2] = new MutableBoolean(false);
         this.woolColors[var2] = new aCN(this.cbJ[var2]);
      }

      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      super.init();
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/blockheightv3.json", new aT(this));
   }

   @Override
   public void reset() {
      this.gradientHeight.setValue(0.0);
      this.redClayTint.setColor(-16776961);
      this.blueClayTint.setColor(-65536);
      this.bedwarsTint.setColor(-65536);
      this.showMapName.setValue(true);
      this.heightLimitCoordinates.setValue(false);

      for (int var1 = 0; var1 < this.woolColors.length; var1++) {
         this.woolColors[var1].setColor(this.cbJ[var1]);
         this.woolColorsCheckBoxes[var1].setValue(false);
      }

      this.skywarsTint.setColor(-65536);
      this.showWoolColors.setValue(true);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.547F, 0.562F, 180.0F, 45.0F, 1920, 1080));
      this.bC(230, 2);
      this.Pk.update(this.heightLimitCoordinates);
      this.showBarrierOnLimit.setValue(false);
      this.topFaceOnly.setValue(false);
      this.barrierTint.setColor(-65536);
      this.allowModApi.setValue(true);
      this.otherTint.setColor(-65536);
      net.badlion.a.db.minecraft.Vg();
      super.reset();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      net.badlion.a.db.minecraft.Vg();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      super.a(var3, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zl(LC.b("Gradient Height"), new aV(this), this.gradientHeight.floatValue(), 0.0F, 16.0F, 1.0F),
            new Zh(LC.b("Height Limit Coordinates"), LC.b("Appends the height limit to the Coordinates mod."), this.heightLimitCoordinates, this.Pk).aov(),
            new Zh(LC.b("Show Map Name"), this.showMapName)
         );
      if (this.ccT == gb.GRAPHICS) {
         var3.a(YJ.GENERAL).a(new Zh(LC.b("Hide Prefix"), this.textModeSettings.jP()).aov());
      }

      var3.fg(LC.b("Bridge")).a(new Zj(LC.b("Red Clay Tint"), this.redClayTint).aoK(), new Zj(LC.b("Blue Clay Tint"), this.blueClayTint).aoK());
      YQ var4 = var3.fg(LC.b("Bedwars"));
      var4.a(
         new Zh(LC.b("Show Map Name"), this.showMapName).aov(),
         new Zh(LC.b("Show Wool Colors"), this.showWoolColors, this.refreshSettingsPageCallback()),
         new Zj(LC.b("Bedwars Tint"), this.bedwarsTint).K(this.cbO).aoK()
      );
      if (this.showWoolColors.getValue()) {
         for (int var5 = 0; var5 < this.woolColors.length; var5++) {
            String var6 = WordUtils.capitalize(this.cbI[var5].replace("_", " "));
            if (var6.equals("lime")) {
               var6 = "Green";
            } else if (var6.equals("cyan")) {
               var6 = "Aqua";
            }

            var4.a(new Zs(LC.b(var6), this.woolColors[var5]).K(this.cbO).aoK());
         }
      }

      var3.fg(LC.b("Skywars"))
         .a(
            new Zh(LC.b("Show Barriers"), this.showBarrierOnLimit),
            new Zh(LC.b("Top Face Only"), this.topFaceOnly),
            new Zh(LC.b("Allow Mod API"), LC.b("Allow other servers to hook into this mod, so it can work on other servers as well."), this.allowModApi),
            new Zj(LC.b("Skywars Settings"), this.skywarsTint).K(this.cbO).aoK(),
            new Zj(LC.b("Barrier Tint"), this.barrierTint).aoK(),
            new Zj(LC.b("Other Servers Tint"), this.otherTint).K(this.cbO).aoK()
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fY) {
         this.bey();
      }

      super.onEvent(var1);
   }

   public void bey() {
      if (!net.badlion.clientcommon.hooks.c.aoz.isEmpty() && this.showBarrierOnLimit.getValue()) {
         net.badlion.a.db.iW.adW();
         net.badlion.a.db.iW.adZ();
         net.badlion.a.db.iW.aW(770, 771);
         Vw var1 = net.badlion.a.db.minecraft.getRenderManager();
         double var2 = var1.acs();
         double var4 = var1.act();
         double var6 = var1.acu();
         net.badlion.a.db.iW.z(-var2, -var4, -var6);
         int var8 = this.barrierTint.Ay().getRed();
         int var9 = this.barrierTint.Ay().getGreen();
         int var10 = this.barrierTint.Ay().getBlue();
         int var11 = this.barrierTint.Ay().getAlpha();
         net.badlion.a.db.minecraft.UM().q(cbD);
         float var12 = 0.0F;
         float var13 = 0.0F;
         float var14 = 1.0F;
         float var15 = 1.0F;
         Wf var16 = net.badlion.a.db.ja;
         var16.a(7, Wf.a.POSITION_TEX_COLOR);
         boolean var17 = this.topFaceOnly.booleanValue();

         for (Set var21 : net.badlion.clientcommon.hooks.c.aoz.values().toArray(new Set[0])) {
            Xk[] var22 = var21.toArray(new Xk[0]);

            for (Xk var26 : var22) {
               net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l.a var27 = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l.a();
               var27.minX = var26.getX();
               var27.maxX = var27.minX + 1.0;
               var27.minY = var26.getY();
               var27.maxY = var27.minY + 1.0;
               var27.minZ = var26.getZ();
               var27.maxZ = var27.minZ + 1.0;
               var27.ae(0.01);
               if (!var17) {
                  var16.A(var27.maxX, var27.minY, var27.maxZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.maxY, var27.maxZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.maxY, var27.maxZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.maxZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.minZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.maxY, var27.minZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.maxY, var27.minZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.minZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.maxZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.minZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.minZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.maxZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.maxZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.minZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.maxY, var27.minZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.maxY, var27.maxZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.minZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.maxZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.maxY, var27.maxZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.maxY, var27.minZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
               }

               var16.A(var27.minX, var27.maxY, var27.minZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
               var16.A(var27.minX, var27.maxY, var27.maxZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
               var16.A(var27.maxX, var27.maxY, var27.maxZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
               var16.A(var27.maxX, var27.maxY, var27.minZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
               if (!var17) {
                  var16.A(var27.minX, var27.minY, var27.maxZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.minZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.minZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.maxZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.maxZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.minY, var27.minZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.maxY, var27.minZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.maxX, var27.maxY, var27.maxZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.minZ).b(var12, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.minY, var27.maxZ).b(var14, var13).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.maxY, var27.maxZ).b(var14, var15).p(var8, var9, var10, var11).endVertex();
                  var16.A(var27.minX, var27.maxY, var27.minZ).b(var12, var15).p(var8, var9, var10, var11).endVertex();
               }
            }
         }

         var16.RH();
         net.badlion.a.db.iW.z(var2, var4, var6);
         net.badlion.a.db.iW.aea();
         net.badlion.a.db.iW.adV();
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.beD()) {
         this.beN();
      } else if (this.beF()) {
         this.beP();
      }

      boolean var2 = net.badlion.a.db.getInstance().fD().isOpen();
      if (this.beR() || this.beC() || this.beD() || this.beF() || var2) {
         if (this.showMapName.getValue() || !this.heightLimitCoordinates.getValue() || var2) {
            if (!this.beL().equals("") || var2) {
               super.eF(var1);
               switch (this.ccT) {
                  case TEXT:
                     gp var8 = null;
                     if (!this.heightLimitCoordinates.getValue()) {
                        int var9 = (int)net.badlion.a.db.minecraft.UP().lP();
                        int var12 = var2 ? 100 : this.bez();
                        this.cbG.setValue(var9 + (var12 == -1 ? "" : " / " + var12));
                        var8 = this.cbG;
                     }

                     gp var10 = null;
                     if (this.showMapName.getValue() || var2) {
                        this.cbF.setValue(var2 ? "Hanging Gardens" : this.beL());
                        var10 = this.cbF;
                     }

                     gp[] var13 = this.k(var8, var10);
                     if (var13 != null) {
                        this.a(var1, var13);
                     }
                     break;
                  case GRAPHICS:
                     boolean var3 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
                     this.fd(var3);
                     this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                     net.badlion.clientcommon.util.cq var4 = null;
                     if (!this.heightLimitCoordinates.getValue()) {
                        int var5 = (int)net.badlion.a.db.minecraft.UP().lP();
                        int var6 = var2 ? 100 : this.bez();
                        String var7 = var5 + (var6 == -1 ? "" : " / " + var6);
                        var4 = new net.badlion.clientcommon.util.cq(this.caY[0], (this.textModeSettings.jP().getValue() ? "" : "Y: ") + var7);
                     }

                     net.badlion.clientcommon.util.cq var11 = null;
                     if (this.showMapName.getValue() || var2) {
                        var11 = new net.badlion.clientcommon.util.cq(
                           this.caY[1], (this.textModeSettings.jP().getValue() ? "" : LC.b("Map: ")) + (var2 ? "Hanging Gardens" : this.beL())
                        );
                     }

                     net.badlion.clientcommon.util.cq[] var14 = this.k(var11, var4);
                     if (var14 != null) {
                        this.a(var14);
                     }

                     this.fe(var3);
               }
            }
         }
      }
   }

   @SafeVarargs
   public final <T> T[] k(T... var1) {
      int var2 = 0;

      for (Object var6 : var1) {
         if (var6 != null) {
            var2++;
         }
      }

      if (var2 == 0) {
         return null;
      } else {
         Object[] var9 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var2);
         int var10 = 0;

         for (Object var8 : var1) {
            if (var8 != null) {
               var9[var10++] = var8;
            }
         }

         return (T[])var9;
      }
   }

   public int bez() {
      if (!this.isEnabled()) {
         return -1;
      } else if (this.beR()) {
         return this.cbN;
      } else {
         if (net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            if (this.beC()) {
               return 100;
            }

            if (this.beD() || this.beF()) {
               Map var1 = this.cbE.get(this.beD() ? "bedwars" : "skywars");
               if (var1 == null) {
                  return -1;
               }

               Integer var2 = (Integer)var1.get(this.beL().toLowerCase(Locale.ROOT));
               if (var2 == null) {
                  return -1;
               }

               return var2 + (this.beD() ? 1 : 0);
            }
         }

         return -1;
      }
   }

   public String beA() {
      int var1 = this.bez();
      return var1 != -1 && this.heightLimitCoordinates.getValue() ? " / " + var1 : "";
   }

   public int beB() {
      return this.gradientHeight.getValue().intValue();
   }

   public boolean beC() {
      return this.beK().equals("DUELS_BRIDGE_DUEL");
   }

   public boolean beD() {
      return this.kP().equals("BEDWARS");
   }

   public boolean beE() {
      return this.isEnabled() && (this.beR() || this.beD() && this.beM() || this.beF() && this.beO() || this.beC());
   }

   public boolean beF() {
      return this.kP().equals("SKYWARS");
   }

   public float[] beG() {
      this.redClayTint.Ay().toHSB(this.cbH);
      return this.cbH;
   }

   public float[] beH() {
      this.blueClayTint.Ay().toHSB(this.cbH);
      return this.cbH;
   }

   public float[] kz(String var1) {
      if (!var1.equals("none")) {
         for (int var2 = 0; var2 < this.cbI.length; var2++) {
            if (this.cbI[var2].equals(var1)) {
               if (this.woolColorsCheckBoxes[var2].getValue()) {
                  this.woolColors[var2].Ay().toHSB(this.cbH);
               } else {
                  this.bedwarsTint.Ay().toHSB(this.cbH);
               }

               return this.cbH;
            }
         }
      }

      this.bedwarsTint.Ay().toHSB(this.cbH);
      return this.cbH;
   }

   public float[] beI() {
      return this.skywarsTint.Ay().toHSB(this.cbH);
   }

   public float[] beJ() {
      return this.otherTint.Ay().toHSB(this.cbH);
   }

   private String beK() {
      aKv var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      aKv.b var2 = var1.bEb();
      return var2 != null && var2.getMode() != null ? var2.getMode() : "";
   }

   private String kP() {
      aKv var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      aKv.b var2 = var1.bEb();
      return var2 != null && var2.bEk() != null ? var2.bEk() : "";
   }

   private String beL() {
      if (this.beR()) {
         return this.cbM;
      } else {
         aKv var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
         aKv.b var2 = var1.bEb();
         return var2 != null && var2.beL() != null ? var2.beL() : "";
      }
   }

   public boolean beM() {
      return this.cbK;
   }

   public void beN() {
      if (this.beL().isEmpty()) {
         this.cbK = false;
      } else {
         int var1 = 0;

         for (String var5 : this.beQ()) {
            if (var5.contains(": ")) {
               var1++;
            }
         }

         this.cbK = var1 != 4;
      }
   }

   public boolean beO() {
      return this.cbL;
   }

   public void beP() {
      if (this.beL().isEmpty()) {
         this.cbL = false;
      } else {
         for (String var4 : this.beQ()) {
            if (var4.contains(":")) {
               String[] var5 = var4.split(": ");
               if (var5.length == 2 && NumberUtils.isNumber(var5[1]) && var5[0].length() > 8) {
                  this.cbL = true;
                  return;
               }
            }
         }

         this.cbL = false;
      }
   }

   public String[] beQ() {
      Wy var1 = net.badlion.a.db.minecraft.UP().YV();
      return var1 == null ? new String[0] : var1.agj().toArray(new String[0]);
   }

   public boolean beR() {
      return this.allowModApi.isTrue() && this.cbM != null && this.cbN > 0;
   }

   @Override
   public void h(JsonObject var1) {
      String var2 = var1.get("mapName").getAsString();
      int var3 = var1.get("maxHeight").getAsInt();
      if (var2 == null || var2.isEmpty()) {
         this.cbM = null;
         this.cbN = -1;
         net.badlion.a.db.minecraft.Vg();
      } else if (var3 <= 0) {
         this.cbM = null;
         this.cbN = -1;
         net.badlion.a.db.minecraft.Vg();
      }

      this.cbM = var2;
      this.cbN = var3;
   }

   @Override
   public void anD() {
      this.cbM = null;
      this.cbN = -1;
   }
}
