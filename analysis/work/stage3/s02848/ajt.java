package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.joml.Vector3d;

public class ajt implements ajg {
   @Override
   public void k(String[] var1) {
      Optional var2 = ais.biq.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         Optional var24 = ais.biq.aMJ();
         if (!var24.isPresent()) {
            Xl var26 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: No route currently active", WY.AQUA, WY.RED, WY.YELLOW));
            db.minecraft.UP().f(var26);
         } else {
            if (var1.length >= 2) {
               boolean var4 = ais.biq.aMy().anyMatch(var1x -> var1x == ((amh)var24.get()).aMW());
               if (!var4) {
                  Xl var28 = net.badlion.clientcommon.util.ab.mr(
                     LC.b(
                        "{0}[BLC] {1}✕ Failed to run command: Route is default and therefore not modifiable, see {2}/route clone [name]{1} to create a modifiable copy of the route",
                        WY.AQUA,
                        WY.RED,
                        WY.YELLOW
                     )
                  );
                  db.minecraft.UP().f(var28);
                  return;
               }

               String var5 = var1[1];
               label89:
               switch (var5) {
                  case "swaponlocked":
                     if (var1.length == 2) {
                        Xl var35 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route sectionmeta swaponlocked [null|<value>]", WY.AQUA, WY.RED, WY.YELLOW)
                        );
                        db.minecraft.UP().f(var35);
                        return;
                     }

                     String var32 = var1[2];
                     if (var32.equals("null")) {
                        var32 = null;
                     } else {
                        var32 = aje.gw(var32);
                     }

                     try {
                        ((amh)var24.get()).aMX().swapOnLocked = var32;
                        ais.biq.a(((alH)var2.get()).aLM(), ((amh)var24.get()).aMW());
                        ais.biq.a(((amh)var24.get()).aMW(), ((alH)var2.get()).aLM(), ((amh)var24.get()).aMW().aMm());
                        ais.biq.f((amh)var24.get());
                        Xl var9 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Set route sectionmeta SwapOnLocked to: ", WY.AQUA, WY.GREEN));
                        var9.s(aje.a(var32, (alH)var2.get()));
                        db.minecraft.UP().f(var9);
                        break;
                     } catch (IOException var23) {
                        Xl var37 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to update the route: {2}", WY.AQUA, WY.RED, var23.getMessage())
                        );
                        db.minecraft.UP().f(var37);
                        return;
                     }
                  case "hologram":
                     if (var1.length == 2) {
                        Xl var31 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route sectionmeta hologram [add|remove]", WY.AQUA, WY.RED, WY.YELLOW)
                        );
                        db.minecraft.UP().f(var31);
                        return;
                     }

                     String var30 = var1[2];
                     switch (var30) {
                        case "add":
                           if (var1.length == 3) {
                              Xl var41 = net.badlion.clientcommon.util.ab.mr(
                                 LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route sectionmeta hologram add [text]", WY.AQUA, WY.RED, WY.YELLOW)
                              );
                              db.minecraft.UP().f(var41);
                              return;
                           }

                           UP var40 = db.minecraft.UP();
                           String var42 = Arrays.stream(var1).skip(3L).collect(Collectors.joining(" "));
                           int var44 = (int)Math.floor(var40.lO());
                           int var45 = (int)Math.floor(var40.lP());
                           int var46 = (int)Math.floor(var40.lQ());
                           List var16 = ((amh)var24.get()).aMX().aNd();
                           int[] var17 = ((alH)var2.get()).ae(var44, var45, var46);
                           var16.add(new amq.a(WY.getTextWithFormattingCodesFromAmpersand(var42), new Vector3d(var17[0], var17[1], var17[2])));

                           try {
                              ais.biq.a(((alH)var2.get()).aLM(), ((amh)var24.get()).aMW());
                              ais.biq.a(((amh)var24.get()).aMW(), ((alH)var2.get()).aLM(), ((amh)var24.get()).aMW().aMm());
                              ais.biq.f((amh)var24.get());
                              Xl var18 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Added new hologram to section meta: ", WY.AQUA, WY.GREEN));
                              var18.s(aje.a((amq.a)var16.get(var16.size() - 1)));
                              db.minecraft.UP().f(var18);
                              break label89;
                           } catch (IOException var22) {
                              Xl var19 = net.badlion.clientcommon.util.ab.mr(
                                 LC.b("{0}[BLC] {1}✕ Failed to update the route: {2}", WY.AQUA, WY.RED, var22.getMessage())
                              );
                              db.minecraft.UP().f(var19);
                              return;
                           }
                        case "remove":
                           if (var1.length == 3) {
                              Xl var39 = net.badlion.clientcommon.util.ab.mr(
                                 LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route sectionmeta hologram remove [id]", WY.AQUA, WY.RED, WY.YELLOW)
                              );
                              db.minecraft.UP().f(var39);
                              return;
                           }

                           String var38 = var1[3];

                           try {
                              int var12 = Integer.parseInt(var38);
                              amq.a var43 = ((amh)var24.get()).aMX().aNd().remove(var12);

                              try {
                                 ais.biq.a(((alH)var2.get()).aLM(), ((amh)var24.get()).aMW());
                                 ais.biq.a(((amh)var24.get()).aMW(), ((alH)var2.get()).aLM(), ((amh)var24.get()).aMW().aMm());
                                 ais.biq.f((amh)var24.get());
                                 Xl var14 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Removed hologram from section meta: ", WY.AQUA, WY.GREEN));
                                 var14.s(aje.a(var43));
                                 db.minecraft.UP().f(var14);
                                 break label89;
                              } catch (IOException var20) {
                                 Xl var15 = net.badlion.clientcommon.util.ab.mr(
                                    LC.b("{0}[BLC] {1}✕ Failed to update the route: {2}", WY.AQUA, WY.RED, var20.getMessage())
                                 );
                                 db.minecraft.UP().f(var15);
                                 return;
                              }
                           } catch (NumberFormatException var21) {
                              Xl var13 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: id must be a number", WY.AQUA, WY.RED));
                              db.minecraft.UP().f(var13);
                              return;
                           }
                        default:
                           Xl var11 = net.badlion.clientcommon.util.ab.mr(
                              LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route sectionmeta hologram [add|remove]", WY.AQUA, WY.RED, WY.YELLOW)
                           );
                           db.minecraft.UP().f(var11);
                           return;
                     }
                  default:
                     Xl var8 = net.badlion.clientcommon.util.ab.mr(
                        LC.b("{0}[BLC] {1}✕ Failed to run command: Unknown meta value: {2}{3}", WY.AQUA, WY.RED, WY.YELLOW, var5)
                     );
                     db.minecraft.UP().f(var8);
                     return;
               }
            }

            Xl var25 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Meta for current section: (", WY.AQUA, WY.GREEN));
            var25.s(aje.a(((amh)var24.get()).aMW(), ((alH)var2.get()).aLM(), WY.WHITE));
            var25.s(net.badlion.clientcommon.util.ab.mr(WY.GRAY + ":" + WY.WHITE + ((amh)var24.get()).getIndex()));
            var25.s(net.badlion.clientcommon.util.ab.a(")", WY.GREEN));
            String var27 = ((amh)var24.get()).aMX().swapOnLocked;
            var25.s(net.badlion.clientcommon.util.ab.mr(LC.b("\n{0} - {1}SwapOnLocked{0}: ", WY.GRAY, WY.YELLOW)));
            var25.s(aje.a(var27, (alH)var2.get()));
            var25.s(net.badlion.clientcommon.util.ab.mp(" "));
            var25.s(
               net.badlion.clientcommon.util.ab.a("[EDIT]", WY.GRAY)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to modify")))
                  .b(UV.a.SUGGEST_COMMAND, "/route sectionmeta swaponlocked ")
            );
            if (var27 != null) {
               var25.s(net.badlion.clientcommon.util.ab.mp(" "));
               var25.s(
                  net.badlion.clientcommon.util.ab.a("[REMOVE]", WY.GRAY)
                     .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to remove")))
                     .b(UV.a.RUN_COMMAND, "/route sectionmeta swaponlocked null")
               );
            }

            List var6 = ((amh)var24.get()).aMX().aNd();
            var25.s(net.badlion.clientcommon.util.ab.mr(LC.b("\n{0} - {1}Holograms{0}: ", WY.GRAY, WY.YELLOW)));
            var25.s(
               net.badlion.clientcommon.util.ab.a("[ADD]", WY.GRAY)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to add")))
                  .b(UV.a.SUGGEST_COMMAND, "/route sectionmeta hologram add ")
            );
            int var29 = 0;

            for (amq.a var36 : var6) {
               var25.s(net.badlion.clientcommon.util.ab.mr(String.format("\n    %s: ", WY.GRAY.toString() + var29)));
               var25.s(aje.a(var36));
               var25.s(net.badlion.clientcommon.util.ab.mp(" "));
               var25.s(
                  net.badlion.clientcommon.util.ab.a("[REMOVE]", WY.GRAY)
                     .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to remove")))
                     .b(UV.a.RUN_COMMAND, "/route sectionmeta hologram remove " + var29)
               );
               var29++;
            }

            db.minecraft.UP().f(var25);
         }
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      if (var1.length == 2) {
         return Stream.of("swaponlocked", "hologram");
      } else if (var1.length == 3 && var1[1].equalsIgnoreCase("swaponlocked")) {
         return Stream.of("null");
      } else {
         return var1.length == 3 && var1[1].equalsIgnoreCase("hologram") ? Stream.of("add", "remove") : Stream.empty();
      }
   }
}
