package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import mc.io.netty.buffer.Unpooled;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import net.badlion.client.Wrapper;

public class aV extends atT {
   @Override
   public void c(String var1, boolean var2) {
      try {
         JsonObject var3 = new JsonObject();
         var3.addProperty("action", "UPDATE_MAP_BANNED");
         var3.addProperty("map", var1);
         var3.addProperty("ban", !var2);
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         DataOutputStream var5 = new DataOutputStream(var4);
         var5.writeUTF(var3.toString());
         em var6 = new em(Unpooled.copiedBuffer(var4.toByteArray()));
         im var7 = new im("GoMod", var6);
         if (db.minecraft.UP() != null) {
            ave.A().h.a.a(var7);
         }
      } catch (IOException var8) {
         var8.printStackTrace();
      }
   }

   @Override
   public void b(String var1, Object var2) {
      if (var1.equals("GoMod")) {
         gg var3 = (gg)var2;
         String var4 = var3.b().c(32767);
         JsonObject var5 = new JsonParser().parse(var4).getAsJsonObject();
         String var6 = var5.get("mode").getAsString();
         String var7 = var5.get("action").getAsString();
         JsonObject var8 = var5.has("data") ? var5.get("data").getAsJsonObject() : null;
         label265:
         switch (var6) {
            case "CWBW":
               switch (var7) {
                  case "STATE_UPDATE":
                     String var38 = var8.get("state").getAsString();
                     if (var38.equals("INGAME")) {
                        Wrapper.getInstance().getActiveModProfile().getShowUsersRight().bhE().clear();
                        Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().bhE().clear();
                        Wrapper.getInstance().getActiveModProfile().getShowTimeIcon().setEnabled(true);
                        Wrapper.getInstance().getActiveModProfile().getShowUsersRight().setEnabled(true);
                        Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().setEnabled(true);
                        Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(false);
                        if (Wrapper.getInstance().getActiveModProfile().getCWModToggle().isEnabled()) {
                           Wrapper.getInstance().getActiveModProfile().getScoreboard().setForceDisabled(true);
                        }
                     } else if (var38.equals("RESTARTING")) {
                        Wrapper.getInstance().getActiveModProfile().getChooseMap().disable();
                     }

                     if (!var38.equals("PREGAME")) {
                        this.state = var38;
                        if (var38.equals("LOBBY")) {
                           this.cfN = System.currentTimeMillis();
                           Wrapper.getInstance().getActiveModProfile().getShowUsersRight().setEnabled(true);
                           Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().setEnabled(true);
                           Wrapper.getInstance().getActiveModProfile().getChooseMap().bhw();
                           Wrapper.getInstance().getActiveModProfile().getChooseMap().a(this.cfJ);
                           Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(true);
                           if (Wrapper.getInstance().getActiveModProfile().getCWModToggle().isEnabled()) {
                              Wrapper.getInstance().getActiveModProfile().getScoreboard().setForceDisabled(true);
                           }

                           return;
                        }
                     }

                     return;
                  case "DESTROY_BED":
                     String var37 = var8.get("team").getAsString();
                     atT.b var42 = this.kG(var37);
                     if (var42 == null) {
                        System.out.println("Invalid teamname: " + var37);
                     } else {
                        if (var37.equalsIgnoreCase("RED")) {
                           Wrapper.getInstance().getActiveModProfile().getShowTimeIcon().gz(false);
                        } else {
                           Wrapper.getInstance().getActiveModProfile().getShowTimeIcon().gy(false);
                        }

                        var42.gx(false);
                        UUID var45 = null;
                        if (var8.has("destroyer")) {
                           String var48 = var8.get("destroyer").getAsString();
                           if (!var48.equals("null")) {
                              var45 = UUID.fromString(var48);
                           }
                        }

                        atT.a var49 = var45 == null ? null : this.D(var45);
                        atT.e.a(new atT.e(atT.d.BED_DESTROYED, var49, var42, null));
                     }

                     return;
                  case "PLAYER_KILLED":
                     UUID var36 = UUID.fromString(var8.get("player").getAsString());
                     boolean var41 = var8.get("respawn").getAsBoolean();
                     atT.a var44 = this.D(var36);
                     if (var44 != null) {
                        if (!var41) {
                           var44.gw(false);
                        }

                        UUID var47 = null;
                        if (var8.has("killer")) {
                           String var51 = var8.get("killer").getAsString();
                           if (!var51.equals("null")) {
                              var47 = UUID.fromString(var51);
                           }
                        }

                        String var52 = null;
                        atT.a var54 = this.D(var47);
                        if (var54 != null) {
                           var52 = var54.bhj().bhs().name();
                        }

                        atT.e.a(new atT.e(atT.d.PLAYER_KILLED, var44, var54, var52));
                     } else {
                        System.out.println("CWPlayer not found: " + var36.toString());
                     }

                     return;
                  case "REJOIN":
                     UUID var35 = UUID.fromString(var8.get("player").getAsString());
                     atT.a var40 = this.D(var35);
                     if (var40 != null) {
                        var40.gw(true);
                     } else {
                        System.out.println("CWPlayer not found: " + var35.toString());
                     }

                     return;
                  case "SYNC_TIMER":
                     int var34 = var8.get("time").getAsInt();
                     this.hc(var34);
                     return;
                  case "INFO":
                     boolean var39 = var8.get("fun").getAsBoolean();
                     String var43 = var8.get("map").getAsString();
                     boolean var46 = var8.get("queued").getAsBoolean();
                     this.state = var39 ? "FUNCLANWAR" : "CLANWAR";
                     this.cfK = var46;
                     this.cfJ = Wrapper.getInstance().getActiveModProfile().getChooseMap().kL(var43);
                     if (this.cfJ == null) {
                        this.cfJ = new atV.b(var43, "Unknown");
                     }

                     return;
                  case "FILL_TEAM":
                     String var50 = var8.get("team").getAsString();
                     atT.b var53 = this.kG(var50);
                     if (var53 == null) {
                        System.out.println("Invalid team name: " + var50);
                        return;
                     }

                     boolean var55 = var8.get("bed_alive").getAsBoolean();
                     var53.gx(var55);
                     if (var8.has("clan-name") && var8.has("clan-tag")) {
                        String var56 = var8.get("clan-name").getAsString();
                        String var21 = var8.get("clan-tag").getAsString();
                        if (var50.equalsIgnoreCase("RED")) {
                           Wrapper.getInstance().getActiveModProfile().getShowUsersRight().kO(var56);
                           Wrapper.getInstance().getActiveModProfile().getShowUsersRight().kJ(var21);
                        } else {
                           Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().kO(var56);
                           Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().kJ(var21);
                        }

                        var53.Y(var56, var21);
                     }

                     ArrayList var57 = new ArrayList();

                     for (JsonElement var23 : var8.get("members").getAsJsonArray()) {
                        JsonObject var24 = var23.getAsJsonObject();
                        boolean var25 = var24.get("unknown").getAsBoolean();
                        if (var25) {
                           atT.a var26 = new atT.a(var53, "Unknown", null);
                           var57.add(var26);
                        } else if (var24.has("name") && var24.has("uuid")) {
                           String var65 = var24.get("name").getAsString();
                           UUID var27 = UUID.fromString(var24.get("uuid").getAsString());
                           boolean var28 = var24.get("alive").getAsBoolean();
                           atT.a var29 = new atT.a(var53, var65, var27);
                           var29.gw(var28);
                           if (var24.has("clan-name") && var24.has("clan-tag")) {
                              String var30 = var24.get("clan-name").getAsString();
                              String var31 = var24.get("clan-tag").getAsString();
                              var29.Y(var30, var31);
                           }

                           var57.add(var29);
                        }
                     }

                     var53.aC(var57);

                     for (atT.a var60 : var57) {
                        if (var50.equalsIgnoreCase("RED")) {
                           boolean var62 = false;

                           for (atT.a var67 : Wrapper.getInstance().getActiveModProfile().getShowUsersRight().bhE()) {
                              if (var67 != null && var60 != null && var67.aLx() != null && var60.aLx() != null && var67.aLx().equals(var60.aLx())) {
                                 var62 = true;
                                 break;
                              }
                           }

                           if (!var62) {
                              Wrapper.getInstance().getActiveModProfile().getShowUsersRight().bhE().add(var60);
                           }
                        } else {
                           boolean var61 = false;
                           Iterator var63 = Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().bhE().iterator();

                           while (true) {
                              if (var63.hasNext()) {
                                 atT.a var66 = (atT.a)var63.next();
                                 if (var66 == null || var60 == null || var66.aLx() == null || var60.aLx() == null || !var66.aLx().equals(var60.aLx())) {
                                    continue;
                                 }

                                 var61 = true;
                              }

                              if (!var61) {
                                 Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().bhE().add(var60);
                              }
                              break;
                           }
                        }
                     }
                     break label265;
                  default:
                     return;
               }
            case "CWLOBBY":
               switch (var7) {
                  case "OPEN_MAP_SELECTION":
                     String var13 = var8.get("mode").getAsString();
                     String var14 = var8.get("window_title").getAsString();
                     if (var13.equalsIgnoreCase("bedwars")) {
                        JsonArray var15 = var8.get("maps").getAsJsonArray();
                        Wrapper.getInstance().getActiveModProfile().getChooseMap().bhw();
                        Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(true);

                        for (JsonElement var17 : var15) {
                           JsonObject var18 = var17.getAsJsonObject();
                           String var19 = var18.get("name").getAsString();
                           String var20 = var18.get("size").getAsString();
                           Wrapper.getInstance().getActiveModProfile().getChooseMap().a(new atV.b(var19, var20));
                        }
                     }

                     this.bha();
                     this.kH(var14);
                     ave.A().a(new aW(this));
                     return;
                  case "CLOSE_MAP_SELECTION":
                     Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(false);
                     db.minecraft.k(null);
                     return;
                  default:
                     return;
               }
            case "GENERAL":
               byte var12 = -1;
               switch (var7.hashCode()) {
                  case -1914042376:
                     if (var7.equals("JOIN_SERVER")) {
                        var12 = 0;
                     }
                  default:
                     switch (var12) {
                        case 0:
                           this.state = "NONE";
                     }
               }
         }
      }
   }
}
