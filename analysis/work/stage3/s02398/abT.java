package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class abT extends Ys {
   private static final String aVm = "Game Menu (Right Click)";
   private static final Pattern aVn = Pattern.compile("-+");
   private static final Pattern aVo = Pattern.compile("[> ]*[\\[\\]+A-Z]+ \\w{1,16} (?:joined|spooked into) the lobby![< ]*");
   private static final Pattern aVp = Pattern.compile("\\[SHOUT] .*");
   private static final Pattern aVq = Pattern.compile("(?:✫ [A-Za-z ]+)?(?:\\[?[A-Za-z0-9✫-]+]? )?(?:✬ )?(?:[\\[\\]+A-Z]* )?\\w{1,16}: .*");
   private static final Pattern aVr = Pattern.compile("(?:\\[?[A-Za-z0-9✫]+]? )?\\[TEAM] .*");
   private static final Pattern aVs = Pattern.compile("(?:From|To) [\\[\\]+A-Z]* ?\\w{1,16}:.*");
   private static final Pattern aVt = Pattern.compile("Friend > \\w{1,16} (?:joined|left).");
   private static final Pattern aVu = Pattern.compile(
      "(?:Friend request from [\\[\\]+A-Z]* ?\\w{1,16})|(?:\\[ACCEPT] - \\[DENY] - \\[IGNORE])|(?:The friend request from Biscuut has expired\\.)"
   );
   private static final Pattern aVv = Pattern.compile("Party > [\\[\\]+A-Z]* ?\\w{1,16}:.*");
   private static final Pattern aVw = Pattern.compile(
      "(?:[\\[\\]+A-Z]* ?\\w{1,16} has invited you to join their party!)|(?:You have 60 seconds to accept. Click here to join!)|(?:The party invite from [\\[\\]+A-Z]* ?\\w{1,16} has expired\\.)"
   );
   private static final Pattern aVx = Pattern.compile("Guild > \\w{1,16} (?:joined|left).");
   private static final Pattern aVy = Pattern.compile("Guild > [\\[\\]+A-Z]* ?\\w{1,16}.*: .*");
   private static final Pattern aVz = Pattern.compile("(\\u00a7\\w\\[)(V)IP((\\u00a7\\w\\+?\\u00a7\\w)?] )");
   private static final Pattern aVA = Pattern.compile("(\\u00a7\\w\\[)(V)IP((\\u00a7\\w\\u00a7\\w\\+?\\u00a7\\w\\u00a7\\w)?] )");
   private static final Pattern aVB = Pattern.compile("(\\u00a7\\w\\[)(M)VP((\\u00a7\\w\\+{0,2}\\u00a7\\w)?] )");
   private static final Pattern aVC = Pattern.compile("(\\u00a7\\w\\[)(M)VP((\\u00a7\\w\\u00a7\\w\\+{0,2}\\u00a7\\w\\u00a7\\w)?] )");
   private static final Pattern aVD = Pattern.compile("(\\u00a7\\w\\[)(A)DMIN(\\u00a7\\w] )");
   private static final Pattern aVE = Pattern.compile("(\\u00a7\\w\\[)(\\u00a7\\wY)OU(T)UBE(\\u00a7\\w] )");
   private static final Pattern aVF = Pattern.compile("(P)arty (\\u00a7[A-Fa-f0-9K-Ok-orR])> |(G)uild > |(O)fficer > |(F)riend > ");
   @aBP
   private MutableBoolean hideLineSeparators = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideFriendJoinLeaveMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideGuildJoinLeaveMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideLobbyJoinMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideDirectMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideGuildMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hidePartyMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideShoutMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hidePartyInvites = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideFriendRequests = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideLobbyMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hidePreGameMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideInGameTeamMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideInGameOtherMessages = new MutableBoolean(false);
   @aBP
   private MutableBoolean hideGuildMOTD = new MutableBoolean(false);
   @aBP
   private MutableBoolean abbrivateChatChannels = new MutableBoolean(false);
   @aBP
   private MutableBoolean abbrivateRanks = new MutableBoolean(false);
   private transient boolean aVG;
   private transient boolean aVH;
   private transient int axv = 0;
   private transient abT.a aVI;

   public abT() {
      super(LC.cW("ToggleChat"), LC.cW("Toggle specific Hypixel chat messages"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(92, 82);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public void reset() {
      this.hideLineSeparators.setValue(false);
      this.hideFriendJoinLeaveMessages.setValue(false);
      this.hideGuildJoinLeaveMessages.setValue(false);
      this.hideLobbyJoinMessages.setValue(false);
      this.hideDirectMessages.setValue(false);
      this.hideGuildMessages.setValue(false);
      this.hidePartyMessages.setValue(false);
      this.hideShoutMessages.setValue(false);
      this.hidePartyInvites.setValue(false);
      this.hideFriendRequests.setValue(false);
      this.hideLobbyMessages.setValue(false);
      this.hidePreGameMessages.setValue(false);
      this.hideInGameTeamMessages.setValue(false);
      this.hideInGameOtherMessages.setValue(false);
      this.hideGuildMOTD.setValue(false);
      this.abbrivateChatChannels.setValue(false);
      this.abbrivateRanks.setValue(false);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Abbreviate Chat Channels"), this.abbrivateChatChannels),
            new Zh(LC.b("Abbreviate Ranks"), this.abbrivateRanks),
            new Zh(LC.b("Hide Direct Messages"), this.hideDirectMessages),
            new Zh(LC.b("Hide Shout Messages"), this.hideShoutMessages),
            new Zh(LC.b("Hide In-Game Team Messages"), this.hideInGameTeamMessages),
            new Zh(LC.b("Hide In-Game Messages (Excludes Team Chat)"), this.hideInGameOtherMessages),
            new Zh(LC.b("Hide Line Separators"), this.hideLineSeparators)
         );
      var3.fg(LC.b("Friends"))
         .a(new Zh(LC.b("Hide Friend Join/Leave Messages"), this.hideFriendJoinLeaveMessages), new Zh(LC.b("Hide Friend Requests"), this.hideFriendRequests));
      var3.fg(LC.b("Guild"))
         .a(
            new Zh(LC.b("Hide Guild Messages"), this.hideGuildMessages),
            new Zh(LC.b("Hide Guild MOTD"), this.hideGuildMOTD),
            new Zh(LC.b("Hide Guild Join/Leave Messages"), this.hideGuildJoinLeaveMessages)
         );
      var3.fg(LC.b("Party")).a(new Zh(LC.b("Hide Party Messages"), this.hidePartyMessages), new Zh(LC.b("Hide Party Invites"), this.hidePartyInvites));
      var3.fg(LC.b("Lobby"))
         .a(
            new Zh(LC.b("Hide Pre-Game Messages"), this.hidePreGameMessages),
            new Zh(LC.b("Hide Lobby Join Messages"), this.hideLobbyJoinMessages),
            new Zh(LC.b("Hide Lobby Messages"), this.hideLobbyMessages)
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fi) {
            this.aVH = true;
         }

         if (var1 instanceof fT && this.aVH) {
            this.axv++;
            if (this.axv > 60) {
               this.aVH = false;
               this.axv = 0;
            }
         }

         if (db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            if (var1 instanceof fq) {
               this.asj();
            }

            if (var1 instanceof eO) {
               this.a((eO)var1);
            }
         }
      }
   }

   public void asj() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var1 != null && var2 != null) {
         abT.a var3 = abT.a.IN_GAME;
         if (var1.YF() != null) {
            Vg var4 = var1.YF().cJ(0);
            if (!var4.isEmpty() && var4.aaG() && WY.getTextWithoutFormattingCodes(var4.getDisplayName()).equals("Game Menu (Right Click)")) {
               var3 = abT.a.LOBBY;
            }
         }

         if (var3 != abT.a.LOBBY) {
            Wy var11 = var1.YV();
            Wx var5 = var11.dr(1);
            if (var5 != null) {
               for (Ww var8 : var11.a(var5)) {
                  Wz var9 = var11.eq(var8.getPlayerName());
                  if (var9 != null) {
                     String var10 = var9.bd(var8.agh()).replaceAll("[^\\w ]", "");
                     if (var10.startsWith("Starting in")) {
                        var3 = abT.a.PRE_GAME;
                        break;
                     }
                  }
               }
            }
         }

         this.aVI = var3;
      }
   }

   public void a(eO var1) {
      List var2 = this.w(var1.kE());
      boolean var3 = false;
      Iterator var4 = var2.iterator();
      if (this.hideGuildMOTD.booleanValue()) {
         this.b(var1);
      }

      while (var4.hasNext()) {
         Xl var5 = (Xl)var4.next();
         if (var5 == null) {
            var3 = true;
            var4.remove();
         } else {
            String var6 = WY.getTextWithoutFormattingCodes(var5.ajo());
            if (this.hideLineSeparators.isTrue() && aVn.matcher(var6).matches()) {
               var3 = true;
               var4.remove();
            } else if (this.hideFriendJoinLeaveMessages.isTrue() && aVt.matcher(var6).matches()) {
               var3 = true;
               var4.remove();
            } else if (this.hideGuildJoinLeaveMessages.isTrue() && aVx.matcher(var6).matches()) {
               var3 = true;
               var4.remove();
            } else if (this.hideLobbyJoinMessages.isTrue() && aVo.matcher(var6).matches()) {
               var3 = true;
               var4.remove();
            } else {
               if (this.hidePartyInvites.isTrue() && aVw.matcher(var6).matches()) {
                  var1.setCancelled(true);
                  return;
               }

               if (this.hideFriendRequests.isTrue() && aVu.matcher(var6).matches()) {
                  var1.setCancelled(true);
                  return;
               }

               if (aVs.matcher(var6).matches()) {
                  if (this.hideDirectMessages.isTrue()) {
                     var3 = true;
                     var4.remove();
                  }
               } else if (aVy.matcher(var6).matches()) {
                  if (this.hideGuildMessages.isTrue()) {
                     var3 = true;
                     var4.remove();
                  }
               } else if (aVv.matcher(var6).matches()) {
                  if (this.hidePartyMessages.isTrue()) {
                     var3 = true;
                     var4.remove();
                  }
               } else if (aVp.matcher(var6).matches()) {
                  if (this.hideShoutMessages.isTrue()) {
                     var3 = true;
                     var4.remove();
                  }
               } else if (this.aVI == abT.a.LOBBY && this.hideLobbyMessages.isTrue() && aVq.matcher(var6).matches()) {
                  var3 = true;
                  var4.remove();
               } else if (this.aVI == abT.a.PRE_GAME && this.hidePreGameMessages.isTrue() && aVq.matcher(var6).matches()) {
                  var3 = true;
                  var4.remove();
               } else if (this.aVI == abT.a.IN_GAME && (this.hideInGameTeamMessages.isTrue() || this.hideInGameOtherMessages.isTrue())) {
                  if (aVr.matcher(var6).matches()) {
                     if (this.hideInGameTeamMessages.isTrue()) {
                        var3 = true;
                        var4.remove();
                     }
                  } else if (aVq.matcher(var6).matches() && this.hideInGameOtherMessages.isTrue()) {
                     var3 = true;
                     var4.remove();
                  }
               }
            }
         }
      }

      if (this.abbrivateChatChannels.booleanValue() || this.abbrivateRanks.booleanValue()) {
         Xl var7 = var1.kE();
         String var9 = var7.ajq();
         if (this.abbrivateChatChannels.booleanValue() && aVF.matcher(var9).find()) {
            var7 = var7.r(aVF.pattern(), "$1$2$3$4$5 > ");
         }

         if (this.abbrivateRanks.booleanValue()) {
            if (aVB.matcher(var9).find()) {
               var7 = var7.r(aVB.pattern(), "$1$2$3");
            }

            if (aVC.matcher(var9).find()) {
               var7 = var7.r("(\\[M)VP", "$1");
            }

            if (aVA.matcher(var9).find()) {
               var7 = var7.r("(\\[V)IP", "$1");
            }

            if (aVz.matcher(var9).find()) {
               var7 = var7.r(aVz.pattern(), "$1$2$3");
            }

            if (aVE.matcher(var9).find()) {
               var7 = var7.r(aVE.pattern(), "$1$2$3$4");
            }

            if (aVD.matcher(var9).find()) {
               var7 = var7.r(aVD.pattern(), "$1$2$3");
            }
         }

         var1.b(var7);
      }

      if (var3) {
         if (var2.size() == 0) {
            var1.setCancelled(true);
         } else {
            Xl var8 = (Xl)var2.get(0);

            for (int var10 = 1; var10 < var2.size(); var10++) {
               var8.eG("\n");
               var8.s((Xl)var2.get(var10));
            }

            var1.b(var8);
         }
      }
   }

   private void b(eO var1) {
      if (this.aVH) {
         if (var1.kE().ajq().startsWith("§b------------")) {
            this.aVG = !this.aVG;
            var1.setCancelled(true);
         } else if (this.aVG) {
            var1.setCancelled(true);
         }
      }
   }

   public List<Xl> w(Xl var1) {
      if (!var1.ajo().contains("\n")) {
         ArrayList var16 = new ArrayList();
         var16.add(var1);
         return var16;
      } else {
         ArrayList var2 = new ArrayList();
         Xl var3 = var1.aju();
         var3.ajs();

         for (Xl var6 : var1.ajr()) {
            if (var6.ajo().equals("\n")) {
               var2.add(var3);
               var3 = null;
            } else if (!var6.ajo().contains("\n")) {
               if (var3 == null) {
                  var3 = var6.aju();
               } else {
                  var3.s(var6);
               }
            } else {
               String var7 = var6.ajo();
               String[] var8 = var7.split("\n");

               for (String var12 : var8) {
                  Xl var13 = net.badlion.clientcommon.util.ab.mp(var12);
                  var13.c(var6.ajw().ajK());
                  var13.setDate(var6.getDate());

                  for (Xl var15 : var6.ajr()) {
                     var13.s(var15.aju());
                  }

                  if (var3 != null) {
                     var3.s(var13);
                     var2.add(var3);
                     var3 = null;
                  } else {
                     var2.add(var13);
                  }
               }

               if (var6.ajo().endsWith("\n")) {
                  var3 = null;
               } else {
                  var3 = (Xl)var2.remove(var2.size() - 1);
               }
            }
         }

         if (var3 != null) {
            var2.add(var3);
         }

         return var2;
      }
   }

   public static enum a {
      LOBBY,
      PRE_GAME,
      IN_GAME;
   }
}
