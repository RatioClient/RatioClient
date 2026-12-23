package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL30;

@aBX(
   bpW = "3.9"
)
public class aeR extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(aeR.class);
   public static final List<aeP> baL = new ArrayList<>();
   private static aeP baM;
   @aBP
   private final gm menuKey = new gm(Xv.a.KEY_MOUSE_MIDDLE, false, false, false);
   @aBP
   private final gm removeKey = new gm(Xv.a.KEY_DELETE, false, false, false);
   @aBP
   private final MutableDouble blockAlpha = new MutableDouble(0.3F);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableBoolean renderOnDirection = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private aBR directionMarker = aBR.ICON;
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableBoolean renderOnMinimap = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private aBR minimapMarker = aBR.DOT;
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final MutableDouble markerSize = new MutableDouble(1.0);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final Set<UUID> mutedPlayers = new HashSet<>();
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final aCN personalMarkerColor = new aCN(-65536);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   private final MutableBoolean playPingSound = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   private final MutableBoolean displayDistance = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   private final MutableBoolean showDistanceBackground = new MutableBoolean(true);
   private final transient Function<aHF, Float> aVd = var1 -> {
      if (var1 == null) {
         return 1.0F;
      } else {
         float var2 = 0.5F * this.markerSize.floatValue();
         double var3 = db.minecraft.UP().b(var1.awn());
         var2 += (float)(0.01 * (var3 / 100.0));
         return var2;
      }
   };
   private final transient Runnable aVe = () -> {
      for (aeP var2 : baL) {
         Vw var3 = db.minecraft.getRenderManager();
         dF var4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         boolean var5 = var4.getLiteTextShadow().booleanValue();
         boolean var6 = var4.getLiteFancyFont().booleanValue();
         double var7 = var2.getX() - var3.acs();
         double var9 = var2.getY() - var3.act();
         double var11 = var2.lg() - var3.acu();
         String var13 = "[" + (int)Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11) + "m]";
         net.badlion.clientcommon.util.cB.a var14 = new net.badlion.clientcommon.util.cB.a(var13, var2.awp());
         net.badlion.clientcommon.util.cB.a(
            Collections.singletonList(var14), var6, var5, var2.getX(), var2.getY() + 1.25, var2.lg(), this.showDistanceBackground.booleanValue()
         );
      }
   };

   public aeR() {
      super(LC.cW("Tactical Markers"), LC.cW("Place tactical markers for your party"), false, Yv.VISUAL);
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      super.init();
      this.menuKey.c(Xv.a.KEY_MOUSE_MIDDLE);
      this.removeKey.c(Xv.a.KEY_DELETE);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Tactical Markers"), LC.b("Marker Keybind"), this.menuKey, var1x -> {
         if (this.isEnabled() && var1x) {
            if (db.minecraft.US() == null) {
               this.a(aeQ.LOCATION);
            }

            return true;
         } else {
            return false;
         }
      }));
      var1.a(new gn(LC.b("Tactical Markers"), LC.b("Remove Marker"), this.removeKey, var1x -> {
         if (var1x) {
            this.aws();
         }

         return true;
      }));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new alo(LC.b("General"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Play Ping Sound"), this.playPingSound),
                  new Zp(LC.b("Marker Keybind"), this.menuKey),
                  new Zp(LC.b("Remove Marker"), this.removeKey)
               ),
            new alo(LC.b("Display"), (MutableBoolean)null, null)
               .b(
                  new Zl(LC.b("Block Opacity"), this.blockAlpha, 0.1F, 1.0F, 0.1F),
                  new Zk(LC.b("Marker"), LC.b("Use slider for marker size"), this.markerSize, 0.5F, 2.0F, 0.1F).C(this.personalMarkerColor).eB(false),
                  new alo(
                        new Zh(LC.b("Show Distance Above Markers"), this.displayDistance, this.refreshSettingsPageCallback()),
                        "tactical_marker_display_distance",
                        this::refreshSettingsPage
                     )
                     .b(this.displayDistance.isTrue(), new Zh(LC.b("Show Background"), this.showDistanceBackground, this.refreshSettingsPageCallback()))
               ),
            new alo(LC.b("Integrations"), (MutableBoolean)null, null)
               .b(
                  new Ze<>(LC.b("Directions Mod Marker"), this.directionMarker, aBR.values(), var1x -> this.directionMarker = var1x).N(this.renderOnDirection),
                  new Ze<>(LC.b("Minimap Mod Marker"), this.minimapMarker, new aBR[]{aBR.DOT, aBR.SMALL_DOT}, var1x -> this.minimapMarker = var1x)
                     .N(this.renderOnMinimap)
               )
         );
      return var3.r(this);
   }

   @Override
   public void reset() {
      super.reset();
      this.menuKey.reset();
      this.removeKey.reset();
      this.blockAlpha.setValue(0.3F);
      this.renderOnDirection.setValue(false);
      this.directionMarker = aBR.ICON;
      this.renderOnMinimap.setValue(false);
      this.minimapMarker = aBR.DOT;
      this.markerSize.setValue(1.0);
      this.mutedPlayers.clear();
      this.personalMarkerColor.setColor(-65536);
      this.playPingSound.setValue(true);
      this.refreshSettingsPage();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1.getEventType() == net.badlion.clientcommon.event.a.WORLD_RENDER) {
         synchronized (baL) {
            for (aeP var4 : baL) {
               var4.awq();
            }

            awr();
            aHE.a(baL, true, this.blockAlpha.floatValue(), this.aVd, this.displayDistance.isTrue() ? this.aVe : null);
         }
      } else if (var1.getEventType() == net.badlion.clientcommon.event.a.WORLD_SWITCH && ((fo)var1).lb()
         || var1.getEventType() == net.badlion.clientcommon.event.a.SERVER_DISCONNECT) {
         this.aws();
      }
   }

   private static void awr() {
      if (db.minecraft.getGameSettings().agu() && db.iX != null) {
         VV var0 = db.iX.afc();
         if (var0 != null) {
            VV var1 = db.minecraft.Vv();
            db.iX.a(var0, var1);
            GL30.glBindFramebuffer(36008, db.minecraft.Vv().getId());
         }
      }
   }

   private void a(aeQ var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         Vector3dc var3 = var2.bU(0.0F);
         Vector3dc var4 = var2.WJ();
         short var5 = 300;
         Xw var6 = db.minecraft.kA().a(var2, var3, var4, var5, false);
         if (var6.ajU() == Xw.a.BLOCK) {
            Xk var7 = var6.kx();
            if (var2.Zs() == XV.CREATIVE) {
               VI var8 = db.minecraft.VL();
               double var9 = var2.b(var7);
               float var11 = var8.adb();
               if (var9 < var11 * var11) {
                  return;
               }
            }

            synchronized (baL) {
               Double var16 = null;
               Double var10 = null;
               boolean var19 = baM == null;
               if (!var19) {
                  var16 = baM.getX();
                  var10 = baM.lg();
                  baL.remove(baM);
               }

               baM = new aeP(Launch.BADLION_UUID, var1, var7.getX() + 0.5, var7.getY() + 1.5, var7.getZ() + 0.5, this.personalMarkerColor);
               baL.add(baM);
               if (var16 != null && (var16 != var7.getX() + 0.5 || var10 != var7.getZ() + 0.5) || var19) {
                  this.awu();
               }

               this.awt();
            }

            OG var15 = db.getInstance().fl();
            boolean var17 = var15.Ru() != null;
            if (var17) {
               JsonObject var18 = new JsonObject();
               var18.addProperty("type", "add");
               var18.add("marker", db.iR.toJsonTree(baM));
               var15.Rx().a(var15.Rv(), new aHY("tactical-marker", db.iR.toJson(var18)));
            }
         }
      }
   }

   public void h(UUID var1, String var2) {
      synchronized (baL) {
         aeP var4 = null;
         if (!var1.equals(Launch.BADLION_UUID)) {
            for (aeP var6 : baL) {
               if (var6.awl().equals(var1)) {
                  var4 = var6;
               }
            }

            if (var4 != null) {
               baL.remove(var4);
            }
         }

         try {
            JsonObject var18 = (JsonObject)db.iQ.fromJson(var2, JsonObject.class);
            if (var18.has("type")) {
               String var19 = var18.get("type").getAsString();
               switch (var19) {
                  case "add":
                     aeP var8 = (aeP)db.iQ.fromJson(var18.get("marker"), aeP.class);
                     if (!var8.awo() && !var8.awl().equals(Launch.BADLION_UUID) && !this.mutedPlayers.contains(var8.awl())) {
                        baL.add(var8);
                        db.minecraft.q(this::awu);
                     }

                     return;
                  case "remove":
                     UUID var9 = UUID.fromString(var18.get("owner").getAsString());
                     this.u(var9);
                     return;
                  default:
                     return;
               }
            }
         } catch (Exception var15) {
            LOGGER.error("Failed to parse marker", var15);
            return;
         } finally {
            this.awt();
         }
      }
   }

   public void t(UUID var1) {
      if (this.mutedPlayers.contains(var1)) {
         this.mutedPlayers.remove(var1);
      } else {
         this.mutedPlayers.add(var1);
         this.u(var1);
      }
   }

   public void aws() {
      if (baM != null) {
         synchronized (baL) {
            baL.remove(baM);
            baM = null;
            this.awt();
         }

         JsonObject var4 = new JsonObject();
         var4.addProperty("type", "remove");
         var4.addProperty("owner", Launch.BADLION_UUID.toString());
         OG var2 = db.getInstance().fl();
         var2.Rx().a(var2.Rv(), new aHY("tactical-marker", db.iR.toJson(var4)));
      }
   }

   public void u(UUID var1) {
      synchronized (baL) {
         aeP var3 = null;

         for (aeP var5 : baL) {
            if (var5.awl().equals(var1)) {
               var3 = var5;
               break;
            }
         }

         if (var3 != null) {
            baL.remove(var3);
         }
      }
   }

   private void awt() {
      baL.sort(Comparator.comparingInt(var0 -> var0.awm().ordinal()));
   }

   private void awu() {
      if (this.isEnabled() && this.playPingSound.booleanValue()) {
         UP var1 = db.minecraft.UP();
         db.minecraft.o((float)var1.lO(), (float)var1.lP(), (float)var1.lQ());
      }
   }

   public boolean v(UUID var1) {
      return this.mutedPlayers.contains(var1);
   }

   public MutableBoolean awv() {
      return this.renderOnDirection;
   }

   public aBR aww() {
      return this.directionMarker;
   }

   public MutableBoolean awx() {
      return this.renderOnMinimap;
   }

   public aBR awy() {
      return this.minimapMarker;
   }

   public aCN awz() {
      return this.personalMarkerColor;
   }
}
