package net.badlion.a;
import mc.*;

import com.google.common.base.Strings;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class aaU extends Ys {
   @aBP
   private final MutableInt scale = new MutableInt(0);
   @aBP
   private final MutableDouble bonusScaling = new MutableDouble(0.0);
   @aBP
   private final MutableBoolean renderOverMods = new MutableBoolean(false);
   @aBP
   private final gm showKeyBind = new gm(Xv.a.KEY_F3, false, false, false);
   @aBP
   private gm.a keybindMode = gm.a.TOGGLE;
   @aBP
   private final Map<aaU.a, aaU.c> sectionOptionsMap = new EnumMap<>(aaU.a.class);
   @aBP
   private final aaU.c globalOptions = new aaU.c();
   @aBP
   private gb renderMode = gb.TEXT;
   private static final aaU.c aUa = new aaU.c();
   private final transient Map<Integer, MutableInt> aUb = new HashMap<>();
   private final transient Map<Integer, MutableInt> aUc = new HashMap<>();
   private transient List<String> aUd;
   private transient List<String> aUe;
   private transient boolean aUf;

   public aaU() {
      super(LC.cW("F3 Menu"), LC.cW("Adds configurability to the F3 menu."), false);

      for (aaU.a var4 : aaU.a.VALUES) {
         this.sectionOptionsMap.put(var4, new aaU.c());
      }
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      if (var1 instanceof fC) {
         if (this.renderMode == gb.GRAPHICS) {
            for (aaU.c var3 : this.sectionOptionsMap.values()) {
               var3.backgroundColor.awq();
               var3.textColor.awq();
            }
         } else {
            this.globalOptions.backgroundColor.awq();
            this.globalOptions.textColor.awq();
         }
      }
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("F3 Menu"), LC.b("Toggle"), this.showKeyBind, var1x -> {
         if (!this.isEnabled()) {
            return false;
         } else {
            this.aUf = var1x;
            if (this.keybindMode == gm.a.HOLD) {
               db.minecraft.getGameSettings().dZ(var1x);
            } else if (!var1x) {
               db.minecraft.getGameSettings().dZ(!db.minecraft.getGameSettings().ahg());
            }

            return true;
         }
      }));
   }

   @Override
   public void reset() {
      this.scale.setValue(0);
      this.bonusScaling.setValue(0.0);
      this.renderOverMods.setValue(false);
      this.showKeyBind.reset();
      this.keybindMode = gm.a.TOGGLE;

      for (aaU.c var2 : this.sectionOptionsMap.values()) {
         var2.reset();
      }

      this.globalOptions.reset();
   }

   public void apT() {
      this.a(this.aUd, aaU.b.LEFT, true);
      this.a(this.aUe, aaU.b.RIGHT, true);
   }

   public void a(List<String> var1, aaU.b var2, boolean var3) {
      if (var1 != null) {
         if (this.apU() && !var3) {
            if (var2 == aaU.b.LEFT) {
               this.aUd = var1;
            } else {
               this.aUe = var1;
            }
         } else if (this.keybindMode != gm.a.HOLD || this.aUf) {
            net.badlion.clientcommon.util.F var4 = new net.badlion.clientcommon.util.F(this.bonusScaling.getValue(), this.scale.getValue());
            float var5 = (float)var4.bAG();
            net.badlion.clientcommon.util.aF.matrixMode(5889);
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.identity();
            net.badlion.clientcommon.util.aF.glOrtho(0.0F, (float)var4.bAG(), (float)var4.bAF(), 0.0F, 1000.0F, 3000.0F);
            net.badlion.clientcommon.util.aF.matrixMode(5888);
            net.badlion.clientcommon.util.aF.glPushMatrix();
            if (db.getInstance().fr().is1_20AndUp()) {
               net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, 9000.0);
            }

            if (this.apU()) {
               net.badlion.clientcommon.util.aF.identity();
               if (db.getInstance().fr().legacyGL()) {
                  net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, -1000.0);
               } else if (db.getInstance().fr().is1_20AndUp()) {
                  net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, 10000.0);
               } else {
                  net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, 1000.0);
               }
            }

            int var6 = 0;

            for (int var7 = 0; var7 < var1.size(); var7++) {
               String var8 = (String)var1.get(var7);
               if (Strings.isNullOrEmpty(var8)) {
                  var6++;
               } else {
                  aaU.a var9 = fm(var8);
                  aaU.c var10 = this.renderMode == gb.GRAPHICS ? this.sectionOptionsMap.get(var9) : this.globalOptions;
                  if (var10 == null) {
                     var10 = aUa;
                  }

                  if (var10.renderSection.getValue()) {
                     int var11 = db.minecraft.UO().abU();
                     int var12 = db.minecraft.UO().cq(var8);
                     int var13 = 2 + var11 * var6;
                     int var14 = var2 == aaU.b.LEFT ? 1 : (int)var5 - 3 - var12;
                     if (var10.renderBackground.getValue()) {
                        gI.a((float)var14, (float)(var13 - 1), (float)(2 + var12 + 1), (float)var11, var10.backgroundColor);
                     }

                     db.minecraft.UO().a(var8, var14 + 1, var13, var10.textColor, var10.textShadow.getValue());
                     var6++;
                  }
               }
            }

            net.badlion.clientcommon.util.aF.glPopMatrix();
            net.badlion.clientcommon.util.aF.matrixMode(5889);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            if (db.getInstance().fr() == aBS.v1_12 || db.getInstance().fr() == aBS.v1_16_5) {
               net.badlion.clientcommon.util.aF.matrixMode(5888);
            }

            db.iW.matrixMode(5888);
            if (var2 == aaU.b.LEFT) {
               this.aUd = null;
            } else {
               this.aUe = null;
            }
         }
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zn(LC.b("Hotbar Scale"), this.bonusScaling, -0.5F, 0.5F, 0.01F)
               .a(net.badlion.clientcommon.mods.render.crosshair.b.values()[this.scale.getValue()])
               .N(var1x -> this.scale.setValue(var1x.ordinal())),
            new Zh(LC.b("Render Over Mods"), this.renderOverMods),
            new Zp(LC.b("Show Menu Keybind"), this.showKeyBind),
            new Ze<>(LC.b("Keybind Mode"), this.keybindMode, gm.a.values(), var1x -> this.keybindMode = var1x, gm.a::getNiceName),
            new Ze<>(LC.b("Render Mode"), this.renderMode, gb.values(), var1x -> {
               this.renderMode = var1x;
               this.refreshSettingsPage();
            }, gb::getNiceName)
         );
      if (this.renderMode == gb.GRAPHICS) {
         YQ var4 = var3.fg("Sections");

         for (Entry var6 : this.sectionOptionsMap.entrySet()) {
            aaU.c var7 = (aaU.c)var6.getValue();
            aaU.a var8 = (aaU.a)var6.getKey();
            var4.a(
               new alo(new Zh(var8.niceName, var7.renderSection, this.refreshSettingsPageCallback()), var8.name(), this::refreshSettingsPage)
                  .b(
                     new Zs(LC.cW("Background Color"), var7.backgroundColor, var7.renderBackground),
                     new Zj(LC.cW("Text color"), var7.textColor),
                     new Zh(LC.cW("Text Shadow"), var7.textShadow)
                  )
            );
         }
      } else {
         YQ var9 = var3.fg("Render");
         var9.a(
            new Zs(LC.cW("Background Color"), this.globalOptions.backgroundColor, this.globalOptions.renderBackground),
            new Zj(LC.cW("Text color"), this.globalOptions.textColor),
            new Zh(LC.cW("Text Shadow"), this.globalOptions.textShadow)
         );
      }

      return var3.r(this);
   }

   public static aaU.a fm(String var0) {
      if (var0.contains("fps")) {
         return aaU.a.FPS;
      } else {
         for (aaU.a var4 : aaU.a.NON_EMPTY_VALUES) {
            if (var0.startsWith(var4.start)) {
               return var4;
            }
         }

         return null;
      }
   }

   public boolean apU() {
      return this.renderOverMods.getValue();
   }

   public static enum a {
      VERSION("Minecraft", LC.cW("Show Minecraft Version")),
      FPS("", LC.cW("Show FPS")),
      INTEGRATED_SERVER("Integrated server", LC.cW("Show Integrated Server")),
      C("C:", LC.cW("Show chunks information (C:)")),
      E("E:", LC.cW("Show rendered entities information (E:)")),
      P("P:", LC.cW("Show particle information (P:)")),
      CHUNKS("Chunks", LC.cW("Show chunk information (Chunks[C/S])")),
      COORDINATES("XYZ:", LC.cW("Show Coordinates")),
      BLOCK("Block:", LC.cW("Show block coordinates")),
      CHUNK("Chunk:", LC.cW("Show chunk location")),
      FACING("Facing:", LC.cW("Show Facing")),
      CLIENT_LIGHT("Client Light:", LC.cW("Show client light")),
      CH("CH S:", LC.cW("Show client heightmaps (CH)")),
      SH("SH S:", LC.cW("Show server heightmaps (SH)")),
      BIOME("Biome:", LC.cW("Show current biome")),
      LOCAL_DIFFICULTY("Local Difficulty:", LC.cW("Show difficulty")),
      BLENDING("Blending:", LC.cW("Show blending")),
      NOISE_ROUTER("NoiseRouter", LC.cW("Show noise values")),
      BIOME_BUILDER("Biome builder", LC.cW("Show categories noise values")),
      SC("SC:", LC.cW("Show loaded entities information (SC:)")),
      SOUNDS("Sounds", LC.cW("Show sounds")),
      DEBUG_CHARTS("Debug charts:", LC.cW("Show debug charts")),
      SKINS_LOADED("Skins Loaded:", LC.cW("Show skins loaded"));

      public final String start;
      public final String niceName;
      public static final aaU.a[] VALUES = values();
      public static final aaU.a[] NON_EMPTY_VALUES = Arrays.stream(VALUES).filter(var0 -> !var0.start.isEmpty()).toArray(aaU.a[]::new);

      private a(String var3, String var4) {
         this.start = var3;
         this.niceName = var4;
      }
   }

   public static enum b {
      LEFT,
      RIGHT;
   }

   @aBN
   public static class c {
      public aCN backgroundColor = new aCN(-1873784752);
      public aCN textColor = new aCN(aCN.afV.Ay());
      public MutableBoolean renderSection = new MutableBoolean(true);
      public MutableBoolean renderBackground = new MutableBoolean(true);
      public MutableBoolean textShadow = new MutableBoolean(false);

      public void reset() {
         this.backgroundColor = new aCN(-1873784752);
         this.textColor = new aCN(aCN.afV.Ay());
         this.renderSection.setValue(true);
         this.renderBackground.setValue(true);
         this.textShadow.setValue(false);
      }
   }
}
