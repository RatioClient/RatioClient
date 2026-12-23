package net.badlion.a;
import mc.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public class acD extends acC {
   private static final SimpleDateFormat aWj = new SimpleDateFormat("d/M/yyyy");
   private static final SimpleDateFormat aWk = new SimpleDateFormat("mm:ss");
   private final aaN autotip;

   public acD(aaN var1) {
      this.autotip = var1;
   }

   @Override
   public String getCommandName() {
      return "autotip";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return aaN.aTI.ab("command.usage");
   }

   @Override
   public List<String> abM() {
      return Collections.singletonList("at");
   }

   @Override
   public void k(String[] var1) {
      acG var2 = this.autotip.apB();
      acB var3 = aaN.aTz;
      acQ var4 = aaN.aTA;
      acK var5 = aaN.aTE;
      acP var6 = aaN.aTB;
      acH var7 = aaN.aTJ;
      if (var1.length <= 0) {
         var3.m("command.usage");
      } else {
         String var8 = var1[0].toLowerCase(Locale.ROOT);
         switch (var8) {
            case "s":
            case "stats":
               Date var10 = adN.aup();
               if (var1.length <= 1) {
                  var6.c(var10).print();
                  return;
               }

               String var11 = var1[1].toLowerCase(Locale.ROOT);
               switch (var11) {
                  case "d":
                  case "day":
                  case "daily":
                  case "today":
                     var6.c(var10).print();
                     return;
                  case "yd":
                  case "yesterday":
                     var6.c(adN.a(var10, 1L)).print();
                     return;
                  case "w":
                  case "week":
                  case "weekly":
                     var6.a(adN.a(var10, 1), adN.a(var10, 7)).print();
                     return;
                  case "m":
                  case "month":
                  case "monthly":
                     var6.a(adN.b(var10, 1), adN.b(var10, adN.e(var10))).print();
                     return;
                  case "y":
                  case "year":
                  case "yearly":
                     var6.a(adN.c(var10, 1), adN.c(var10, adN.f(var10))).print();
                     return;
                  case "a":
                  case "all":
                  case "total":
                  case "life":
                  case "lifetime":
                     var6.atJ().print();
                     return;
                  default:
                     if (var11.contains("-")) {
                        ArrayList var14 = new ArrayList(2);

                        for (String var31 : var11.split("-")) {
                           Date var19;
                           try {
                              var19 = aWj.parse(var31);
                           } catch (ParseException var23) {
                              continue;
                           }

                           var14.add(var19);
                           if (var14.size() == 2) {
                              Collections.sort(var14);
                              break;
                           }
                        }

                        if (var14.size() != 2) {
                           var3.m("command.stats.invalidRange");
                           return;
                        }

                        var6.a((Date)var14.get(0), (Date)var14.get(1)).print();
                        return;
                     } else if (var11.contains("/")) {
                        try {
                           Date var27 = aWj.parse(var11);
                           var6.c(var27).print();
                        } catch (ParseException var22) {
                           var3.m("command.stats.invalidDate");
                        }

                        return;
                     } else {
                        var3.m("command.stats.usage");
                        return;
                     }
               }
            case "?":
            case "info":
               adF var12 = var6.atI();
               var3.fv("command.info")
                  .asX()
                  .l("version", aaN.aTx)
                  .a("credits", var0 -> var0.h().j(var0.ab("creditsHover")).send())
                  .fs("Ported to the Badlion Client by the Badlion Developer Team")
                  .l("status." + (var2.isEnabled() ? "enabled" : "disabled"))
                  .l("messages", var2.ate())
                  .l("tipsSent", var12.atY())
                  .l("tipsReceived", var12.aua())
                  .l("statsCommand")
                  .asX();
               break;
            case "m":
            case "messages":
               try {
                  if (var1.length > 1) {
                     acz var25 = acz.valueOfIgnoreCase(var1[1]);
                     var2.b(var25).atg();
                  } else {
                     var2.atf().atg();
                  }

                  var3.m("command.messages.next", var2.ate());
               } catch (IllegalArgumentException var24) {
                  var3.m("command.messages.error", var1.length > 1 ? var1[1] : null);
               }
               break;
            case "t":
            case "toggle":
               if (!var5.atA()) {
                  var2.b(this.autotip).atg();
                  var3.fv("command.toggle").l(var2.isEnabled() ? "enabled" : "disabled");
                  return;
               }

               if (!var2.isEnabled()) {
                  if (!var5.isLoggedIn()) {
                     this.autotip.login();
                     var2.a(this.autotip, true).atg();
                     var3.m("command.toggle.enabled");
                  } else {
                     var3.m("command.toggle.error");
                  }
               } else if (var5.isLoggedIn()) {
                  var4.a(acQ.a.LOGOUT, var5::logout);
                  var2.a(this.autotip, false).atg();
                  var3.m("command.toggle.disabled");
               } else {
                  var3.m("command.toggle.error");
               }
               break;
            case "w":
            case "wave":
               if (!var2.isEnabled()) {
                  var3.m("error.disabled");
                  return;
               }

               if (!var5.atA()) {
                  var3.m("error.disabledHypixel");
                  return;
               }

               if (var5.atC() == 0L) {
                  var3.m("command.wave.error");
                  return;
               }

               long var13 = System.currentTimeMillis();
               String var15 = aWk.format(adN.t((var5.atC() - var13) / 1000L + 1L));
               String var16 = aWk.format(adN.t((var13 - var5.atB()) / 1000L));
               var3.fv("command.wave").asX().l("nextWave", var15).l("lastWave", var16).asX();
               break;
            case "changelog":
               var3.fv("command.changelog").asX().l("version", aaN.aTx).a("entry", new acE(this, var7)).asX();
               break;
            case "debug":
               acT var17 = aaN.aTD;
               Xl var18 = var17.afA();
               var3.fv("command.debug")
                  .asX()
                  .l("serverIp", var17.Vy())
                  .l("mcVersion", aaN.aTy)
                  .l("header." + (var18 == null ? "none" : "present"), var18 == null ? null : var18.ajo())
                  .asX();
               break;
            case "reload":
               try {
                  this.autotip.apz();
                  this.autotip.apA();
                  var3.m("command.reload.success");
               } catch (IllegalStateException var21) {
                  var3.m("command.reload.error");
               }
               break;
            default:
               var3.n(this.abL());
         }
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      switch (var1.length) {
         case 1:
            return this.a(var1, new String[]{"stats", "info", "messages", "toggle", "wave", "changelog"});
         case 2:
            String var2 = var1[0].toLowerCase(Locale.ROOT);
            switch (var2) {
               case "s":
               case "stats":
                  return this.a(var1, new String[]{"day", "yesterday", "week", "month", "year", "lifetime"});
            }
         default:
            return Collections.emptyList();
      }
   }

   @Override
   public boolean isEnabled() {
      return true;
   }
}
