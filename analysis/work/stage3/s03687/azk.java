package net.badlion.a;
import mc.*;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class azk {
   public static final net.badlion.clientcommon.util.co<String> cpm = () -> db.minecraft.lT().getUsername() + "'s Room";
   private final aJc coD;
   private final azi coB;
   private final Set<net.badlion.a.azh> cpn = new LinkedHashSet<>();
   private final Set<azC> cpo = new LinkedHashSet<>();
   private final net.badlion.clientcommon.util.cf cpp = new net.badlion.clientcommon.util.cf(3500L, TimeUnit.MILLISECONDS);

   public azk(aJc var1, azi var2) {
      this.coD = var1;
      this.coB = var2;
      this.coD.b(azv.class, this::a);
      this.coD.b(azs.class, this::a);
      this.coD.a(new azJ(), azw.class, var1x -> {
         if (var1x.isSuccess()) {
            var1x.bop().stream().map(net.badlion.a.azh::new).forEach(this.cpn::add);
         }

         new ayZ("sessionManager", "fetchBlockedUsers").j("response", db.iR.toJson(var1x)).execute();
      });
   }

   public void bnX() {
      if (this.cpp.bDa() && db.getInstance().fI().p(yC.class)) {
         this.cpp.bDb();
         this.O(() -> {
            yM var1 = db.getInstance().fI().Ac();
            if (var1 != null && var1.getClass().equals(yC.class)) {
               ((yC)var1).b(this.boo());
            }
         });
      }
   }

   private void O(Runnable var1) {
      this.coD.a(new azL(), azy.class, var2 -> {
         if (!var2.isSuccess()) {
            new ayZ("sessionManager", "ListRoomsResponseError").j("error", var2.getError()).execute();
         } else {
            this.cpo.clear();
            this.cpo.addAll(var2.boA());
            db.jp.m(var1);
         }
      });
   }

   public void a(azC var1, @Nullable String var2) {
      if (this.bom().isPresent()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Unable to join room; you are already in a room."));
      } else {
         this.coD.a(new azI(var1.aLL(), var2), azu.class, var2x -> {
            if (!var2x.isSuccess()) {
               if ("ROOM_CAPACITY_REACHED".equals(var2x.getError())) {
                  net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("The room you tried to join is full!"));
               } else {
                  net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Error while joining {0}: {1}", var1.aLL(), var2x.getError()));
               }
            } else {
               if (!this.coB.a(var2x.bow(), var1)) {
                  net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Unknown error while joining {0}", var1.aLL()));
               }
            }
         });
      }
   }

   public void lk(@Nullable String var1) {
      if (this.bon().isPresent()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Unable to create room; you are already in a room."));
      } else {
         this.coD.a(new azF(cpm.get(), var1), azr.class, var2 -> {
            if (!var2.isSuccess()) {
               net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Error while creating room: {0}", var2.getError()));
            } else {
               azC var3 = var2.bnH();
               if (var3 == null) {
                  net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Error while creating room: No room data"));
               } else {
                  net.badlion.a.aza.bnA().a(var3, 0);
                  this.cpo.add(var3);
                  this.a(var3, var1);
               }
            }
         });
      }
   }

   public boolean bol() {
      Optional var1 = this.bom();
      if (!var1.isPresent()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Unable to leave room; you are not in a room."));
         return false;
      } else if (!this.coB.bnV()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Unknown error trying to leave room"));
         return false;
      } else {
         db.jp.m(() -> {
            yQ var1x = db.getInstance().fI();
            yE var2 = var1x.r(yE.class);
            if (var2 != null) {
               var1x.o(yE.class);
               var1x.a(new yC(var1x.Ac(), this.boo()), true);
            }
         });
         return true;
      }
   }

   public void ll(@Nullable String var1) {
      Optional var2 = this.bon();
      if (!var2.isPresent()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Unable to update pin; no room found."));
      } else {
         String var3 = ((azC)var2.get()).aLL();
         this.coD
            .a(
               new azP(var3, var1),
               azB.class,
               var1x -> net.badlion.a.aza.bnA()
                  .a(
                     !var1x.isSuccess() ? aHH.a.ERROR : aHH.a.SUCCESS,
                     !var1x.isSuccess()
                        ? LC.b("Error while updating Room Security Pin for {0}: {1}", var3, var1x.getError())
                        : LC.b("Updated Room Security Pin for {0}", var3)
                  )
            );
      }
   }

   public void a(net.badlion.a.azb var1, net.badlion.a.azl var2) {
      if (!var1.bnE().isPresent()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Error while banning user: No peer data!"));
      } else {
         UUID var3 = var1.bnD();
         String var4 = var1.bnE().get().getUsername();
         this.coD.a(new azD(var3, var2), net.badlion.a.azp.class, var3x -> {
            if (!var3x.isSuccess()) {
               net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Error while banning {0}: {1}", var4, var3x.getError()));
            } else {
               this.cpn.add(new net.badlion.a.azh(var3, var4));
            }
         });
      }
   }

   public void c(net.badlion.a.azh var1) {
      String var2 = var1.getUsername();
      this.coD
         .a(
            new azO(var1.getUuid()),
            azA.class,
            var3 -> {
               net.badlion.a.aza.bnA()
                  .a(
                     !var3.isSuccess() ? aHH.a.ERROR : aHH.a.SUCCESS,
                     !var3.isSuccess() ? LC.b("Error trying to unban {0}: {1}", var2, var3.getError()) : LC.b("{0} has been unbanned", var2)
                  );
               if (var3.isSuccess()) {
                  this.cpn.remove(var1);
                  db.jp.m(() -> {
                     yD var1xx = db.getInstance().fI().r(yD.class);
                     if (var1xx != null) {
                        var1xx.b(this.bop());
                     }
                  });
               }
            }
         );
   }

   public void lm(String var1) {
      Optional var2 = this.bom();
      if (!var2.isPresent()) {
         net.badlion.a.aza.bnA().a(aHH.a.ERROR, "Can't invite player to room; no room exists");
      } else {
         net.badlion.a.azc var3 = (net.badlion.a.azc)var2.get();
         if (var3.bnI().size() >= var3.bnH().boE()) {
            net.badlion.a.aza.bnA().a(var3.bnH(), var3.bnI().size());
         } else {
            Optional var4 = db.getInstance().eZ().LE().stream().filter(var1x -> var1x.getUsername().equalsIgnoreCase(var1)).findAny();
            if (!var4.isPresent()) {
               qk var5 = new qk(
                  LC.b("Voice"),
                  LC.b(
                     "You are only allowed to invite your friends to your Voice room. {0} is not on your friend list, do you want to send them a friend request instead?",
                     var1
                  ),
                  LC.b("Send"),
                  LC.b("Cancel"),
                  var1x -> {
                     if (var1x) {
                        db.getInstance().eZ().cN(var1);
                     }
                  }
               );
               db.getInstance().fI().a(var5, true);
            } else if (((aGa)var4.get()).bxo() != aGe.OFFLINE && ((aGa)var4.get()).bxo() != aGe.INVISIBLE) {
               this.coD
                  .a(
                     new azH(((aGa)var4.get()).getUuid(), var3.bnH().aLL()),
                     azt.class,
                     var2x -> {
                        if ("ALREADY_INVITED".equals(var2x.getError())) {
                           net.badlion.a.aza.bnA()
                              .a(
                                 aHH.a.ERROR,
                                 LC.b("You have already invited {0} to your room. You can send a new invite every 5 minutes.", ((aGa)var4.get()).getUsername())
                              );
                        } else {
                           net.badlion.a.aza.bnA()
                              .a(
                                 !var2x.isSuccess() ? aHH.a.ERROR : aHH.a.SUCCESS,
                                 !var2x.isSuccess()
                                    ? LC.b("Error trying to invite {0}: {1}", var1, var2x.getError())
                                    : LC.b("{0} has been invited to your room", var1)
                              );
                        }
                     }
                  );
            } else {
               net.badlion.a.aza.bnA().a(aHH.a.INFO, LC.b("{0} is not online!", ((aGa)var4.get()).getUsername()));
            }
         }
      }
   }

   private void a(azv var1) {
      if (var1.box().equals(db.minecraft.lT().getPlayerUUID())) {
         net.badlion.a.azl var2 = var1.boy();
         this.bol();
         db.jp.m(() -> {
            db.getInstance().fI().o(yE.class);
            db.getInstance().fI().a(new yH(LC.b("You have been banned from the room.{0}Reason: {1}", "\n", var2.getLocalizedName())), true);
         });
      }
   }

   private void a(azs var1) {
      AtomicReference var2 = new AtomicReference();
      aHH var3 = new aHI()
         .aC(TimeUnit.MINUTES.toMillis(5L))
         .e(LC.b("Accept Invite"), () -> {
            new ayZ("sessionManager", "acceptRoomInvitePre").execute();
            if (!net.badlion.a.aza.bnx().boa()) {
               net.badlion.a.aza.bnA().a(aHH.a.INFO, LC.b("Voice Mod is disabled, attempting to enable automatically..."));
               net.badlion.a.aza.bnA().setEnabled(true);
            }

            net.badlion.a.aza.cox.execute(() -> db.jp.m(() -> {
               new ayZ("sessionManager", "acceptRoomInvitePost").execute();
               if (net.badlion.a.aza.bnx().boa()) {
                  this.O(() -> {
                     Optional var2x = this.cpo.stream().filter(var1xxxxx -> var1xxxxx.aLL().equals(var1.aLL())).findFirst();
                     if (!var2x.isPresent()) {
                        net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("{0} doesn't exist anymore!", var1.aLL()));
                     } else if (((azC)var2x.get()).boD() >= ((azC)var2x.get()).boE()) {
                        net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("{0} is full!", ((azC)var2x.get()).aLL()));
                     } else if (!this.bom().isPresent() || this.bol()) {
                        new yw((azC)var2x.get()).aD(true);
                     }
                  });
               }
            }));
         })
         .e(LC.b("Reject Invite"), () -> {})
         .hw(true)
         .a(aHH.a.INFO)
         .lM(LC.b("Voice Room Invite"))
         .lN(LC.b("You have been invited to join {0}!", var1.aLL()))
         .byS();
      var2.set(var3);
      db.getInstance().fJ().a(var3);
   }

   public Optional<net.badlion.a.azc> bom() {
      net.badlion.a.azc var1 = this.coB.bnW();
      return var1 == null ? Optional.empty() : Optional.of(var1);
   }

   public Optional<azC> bon() {
      return this.boo().stream().filter(azC::bnJ).findFirst();
   }

   @NotNull
   public Set<azC> boo() {
      return new LinkedHashSet<>(this.cpo);
   }

   @NotNull
   public Set<net.badlion.a.azh> bop() {
      return new LinkedHashSet<>(this.cpn);
   }
}
