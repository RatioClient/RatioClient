package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class KV {
   private static final Logger LOGGER = LogManager.getLogger(KV.class);
   public static final int aqH = 1000;
   public static final aGe[] aqI = new aGe[]{aGe.ONLINE, aGe.IDLE, aGe.DO_NOT_DISTURB, aGe.INVISIBLE};
   private static final String aqJ = "FETCH_LIST";
   private static final String aqK = "CHANGE_STATE";
   private static final String aqL = "FAVORITE";
   private static final String aqM = "UPDATE_SETTINGS";
   private static final String aqN = "CHANGE_SERVER";
   private final Executor aqO = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("Friend Thread #%d").build());
   private final List<aGa> aqP = new ArrayList<>();
   private final List<aGf> aqQ = new ArrayList<>();
   private boolean initialized = false;
   private aGa aqR;
   private aGd aqS = aGd.EVERYONE;

   public aGa LD() {
      return this.aqR;
   }

   public List<aGa> LE() {
      synchronized (this.aqP) {
         return new ArrayList<>(this.aqP);
      }
   }

   public List<aGf> LF() {
      synchronized (this.aqP) {
         return new ArrayList<>(this.aqQ);
      }
   }

   public aGd LG() {
      return this.aqS;
   }

   public void b(aGe var1) {
      this.aqR.c(var1);
   }

   public void a(aGd var1) {
      this.aqS = var1;
   }

   public void LH() {
      this.aqR = new aGa(Launch.BADLION_USERNAME, Launch.BADLION_UUID, false, false);
      this.aqO.execute(new KW(this));
   }

   public void cN(String var1) {
      synchronized (this.aqP) {
         if (!this.LI()) {
            this.aqO.execute(new Lc(this, var1));
         }
      }
   }

   public void c(aGf var1) {
      synchronized (this.aqP) {
         if (!this.LI()) {
            this.aqO.execute(new Ld(this, var1));
         }
      }
   }

   public void d(aGf var1) {
      this.aqO.execute(new Le(this, var1));
   }

   public void m(aGa var1) {
      this.aqO.execute(new Lf(this, var1));
   }

   public void n(aGa var1) {
      this.aqO.execute(new Lg(this, var1));
   }

   public void zc() {
      this.aqO.execute(new Lh(this));
   }

   public void cO(String var1) {
      this.aqO.execute(new Li(this, var1));
   }

   public void a(aJa var1) {
      aJd var2 = (aJd)db.iR.fromJson(var1.bqI(), aJd.class);
      String var3 = var2.getType();
      switch (var3) {
         case "FETCH_LIST_RESPONSE":
            aGz var5 = (aGz)db.iR.fromJson(var2.bqI(), aGz.class);
            this.a(var5);
            break;
         case "CHANGE_STATE_RESPONSE":
            aGA var6 = (aGA)db.iR.fromJson(var2.bqI(), aGA.class);
            this.a(var6);
            break;
         case "FAVORITE_RESPONSE":
            aGy var7 = (aGy)db.iR.fromJson(var2.bqI(), aGy.class);
            this.a(var7);
            break;
         case "UPDATE_SETTINGS_RESPONSE":
            aBY var8 = (aBY)db.iR.fromJson(var2.bqI(), aBY.class);
            this.a(var8);
            break;
         case "CHANGE_STATE_MESSAGE":
            aGj var9 = (aGj)db.iR.fromJson(var2.bqI(), aGj.class);
            this.a(var9);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(aGz var1) {
      synchronized (this.aqP) {
         this.aqP.clear();
         this.aqQ.clear();

         for (Entry var4 : var1.bxJ().entrySet()) {
            switch (((aGb)var4.getValue()).bxs()) {
               case FRIEND:
                  this.aqP.add(new aGa((UUID)var4.getKey(), (aGb)var4.getValue()));
                  this.LJ();
                  break;
               case PENDING:
                  this.aqQ.add(new aGf((UUID)var4.getKey(), (aGb)var4.getValue(), true));
                  break;
               case REQUEST:
                  this.aqQ.add(new aGf((UUID)var4.getKey(), (aGb)var4.getValue(), false));
            }
         }

         Launch.BADLION_USERNAME = var1.bxI().getUsername();
         this.aqR = new aGa(Launch.BADLION_USERNAME, Launch.BADLION_UUID, false, false);
         this.aqR.c(var1.bxI().bxt());
         this.aqS = var1.bxI().bxw();
         dM var11 = db.getInstance().getWrapper().getActiveModProfile().getFriendSettings();
         var11.jc().setValue(var1.bxI().bxx());
         var11.jf().setValue(var1.bxI().bxy());
         dE var12 = db.getInstance().fu();
         int var5 = 0;
         Set var6 = var12.hR();

         for (aGf var8 : this.aqQ) {
            if (var8.bxv() && var6.add(var8.getUuid())) {
               var5++;
            }
         }

         if (var5 != 0) {
            db.getInstance().fB();
            if (var12.hQ().booleanValue()) {
               String var13;
               if (var5 == 1) {
                  var13 = LC.b("You received a friend request while you were offline");
               } else {
                  var13 = LC.b("You received {0} new friend requests while you were offline", var5);
               }

               db.getInstance().fJ().a(new aHI().lM(LC.b("Friends")).lN(var13).a(aHH.a.INFO).byS());
            }
         }

         this.initialized = true;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(aGA var1) {
      if (!var1.isSuccess()) {
         this.handleError(var1.getErrorMessage());
      } else {
         switch (var1.bxK()) {
            case ADD:
               db.getInstance()
                  .fJ()
                  .a(new aHI().lM(LC.b("Friends")).lN(LC.b("You've sent a friend request to {0}", var1.bxA().getName())).a(aHH.a.SUCCESS).byS());
               this.aqQ.add(new aGf(var1.getUuid(), var1.bxA(), false));
               this.i(true, false);
               db.getInstance().fu().hR().add(var1.getUuid());
               db.getInstance().fB();
               break;
            case ACCEPT_REQUEST:
               synchronized (this.aqP) {
                  aGf var13 = this.d(var1.getUuid());
                  if (var13 != null) {
                     db.getInstance()
                        .fJ()
                        .a(new aHI().lM(LC.b("Friends")).lN(LC.b("You are now friends with {0}", var13.getUsername())).a(aHH.a.SUCCESS).byS());
                     this.aqQ.remove(var13);
                     this.aqP.add(new aGa(var1.getUuid(), var1.bxA()));
                     this.LJ();
                     this.i(true, true);
                     db.getInstance().fu().hR().remove(var13.getUuid());
                     db.getInstance().fB();
                  }
                  break;
               }
            case DENY_REQUEST:
               synchronized (this.aqP) {
                  aGf var12 = this.d(var1.getUuid());
                  if (var12 != null) {
                     db.getInstance()
                        .fJ()
                        .a(
                           new aHI()
                              .lM(LC.b("Friends"))
                              .lN(
                                 LC.b(var12.bxv() ? "Friend request with {0} has been denied" : "Friend request with {0} has been removed", var12.getUsername())
                              )
                              .a(aHH.a.SUCCESS)
                              .byS()
                        );
                     this.aqQ.remove(var12);
                     this.i(true, false);
                     db.getInstance().fu().hR().remove(var12.getUuid());
                     db.getInstance().fB();
                  }
                  break;
               }
            case REMOVE:
               synchronized (this.aqP) {
                  aGa var3 = this.e(var1.getUuid());
                  if (var3 != null) {
                     db.getInstance()
                        .fJ()
                        .a(new aHI().lM(LC.b("Friends")).lN(LC.b("You are no longer friends with {0}", var3.getUsername())).a(aHH.a.SUCCESS).byS());
                     this.aqP.remove(var3);
                     this.i(false, true);
                  }
               }
         }
      }
   }

   private void a(aGy var1) {
      synchronized (this.aqP) {
         if (!var1.isSuccess()) {
            this.handleError(var1.getErrorMessage());
         } else {
            aGa var3 = this.e(var1.bxH());
            if (var3 != null) {
               var3.setFavorite(var1.isFavorite());
               this.i(false, true);
            }
         }
      }
   }

   private void a(aBY var1) {
      if (!var1.isSuccess()) {
         this.handleError(var1.getErrorMessage());
      }
   }

   private void a(aGj var1) {
      synchronized (this.aqP) {
         aGb var3 = var1.bxA();
         switch (var1.bxz()) {
            case STATE:
               aGf var4 = this.d(var1.getUuid());
               if (var4 != null) {
                  if (var3.bxs() == aGg.FRIEND) {
                     this.aqQ.remove(var4);
                     this.aqP.add(new aGa(var1.getUuid(), var3));
                     this.LJ();
                     db.getInstance().fJ().a(new aHI().lM(LC.b("Friends")).lN(LC.b("You are now friends with {0}", var3.getName())).a(aHH.a.SUCCESS).byS());
                     this.i(true, true);
                     return;
                  }

                  if (var3.bxs() == aGg.DENIED && !var4.bxv()) {
                     this.aqQ.remove(var4);
                     db.getInstance().fJ().a(new aHI().lM(LC.b("Friends")).lN(LC.b("{0} denied your friend request", var3.getName())).a(aHH.a.ERROR).byS());
                     this.i(true, false);
                     return;
                  }

                  return;
               }

               if (var3.bxs() == aGg.PENDING) {
                  aGf var12 = new aGf(var1.getUuid(), var3, true);
                  this.aqQ.add(var12);
                  db.getInstance()
                     .fJ()
                     .a(
                        new aHI()
                           .lM(LC.b("Friends"))
                           .lN(LC.b("{0} sent you a friend request", var3.getName()))
                           .a(aHH.a.SUCCESS)
                           .e(LC.b("Accept"), new KX(this, var12))
                           .e(LC.b("Deny"), new Lj(this, var12))
                           .byS()
                     );
                  this.i(true, false);
                  db.getInstance().fu().hR().add(var1.getUuid());
                  db.getInstance().fB();
                  return;
               }

               aGa var11 = this.e(var1.getUuid());
               if (var11 != null && var3.bxs() == aGg.REMOVED) {
                  this.aqP.remove(var11);
                  this.i(true, false);
                  return;
               }
               break;
            case STATUS:
               aGa var10 = this.e(var1.getUuid());
               if (var10 != null) {
                  dM var6 = db.getInstance().getWrapper().getActiveModProfile().getFriendSettings();
                  if (var6.jd().booleanValue() && (!var6.je().booleanValue() || var10.isFavorite())) {
                     String var7 = null;
                     if (var10.bxo() != aGe.ONLINE || var3.bxt() != aGe.INVISIBLE && var3.bxt() != aGe.OFFLINE) {
                        if ((var10.bxo() == aGe.OFFLINE || var10.bxo() == aGe.INVISIBLE) && var3.bxt() == aGe.ONLINE) {
                           var7 = LC.b("{0} is now online.", var10.getUsername());
                        }
                     } else {
                        var7 = LC.b("{0} has logged off.", var10.getUsername());
                     }

                     if (var7 != null) {
                        db.getInstance().fJ().a(new aHI().lM(LC.b("Friends")).lN(var7).a(aHH.a.INFO).byS());
                     }
                  }

                  var10.c(var3.bxt());
                  var10.aB(var3.bxq());
                  this.LJ();
                  this.i(false, true);
               }
               break;
            case SERVER:
               aGa var5 = this.e(var1.getUuid());
               if (var5 != null) {
                  var5.lH(var3.getServer());
                  this.i(false, true);
               }
         }
      }
   }

   private void handleError(String var1) {
      String var2 = "";
      switch (var1) {
         case "rate_limited":
            var2 = LC.b("Please wait before doing this action again");
            break;
         case "failed":
            var2 = LC.b("Failed to do this action. Please try again.");
            break;
         case "ERR_ALREADY_FRIENDS":
            var2 = LC.b("You are already friends.");
            break;
         case "ERR_ALREADY_REQUESTED":
            var2 = LC.b("You have already sent a request to this person.");
            break;
         case "ERR_CANNOT_ACCEPT":
            var2 = LC.b("You can't accept that request.");
            break;
         case "ERR_INVALID_STATE":
            var2 = LC.b("Invalid changed state.");
            break;
         case "ERR_INVALID_UUID_OR_USERNAME":
            var2 = LC.b("Invalid friend UUID / Username sent to server.");
            break;
         case "ERR_MAX_FRIENDS":
            var2 = LC.b("You have reached the maximum friend list limit.");
            break;
         case "ERR_MAX_FRIENDS_OTHER":
            var2 = LC.b("This user has reached the maximum friend list limit.");
            break;
         case "ERR_NO_PENDING_REQUEST":
            var2 = LC.b("You have no pending request with this person.");
            break;
         case "ERR_NO_RELATIONSHIP":
            var2 = LC.b("You have no existing relationship with that player.");
            break;
         case "ERR_REQUESTS_DISABLED":
            var2 = LC.b("This user has friend requests disabled.");
            break;
         case "ERR_SELF_RELATION":
            var2 = LC.b("You can't have any relationship with yourself.");
            break;
         case "ERR_UNKNOWN":
            var2 = LC.b("An unknown error occurred.");
            break;
         case "ERR_WAIT_RESEND":
            var2 = LC.b("You must wait a minute to resend a friend request.");
      }

      if (var2.isEmpty()) {
         var2 = LC.b("An unknown error occurred.");
      }

      db.getInstance().fJ().a(new aHI().lM(LC.b("Friends")).lN(var2).a(aHH.a.WARNING).byS());
   }

   private boolean LI() {
      if (this.aqP.size() >= 1000) {
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("Friends")).lN(LC.b("You have reached the maximum friend list limit ({0} friends).", 1000)).a(aHH.a.ERROR).byS());
         return true;
      } else {
         return false;
      }
   }

   private void i(boolean var1, boolean var2) {
      if (!db.minecraft.isMainThread()) {
         db.minecraft.q(new KY(this, var1, var2));
      } else {
         yM var3 = db.getInstance().fI().r(im.class);
         if (var3 != null) {
            im var4 = (im)var3;
            if (var1) {
               var4.ps();
            }

            if (var2) {
               var4.pr();
            }
         }
      }
   }

   private void a(aJd var1) {
      aJb var2 = new aJb(db.minecraft.lT().getPlayerUUID(), "friendservice", db.iR.toJsonTree(var1).getAsJsonObject());
      String var3 = db.iR.toJson(var2);
      LOGGER.debug("Sending request to friend service: " + var3);
      db.jp.l(new KZ(this, var3));
   }

   private aGf d(UUID var1) {
      for (aGf var3 : this.aqQ) {
         if (var3.getUuid().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public aGa e(UUID var1) {
      for (aGa var3 : this.aqP) {
         if (var3.getUuid().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private void LJ() {
      synchronized (this.aqP) {
         Collections.sort(this.aqP, new La(this));
      }
   }
}
