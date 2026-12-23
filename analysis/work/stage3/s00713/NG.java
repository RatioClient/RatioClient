package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Locale;

public class NG {
   public void a(aHH var1) {
      db.minecraft.q(() -> db.getInstance().fI().An().a(var1));
   }

   public void a(aHI var1) {
      this.a(var1.byS());
   }

   public void a(aHH.a var1, String var2, String var3) {
      this.a(aHI.b(var1, var2, var3));
   }

   public void g(JsonObject var1) {
      aHO var2 = (aHO)db.iR.fromJson(var1, aHO.class);
      if (var2 != null) {
         String var3 = var2.getType().toLowerCase(Locale.ROOT);
         switch (var3) {
            case "gamification-crate-received":
               aHR var5 = (aHR)db.iR.fromJson(var2.bqI(), aHR.class);
               String var6;
               if (var5.aOy() == 1) {
                  String var12 = var5.getSource();
                  byte var14 = -1;
                  switch (var12.hashCode()) {
                     case -1211426191:
                        if (var12.equals("hourly")) {
                           var14 = 0;
                        }
                     default:
                        label160:
                        switch (var14) {
                           case 0:
                              String var17 = var5.byW();
                              switch (var17) {
                                 case "common":
                                    var6 = LC.b("You have received a common crate for playing on BLC");
                                    break label160;
                                 case "rare":
                                    var6 = LC.b("You have received a rare crate for playing on BLC");
                                    break label160;
                                 case "epic":
                                    var6 = LC.b("You have received a epic crate for playing on BLC");
                                    break label160;
                                 case "legendary":
                                    var6 = LC.b("You have received a legendary crate for playing on BLC");
                                    break label160;
                                 case "liondary":
                                    var6 = LC.b("You have received a liondary crate for playing on BLC");
                                    break label160;
                                 default:
                                    var6 = LC.b("You have received a crate for playing on BLC");
                                    break label160;
                              }
                           default:
                              String var16 = var5.byW();
                              switch (var16) {
                                 case "common":
                                    var6 = LC.b("You have received a common crate");
                                    break;
                                 case "rare":
                                    var6 = LC.b("You have received a rare crate");
                                    break;
                                 case "epic":
                                    var6 = LC.b("You have received a epic crate");
                                    break;
                                 case "legendary":
                                    var6 = LC.b("You have received a legendary crate");
                                    break;
                                 case "liondary":
                                    var6 = LC.b("You have received a liondary crate");
                                    break;
                                 default:
                                    var6 = LC.b("You have received a crate");
                              }
                        }
                  }
               } else {
                  String var13 = var5.getSource();
                  byte var15 = -1;
                  switch (var13.hashCode()) {
                     case -1211426191:
                        if (var13.equals("hourly")) {
                           var15 = 0;
                        }
                     default:
                        label139:
                        switch (var15) {
                           case 0:
                              String var19 = var5.byW();
                              switch (var19) {
                                 case "common":
                                    var6 = LC.b("You have received {0} common crates for playing on BLC", var5.aOy());
                                    break label139;
                                 case "rare":
                                    var6 = LC.b("You have received {0} rare crates for playing on BLC", var5.aOy());
                                    break label139;
                                 case "epic":
                                    var6 = LC.b("You have received {0} epic crates for playing on BLC", var5.aOy());
                                    break label139;
                                 case "legendary":
                                    var6 = LC.b("You have received {0} legendary crates for playing on BLC", var5.aOy());
                                    break label139;
                                 case "liondary":
                                    var6 = LC.b("You have received {0} liondary crates for playing on BLC", var5.aOy());
                                    break label139;
                                 default:
                                    var6 = LC.b("You have received {0} crates for playing on BLC", var5.aOy());
                                    break label139;
                              }
                           default:
                              String var18 = var5.byW();
                              switch (var18) {
                                 case "common":
                                    var6 = LC.b("You have received {0} common crates", var5.aOy());
                                    break;
                                 case "rare":
                                    var6 = LC.b("You have received {0} rare crates", var5.aOy());
                                    break;
                                 case "epic":
                                    var6 = LC.b("You have received {0} epic crates", var5.aOy());
                                    break;
                                 case "legendary":
                                    var6 = LC.b("You have received {0} legendary crates", var5.aOy());
                                    break;
                                 case "liondary":
                                    var6 = LC.b("You have received {0} liondary crates", var5.aOy());
                                    break;
                                 default:
                                    var6 = LC.b("You have received {0} crates", var5.aOy());
                              }
                        }
                  }
               }

               this.a(
                  new aHI()
                     .lM(LC.b("New crate received!"))
                     .lN(var6)
                     .a(aHH.a.INFO)
                     .aC(5000L)
                     .hw(true)
                     .a(LC.b("Open Website"), aHG.OPEN_URL, "https://client.badlion.net/crates")
                     .byS()
               );
               break;
            case "modapi":
               if (db.getInstance().fu().hJ().isFalse()) {
                  return;
               }

               aHQ var7 = (aHQ)db.iR.fromJson(var2.bqI(), aHQ.class);
               if (var7 == null) {
                  return;
               }

               aHI var8 = new aHI()
                  .lM(var7.getTitle())
                  .lN(var7.getDescription())
                  .a(var7.byV() == null ? aHH.a.INFO : var7.byV())
                  .aC(var7.getDuration())
                  .hw(var7.byR());
               if (var2.byP().size() > 0) {
                  int var9 = 0;

                  for (aHP var11 : var2.byP()) {
                     if (var9 >= 2) {
                        break;
                     }

                     var8.a(var11.getText(), var11.byT(), var11.byU());
                     var9++;
                  }
               }

               this.a(var8.byS());
               break;
            case "litewave":
               if (!db.eX()) {
                  return;
               }

               this.a(
                  new aHI()
                     .lM(LC.b("BLC Lite Access Codes"))
                     .lN(LC.b("You have received a new BLC Lite Access Code!\n Click to open your code page!"))
                     .a(aHH.a.INFO)
                     .aC(5000L)
                     .hw(true)
                     .a(LC.b("Open Website"), aHG.OPEN_URL, "https://www.badlion.net/account/codes")
                     .byS()
               );
         }
      }
   }
}
