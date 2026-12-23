package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.google.common.primitives.Longs;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DeflaterOutputStream;
import net.badlion.a.LC;
import net.badlion.a.OG;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.Xw;
import net.badlion.a.Yc;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHS;
import net.badlion.a.aHT;
import net.badlion.a.aHW;
import net.badlion.a.aHY;
import net.badlion.a.aHe;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akM;
import net.badlion.a.akS;
import net.badlion.a.alH;
import net.badlion.a.alJ;
import net.badlion.a.alK;
import net.badlion.a.alw;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eP;
import net.badlion.a.eS;
import net.badlion.a.eX;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.bi;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class x extends ait {
   public static final HashSet<String> bGX = new HashSet<>(
      Arrays.asList(
         "Decoy",
         "Defuse Kit",
         "Dungeon Chest Key",
         "Health Potion VIII",
         "Inflatable Jerry",
         "Spirit Leap",
         "Training Weights",
         "Trap",
         "Treasure Talisman",
         "Revive Stone"
      )
   );
   private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");
   private static final Ve bGY = db.minecraft.UW().b(UX.CHEST).kC();
   private static final Ve bGZ = db.minecraft.UW().b(UX.TRAPPED_CHEST).kC();
   private static final Ve bHa = db.minecraft.UW().b(UX.LEVER).kC();
   private static final List<String> bHb = Arrays.asList(
      "minecraft:stone_slab",
      "minecraft:double_stone_slab",
      "minecraft:stone_brick_stairs",
      "minecraft:smooth_stone_slab",
      "minecraft:stone_brick_slab",
      "minecraft:diamond_block",
      "minecraft:gold_block"
   );
   private static final String btB = "blc/skyblock/catacombs/";
   private static final String bHc = "blc/skyblock/DungeonRooms.json";
   private static final Logger LOGGER = LogManager.getLogger(x.class);
   private static final int bHd = 150;
   private static int bHe = 0;
   private transient Map<String, List<x.b>> bHf;
   private transient List<x.b> bHg;
   private transient boolean bHh = false;
   private transient int bHi = -1;
   private transient Xk bHj;
   private transient Xk bHk;
   private transient String bHl = "";
   private transient String bHm = "";
   private transient String bHn = "";
   private transient ais skyblockAddons;
   private transient boolean bHo = false;
   private transient Xk bHp;
   private final transient List<aHS> bHq = new ArrayList<>();
   private final transient List<aHS> bHr = new ArrayList<>();
   private transient UI bHs;
   private transient boolean bHt = false;
   private transient alH bHu;
   private final transient Object lock = new Object();
   @aBP
   private final List<String> fairysoulsFound = new ArrayList<>();

   public x() {
      super("Dungeon Secret Waypoints", "", false);
      this.setShowInModslist(false);
   }

   private void a(String var1, String var2, String var3, Xk var4) {
      UP var5 = db.minecraft.UP();
      if (var5 != null) {
         alK var6 = this.bHu.aLH();
         ArrayList var7 = new ArrayList();

         for (net.badlion.a.ama var9 : this.bHu.getComponents()) {
            var7.add(new Vector2i((int)var9.aMa(), (int)var9.aMb()));
         }

         int[] var28 = this.bHu.ae(var4.getX(), var4.getY(), var4.getZ());
         x.b var29 = new x.b(var2, var3, var28[0], var28[1], var28[2]);
         Object var10;
         if (this.bHf != null) {
            var10 = this.bHf;
         } else {
            var10 = new HashMap();
         }

         Object var11 = (List)var10.get(var1);
         if (var11 == null) {
            var11 = new ArrayList();
         }

         var11.add(var29);
         var10.put(var1, var11);

         try {
            URI var12 = this.getClass().getClassLoader().getResource("blc/skyblock/DungeonRooms.json").toURI();
            File var13 = new File(var12);

            try (BufferedWriter var14 = net.badlion.clientcommon.util.x.v(var13)) {
               db.iQ.toJson(var10, var14);
            }

            var5.f(net.badlion.clientcommon.util.ab.mp("WP Saved"));
         } catch (Exception var27) {
            LOGGER.error("Failed to save auction values : " + var27.getMessage(), var27);
            var5.f(net.badlion.clientcommon.util.ab.mp("WP Save failed"));
         }
      }
   }

   private void aTo() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/DungeonRooms.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            this.bHf = (Map<String, List<x.b>>)db.iQ.fromJson(var2, new y(this).getType());
         } catch (Exception var15) {
            LOGGER.error("An error occurred while trying to load the Dungeon Waypoints file!", var15);
         }
      } else {
         LOGGER.error("Unable to load the Dungeon Waypoints file!");
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_DEATH);
      this.registerEvent(net.badlion.clientcommon.event.a.PICK_ITEM);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
      this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
   }

   public void iL(String var1) {
      alw var2 = ais.bhD.aJA().orElse(null);
      UP var3 = db.minecraft.UP();
      if (var2 == null || var3 == null) {
         LOGGER.warn("Tried saving a dungeon room when dungeon room is null");
      } else if (var2.aKV() != null && var2.aKV().aLk() != null) {
         alH var4 = var2.aKV().aLk();
         HashMap var5 = this.i(var4);
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();

         for (net.badlion.a.ama var9 : this.bHu.getComponents()) {
            var7.add(new Vector2i((int)var9.aMa(), (int)var9.aMb()));
         }

         if (var7.isEmpty()) {
            var3.f(net.badlion.clientcommon.util.ab.mp("Error saving room"));
         } else {
            Vector2i var17 = akS.a(alJ.NORTH_WEST, var4.getComponents());
            alJ var18 = alJ.NORTH_WEST;
            alK var10 = this.bHu.aLH();
            if (var10.equals(alK.L_SHAPE) || !var10.equals(alK.ONE_BY_ONE) && !var10.equals(alK.TWO_BY_TWO)) {
               List var11 = akS.a(var10, var7);
               if (var11.size() == 1) {
                  var17 = akS.a((alJ)var11.get(0), var4.getComponents());
                  var18 = (alJ)var11.get(0);
               } else if (var10.name.contains("1x")) {
                  var17 = akS.a((alJ)var11.get(0), var4.getComponents());
                  var18 = (alJ)var11.get(0);
               }
            }

            for (Entry var12 : var5.entrySet()) {
               Xk var13 = akS.b((Xk)var12.getKey(), var18, var17);
               var6.add(akS.a((short)var13.getX(), (short)var13.getY(), (short)var13.getZ(), ((Integer)var12.getValue()).shortValue()));
            }

            Collections.sort(var6);
            long[] var20 = Longs.toArray(var6);

            try {
               URI var14 = this.getClass().getClassLoader().getResource("blc/skyblock/catacombs/").toURI();
               FileOutputStream var21 = new FileOutputStream(var14.getPath() + "/" + var10.name + "/" + var1 + ".lion", true);
               ObjectOutputStream var22 = new ObjectOutputStream(new DeflaterOutputStream(var21));
               var22.writeObject(var20);
               var22.flush();
               var22.close();
               File var15 = new File(var14.getPath() + "/" + var10.name + "/" + var1 + ".skeleton");
               if (var15.exists() && var15.delete()) {
                  var3.f(net.badlion.clientcommon.util.ab.mp("Saved"));
               }
            } catch (IOException | URISyntaxException var16) {
               var16.printStackTrace();
            }
         }
      } else {
         LOGGER.warn("Tried saving a dungeon room when dungeonPlayer or lastRoom is null");
      }
   }

   private void a(UI var1, List<x.c> var2, double var3, Xk var5) {
      synchronized (this.lock) {
         UP var7 = db.minecraft.UP();
         if (var7 != null) {
            if (this.bHu != null && this.bHg != null && !this.bHg.isEmpty() && this.bHu.aLS()) {
               Iterator var8 = this.bHg.iterator();
               boolean var9 = false;
               int[] var10 = null;
               String var11 = this.bHu.aLL();

               while (var8.hasNext()) {
                  x.b var12 = (x.b)var8.next();
                  if (var2.contains(x.c.getType(var12.category.toUpperCase(Locale.ROOT)))) {
                     int[] var13 = this.bHu.af(var12.x, var12.y, var12.z);
                     Xk var14 = db.minecraft.Vr().T(var13[0], var13[1], var13[2]);
                     OG var15 = db.getInstance().fl();
                     boolean var16 = var15.Ru() != null && var15.Rv() != null;
                     aHS var17 = null;
                     if (var12.category.equals("superboom") && this.bHp != null && this.bHp.equals(var5) && var7.b(var14) <= var3) {
                        var10 = this.a(var12);
                        var9 = false;
                        var8.remove();
                        var17 = new aHS(var11, var12.secretName, var12.category);
                     } else if (var12.category.equals("lever") && var7.b(var14) <= var3) {
                        var10 = this.a(var12);
                        var9 = false;
                        var8.remove();
                     } else if (var5 != null
                        && var14.getX() == var5.getX()
                        && var14.getY() == var5.getY()
                        && var14.getZ() == var5.getZ()
                        && !var12.category.equals("lever")) {
                        var10 = this.a(var12);
                        var9 = true;
                        var8.remove();
                        var17 = new aHS(var11, var12.secretName, var12.category);
                     } else if (var1 != null) {
                        var10 = this.a(var12);
                        if (var12.secretType == x.c.BAT) {
                           List var18 = this.aTt();
                           if (var18.size() == 2) {
                              x.b var19 = (x.b)var18.get(0);
                              if (var18.get(0) == var12) {
                                 var19 = (x.b)var18.get(1);
                              }

                              int[] var21 = this.bHu.af(var19.x, var19.y, var19.z);
                              Xk var20 = db.minecraft.Vr().T(var21[0], var21[1], var21[2]);
                              if (var7.b(var14) > var7.b(var20)) {
                                 var10 = this.a(var19);
                                 var17 = new aHS(var11, var19.secretName, var19.category);
                              } else {
                                 var8.remove();
                                 var17 = new aHS(var11, var12.secretName, var12.category);
                              }
                           }
                        } else {
                           if (var7.a(var14) > var3) {
                              continue;
                           }

                           var8.remove();
                           var17 = new aHS(var11, var12.secretName, var12.category);
                        }

                        var9 = true;
                     }

                     if (var17 != null) {
                        this.bHr.add(var17);
                        if (var16) {
                           var15.Rx().a(var15.Rv(), new aHY("dungeon-secret-guide", db.iR.toJson(var17)));
                        }
                     }
                  }

                  if (var9) {
                     Iterator var25 = this.bHg.iterator();

                     while (var25.hasNext()) {
                        x.b var26 = (x.b)var25.next();

                        for (int var30 : var10) {
                           for (int var22 : this.a(var26)) {
                              if (var22 > var30) {
                                 return;
                              }

                              if (var30 == var22) {
                                 var25.remove();
                              }
                           }
                        }
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   private void B(UI var1) {
      synchronized (this.lock) {
         if (var1.WW()) {
            Vg var3 = var1.WY();
            if (var3 != null) {
               String var4 = var3.getDisplayName();

               for (String var6 : bGX) {
                  if (var4.contains(var6)) {
                     this.a(var1, Collections.singletonList(x.c.ITEM), 36.0, null);
                  }
               }
            }
         }
      }
   }

   private void Q(UI var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         if (var1.WU()) {
            if (this.bHs == var1) {
               return;
            }

            this.bHs = var1;
            double var3 = var2.f(var1);
            if (var3 <= 150.0) {
               this.a(var1, Collections.singletonList(x.c.BAT), 50.0, null);
            }
         }
      }
   }

   private void b(eS var1) {
      int var2 = var1.kI();
      if (var2 == 0 || var2 == 1) {
         Xw var3 = db.minecraft.UU();
         if (var3 != null && var3.ajV() != null) {
            this.h(var3.ajW());
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      synchronized (this.lock) {
         if (this.isEnabled()) {
            UP var3 = db.minecraft.UP();
            if (var3 != null) {
               if (var1 instanceof fC) {
                  Xw var4 = db.minecraft.UU();
                  if (var4 != null && var4.ajU() == Xw.a.BLOCK && var4.kx() != null) {
                     this.bHk = var4.kx();
                  } else {
                     this.bHk = null;
                  }
               }

               if (var1 instanceof eP && asw.isInDungeon()) {
                  if (this.bHu == null) {
                     return;
                  }

                  String var10 = this.bHu.aLL();
                  String var6 = ((eP)var1).kH();
                  if (this.bHi != -1) {
                     if (var6.equals("cancel")) {
                        this.bHi = -1;
                        return;
                     }

                     switch (this.bHi) {
                        case 0:
                           if (var6.equals("roomname")) {
                              if (var10 == null) {
                                 var3.f(net.badlion.clientcommon.util.ab.mp("Room name not found"));
                                 this.bHi = -1;
                                 return;
                              }

                              this.bHn = var10;
                           } else {
                              this.bHn = var6;
                           }

                           this.gp(1);
                           break;
                        case 1:
                           this.bHl = var6;
                           this.gp(2);
                           break;
                        case 2:
                           this.bHm = var6;
                           this.gp(3);
                     }
                  }

                  Matcher var5;
                  if ((var5 = Pattern.compile("\\/save (?<roomName>([a-zA-Z0-9- ]+))").matcher(var6)).matches()) {
                     String var7 = var5.group("roomName");
                     this.iL(var7);
                  }

                  if (Pattern.compile("\\/room").matcher(var6).matches()) {
                     if (var10 != null) {
                        var3.f(net.badlion.clientcommon.util.ab.mp("Room name: " + var10));
                     } else {
                        var3.f(net.badlion.clientcommon.util.ab.mp("Not found"));
                     }
                  }

                  if ((var5 = Pattern.compile("\\/saveWaypoint (?<roomName>([a-zA-Z0-9- ]+)) (?<secretName>([a-zA-Z0-9- ]+)) (?<secretType>([a-zA-Z0-9- ]+))")
                        .matcher(var6))
                     .matches()) {
                     Xk var17 = db.minecraft.Vr().T((int)var3.lO(), (int)var3.lP() - 1, (int)var3.lQ());
                     this.a(var5.group("roomName"), var5.group("secretName"), var5.group("secretType"), var17);
                  }

                  if (Pattern.compile("\\/dwpreload").matcher(var6).matches()) {
                     this.aTo();
                     this.aTq();
                     db.jp.b(ais.bhD.bsW::aKf);
                     ais.bhD.bsW.aKh().aKj();
                     ais.bhD.aJA().ifPresent(alw::aLf);
                  }
               }

               if (var1 instanceof fu) {
                  this.B(((fu)var1).kw());
               }

               if (var1 instanceof eX) {
                  this.Q(((eX)var1).kw());
               }

               if (var1 instanceof eS) {
                  this.b((eS)var1);
               }

               if (var1 instanceof fT) {
                  if (!akM.bty) {
                     alw var11 = ais.bhD.aJA().orElse(null);
                     if (var11 != null && var11.aKV() != null) {
                        alH var14 = var11.aKV().aLk();
                        if (this.bHu != var14) {
                           this.aTq();
                           this.bHu = var14;
                           this.bHt = var14 != null;
                        } else if (var14 != null && var14.aLL() != null && this.bHg == null && !var14.aLA().is0Secrets() && this.bHt) {
                           this.bHt = false;
                           this.aTs();
                        }
                     }
                  }

                  if (++bHe == 20) {
                     bHe = 0;
                     Yc var12 = var3.kA();
                     if (var12 == null) {
                        return;
                     }

                     if (this.bHo) {
                        for (UI var16 : var12.e(
                           this.bHp.getX() - 4, this.bHp.getY() - 4, this.bHp.getZ() - 4, this.bHp.getX() + 4, this.bHp.getY() + 4, this.bHp.getZ() + 4
                        )) {
                           if (var16.Xx() != -1) {
                              this.a(null, Collections.singletonList(x.c.SUPERBOOM), 100.0, this.bHp);
                              break;
                           }
                        }

                        this.bHo = false;
                     }

                     if (!this.bHh) {
                        this.aTo();
                        this.bHh = true;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.dungeonSecretDisplay.isTrue() && asw.isInDungeon();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.dungeonSecretDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dungeon Secrets Display");
   }

   public void h(UUID var1, String var2) {
      if (!this.skyblockAddons.dungeonSecretPartySupport.isFalse()) {
         aHS var3 = (aHS)db.iR.fromJson(var2, aHS.class);
         boolean var4 = var1.equals(Launch.BADLION_UUID);
         if (var4) {
            Xl var15 = net.badlion.clientcommon.util.ab.mr(
               "§3" + LC.b("You collected the {0} secret! Other players in your party have been informed.", "§b" + var3.byY() + "§3")
            );
            Xl var16 = net.badlion.clientcommon.util.ab.a(net.badlion.clientcommon.util.ab.a("[Parties] ", WY.BLUE, 2), var15);
            db.minecraft.UP().f(var16);
         } else {
            aHT var5 = db.getInstance().fl().Ru();
            if (var5 != null) {
               aHW var6 = var5.O(var1);
               if (var6 != null) {
                  if (var3.byX().equalsIgnoreCase(this.bHu.aLL())) {
                     synchronized (this.lock) {
                        x.b var18 = null;

                        for (x.b var10 : this.bHg) {
                           if (var10.secretName.equals(var3.byY()) && var10.category.equals(var3.mq())) {
                              var18 = var10;
                              break;
                           }
                        }

                        if (var18 != null) {
                           x.b var20 = null;
                           if (var18.secretName.contains(" - ")) {
                              String[] var21 = var18.secretName.split(" - ");

                              for (x.b var12 : this.bHg) {
                                 if (var12.secretName.startsWith(var21[0]) && var12.secretName.endsWith("Entrance")) {
                                    var20 = var12;
                                    break;
                                 }
                              }
                           }

                           this.bHg.remove(var18);
                           if (var20 != null) {
                              this.bHg.remove(var20);
                           }

                           String var22 = WY.BLUE
                              + "§l[Parties] §3"
                              + LC.b(
                                 "{0} has collected the {1} secret! It has now been hidden from your mod.",
                                 "§b" + var6.getUsername() + "§3",
                                 "§b" + var3.byY() + "§3"
                              );
                           Xl var23 = net.badlion.clientcommon.util.ab.mp(var22);
                           Xu var24 = var23.ajw();
                           var24.f(WY.DARK_AQUA);
                           var23.c(var24);
                           db.minecraft.UP().f(var23);
                        }
                     }
                  } else {
                     this.bHq.add(var3);
                     String var7 = WY.BLUE
                        + "§l[Parties] §3"
                        + LC.b(
                           "{0} has collected the {1} secret in the {2} room! It will be hidden when you get there.",
                           "§b" + var6.getUsername() + "§3",
                           "§b" + var3.byY() + "§3",
                           "§b" + var3.byX() + "§3"
                        );
                     Xl var8 = net.badlion.clientcommon.util.ab.mp(var7);
                     Xu var9 = var8.ajw();
                     var9.f(WY.DARK_AQUA);
                     var8.c(var9);
                     db.minecraft.UP().f(var8);
                  }
               }
            }
         }
      }
   }

   private int[] a(x.b var1) {
      String var2 = var1.secretName;
      int[] var3;
      if (var2.charAt(1) == '/') {
         if (var2.charAt(3) == '/') {
            var3 = new int[]{0, 0, Character.getNumericValue(var2.charAt(4))};
         } else {
            var3 = new int[2];
         }

         var3[1] = Character.getNumericValue(var2.charAt(2));
      } else {
         var3 = new int[1];
      }

      var3[0] = Character.getNumericValue(var2.charAt(0));
      return var3;
   }

   public void gp(int var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         switch (var1) {
            case 0:
               if (this.bHk == null) {
                  var2.f(net.badlion.clientcommon.util.ab.mp("Not looking at block"));
                  return;
               }

               this.bHj = this.bHk;
               var2.f(net.badlion.clientcommon.util.ab.mp("Please provide room name"));
               break;
            case 1:
               var2.f(net.badlion.clientcommon.util.ab.mp("Please provide waypoint name"));
               break;
            case 2:
               var2.f(net.badlion.clientcommon.util.ab.mp("Please provide waypoint type"));
               break;
            case 3:
               this.a(this.bHn, this.bHl, this.bHm, this.bHj);
         }

         if (var1 == 3) {
            this.bHi = -1;
         } else {
            this.bHi = var1;
         }
      }
   }

   public void aTp() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         if (this.isEnabled() && this.bHg != null) {
            this.a(var1, Arrays.asList((Object[])x.c.values().clone()), 16.0, null);
         }
      }
   }

   protected void aTq() {
      synchronized (this.lock) {
         this.bHg = null;
         this.skyblockAddons.aCx().reset();
      }
   }

   public void aTr() {
      synchronized (this.lock) {
         this.bHq.clear();
         this.bHr.clear();
      }
   }

   private void aTs() {
      synchronized (this.lock) {
         if (this.bHu != null && this.bHu.aLL() != null && this.bHf != null) {
            String var2 = this.bHu.aLL();
            ArrayList var3 = new ArrayList();
            List var4 = this.bHf.get(var2);
            if (var4 != null) {
               var3.addAll(var4);
            }

            if (!var3.isEmpty()) {
               this.bHg = var3;
               if ((this.bHr.isEmpty() || this.bHq.isEmpty()) && this.skyblockAddons.dungeonSecretPartySupport.isTrue()) {
                  ArrayList var5 = new ArrayList();

                  for (x.b var7 : this.bHg) {
                     ArrayList var8 = new ArrayList();
                     var8.addAll(this.bHq);
                     var8.addAll(this.bHr);

                     for (aHS var10 : var8) {
                        if (Objects.equals(var2, var10.byX()) && var7.secretName.equals(var10.byY()) && var7.category.equals(var10.mq())) {
                           var5.add(var7);
                        }
                     }
                  }

                  ArrayList var14 = new ArrayList();

                  for (x.b var17 : var5) {
                     if (var17.secretName.contains(" - ")) {
                        String[] var19 = var17.secretName.split(" - ");

                        for (x.b var11 : this.bHg) {
                           if (var11.secretName.startsWith(var19[0]) && var11.secretName.endsWith("Entrance")) {
                              var14.add(var11);
                           }
                        }
                     }
                  }

                  var5.addAll(var14);
                  if (var5.size() > 0) {
                     this.bHg.removeAll(var5);
                     String var16 = WY.BLUE + "§l[Parties] §3" + LC.b("{0} secrets have already been collected in this room.", "§b" + var5.size() + "§3");
                     Xl var18 = net.badlion.clientcommon.util.ab.mp(var16);
                     Xu var20 = var18.ajw();
                     var20.f(WY.DARK_AQUA);
                     var18.c(var20);
                     db.minecraft.UP().f(var18);
                  }
               }
            }
         }
      }
   }

   private boolean U(Vg var1) {
      if (var1 != null && var1.aaM()) {
         VN var2 = var1.aaN().en("SkullOwner");
         if (var2 != null) {
            VN var3 = var2.en("Properties");
            if (var3 != null) {
               VO var4 = var3.n("textures", 10);
               if (var4 != null && var4.adA() > 0) {
                  for (int var5 = 0; var5 < var4.adA(); var5++) {
                     String var6 = var4.cY(var5).getString("Value");
                     if (var6 != null
                        && var6.equals(
                           "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjk2OTIzYWQyNDczMTAwMDdmNmFlNWQzMjZkODQ3YWQ1Mzg2NGNmMTZjMzU2NWExODFkYzhlNmIyMGJlMjM4NyJ9fX0="
                        )) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public void h(Vector3dc var1) {
      synchronized (this.lock) {
         if (this.isEnabled()) {
            if (this.bHu == null || this.bHu.aLL() == null || var1 == null) {
               return;
            }

            String var3 = this.bHu.aLL();
            Yc var4 = db.minecraft.kA();
            if (var4 == null) {
               return;
            }

            for (UI var7 : var4.e(var1.x() - 1.0, var1.y() - 3.0, var1.z() - 1.0, var1.x() + 1.0, var1.y() + 3.0, var1.z() + 1.0)) {
               if (var7.WL() && this.U(var7.XB())) {
                  if (this.fairysoulsFound.contains(var3)) {
                     this.a(var7, Collections.singletonList(x.c.FAIRYSOUL), 36.0, null);
                     return;
                  }

                  this.fairysoulsFound.add(var3);
                  db.getInstance().getModProfileManager().aoe();
                  return;
               }
            }
         }
      }
   }

   private HashMap<Xk, Integer> i(alH var1) {
      HashMap var2 = new HashMap();
      Yc var3 = db.minecraft.kA();
      if (var3 == null) {
         return var2;
      } else {
         ArrayList var4 = new ArrayList();

         for (net.badlion.a.ama var6 : var1.getComponents()) {
            var4.add(new Vector2i((int)var6.aMa(), (int)var6.aMb()));
         }

         if (!var4.isEmpty()) {
            for (Vector2i var12 : var4) {
               int var17 = akS.a(var3, var12.x, var12.y);
               int var7 = akS.b(var3, var12.x, var12.y);
               Xk var8 = db.minecraft.Vr().T(var12.x, var17, var12.y);
               Xk var9 = db.minecraft.Vr().T(var12.x + 32, var7, var12.y + 32);

               for (Xk var14 : db.minecraft.Vr().c(var8, var9)) {
                  XX var15 = db.minecraft.kA().k(var14);
                  if (var15 != null) {
                     XW var16 = var15.alW();
                     if (var16 != null && !var16.akK() && akS.btN.contains(akS.c(var15, var14))) {
                        var2.put(var14, akS.c(var15, var14));
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   public void C(Xk var1) {
      synchronized (this.lock) {
         if (this.isEnabled()) {
            Yc var3 = db.minecraft.kA();
            UP var4 = db.minecraft.UP();
            if (var3 == null || var4 == null) {
               return;
            }

            if (var1 == null || var3.k(var1) == null || this.bHu == null) {
               return;
            }

            Vg var5 = var4.YF().cJ(0);
            if (!var5.isEmpty() && WY.getTextWithoutFormattingCodes(var5.getDisplayName()).startsWith("Haunt")) {
               return;
            }

            XW var6 = var3.k(var1).alW();
            if (var6.akD().a(bHa)) {
               this.a(null, Collections.singletonList(x.c.LEVER), 25.0, var1);
            } else if ((var6.akD().a(bGY) || var6.akD().a(bGZ) || var6.aad()) && this.bHu.aLL() != null && this.bHg != null && !this.bHg.isEmpty()) {
               this.a(null, Arrays.asList(x.c.CHEST, x.c.WITHER, x.c.FAIRYSOUL), 0.0, var1);
            } else {
               this.bHo = true;
               this.bHp = var1;
            }
         }
      }
   }

   public void render() {
      synchronized (this.lock) {
         Yc var2 = db.minecraft.kA();
         if (var2 != null && this.bHg != null && this.bHu != null && this.bHu.aLP() != null) {
            db.iW.aes();
            db.iW.aen();
            db.iW.dM(false);
            if (this.skyblockAddons.dungeonSecretDisplayBeamThroughWalls.isTrue()) {
               db.iW.adX();
            }

            db.iW.adT();
            db.iW.adZ();
            db.iW.aW(770, 771);
            Vector3d var3 = bi.l(db.ja.afe());
            db.iW.b(var3.negate());
            Wf var4 = db.ja;
            boolean var5 = this.skyblockAddons.customDungeonWaypointColors.getValue();

            for (x.b var7 : this.bHg) {
               if (var7.secretType == null) {
                  var7.secretType = x.c.valueOf(var7.category.toUpperCase(Locale.ROOT));
               }

               if (var7.secretType == x.c.FAIRYSOUL || this.bHu.aLJ() != this.bHu.aLI()) {
                  int[] var8 = this.bHu.af(var7.x, var7.y, var7.z);
                  Xk var9 = db.minecraft.Vr().T(var8[0], var8[1], var8[2]);
                  ass var10 = this.a(var7.secretType, var9);
                  if (var10 == null) {
                     return;
                  }

                  x.c var11 = var7.secretType;
                  if (!var7.category.equals("fairysoul")
                     || !this.skyblockAddons.dungeonSecretDisplayFairysouls.isFalse()
                        && (!this.skyblockAddons.dungeonSecretDisplayHideClaimedFairysouls.isTrue() || !this.fairysoulsFound.contains(this.bHu.aLL()))) {
                     aCN var12 = new aCN();
                     if (!var5) {
                        var12.setColor(var7.secretType.color);
                     } else {
                        int var13 = this.a(var7)[0];
                        boolean var14 = false;

                        for (x.d var16 : this.skyblockAddons.customDungeonWaypointColorList) {
                           if (var16.isEnabled() && var16.secretNumber == var13) {
                              var12 = var16.color;
                              var14 = true;
                              break;
                           }
                        }

                        if (!var14) {
                           var12.setColor(var7.secretType.color);
                        }
                     }

                     if (var9 != null
                        && (!this.skyblockAddons.dungeonSecretWaypointsHideEntrance.getValue() || var7.secretType != x.c.ENTRANCE)
                        && (!this.skyblockAddons.dungeonSecretWaypointsHideLever.getValue() || var7.secretType != x.c.LEVER)
                        && (!this.skyblockAddons.dungeonSecretWaypointsHideSuperboom.getValue() || var7.secretType != x.c.SUPERBOOM)) {
                        if (var7.category != null && this.skyblockAddons.dungeonSecretDisplayBeam.getValue()) {
                           if (!this.skyblockAddons.dungeonSecretWaypointsBeacon.getValue()) {
                              this.a(var4, var9, var11, var12);
                           }

                           this.a(var4, var10, var12);
                        }

                        if (this.skyblockAddons.dungeonSecretDisplayName.getValue()) {
                           this.a(var7, var9);
                        }
                     }
                  }
               }
            }

            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aea();
            db.iW.adT();
            db.iW.aem();
            db.iW.dM(true);
            db.iW.adY();
            db.iW.aet();
         }
      }
   }

   private void a(x.b var1, Xk var2) {
      Vw var9 = db.minecraft.getRenderManager();
      double var3 = var2.getX();
      double var5 = var2.getY();
      double var7 = var2.getZ();
      double var10 = var2.getX() - var9.acs();
      double var12 = var2.getY() - var9.act();
      double var14 = var2.getZ() - var9.acu();
      double var16 = Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14);
      String var18 = var1.secretName + " [" + (int)var16 + "m]";
      double var19 = db.minecraft.getGameSettings().agq() * 12.0;
      if (var16 > var19) {
         var16 = var19;
      }

      float var21 = ((float)var16 * 0.1F + 1.0F) * 0.0266F;
      int var22 = db.badlionFontRenderer.a(var18, 10.0F, net.badlion.clientcommon.util.h.a.TITLE) / 2;
      float var23 = -var9.getPlayerViewY();
      float var24 = var9.getPlayerViewX();
      float var25 = 180.0F;
      if (db.getInstance().fr().is1_14AndUp() && db.minecraft.getGameSettings().ahf() == 2) {
         var24 -= 180.0F;
         var25 = 0.0F;
      }

      db.iW.aes();
      db.iW.s((float)var3, (float)var5 + 0.5F, (float)var7);
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      }

      db.iW.A(var23, 0.0F, 1.0F, 0.0F);
      db.iW.A(var24, 1.0F, 0.0F, 0.0F);
      db.iW.A(var25, 0.0F, 0.0F, 1.0F);
      db.iW.r(var21, var21, var21);
      db.iW.dM(false);
      db.iW.adY();
      if (var16 < var19) {
         db.iW.dM(true);
      }

      ais var26 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      aCN var27 = var26.dungeonSecretTextColor;
      aCN var28 = var26.dungeonSecretBGColor;
      db.iW.aek();
      db.iW.L(1.0F, 3.0F);
      db.iY.f(-var22 - 2, -2, var22 + 2, 9, var28.brc());
      db.iW.L(1.0F, 1.0F);
      db.iY.f(-var22 - 1, -1, var22 + 1, 8, net.badlion.clientcommon.util.W.S(38, 0, 0, 0));
      db.iW.adX();
      db.iW.dM(false);
      db.iW.L(1.0F, 7.0F);
      db.iY.f(-var22 - 2, -2, var22 + 2, 9, net.badlion.clientcommon.util.W.S(40, var28.Ay().getRed(), var28.Ay().getGreen(), var28.Ay().getBlue()));
      db.iW.L(1.0F, 5.0F);
      db.iY.f(-var22 - 1, -1, var22 + 1, 8, net.badlion.clientcommon.util.W.S(38, 0, 0, 0));
      db.iW.ael();
      db.iW.aem();
      db.iW.color(var28.Ay().getRed(), var28.Ay().getGreen(), var28.Ay().getBlue(), var28.Ay().getAlpha());
      db.badlionFontRenderer.a(-var22, -2.0F, var18, 10.0F, net.badlion.clientcommon.util.h.a.TITLE, var27);
      db.iW.adY();
      db.badlionFontRenderer.a(-var22, -2.0F, var18, 10.0F, net.badlion.clientcommon.util.h.a.TITLE, var27);
      db.iW.dM(true);
      db.iW.adZ();
      if (this.skyblockAddons.dungeonSecretDisplayBeamThroughWalls.isTrue()) {
         db.iW.adX();
      }

      db.iW.dM(true);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
   }

   private void a(Wf var1, Xk var2, x.c var3, aCN var4) {
      Yc var5 = db.minecraft.kA();
      if (var5 != null) {
         int var6 = 255 - (int)Math.ceil(var2.getY());
         double var7 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
         double var9 = XG.x(-var7 * 0.2 - XG.w(-var7 * 0.1));
         double var11 = -1.0 + var9;
         double var13 = var6 + var11;
         var4.dL(this.skyblockAddons.dungeonSecretWaypointsOpacity.floatValue());
         db.minecraft.UM().q(bnJ);
         XX var15 = var5.k(var2);
         double var16 = 0.0;
         if (this.skyblockAddons.dungeonSecretDisplayBetterFit.isTrue() && var3 != x.c.LEVER) {
            if (var15.alW().akX() && var15.alX() != null && var15.alX().equals(net.badlion.clientcommon.util.au.BOTTOM)) {
               var16 = 0.5;
            } else {
               var16 = var15.alW().f(var15, var5, var2);
            }
         }

         var1.a(7, Wf.a.POSITION_TEX_COLOR);
         var1.A(var2.getX() + 0.2, var2.getY() + 1 - var16, var2.getZ() + 0.2).b(1.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.2)
            .b(1.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.2)
            .b(0.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.8, var2.getY() + 1 - var16, var2.getZ() + 0.2).b(0.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.8, var2.getY() + 1 - var16, var2.getZ() + 0.8).b(1.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.8)
            .b(1.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.8)
            .b(0.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.2, var2.getY() + 1 - var16, var2.getZ() + 0.8).b(0.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.8, var2.getY() + 1 - var16, var2.getZ() + 0.2).b(1.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.2)
            .b(1.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.8, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.8)
            .b(0.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.8, var2.getY() + 1 - var16, var2.getZ() + 0.8).b(0.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.2, var2.getY() + 1 - var16, var2.getZ() + 0.8).b(1.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.8)
            .b(1.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.2, (double)(var2.getY() + 1) + var6, var2.getZ() + 0.2)
            .b(0.0, var11)
            .B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha())
            .endVertex();
         var1.A(var2.getX() + 0.2, var2.getY() + 1 - var16, var2.getZ() + 0.2).b(0.0, var13).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
         var1.RH();
      }
   }

   private void a(Wf var1, ass var2, aCN var3) {
      if (var2 != null) {
         if (this.skyblockAddons.dungeonSecretWaypointsOutLines.getValue()) {
            db.iW.ci(3.0F);
            var1.a(1, Wf.a.POSITION_COLOR);
            var1.A(var2.minX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.maxX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.minX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.maxX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.minX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.maxX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.minX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
            var1.A(var2.maxX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         } else {
            var1.a(7, Wf.a.POSITION_COLOR);
         }

         var1.A(var2.maxX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.maxX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.minY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.minY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.maxY, var2.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.A(var2.minX, var2.maxY, var2.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
         var1.RH();
      }
   }

   private void a(Set<Xk> var1, List<Xk> var2, Xk var3) {
      Yc var4 = db.minecraft.kA();
      if (var4 != null) {
         if (var1.add(var3)) {
            String var5 = var4.k(var3).alW().akY();
            if (bHb.contains(var5)) {
               var2.add(var3);
               this.a(var1, var2, var3.a(Xe.UP, 1));
               this.a(var1, var2, var3.a(Xe.DOWN, 1));
               this.a(var1, var2, var3.a(Xe.EAST, 1));
               this.a(var1, var2, var3.a(Xe.WEST, 1));
               this.a(var1, var2, var3.a(Xe.NORTH, 1));
               this.a(var1, var2, var3.a(Xe.SOUTH, 1));
            }
         }
      }
   }

   private List<x.b> aTt() {
      ArrayList var1 = new ArrayList();
      if (this.bHg != null) {
         for (x.b var3 : this.bHg) {
            if (var3.secretType == x.c.BAT && !this.bHq.contains(var3) && !this.bHr.contains(var3)) {
               var1.add(var3);
            }
         }
      }

      return var1;
   }

   private ass a(x.c var1, Xk var2) {
      Yc var3 = db.minecraft.kA();
      if (var3 == null) {
         return null;
      } else {
         double var4 = 0.0;
         double var6 = 0.0;
         double var8 = 0.0;
         double var10 = 1.0;
         double var12 = 1.0;
         double var14 = 1.0;
         if (var1 == x.c.SUPERBOOM && this.skyblockAddons.dungeonSecretDisplayHighlightWholeCrypt.isTrue()) {
            HashSet var16 = new HashSet();
            ArrayList var17 = new ArrayList();

            try {
               this.a(var16, var17, var2);
            } catch (StackOverflowError var23) {
            }

            for (Xk var19 : var17) {
               int var20 = var19.getX() - var2.getX();
               int var21 = var19.getY() - var2.getY();
               int var22 = var19.getZ() - var2.getZ();
               var4 = Math.min(var4, (double)var20);
               var6 = Math.min(var6, (double)var21);
               var8 = Math.min(var8, (double)var22);
               var10 = Math.max(var10, (double)(var20 + 1));
               var12 = Math.max(var12, (double)(var21 + 1));
               var14 = Math.max(var14, (double)(var22 + 1));
            }

            if (var4 != 0.0 && var6 != 0.0 && var8 != 0.0 && var10 != 1.0 && var12 != 1.0 && var14 != 1.0) {
               return new ass(var2.getX() + var4, var2.getY() + var6, var2.getZ() + var8, var2.getX() + var10, var2.getY() + var12, var2.getZ() + var14)
                  .W(0.002F, 0.002F, 0.002F);
            }
         }

         XX var24 = var3.k(var2);
         if (this.skyblockAddons.dungeonSecretDisplayBetterFit.isTrue()) {
            if (var24.alW().akX()) {
               net.badlion.clientcommon.util.au var25 = var24.alX();
               if (var25 != null) {
                  switch (var25) {
                     case TOP:
                        var6 = 0.5;
                        break;
                     case BOTTOM:
                        var6 = 0.0;
                        var12 = 0.5;
                        break;
                     case DOUBLE:
                        var6 = 0.0;
                  }
               }
            } else {
               var12 = var24.alW().f(var24, var3, var2);
               var6 = var24.alW().c(var24, var3, var2);
            }

            var4 = var24.alW().b(var24, var3, var2);
            var10 = var24.alW().e(var24, var3, var2);
            var8 = var24.alW().d(var24, var3, var2);
            var14 = var24.alW().g(var24, var3, var2);
         }

         return new ass(var2.getX() + var4, var2.getY() + var6, var2.getZ() + var8, var2.getX() + var10, var2.getY() + var12, var2.getZ() + var14)
            .W(0.002F, 0.002F, 0.002F);
      }
   }

   public void aTu() {
      this.aTp();
   }

   private static enum a {
      DARK_RED(-1434451968),
      ORANGE(-1426750927),
      LIME(-1430261947),
      LIGHT_GREEN(-1431633981),
      LIGHT_BLUE(-1438460684),
      DARK_BLUE(-1438424104),
      LIGHT_PINK(-1426407724),
      PURPLE(-1433329996),
      DARK_PINK(-1427098906),
      WHITE(-1426063361);

      private final int color;

      private a(int var3) {
         this.color = var3;
      }
   }

   @aBN
   private static class b {
      public String secretName;
      public String category;
      public int x;
      public int y;
      public int z;
      private transient x.c secretType;

      public b(String var1, String var2, int var3, int var4, int var5) {
         this.secretName = var1;
         this.category = var2;
         this.x = var3;
         this.y = var4;
         this.z = var5;
         this.secretType = null;
      }
   }

   public static enum c {
      LEVER("lever", 1358907648),
      CHEST("chest", 1342636287),
      FAIRYSOUL("fairysoul", 1358889138),
      ITEM("item", 1342201343),
      SUPERBOOM("superboom", 1358888960),
      WITHER("wither", 1342177280),
      BAT("bat", 1352532223),
      ENTRANCE("entrance", 1357446912),
      PUZZLE("puzzle", 1342636287);

      private final String name;
      private final int color;

      private c(String var3, int var4) {
         this.name = var3;
         this.color = var4;
      }

      public int getColor() {
         return this.color;
      }

      private static x.c getType(String var0) {
         try {
            return valueOf(var0);
         } catch (IllegalArgumentException var2) {
            x.LOGGER.debug(var2.getMessage());
            return ENTRANCE;
         }
      }
   }

   @aBN
   public static class d extends aHe {
      public int secretNumber;
      public aCN color;
      public x.c type;

      public d(int var1, x.c var2) {
         super(null, true);
         this.secretNumber = var1;
         this.type = var2;
         this.color = new aCN(x.a.values()[this.secretNumber % 10].color);
      }

      public x.c aTv() {
         return this.type;
      }

      public void o(aCN var1) {
         this.color = var1;
      }

      public void a(x.c var1) {
         this.type = var1;
      }

      public void gq(int var1) {
         this.secretNumber = var1;
      }

      @Override
      public String apv() {
         return this.type == null ? LC.b("Waypoint") : LC.b("Waypoint") + "-" + this.secretNumber;
      }
   }
}
