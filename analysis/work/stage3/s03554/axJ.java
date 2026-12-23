package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class axJ extends Ys implements Yt {
   private static final Pattern cmM = Pattern.compile(".*?(BLCWP:[-A-Za-z0-9+/]*={0,3};).*");
   private static final Logger LOGGER = LogManager.getLogger(axJ.class);
   @aBP
   @Deprecated
   private final List<axJ.d> waypoints = new ArrayList<>();
   @aBP
   private final List<axS> newWaypoints = new ArrayList<>();
   @aBP
   private axQ globalVisualOptions = new axQ();
   @aBP
   private final Xv.a openKey = Xv.a.KEY_M;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final gm openKeybind = new gm(Xv.a.KEY_M, false, false, false);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   private final MutableBoolean allowTemporaryApiWaypoints = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   private final MutableBoolean askToAddWaypoints = new MutableBoolean(true);
   @aBP
   private final MutableBoolean createDeathWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.1"
   )
   private final MutableBoolean enableBlcPartyWaypoints = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   private final MutableBoolean enableChatCoordinateParsing = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   private final MutableBoolean underlineParsedCoordinates = new MutableBoolean(false);
   @aBP
   public axJ.e expireSetting = axJ.e.NEVER;
   @aBP
   public long expiryDurationMS = -1L;
   @aBP
   public String lastSelectedGroupName = null;
   public static final WJ cmN = db.jd.dY("textures/entity/beacon_beam.png");
   public static final WJ cmO = db.jd.dY("textures/font/ascii.png");
   private static long bix;
   private static ayN cmP = null;
   private static aHT cmQ = null;
   private final transient axS cmR = new axS();
   private final transient List<net.badlion.clientcommon.util.bm.c> cmS = new ArrayList<>();
   private final transient Map<UUID, net.badlion.clientcommon.util.bm.c> cmT = new HashMap<>();
   private transient long cmU;

   public axJ() {
      super(LC.cW("Waypoints"), LC.cW("Set markers in the world to go back to later"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(58, 84);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991259-Waypoints-Mod");
      this.forceAddMod = true;
   }

   public static long blC() {
      return bix;
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.openKeybind.b(this.openKey);
         this.migratedKeys = true;
      }

      this.openKeybind.c(Xv.a.KEY_M);
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Waypoints"), LC.b("Open Waypoints Settings"), this.openKeybind, var1x -> {
         if (!this.isEnabled()) {
            return false;
         } else if (var1x && db.minecraft.US() == null && !db.getInstance().fC().ayv()) {
            nc var2 = (nc)db.getInstance().fI().k(nc.rb());
            var2.d(this);
            return true;
         } else {
            return false;
         }
      }));
   }

   @Override
   public void reset() {
      this.waypoints.clear();
      this.openKeybind.reset();
      this.allowTemporaryApiWaypoints.setValue(true);
      this.askToAddWaypoints.setValue(true);
      this.createDeathWaypoints.setValue(false);
      this.enableBlcPartyWaypoints.setValue(true);
      this.newWaypoints.clear();
      this.globalVisualOptions = new axQ();
      this.enableChatCoordinateParsing.setValue(true);
      this.underlineParsedCoordinates.setValue(false);
      this.lastSelectedGroupName = null;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      return this.a(var1, var2, this::refreshSettingsPage);
   }

   public Map<String, Map<zu<?>, String>> a(IR var1, float var2, Runnable var3) {
      YO var4 = new YO(this, var2);
      var4.a(YJ.GENERAL)
         .a(
            new Zp(LC.b("Keybind"), this.openKeybind),
            new Zh(
               LC.b("Allow Mod API"),
               LC.b("Allow servers to hook into this mod and automatically create temporary waypoints."),
               this.allowTemporaryApiWaypoints
            ),
            new Zh(
               LC.b("Prompt Add Waypoint in Chat"),
               LC.b("Allow the client to ask you in the chat if you want to permanently save a temporary waypoint added by a server."),
               this.askToAddWaypoints
            ),
            new Zh(
                  LC.b("Sync Extra Group With BLC Party"),
                  LC.b("Will add an extra waypoint group that will be synced with BLC party members."),
                  this.enableBlcPartyWaypoints,
                  var1x -> var3.run()
               )
               .ff("enableBlcPartyWaypoints"),
            new Zh(LC.b("Enable Death Waypoints"), this.createDeathWaypoints),
            new Zh(
               LC.b("Parse Coordinates Sent In Chat"),
               LC.b("When coordinates are sent in chat, you will{0}have the option to click on them to create a waypoint.", "\n"),
               this.enableChatCoordinateParsing,
               var1x -> var3.run()
            ),
            this.enableChatCoordinateParsing.isFalse() ? null : new Zh(LC.b("Underline Coordinates Sent In Chat"), this.underlineParsedCoordinates)
         )
         .a(LC.b("Edit Default Visual Options"), () -> db.getInstance().fI().a(new ayG(null, null, var3), true));
      float var5;
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var5 = var2 - 16.0F;
      } else {
         var5 = var2 - 12.0F;
      }

      MutableObject var6 = new MutableObject();
      ayK var7;
      var4.fg(LC.b("Waypoint Groups")).K(var7 = new ayK(var5, this.newWaypoints, var3, this, () -> {
         if (var6.getValue() != null) {
            ((ayJ)var6.getValue()).bmX();
         }
      })).a(LC.b("Add Group"), () -> {
         axS var2x = new axS();
         var2x.bms();
         this.newWaypoints.add(var2x);
         var3.run();
      });
      var4.fg(LC.b("Import/Export")).a(new ayF(LC.b("Import"), () -> {
         boolean var1x = false;

         try {
            String var2x = db.jG.getClipboard();
            Optional var3x = axT.ld(var2x);
            if (var3x.isPresent()) {
               db.getInstance().fI().a(new ayC((Collection<axS>)var3x.get(), var1xx -> {
                  this.newWaypoints.addAll(var1xx);
                  this.refreshSettingsPage();
               }), true);
            } else {
               var1x = true;
            }
         } catch (Exception var4x) {
            var1x = true;
         }

         if (var1x) {
            db.getInstance().fI().a(new qk(LC.b("An error occured"), LC.b("Failed to load waypoints from your clipboard!"), LC.b("OK"), null, null), true);
         }
      }, LC.b("Export"), () -> db.getInstance().fI().a(new ayB(this.blH()), true)));
      if (this.enableBlcPartyWaypoints.isTrue() && cmP != null) {
         var6.setValue(ayJ.a(var5, this::refreshSettingsPage, cmP, null, this, var7::bmX));
         var4.fg(LC.b("BLC Party Sync")).K((zu<?>)var6.getValue());
      }

      return var4.r(this);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_DIED);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      db.minecraft.Vl().a(new axJ.a());
      db.minecraft.Vl().a(new axJ.c());
      db.minecraft.Vl().a(new axM());
      if (!this.waypoints.isEmpty()) {
         axS var1 = this.p("Migrated", false);

         for (axJ.d var3 : this.waypoints) {
            if (var3.backgroundColor == null) {
               var3.backgroundColor = new aCN(1744830464);
            }

            if (var3.fancyFont == null) {
               var3.fancyFont = new net.badlion.clientcommon.util.az(false);
            }

            if (var3.dimensionSpecific == null) {
               var3.dimensionSpecific = new net.badlion.clientcommon.util.az(true);
            }

            if (var3.beamColor == null) {
               var3.beamColor = new aCN(1744830464);
            }

            if (var3.beamMode == null) {
               var3.beamMode = axJ.b.SINGLE;
            }

            if (var3.toBedrock == null) {
               var3.toBedrock = new net.badlion.clientcommon.util.az(false);
            }

            if (var3.mapMarker == null) {
               var3.mapMarker = aBR.DOT;
            }

            if (var3.mapMarkerColor == null) {
               var3.mapMarkerColor = new aCN(1744830464);
            }

            if (var3.directionMarker == null) {
               var3.directionMarker = aBR.DOT;
            }

            if (var3.directionMarkerColor == null) {
               var3.directionMarkerColor = new aCN(1744830464);
            }

            try {
               axR var4 = new axR(var3);
               var1.a(var4);
            } catch (Throwable var5) {
            }
         }

         this.waypoints.clear();
      }

      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled() && !this.isForceDisabled()) {
         this.globalVisualOptions.tickColors();
         this.blE().forEach(var0 -> {
            if (var0.isEnabled()) {
               if (var0.bmm() != null) {
                  var0.bmm().tickColors();
               }

               for (axR var2x : var0.bmu()) {
                  if (var2x.h(var0) && var2x.bmm() != null) {
                     var2x.bmm().tickColors();
                  }
               }
            }
         });
      }

      if (var1 instanceof fY && this.isEnabled()) {
         this.blE().forEach(axH::c);
         axH.c(this.cmR);
      }

      if (var1 instanceof fo) {
         fo var2 = (fo)var1;
         if (var2.kw().lb()) {
            bix = System.currentTimeMillis();
            this.blE().forEach(var0 -> var0.cnn = -1);
         }
      }

      if (var1 instanceof fw && this.createDeathWaypoints.isTrue() && System.currentTimeMillis() - this.cmU > 5000L) {
         UP var7 = db.minecraft.UP();
         axR var3 = new axR();
         var3.setName("Death @ " + new SimpleDateFormat().format(new Date()));
         var3.B(var7.lO());
         var3.C(var7.lP());
         var3.D(var7.lQ());
         var3.bmo();
         this.p("Deaths", false).a(var3);
         this.cmU = System.currentTimeMillis();
      }

      if (var1 instanceof eO) {
         eO var8 = (eO)var1;
         String var10 = var8.kE().ajp();
         Matcher var4 = cmM.matcher(var10);
         if (var4.matches()) {
            String var5 = var4.group(1);
            Xl var6 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}Click to import waypoints from the following chat message:", WY.AQUA, WY.GREEN))
               .b(UV.a.RUN_COMMAND, "/blcwpimport " + var5)
               .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click!")));
            db.minecraft.UP().f(var6);
         } else if (this.enableChatCoordinateParsing.isTrue()) {
            Xl var11 = axN.cmY.b(var8.kE(), this.underlineParsedCoordinates.booleanValue());
            if (var11 != null) {
               var8.b(var11);
            }
         }
      }

      if (var1 instanceof fT) {
         long var9 = System.currentTimeMillis();
         this.blE()
            .forEach(
               var2x -> var2x.bmu()
                  .stream()
                  .filter(var2xx -> var2xx != null && var2xx.bmq() != -1L && var9 >= var2xx.bmq())
                  .collect(Collectors.toList())
                  .forEach(var2x::b)
            );
         this.blF();
      }

      super.onEvent(var1);
   }

   private void blD() {
      this.cmR.bmu().clear();

      for (net.badlion.clientcommon.util.bm.c var2 : this.cmS) {
         this.cmR.a(var2.bCe());
      }
   }

   public Stream<axS> blE() {
      return cmP != null && this.enableBlcPartyWaypoints.isTrue() ? Stream.concat(this.newWaypoints.stream(), Stream.of(cmP)) : this.newWaypoints.stream();
   }

   private axS p(String var1, boolean var2) {
      Optional var3 = this.newWaypoints.stream().filter(var1x -> var1x.getName().equals(var1)).findFirst();
      if (var3.isPresent()) {
         return (axS)var3.get();
      } else {
         axS var4 = new axS();
         var4.lc(var1);
         if (!var2) {
            var4.bmx().b(net.badlion.a.ayv.TYPE).setValue(false);
         } else {
            var4.bms();
         }

         this.newWaypoints.add(var4);
         return var4;
      }
   }

   public void blF() {
      OG var1 = db.getInstance().fl();
      aHT var2 = var1.Ru();
      if (var2 != cmQ) {
         cmQ = var2;
         if (var2 == null) {
            cmP = null;
         } else {
            cmP = new ayN(
               (var1x, var2x) -> db.jp.l(() -> var1.Rx().a(var1.Rv(), new aHY("waypoints-sync", db.iR.toJson(Arrays.asList(var1x, var2x))))),
               var2.bza().getUuid().equals(db.getInstance().getWrapper().getBadlionUUID())
            );
            cmP.lc("BLC Party Sync Group");
            cmP.bmx().b(net.badlion.a.ayv.TYPE).setValue(false);
         }

         if (nc.Gl == this) {
            this.refreshSettingsPage();
         }
      }

      if (cmP != null && var2 != null) {
         cmP.gP(var2.bza().getUuid().equals(db.getInstance().getWrapper().getBadlionUUID()));
      }
   }

   public void kZ(String var1) {
      db.jp.b(() -> {
         try {
            List var2 = (List)db.iR.fromJson(var1, new axK(this).getType());
            String var3 = (String)var2.get(0);
            String var4 = (String)var2.get(1);
            cmP.ab(var3, var4);
         } catch (Throwable var5) {
            LOGGER.error(var5);
         }
      }, 0L);
   }

   @Override
   public void h(JsonObject var1) {
      if (!this.allowTemporaryApiWaypoints.isFalse() && this.isEnabled()) {
         String var2 = var1.get("action").getAsString();
         if ("add".equalsIgnoreCase(var2)) {
            UP var3 = db.minecraft.UP();
            if (var3 == null || var3.kA() == null) {
               return;
            }

            if (!var1.has("waypoints")) {
               return;
            }

            for (JsonElement var6 : var1.get("waypoints").getAsJsonArray()) {
               net.badlion.clientcommon.util.bm.c var7 = (net.badlion.clientcommon.util.bm.c)db.iR.fromJson(var6, net.badlion.clientcommon.util.bm.c.class);
               if (var7 != null) {
                  this.cmS.add(var7);
                  this.blD();
                  if (!var7.bCh()) {
                     Xl var8 = net.badlion.clientcommon.util.ab.a(
                        net.badlion.clientcommon.util.ab.a("[BLC] ", WY.YELLOW),
                        net.badlion.clientcommon.util.ab.mr(
                           LC.b("Waypoint named {0} was added by this server.", "§6" + WY.getTextWithFormattingCodesFromAmpersand(var7.getName()) + "§e")
                        )
                     );
                     db.minecraft.UP().f(var8);
                     if (this.askToAddWaypoints.isTrue() && var7.bCg()) {
                        UUID var9 = UUID.randomUUID();
                        this.cmT.put(var9, var7);
                        Xl var10 = net.badlion.clientcommon.util.ab.b(LC.b("Click to permanently add this waypoint!"), WY.GREEN, 2)
                           .b(UV.a.RUN_COMMAND, "/blcwp " + var9);
                        db.minecraft.UP().f(var10);
                     }
                  }
               }
            }
         } else if ("delete".equalsIgnoreCase(var2)) {
            int var11 = var1.get("waypointId").getAsInt();
            net.badlion.clientcommon.util.bm.c var12 = null;

            for (net.badlion.clientcommon.util.bm.c var14 : this.cmS) {
               if (var14.getId() == var11) {
                  var12 = var14;
                  break;
               }
            }

            if (var12 == null) {
               return;
            }

            this.cmS.remove(var12);
            this.blD();
         } else if ("reset".equalsIgnoreCase(var2)) {
            this.cmS.clear();
            this.blD();
         }
      }
   }

   @Override
   public void anD() {
      this.cmS.clear();
      this.blD();
   }

   public axQ blG() {
      return this.globalVisualOptions;
   }

   public List<axS> blH() {
      return this.newWaypoints;
   }

   public void E(UUID var1) {
      net.badlion.clientcommon.util.bm.c var2 = this.cmT.get(var1);
      if (var2 != null) {
         axR var3 = new axR();
         var3.setName(WY.getTextWithoutFormattingCodes(var2.getName()));
         var3.B(var2.bCf().getX());
         var3.C(var2.bCf().getY());
         var3.D(var2.bCf().lg());
         var3.bmo();
         axS var4 = this.p("Server Waypoints", false);
         var4.a(var3);
         this.cmT.remove(var1);
         this.cmS.remove(var2);
         this.blD();
         String var5 = WY.YELLOW + "§l[BLC] §a" + LC.b("Added waypoint {0} to your waypoints mod!", "§2" + var3.getName() + "§a");
         Xl var6 = net.badlion.clientcommon.util.ab.mp(var5);
         Xu var7 = var6.ajw();
         var7.f(WY.GREEN);
         var6.c(var7);
         db.minecraft.UP().f(var6);
      }
   }

   public static class a implements Vq.a {
      @Override
      public String getCommandName() {
         return "blcwp";
      }

      @Override
      public int abK() {
         return 0;
      }

      @Override
      public String abL() {
         return "/" + this.getCommandName() + " <id>";
      }

      @Override
      public List<String> abM() {
         return ImmutableList.of();
      }

      @Override
      public void i(String[] var1) {
         if (var1.length != 0) {
            try {
               UUID var2 = UUID.fromString(var1[0]);
               db.getInstance().getActiveModProfile().getWaypoints().E(var2);
            } catch (Exception var3) {
               db.minecraft.UP().f(net.badlion.clientcommon.util.ab.a("You provided an invalid waypoint cache ID!", WY.RED));
            }
         }
      }

      @NotNull
      @Override
      public List<String> j(String[] var1) {
         return ImmutableList.of();
      }

      @Override
      public boolean isEnabled() {
         return db.getInstance().getActiveModProfile().getWaypoints().isEnabled();
      }
   }

   public static enum b {
      SINGLE,
      BEACON,
      MATRIX;
   }

   public class c implements Vq.a {
      @Override
      public String getCommandName() {
         return "blcwpimport";
      }

      @Override
      public int abK() {
         return 0;
      }

      @Override
      public String abL() {
         return "/" + this.getCommandName() + " <id>";
      }

      @Override
      public List<String> abM() {
         return ImmutableList.of();
      }

      @Override
      public void i(String[] var1) {
         if (var1.length != 0) {
            boolean var2 = false;

            try {
               Optional var3 = axT.ld(var1[0]);
               if (var3.isPresent()) {
                  db.getInstance().fI().a(new ayC((Collection<axS>)var3.get(), var1x -> {
                     axJ.this.newWaypoints.addAll(var1x);
                     nc var2x = (nc)db.getInstance().fI().k(nc.rb());
                     var2x.d(axJ.this);
                  }), true);
               } else {
                  var2 = true;
               }
            } catch (Exception var4) {
               var2 = true;
            }

            if (var2) {
               db.getInstance().fI().a(new qk(LC.b("An error occured"), LC.b("Failed to load waypoints from your clipboard!"), LC.b("OK"), null, null), true);
            }
         }
      }

      @NotNull
      @Override
      public List<String> j(String[] var1) {
         return ImmutableList.of();
      }

      @Override
      public boolean isEnabled() {
         return db.getInstance().getActiveModProfile().getWaypoints().isEnabled();
      }
   }

   @Deprecated
   public static class d implements aHf {
      @aBP
      private final net.badlion.clientcommon.util.az global;
      @aBP
      private net.badlion.clientcommon.util.az dimensionSpecific;
      @aBP
      private final net.badlion.clientcommon.util.az minimapMod;
      @aBP
      public final net.badlion.clientcommon.util.az directionMod;
      @aBP
      private final net.badlion.clientcommon.util.az beamMarker;
      @aBP
      private final net.badlion.clientcommon.util.az textMarker;
      @aBP
      private final net.badlion.clientcommon.util.az enabled;
      @aBP
      private net.badlion.clientcommon.util.az fancyFont;
      @aBP
      private double x;
      @aBP
      private double y;
      @aBP
      private double z;
      @aBP
      private final int dimension;
      @aBP
      private final aCN nameColor;
      @aBP
      private aCN backgroundColor;
      @aBP
      private aCN beamColor;
      @aBP
      private String name;
      @aBP
      private final String server;
      @aBP
      private axJ.b beamMode;
      @aBP
      private net.badlion.clientcommon.util.az toBedrock;
      @aBP
      public aBR mapMarker;
      @aBP
      private aCN mapMarkerColor;
      @aBP
      private aBR directionMarker;
      @aBP
      private aCN directionMarkerColor;
      @aBP
      private String singleplayerWorldName;
      @aBP
      private boolean isDeathWaypoint;
      private transient boolean subMenuOpen = false;
      private transient boolean cmX = false;

      public d(String var1, double var2, double var4, double var6, boolean var8, boolean var9, int var10, String var11) {
         this.global = new net.badlion.clientcommon.util.az(var8);
         this.dimensionSpecific = new net.badlion.clientcommon.util.az(var9);
         this.name = var1;
         this.x = var2;
         this.y = var4;
         this.z = var6;
         this.server = var11;
         this.nameColor = new aCN(-1);
         this.backgroundColor = new aCN(1744830464);
         this.beamColor = new aCN(1744830464);
         this.enabled = new net.badlion.clientcommon.util.az(true);
         this.textMarker = new net.badlion.clientcommon.util.az(true);
         this.beamMarker = new net.badlion.clientcommon.util.az(false);
         this.minimapMod = new net.badlion.clientcommon.util.az(false);
         this.directionMod = new net.badlion.clientcommon.util.az(false);
         this.fancyFont = new net.badlion.clientcommon.util.az(true);
         this.dimension = var10;
         this.beamMode = axJ.b.SINGLE;
         this.toBedrock = new net.badlion.clientcommon.util.az(false);
         this.mapMarker = aBR.DOT;
         this.mapMarkerColor = new aCN(-16777216);
         this.directionMarker = aBR.DOT;
         this.directionMarkerColor = new aCN(-16777216);
      }

      @Override
      public boolean isEnabled() {
         return this.enabled.isTrue();
      }

      @Override
      public void setEnabled(boolean var1) {
         this.enabled.setValue(var1);
      }

      @Override
      public String apv() {
         return this.name;
      }

      @Override
      public String aqI() {
         return this.name;
      }

      public double getX() {
         return this.x;
      }

      public double getY() {
         return this.y;
      }

      public double lg() {
         return this.z;
      }

      @Override
      public String getName() {
         return this.name;
      }

      @Override
      public void setName(String var1) {
         this.name = var1;
      }

      @Override
      public boolean aqJ() {
         return this.subMenuOpen;
      }

      @Override
      public void eH(boolean var1) {
         this.subMenuOpen = var1;
      }

      @Override
      public boolean aqK() {
         return this.cmX;
      }

      @Override
      public void eI(boolean var1) {
         this.cmX = var1;
      }

      public aCN blJ() {
         return this.mapMarkerColor;
      }

      public aBR aww() {
         return this.directionMarker;
      }

      public aCN blK() {
         return this.directionMarkerColor;
      }

      public aCN Ic() {
         return this.backgroundColor;
      }

      public aCN blL() {
         return this.nameColor;
      }

      public net.badlion.clientcommon.util.az blM() {
         return this.textMarker;
      }

      public net.badlion.clientcommon.util.az blN() {
         return this.global;
      }

      public net.badlion.clientcommon.util.az blO() {
         return this.dimensionSpecific;
      }

      public int getDimension() {
         return this.dimension;
      }

      public net.badlion.clientcommon.util.az blP() {
         return this.fancyFont;
      }

      public net.badlion.clientcommon.util.az blQ() {
         return this.beamMarker;
      }

      public net.badlion.clientcommon.util.az blR() {
         return this.toBedrock;
      }

      public aCN blS() {
         return this.beamColor;
      }

      public axJ.b blT() {
         return this.beamMode;
      }

      public boolean blU() {
         return this.isDeathWaypoint;
      }

      public MutableBoolean blV() {
         return this.minimapMod;
      }

      public String getServer() {
         return this.server;
      }

      public String VK() {
         return this.singleplayerWorldName;
      }

      public MutableBoolean getEnabled() {
         return this.enabled;
      }
   }

   @aBN
   public static enum e {
      NEVER(LC.cW("Never")),
      SECONDS(LC.cW("Seconds")),
      MINUTES(LC.cW("Minutes")),
      HOURS(LC.cW("Hours"));

      private final String label;

      private e(String var3) {
         this.label = var3;
      }

      public String getDisplay() {
         return LC.translate(this.label);
      }

      public long getTimeMS(String var1) {
         if (var1 != null && !var1.trim().isEmpty() && this != NEVER) {
            int var2;
            try {
               var2 = Integer.parseInt(var1);
            } catch (Exception var4) {
               return -1L;
            }

            switch (this) {
               case SECONDS:
                  return TimeUnit.SECONDS.toMillis(var2);
               case MINUTES:
                  return TimeUnit.MINUTES.toMillis(var2);
               case HOURS:
                  return TimeUnit.HOURS.toMillis(var2);
               default:
                  return -1L;
            }
         } else {
            return -1L;
         }
      }

      public String formatTime(long var1) {
         if (this != NEVER && var1 != -1L) {
            switch (this) {
               case SECONDS:
                  return String.valueOf(TimeUnit.MILLISECONDS.toSeconds(var1));
               case MINUTES:
                  return String.valueOf(TimeUnit.MILLISECONDS.toMinutes(var1));
               case HOURS:
                  return String.valueOf(TimeUnit.MILLISECONDS.toHours(var1));
               default:
                  return "";
            }
         } else {
            return "";
         }
      }
   }
}
