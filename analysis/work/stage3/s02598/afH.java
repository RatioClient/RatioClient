package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afH extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(afH.class);
   private static final String bbT = "blc/quickplay/quickplay.json";
   private static final Comparator<afK> bbU = new afI();
   private transient boolean bbV;
   private transient String bbW = "";
   private transient aKv.b bbX;
   @aBP
   private Xv.a openMenuKeybind = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private gm openMenuKeybinding = new gm();
   @aBP
   private ArrayList<afK> quickPlayGames = new ArrayList<>();
   @aBP
   private final MutableBoolean lobbyCommands = new MutableBoolean(false);
   @aBP
   private final MutableDouble partyModSpinnerTime = new MutableDouble(5.0);
   @aBP
   private final afM quickPlayLobbyHud = new afM();
   @aBP
   private final MutableBoolean lobbyInstanceHud = new MutableBoolean(false);
   @aBP
   private final aCN lobbyInstanceHudTextColor = new aCN(-1);
   private transient boolean bbY;

   public afH() {
      super(LC.cW("Quickplay"), LC.cW("Join Hypixel Minigames Quickly"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(886, 886);
      this.addModCredits(new Yu(LC.cW("Created by bugfroggy")).a(Yu.a.TWITTER, "https://twitter.com/bugfroggy"));
      this.names.addAll(Arrays.asList("Minigames", "Hypixel"));
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.openMenuKeybinding.b(this.openMenuKeybind);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Quickplay"), LC.b("Open Menu"), this.openMenuKeybinding, new afJ(this)));
      if (this.quickPlayGames.isEmpty()) {
         this.bbY = true;
      }

      var1.anA();
      db.jp.l(() -> {
         this.axP();

         try {
            this.a(var1);
         } finally {
            var1.anB();
         }
      });
   }

   public void a(Yr var1) {
      if (this.bbY) {
         Collections.sort(this.quickPlayGames, bbU);
      }

      for (afK var3 : this.quickPlayGames) {
         for (afL var5 : var3.axY().values()) {
            var1.a(
               new gn(
                  LC.b("Quickplay"),
                  var5.ayd() + " - " + var5.getName(),
                  var5.aye(),
                  var2 -> {
                     if (var2
                        && this.isEnabled()
                        && db.minecraft.UP() != null
                        && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
                        String var3x = var5.ayc();
                        if (var3x == null) {
                           return false;
                        } else {
                           for (net.badlion.clientcommon.util.X.a var5x : db.getInstance().fs().getAll()) {
                              if (var5x != null
                                 && var5x.getCommand() != null
                                 && (var5x.getCommand().equals(var3x) || var3x.contains("quickplaylobby") && var5x.getCommand().contains("swaplobby"))) {
                                 return true;
                              }
                           }

                           this.bbV = true;
                           db.getInstance().fs().push(var3x);
                           return true;
                        }
                     } else {
                        return false;
                     }
                  },
                  false
               )
            );
         }
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      var4.a(
         new Zp(LC.b("Open Menu"), this.openMenuKeybinding),
         new Zh(LC.b("Lobby Name HUD"), this.lobbyCommands),
         new Zh(LC.b("Badlion Font"), this.quickPlayLobbyHud.getGraphicModeSettings().jm()),
         new Zh(LC.b("Improved Lobby Commands"), this.lobbyCommands),
         new Zl(LC.b("Party Mode Spinner Duration"), this.partyModSpinnerTime, 0.0F, 10.0F, 0.1F)
      );
      var5.a(
         new Zj(LC.b("Lobby HUD Text"), this.lobbyInstanceHudTextColor),
         new Zj(LC.b("Lobby HUD Background"), this.quickPlayLobbyHud.getGraphicModeSettings().jg()),
         new Zs(LC.b("Lobby HUD Border"), this.quickPlayLobbyHud.getGraphicModeSettings().jh())
      );
      return var3.r(this);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.axS();
   }

   @Override
   public void reset() {
      this.openMenuKeybinding.reset();
      this.partyModSpinnerTime.setValue(5.0);
      this.lobbyCommands.setValue(false);
      this.lobbyInstanceHud.setValue(false);
      this.lobbyInstanceHudTextColor.setColor(-1);
      this.quickPlayLobbyHud.reset();

      for (afK var2 : this.quickPlayGames) {
         for (afL var4 : var2.axY().values()) {
            var4.aye().reset();
         }
      }

      Collections.sort(this.quickPlayGames, bbU);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      aKv var2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      if (this.isEnabled() && var1 instanceof fC && var2.atA()) {
         aKv.b var3 = var2.bEb();
         if (!Objects.equals(this.bbX, var3)) {
            this.bbX = var3;
            if (!this.bbW.isEmpty()) {
               db.getInstance().fs().push(this.bbW);
               this.bbW = "";
            }
         }

         this.lobbyInstanceHudTextColor.awq();
      }

      if (var1 instanceof fI) {
         db.getInstance().fs().clear();
      }
   }

   public List<afK> axM() {
      return this.quickPlayGames;
   }

   public void a(ArrayList<afK> var1) {
      this.quickPlayGames = var1;
   }

   public boolean axN() {
      return this.bbV;
   }

   public void eQ(boolean var1) {
      this.bbV = var1;
   }

   public void fW(String var1) {
      this.bbW = var1;
   }

   public void axO() {
      ArrayList var1 = new ArrayList();

      for (afK var3 : db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().axM()) {
         if (!var3.getName().equalsIgnoreCase("Main Lobby") && !var3.getName().equalsIgnoreCase("Housing") && !var3.getName().equalsIgnoreCase("Skyblock")) {
            for (afL var5 : var3.axY().values()) {
               if (!var5.getName().toLowerCase(Locale.ROOT).contains("go to lobby") && !var5.ayb().isFalse()) {
                  var1.add(var5);
               }
            }
         }
      }

      if (!var1.isEmpty()) {
         db.getInstance().fI().zW();
         db.getInstance().fI().f(new oD(var1));
      }
   }

   private void axP() {
      JsonObject var1 = this.axT();
      if (var1 == null) {
         InputStream var2 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/quickplay/quickplay.json");
         if (var2 != null) {
            try (BufferedReader var3 = net.badlion.clientcommon.util.x.j(var2)) {
               var1 = (JsonObject)db.iR.fromJson(var3, JsonObject.class);
            } catch (Exception var23) {
               LOGGER.error("An error occured while trying to load the Quickplay games! " + var23.getMessage());
               LOGGER.catching(var23);
            }
         } else {
            LOGGER.error("Unable to load load the Quickplay games file!");
         }
      }

      this.axQ();
      if (var1 != null) {
         JsonArray var24 = var1.get("games").getAsJsonArray();

         for (int var25 = 0; var25 < var24.size(); var25++) {
            JsonObject var26 = var24.get(var25).getAsJsonObject();
            String var5 = var26.get("id").getAsString();
            String var6 = var26.has("image") ? var26.get("image").getAsString() : null;
            String var7 = var26.get("name").getAsString();
            if (!var7.toLowerCase(Locale.ROOT).contains("party mode")) {
               afK var8 = this.fX(var7);
               LinkedHashMap var9 = new LinkedHashMap();
               JsonArray var10 = var26.get("modes").getAsJsonArray();

               for (int var11 = 0; var11 < var10.size(); var11++) {
                  JsonObject var12 = var10.get(var11).getAsJsonObject();
                  String var13 = var12.get("name").getAsString();
                  String var14 = var12.get("command").getAsString();
                  if (var8 != null) {
                     if (!var8.axY().containsKey(var13)) {
                        var8.axY().put(var13, new afL(var7, var13, var14));
                     }
                  } else {
                     var9.put(var13, new afL(var7, var13, var14));
                  }
               }

               if (var8 == null) {
                  this.quickPlayGames.add(new afK(var7, var9, var5, var6));
               } else if (var6 != null && !var6.equals(var8.yQ())) {
                  var8.fY(var6);
               }
            }
         }

         this.axR();
      }
   }

   private void axQ() {
      Iterator var1 = this.axM().iterator();

      while (var1.hasNext()) {
         afK var2 = (afK)var1.next();
         if (var2 == null) {
            var1.remove();
         } else {
            for (afL var4 : var2.axY().values()) {
               if (var4.ayb() == null && var4.ayd() == null && var4.ayc() == null) {
                  this.quickPlayGames.clear();
                  return;
               }
            }
         }
      }
   }

   private void axR() {
      for (afK var2 : this.quickPlayGames) {
         Iterator var3 = var2.axY().entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            String var5 = (String)var4.getKey();
            if (var5.contains("§")) {
               var3.remove();
               LOGGER.info("Removed invalid Quickplay gamemode with name " + var5 + "!");
            }
         }
      }
   }

   private afK fX(String var1) {
      for (afK var3 : this.quickPlayGames) {
         if (var3.getName().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   private void axS() {
      db.minecraft.Vl().a(new afP("l"));
      db.minecraft.Vl().a(new afP("lobby"));
      db.minecraft.Vl().a(new afP("spawn"));
      db.minecraft.Vl().a(new afP("main"));
      db.minecraft.Vl().a(new afP("quickplaylobby", "leave"));
      db.minecraft.Vl().a(new afO());
   }

   private JsonObject axT() {
      HttpGet var1 = new HttpGet("https://assets.badlion.net/mods/quickplay.json");

      try {
         CloseableHttpResponse var2 = net.badlion.clientcommon.util.x.bAs().execute(var1);
         Throwable var3 = null;

         JsonObject var8;
         try {
            HttpEntity var4 = var2.getEntity();
            Header var5 = var4.getContentType();
            if (var5 == null) {
               return null;
            }

            try (BufferedReader var6 = net.badlion.clientcommon.util.x.j(var4.getContent())) {
               var8 = (JsonObject)db.iR.fromJson(var6, JsonObject.class);
            }
         } catch (Throwable var36) {
            var3 = var36;
            throw var36;
         } finally {
            if (var2 != null) {
               if (var3 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var32) {
                     var3.addSuppressed(var32);
                  }
               } else {
                  var2.close();
               }
            }
         }

         return var8;
      } catch (Exception var38) {
         return null;
      }
   }

   public void M(List<Yq> var1) {
      var1.add(this.quickPlayLobbyHud);
   }

   public MutableBoolean axU() {
      return this.lobbyCommands;
   }

   public MutableDouble axV() {
      return this.partyModSpinnerTime;
   }

   public MutableBoolean axW() {
      return this.lobbyInstanceHud;
   }

   public aCN axX() {
      return this.lobbyInstanceHudTextColor;
   }
}
