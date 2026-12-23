package net.badlion.a;
import mc.*;

import java.util.Locale;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OA {
   private static final Logger LOGGER = LogManager.getLogger(OA.class);
   private final OG kq;
   private boolean aDw = false;

   public OA(OG var1) {
      this.kq = var1;
   }

   public void a(aIp var1) {
      if (!var1.isSuccess()) {
         String var3 = var1.getErrorMessage();
         String var2;
         switch (var3) {
            case "UNKNOWN_ERROR":
               var2 = LC.b("An unknown party error occurred.");
               break;
            case "USER_NOT_FOUND":
               var2 = LC.b("Given username does not exist!");
               break;
            case "SAME_USER":
               var2 = LC.b("You can't invite yourself to a party!");
               break;
            case "DISABLED_REQUESTS":
               var2 = LC.b("This user has disabled party requests!");
               break;
            case "NOT_FRIENDS":
               var2 = LC.b("This user only accepts party invites from friends!");
               break;
            case "NOT_ONLINE":
               var2 = LC.b("The player you tried to invite is not online.");
               break;
            case "NOT_LEADER":
               var2 = LC.b("You are not the party leader!");
               break;
            case "ALREADY_IN_PARTY":
               var2 = LC.b("The player you tried to invite is already in your party!");
               break;
            case "ALREADY_INVITE_PENDING":
               var2 = LC.b("You already have a pending invite for this player!");
               break;
            case "PARTY_FULL":
               var2 = LC.b("Your party is currently full.");
               break;
            default:
               var2 = LC.b("Couldn't invite player {0}: {1}", var1.bzg(), var1.getErrorMessage());
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
      } else {
         this.kq.Rt().add(new aHU(var1.bzl(), null, null, var1.bzu(), var1.bzg()));
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("Parties")).lN(LC.b("Sent a party invite to {0}, they have 30 seconds to accept.", var1.bzg())).a(aHH.a.SUCCESS).byS());
         this.kq.Rz();
      }
   }

   public void a(aIc var1) {
      db.getInstance()
         .fJ()
         .a(
            new aHI()
               .lM(LC.b("Parties"))
               .lN(LC.b("You have been invited to join {0}'s party!", var1.bze()))
               .a(aHH.a.INFO)
               .aC(25000L)
               .e(LC.b("Accept"), new OC(this, var1))
               .e(LC.b("Deny"), new OB(this, var1))
               .byS()
         );
      this.kq.Rt().add(new aHU(var1.bzl(), var1.bzm(), var1.bze(), null, null));
      this.kq.Rz();
   }

   public void a(aIb var1) {
      aHU var2 = this.kq.n(var1.bzl());
      if (var2 != null) {
         if (var2.bzd() != null) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("The party invite from {0}'s party has expired.", var2.bze())).a(aHH.a.INFO).byS());
         } else {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("The party invite to {0} has expired.", var2.bzg())).a(aHH.a.INFO).byS());
         }

         this.kq.Rt().remove(var2);
         this.kq.Rz();
      }
   }

   public void a(aIe var1) {
      aHU var2 = this.kq.n(var1.bzl());
      if (var2 != null) {
         if (!var1.bzo()) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("{0} denied your party invite.", var2.bzg())).a(aHH.a.INFO).byS());
         }

         this.kq.Rt().remove(var2);
         this.kq.Rz();
      }
   }

   public void a(aIq var1) {
      if (!var1.isSuccess()) {
         String var3 = var1.getErrorMessage();
         String var5;
         switch (var3) {
            case "INVALID_INVITE":
               var5 = LC.b("The invite is invalid or might have expired.");
               break;
            case "SENDER_NOT_LEADER":
               var5 = LC.b("The player who invited you is no longer the party leader!");
               break;
            case "PARTY_FULL":
               var5 = LC.b("The party you tried to join is currently full.");
               break;
            default:
               var5 = LC.b("An error occurred while responding to this invite!");
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var5).a(aHH.a.ERROR).byS());
      } else {
         aHU var2 = this.kq.n(var1.bzl());
         if (var2 != null) {
            this.kq.Rt().remove(var2);
            this.kq.Rz();
         }
      }
   }

   public void a(aIa var1) {
      aHW var2 = this.kq.Ru().O(var1.bzj());
      boolean var3 = var1.bzj().equals(Launch.BADLION_UUID);
      String var4 = var1.getState();
      switch (var4) {
         case "KICKED":
            if (var3) {
               db.getInstance()
                  .fJ()
                  .a(new aHI().lM(LC.b("Parties")).lN(LC.b("You have been kicked from {0}'s party!", this.kq.Ru().bza().getUsername())).a(aHH.a.INFO).byS());
            } else if (var2 != null) {
               db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("{0} has been kicked from the party.", var2.getUsername())).a(aHH.a.INFO).byS());
            }
            break;
         case "TIMEOUT":
            if (var3) {
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Parties"))
                        .lN(LC.b("You have been kicked from the party for being AFK!", this.kq.Ru().bza().getUsername()))
                        .a(aHH.a.INFO)
                        .byS()
                  );
            } else if (var2 != null && db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jw().isTrue()) {
               db.getInstance()
                  .fJ()
                  .a(new aHI().lM(LC.b("Parties")).lN(LC.b("{0} was kicked from the party for being AFK!", var2.getUsername())).a(aHH.a.INFO).byS());
            }
            break;
         default:
            if (var2 != null && db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jw().isTrue()) {
               db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("{0} left the party!", var2.getUsername())).a(aHH.a.INFO).byS());
            }
      }

      if (var3) {
         this.kq.a(null);
      } else {
         this.kq.Ru().P(var1.bzj());
         db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers().u(var1.bzj());
      }

      this.kq.Rz();
   }

   public void a(aIs var1) {
      if (!var1.isSuccess() || this.kq.Ru() == null) {
         String var2;
         if (this.kq.Ru() == null) {
            var2 = LC.b("No party has been created yet!");
         } else {
            String var3 = var1.getErrorMessage();
            switch (var3) {
               case "NOT_LEADER":
                  var2 = LC.b("You are not the party leader!");
                  break;
               case "NO_PARTY":
                  var2 = LC.b("You are not currently in a party!");
                  break;
               case "NOT_IN_PARTY":
                  var2 = LC.b("The player you tried to kick is not in your party!");
                  break;
               default:
                  var2 = LC.b("An error occurred while kicking the player!");
            }
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
      }
   }

   public void c(aBY var1) {
      if (var1.isSuccess() && this.kq.Ru() != null) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("You left the party!")).a(aHH.a.SUCCESS).byS());
         this.kq.a(null);
         this.kq.Rz();
      } else {
         String var2;
         if (this.kq.Ru() == null) {
            var2 = LC.b("No party has been created yet!");
         } else {
            String var3 = var1.getErrorMessage();
            switch (var3) {
               case "NO_PARTY":
                  var2 = LC.b("You are not currently in a party!");
                  break;
               case "NOT_IN_PARTY":
                  var2 = LC.b("The player you tried to kick is not in your party!");
                  break;
               default:
                  var2 = LC.b("An error occurred while leaving the party!");
            }
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
      }
   }

   public void d(aBY var1) {
      if (!var1.isSuccess() || this.kq.Ru() == null) {
         String var2;
         if (this.kq.Ru() == null) {
            var2 = LC.b("No party has been created yet!");
         } else {
            String var3 = var1.getErrorMessage();
            switch (var3) {
               case "NO_PARTY":
                  var2 = LC.b("You are not currently in a party!");
                  break;
               case "NOT_LEADER":
                  var2 = LC.b("You are not the party leader!");
                  break;
               default:
                  var2 = LC.b("An error occurred while disbanding the party!");
            }
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
      }
   }

   public void a(aIg var1) {
      if (var1.bzr() != null) {
         this.kq.a(var1.bzr());
         this.kq.Rz();
      }
   }

   public void a(aIf var1) {
      if (var1.bzq() != aHX.MEMBER) {
         String var2 = LC.b("{0} is now a {1}.", var1.getUsername(), var1.bzq().getName());
         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.INFO).byS());
      }

      aHT var5 = this.kq.Ru();
      if (var5 != null) {
         aHW var3 = var5.O(var1.bzn());
         if (var3 != null) {
            if (var1.bzq() == aHX.LEADER) {
               aHW var4 = var5.bza();
               if (var4 != null) {
                  var4.a(aHX.MEMBER);
               }

               var5.a(var3);
               var3.a(var1.bzq());
            } else {
               var3.a(var1.bzq());
            }

            this.kq.Rz();
         }
      }
   }

   public void a(aId var1) {
      if (!var1.bzn().equals(Launch.BADLION_UUID)) {
         if (db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jw().isTrue()) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("{0} has joined the party!", var1.getUsername())).a(aHH.a.INFO).byS());
         }
      } else {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("You joined the party!")).a(aHH.a.INFO).byS());
      }
   }

   public void a(aHZ var1) {
      String var3 = var1.getReason();
      String var2;
      switch (var3) {
         case "NO_LEADER":
            var2 = LC.b("The party has been disbanded because there's no leader available.");
            break;
         case "1_USER":
            var2 = LC.b("The party has been disbanded because you are the only user left.");
            break;
         case "MANUAL":
         default:
            var2 = LC.b("The party has been disbanded!");
      }

      db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.WARNING).byS());
      this.kq.a(null);
      this.kq.Rz();
   }

   public void b(aIs var1) {
      if (var1.isSuccess() && this.kq.Ru() != null) {
         aHW var5 = this.kq.Ru().O(var1.bzn());
         if (var5 != null) {
            String var6 = LC.b("Made the user {0} a {1}.", var5.getUsername(), var5.bzh().getName());
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var6).a(aHH.a.INFO).byS());
         }
      } else {
         String var2;
         if (this.kq.Ru() == null) {
            var2 = LC.b("No party has been created yet!");
         } else {
            String var3 = var1.getErrorMessage();
            switch (var3) {
               case "NOT_LEADER":
                  var2 = LC.b("You are not the party leader!");
                  break;
               case "NO_PARTY":
                  var2 = LC.b("You are not currently in a party!");
                  break;
               case "NOT_IN_PARTY":
                  var2 = LC.b("The player you tried to kick is not in your party!");
                  break;
               case "SAME_ROLE":
                  var2 = LC.b("The player already has this party role.");
                  break;
               default:
                  var2 = LC.b("An error occurred while changing roles for the player!");
            }
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
      }
   }

   public void e(aBY var1) {
      if (!var1.isSuccess()) {
         String var2 = LC.b("Something went wrong updating your party team state.");
         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
         LOGGER.error("Team change response failed: " + var1.getErrorMessage());
      }
   }

   public void f(aBY var1) {
      if (!var1.isSuccess()) {
         LOGGER.error("Data sync response failed: " + var1.getErrorMessage());
      }
   }

   public void a(aIh var1) {
      aHY var2 = var1.bzs();
      String var3 = var2.bzi().toLowerCase(Locale.ROOT);
      switch (var3) {
         case "dungeon-score-calculator":
            db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDi().h(var1.bzn(), var2.getData());
            break;
         case "skyblock-auto-location-share":
            ais.bhX.h(var1.bzn(), var2.getData());
            break;
         case "dungeon-secret-guide":
            db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCL().h(var1.bzn(), var2.getData());
            break;
         case "party-fights":
            this.kq.Ry().a(var1.bzn(), var2);
            break;
         case "tactical-marker":
            db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers().h(var1.bzn(), var2.getData());
            break;
         case "team-marker-position":
            aHW var5 = this.kq.Ru().O(var1.bzn());
            db.getInstance().getWrapper().getActiveModProfile().getTeamMarker().a(var1.bzn(), var2.getData(), var5);
            break;
         case "waypoints-sync":
            if (!var1.bzn().equals(db.getInstance().getWrapper().getBadlionUUID())) {
               db.getInstance().getWrapper().getActiveModProfile().getWaypoints().kZ(var2.getData());
            }
      }
   }

   public void a(aIr var1) {
      if (!var1.isSuccess()) {
         String var2;
         if ("LOAD_FAILED".equals(var1.getErrorMessage())) {
            var2 = LC.b("The party settings failed to load!");
         } else {
            var2 = LC.b("An error occurred while loading your settings!");
         }

         if (!this.aDw) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
            this.aDw = true;
         }
      } else {
         this.kq.dq(true);
         db.getInstance().getWrapper().getActiveModProfile().setRemotePartySettings(var1.bzv());
         this.kq.Rx().Rn();
      }
   }

   public void g(aBY var1) {
      if (!var1.isSuccess()) {
         String var2 = LC.b("An error occurred while updating your party settings!");
         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(var2).a(aHH.a.ERROR).byS());
         LOGGER.error("Failed to update party user settings: " + var1.getErrorMessage());
      } else {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("Your party settings were updated.")).a(aHH.a.SUCCESS).byS());
      }
   }
}
