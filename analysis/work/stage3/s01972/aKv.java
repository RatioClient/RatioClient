package net.badlion.a;
import mc.*;

import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.badlion.clientcommon.event.Event;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class aKv extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(aKv.class);
   private static final Map<String, aeU> cKA = new HashMap<>();
   public static final String cKB = "^(?:.*\\.)?hypixel\\.(?:net|io|net\\.cn)\\.?$";
   public static final Pattern cKC = Pattern.compile("Party Finder > ([a-zA-Z_0-9]+) joined the dungeon group! \\([a-zA-Z]+ Level [0-9]+\\)");
   private transient Pattern cKD;
   private transient volatile boolean cKE = false;
   private transient aKv.b cKF = null;
   private transient volatile boolean cKG = false;
   private transient boolean cKH = false;
   private transient boolean cKI = false;
   private transient boolean cKJ = false;
   private transient long cKK = -1L;
   private transient boolean cKL = true;
   private transient aKv.a cKM = null;
   private transient String cKN = null;
   private final transient Set<String> cKO = new HashSet<>();
   private transient UUID cKP = null;

   public aKv() {
      super("", "", true);
      this.cKD = Pattern.compile("^(?:.*\\.)?hypixel\\.(?:net|io|net\\.cn)\\.?$");
      HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket.class);
      HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket.class, this::a);
   }

   @Override
   public void init() {
      Pattern var1;
      if (db.getInstance().fu().customHypixelIpRegex != null) {
         try {
            var1 = Pattern.compile(db.getInstance().fu().customHypixelIpRegex);
         } catch (PatternSyntaxException var3) {
            var3.printStackTrace();
            System.err.println("Replacing custom Hypixel IP regex with default, since custom regex was invalid.");
            var1 = Pattern.compile("^(?:.*\\.)?hypixel\\.(?:net|io|net\\.cn)\\.?$");
         }
      } else {
         var1 = Pattern.compile("^(?:.*\\.)?hypixel\\.(?:net|io|net\\.cn)\\.?$");
      }

      this.cKD = var1;
      this.setShowInModslist(false);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
      this.registerEvent(net.badlion.clientcommon.event.a.TITLE_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.CHUNK_LOAD);
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
      String var2 = db.minecraft.Vy();
      if (var2 != null) {
         this.mM(var2);
      }

      bEh();
   }

   private void a(ClientboundLocationPacket var1) {
      aKv.b var2 = aKv.b.b(var1);
      db.jp.m(() -> {
         if (!Objects.equals(var2, this.cKF)) {
            this.cKF = var2;
            fj var2x = new fj(this.cKF);
            db.getInstance().getWrapper().getActiveModProfile().passEvent(var2x);
            this.b(var2x);
            OD var3 = db.getInstance().fl().Rx();
            if (this.cKE) {
               var3.dm(this.a(this.cKF));
            } else {
               var3.Rk();
            }
         }
      });
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fJ) {
         this.mM(((fJ)var1).getServerName());
      } else if (var1 instanceof fI || var1 instanceof fL || var1 instanceof fM) {
         this.mM(null);
      } else if (var1 instanceof fo) {
         if (((fo)var1).lb()) {
            this.cKP = null;
            if (this.atA()) {
               this.cKG = true;
            }
         }
      } else if (var1 instanceof eQ) {
         if (this.cKG) {
            this.cKG = false;
            if (this.cKJ) {
               this.cKJ = false;
               this.bDZ();
            }
         }
      } else if (var1 instanceof eO) {
         Xl var2 = ((eO)var1).kE();
         if (var2 == null) {
            return;
         }

         this.I(var2);
      } else if (var1 instanceof eP) {
         this.mL(((eP)var1).kH());
      } else if (var1 instanceof fU) {
         Xl var6 = ((fU)var1).kE();
         if (var6 == null) {
            return;
         }

         this.I(var6);
      } else if (var1 instanceof fj) {
         fj var7 = (fj)var1;
         aKv.b var3 = var7.kQ();
         if (var3 == null || var3.gametype == null) {
            return;
         }

         Nr var4 = new Nr(var3.gametype);
         JsonObject var5 = db.iR.toJsonTree(var4).getAsJsonObject();
         db.getInstance().fn().a(No.HYPIXEL_SESSION, var5);
      }

      super.onEvent(var1);
   }

   private void a(aeU var1) {
      if (db.getInstance().fl().Ru() != null) {
         db.jp.b(new aKw(this, var1), 1500L);
      }
   }

   private void I(Xl var1) {
      if (var1 != null && var1.ajx()) {
         this.J(var1);
         this.K(var1);
         String var2 = this.cKF == null ? null : this.cKF.bEk();
         if (var2 != null) {
            if (var2.equals("PROTOTYPE")) {
               var2 = this.cKF.getMode();
               if (var2 == null) {
                  return;
               }
            }

            if ((var1.ajo().contains("New combatants") || var1.ajo().contains("You have been put back into your old team")) && var2.equals("MCGO")) {
               this.cKH = true;
            }

            if (this.cKH) {
               String var4 = var1.ajq();
               boolean var3;
               switch (var2) {
                  case "WOOL_WARS":
                     var3 = var4.contains(WY.YELLOW.toString()) && var4.contains(WY.BOLD.toString());
                     break;
                  case "BEDWARS":
                     String var7 = WY.getTextWithoutFormattingCodes(var4).trim();
                     var3 = var7.equals("Bed Wars");
                     break;
                  case "MCGO":
                     var3 = var1.ajo().contains("You have been put back into your old team")
                        || var1.ajo().contains("▬")
                        || var1.ajo().contains("New combatants");
                     break;
                  default:
                     var3 = var4.contains("▬");
               }

               if (var3) {
                  this.cKH = false;
                  fh var5 = new fh(var2);
                  db.getInstance().getWrapper().getActiveModProfile().passEvent(var5);
                  aeU var8 = cKA.get(var2);
                  if (var8 != null) {
                     this.a(var8);
                     db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers().aws();
                  }
               }
            }
         }
      }
   }

   private void J(Xl var1) {
      if (this.atA()) {
         String var2 = var1.ajq().trim();
         String var3 = var1.ajp();
         if (var2.startsWith("§cYou are not currently in a party")) {
            this.cKN = null;
            this.cKO.clear();
         } else {
            if (var3.startsWith("Party Leader: ")) {
               String[] var4 = var3.replace("Party Leader: ", "").split(" ");
               String var5 = null;

               for (String var9 : var4) {
                  if (!var9.equals("●") && !var9.startsWith("[")) {
                     var5 = var9;
                  }
               }

               if (var5 != null) {
                  this.cKO.add(var5);
                  this.cKN = var5;
               }
            }

            if (var3.startsWith("Party Leader: ") || var3.startsWith("Party Members: ") || var3.startsWith("Party Moderators: ")) {
               String[] var10 = var3.replace("Party Leader: ", "").replace("Party Members: ", "").replace("Party Moderators: ", "").split(" ");

               for (String var30 : var10) {
                  if (!var30.equals("●") && !var30.startsWith("[")) {
                     this.cKO.add(var30);
                  }
               }
            }
         }

         if (var3.startsWith("The party was transferred to ")) {
            String[] var11 = var3.replace("The party was transferred to ", "").split(" by ");
            String[] var17 = var11[0].split(" ");
            this.cKN = var17[var17.length - 1];
         }

         if (var2.startsWith("§eYou have joined") && var2.endsWith("'s §r§eparty!§r")) {
            String[] var15 = var2.split(" ");
            String var20 = WY.stripColorCodesIncludingInvalid(var15[var15.length - 2].replace("'s", ""));
            this.cKN = var20;
            this.cKO.clear();
            this.cKO.add(db.minecraft.UP().getName());
            this.cKO.add(var20);
         } else if (!var2.startsWith("§eYou'll be partying with:")) {
            if (!var2.startsWith("§eYou left the party.")
               && !var2.startsWith("§You have been kicked from the party")
               && !var2.startsWith("§cThe party was disbanded")
               && !var3.equals("The party was disbanded because all invites expired and the party was empty")
               && !var2.endsWith("§r§ehas disbanded the party!§r")) {
               String var13 = null;
               boolean var19 = false;
               if (var2.endsWith(" §r§ejoined the party.§r")) {
                  String[] var23 = var2.split(" §r§ejoined the party.§r");
                  var13 = WY.stripColorCodesIncludingInvalid(var23[0]);
                  var19 = true;
               }

               if (var2.endsWith(" §r§ehas left the party.§r")) {
                  String[] var24 = var2.split(" §r§ehas left the party.§r");
                  var13 = WY.stripColorCodesIncludingInvalid(var24[0]);
                  this.cKO.remove(var13);
                  var19 = false;
               }

               if (var2.endsWith(" §r§ehas been removed from the party.§r")) {
                  String[] var25 = var2.split(" §r§ehas been removed from the party.§r");
                  var13 = WY.stripColorCodesIncludingInvalid(var25[0]);
                  this.cKO.remove(var13);
                  var19 = false;
               }

               if (var2.endsWith(" §r§ewas removed from your party because they disconnected§r")) {
                  String[] var26 = var2.split(" §r§ewas removed from your party because they disconnected§r");
                  var13 = WY.stripColorCodesIncludingInvalid(var26[0]);
                  this.cKO.remove(var13);
                  var19 = false;
               }

               if (var13 == null) {
                  Matcher var27 = cKC.matcher(var1.ajo());
                  if (var27.matches()) {
                     var13 = var27.group(1);
                     var19 = true;
                     if (var13.equalsIgnoreCase(db.minecraft.UP().getName())) {
                        this.bDZ();
                        return;
                     }
                  }
               }

               if (var13 != null) {
                  var13 = var13.trim();
                  if (var13.contains("] ")) {
                     var13 = var13.split(" ")[1];
                  }

                  if (this.cKN == null) {
                     if (!var19) {
                        return;
                     }

                     this.cKN = db.minecraft.UP().getName();
                     this.cKO.clear();
                     this.cKO.add(db.minecraft.UP().getName());
                  }

                  if (var19) {
                     this.cKO.add(var13);
                  } else {
                     this.cKO.remove(var13);
                  }
               }
            } else {
               this.cKN = null;
               this.cKO.clear();
            }
         } else {
            String[] var12 = var3.replace("You'll be partying with: ", "").split(",");

            for (String var31 : var12) {
               this.cKO.add(var31.split(" ")[0]);
            }
         }
      }
   }

   private void mL(String var1) {
      if (var1 != null && this.atA()) {
         var1 = var1.toLowerCase(Locale.ROOT);
         if (var1.startsWith("/g") && var1.contains(" ")) {
            String[] var2 = var1.split(" ");
            String var3 = var2[0];
            if (var3.equals("/g") || var3.equals("/guild")) {
               String var4 = var2[1];
               HashSet var5 = Sets.newHashSet(new String[]{"accept", "disband", "kick", "confirm", "join"});
               HashSet var6 = Sets.newHashSet(new String[]{"accept", "kick", "join"});
               HashSet var7 = Sets.newHashSet(new String[]{"disband", "kick", "confirm"});
               if (var5.contains(var4)) {
                  if (var6.contains(var4) && var2.length <= 2) {
                     return;
                  }

                  if (var7.contains(var4) && this.cKM == null) {
                     return;
                  }

                  db.getInstance().fH().LT().biu();
               }
            }
         }
      }
   }

   private void K(Xl var1) {
      String var2 = var1.ajp();
      if (var2.startsWith("SMP ID: ")) {
         String var3 = var2.substring("SMP ID: ".length());

         try {
            this.cKP = UUID.fromString(var3);
         } catch (Exception var5) {
            this.cKP = null;
            LOGGER.throwing(var5);
         }
      }
   }

   private void bDZ() {
      db.jp.b(() -> {
         this.cKO.clear();
         this.cKO.add(db.minecraft.UP().getName());
         db.minecraft.UP().dP("/party list");
      }, 1000L);
   }

   public String a(aKv.b var1) {
      return var1 != null ? "HP|" + this.cKF.server : "HP|UNKNOWN";
   }

   private void b(fj var1) {
      String var2 = var1.kQ().bEk();
      if (var2 != null) {
         if (var2.equals("PROTOTYPE")) {
            var2 = var1.kQ().getMode();
         }

         if (cKA.containsKey(var2)) {
            this.cKH = true;
         }
      }
   }

   public boolean atA() {
      return this.cKE;
   }

   public boolean bEa() {
      return this.cKG;
   }

   public aKv.b bEb() {
      return !this.atA() ? null : this.cKF;
   }

   private void mM(String var1) {
      boolean var2 = this.atA();
      if (var1 == null) {
         this.cKE = false;
         this.cKF = null;
         if (var2) {
            this.bEc();
         }
      } else {
         this.cKE = this.cKD.matcher(var1.toLowerCase(Locale.ROOT)).matches();
         if (this.atA()) {
            if (this.cKL) {
               this.cKL = false;
               this.cKJ = true;
            }

            db.getInstance().getWrapper().getActiveModProfile().passEvent(new fi());
         } else if (var2) {
            this.bEc();
         }

         if (!var2 && this.atA()) {
            db.getInstance().fH().LT().biu();
            if (this.cKK != -1L) {
               long var3 = System.currentTimeMillis() - this.cKK;
               if (var3 > TimeUnit.MINUTES.toMillis(5L)) {
                  this.cKI = false;
               }

               this.cKK = -1L;
            }

            if (this.cKI) {
               this.cKI = false;
               this.cKJ = true;
            }
         }
      }
   }

   private void bEc() {
      db.getInstance().getWrapper().getActiveModProfile().passEvent(new fj(null));
      this.cKK = System.currentTimeMillis();
      this.cKI = !this.cKO.isEmpty();
      this.cKO.clear();
   }

   public aKv.a bEd() {
      return this.cKM;
   }

   public void a(aKv.a var1) {
      this.cKM = var1;
   }

   public String bEe() {
      return this.cKN;
   }

   public Set<String> bEf() {
      return this.cKO;
   }

   @Nullable
   public UUID bEg() {
      if (this.cKP == null) {
         return null;
      } else {
         aKv.b var1 = this.bEb();
         return var1 != null && "SMP".equals(var1.getServer()) ? this.cKP : null;
      }
   }

   public static void bEh() {
      cKA.put("BEDWARS", new aeS());
      cKA.put("SKYWARS", new aeT());
      cKA.put("SURVIVAL_GAMES", new aeV());
      cKA.put("WOOL_WARS", new aeS());
      cKA.put("MCGO", new aeS());
      cKA.put("SPEED_UHC", new aeT());
      cKA.put("DUELS", new aeV());
   }

   public Pattern bEi() {
      return this.cKD;
   }

   public static class a {
      public final List<aKv.a.aR> cKS = new ArrayList<>();

      public static class aR {
         public final UUID bXH;
         private String username;

         public aR(UUID var1) {
            this.bXH = var1;
         }

         public String getUsername() {
            return this.username;
         }

         public void setUsername(String var1) {
            this.username = var1;
         }
      }
   }

   @aBN
   public static class b {
      String server;
      String gametype;
      String lobbyname;
      String mode;
      String map;

      public static aKv.b b(ClientboundLocationPacket var0) {
         aKv.b var1 = new aKv.b();
         var1.server = var0.getServerName();
         var0.getServerType().ifPresent(var1x -> var1.gametype = var1x.name());
         var1.lobbyname = var0.getLobbyName().orElse(null);
         var1.mode = var0.getMode().orElse(null);
         var1.map = var0.getMap().orElse(null);
         return var1;
      }

      public String getServer() {
         return this.server;
      }

      public String bEk() {
         return this.gametype;
      }

      public String bEl() {
         return this.lobbyname;
      }

      public String getMode() {
         return this.mode;
      }

      public String beL() {
         return this.map;
      }

      @Override
      public int hashCode() {
         int var1 = this.server == null ? 0 : this.server.hashCode();
         int var2 = this.gametype == null ? 0 : this.gametype.hashCode();
         int var3 = this.lobbyname == null ? 0 : this.lobbyname.hashCode();
         int var4 = this.mode == null ? 0 : this.mode.hashCode();
         int var5 = this.map == null ? 0 : this.map.hashCode();
         return var1 ^ var2 ^ var3 ^ var4 ^ var5;
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof aKv.b)) {
            return false;
         } else {
            aKv.b var2 = (aKv.b)var1;
            return Objects.equals(this.server, var2.server)
               && Objects.equals(this.gametype, var2.gametype)
               && Objects.equals(this.lobbyname, var2.lobbyname)
               && Objects.equals(this.mode, var2.mode)
               && Objects.equals(this.map, var2.map);
         }
      }

      @Override
      public String toString() {
         return "LocationData{server="
            + this.server
            + ", gametype="
            + this.gametype
            + ", lobbyname="
            + this.lobbyname
            + ", mode="
            + this.mode
            + ", map="
            + this.map
            + '}';
      }
   }
}
