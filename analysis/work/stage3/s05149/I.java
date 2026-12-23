package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.XG;
import net.badlion.a.XH;
import net.badlion.a.XX;
import net.badlion.a.Yc;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aKA;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.amR;
import net.badlion.a.aoU;
import net.badlion.a.aoV;
import net.badlion.a.aoW;
import net.badlion.a.asA;
import net.badlion.a.asr;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.axJ;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.fP;
import net.badlion.a.fR;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.codec.binary.Base64;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class I extends aiP {
   public static boolean bnT = false;
   public static final Map<String, Integer> bnU = new HashMap<>();
   private static final Pattern bnV = Pattern.compile(
      "(?<type>Tarantula Broodfather|Revenant Horror|Sven Packmaster|Voidgloom Seraph|Inferno Demonlord|Riftstalker Bloodfiend) (?<level>[IV]+)"
   );
   private static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!§\\[\\]❤]");
   public static final aCN bnW = new aCN(-1);
   private static final List<String> bnX = Arrays.asList("CRYSTAL", "ASHEN", "SPIRIT", "AURIC", "IMMUNE");
   private final List<amR> bnY = new ArrayList<>();
   private final aoW bnZ = new aoW();
   private boolean boa = false;
   private long bob = -1L;
   private long boc = -1L;
   private long bod = -1L;
   private long boe = -1L;
   private long bof = -1L;
   private aoU bog;
   private String boh;
   private final List<I.d> boi = new ArrayList<>();
   private final List<I.e> boj = new ArrayList<>();
   private final Set<Integer> bok = new HashSet<>();
   private final List<I.a> bol = new ArrayList<>();
   private final List<I.b> bom = new ArrayList<>();
   private final Map<Integer, aCN> bon = new HashMap<>();
   private UI boo = null;
   private UI bop = null;
   private boolean boq = false;
   private long bor = 0L;
   @aiG
   private final ajZ.a bos = new ajZ.a().aHW().aHZ().hq("SLAYER QUEST STARTED!").a((var1, var2) -> this.boc = System.currentTimeMillis());
   @aiG
   private final ajZ.a bot = new ajZ.a()
      .aHW()
      .aHZ()
      .ab(Arrays.asList("SLAYER QUEST COMPLETE!", "NICE! SLAYER BOSS SLAIN!"))
      .a((var0, var1) -> ais.bhX.d(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.SLAYER_BOSS));
   @aiG
   private final ajZ.a bou = new ajZ.a()
      .aHW()
      .aHZ()
      .hq("Your Slayer Quest has been cancelled!")
      .a((var0, var1) -> ais.bhX.d(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.SLAYER_BOSS));
   @aiG
   private final ajZ.a bov = new ajZ.a().aHW().aHZ().hq("SLAYER QUEST FAILED!").a((var1, var2) -> {
      ais.bhX.d(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.SLAYER_BOSS);
      this.aGL();
   });
   @aiG
   private final ajZ.a bow = new ajZ.a().aHW().aHZ().b(Pattern.compile("(?<slayerType>[A-Za-z]+) Slayer LVL \\d - .+")).a((var1, var2) -> {
      this.hf(var2.group("slayerType"));
      this.boa = true;
   });
   @aiG
   private final ajZ.a boy = new ajZ.a()
      .aHW()
      .aHZ()
      .b(Pattern.compile("(?<slayerType>[A-Za-z]+) Slayer LVL (?<slayerLvl>([0-9.,]*)) - Next LVL in (?<amount>([0-9.,]*)) XP!"))
      .a((var1, var2) -> {
         if (ais.bhF.boa) {
            this.boa = false;
         } else {
            this.hf(var2.group("slayerType"));
         }
      });

   @aiK(
      aDT = 5
   )
   private void aGH() {
      this.update();
      this.bog = null;
      this.boq = false;
      boolean var1 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         Wy var3 = var2.YV();
         Wx var4 = var3.dr(1);
         if (var4 != null) {
            for (Ww var7 : var3.a(var4)) {
               String var8 = var7.getPlayerName();
               if (var8 != null && !var8.startsWith("#")) {
                  Wz var9 = var3.eq(var8);
                  String var10 = WY.getTextWithoutFormattingCodes(var9 == null ? var8 : var9.bd(var1 ? "" : var7.agh()));
                  String var11 = ALPHA_NUMERIC_PATTERN.matcher(var10).replaceAll("");
                  Matcher var12 = bnV.matcher(var11);
                  if (var12.matches()) {
                     String var13 = var12.group("type");
                     switch (var13) {
                        case "Revenant Horror":
                           this.bog = aoU.REVENANT;
                           break;
                        case "Tarantula Broodfather":
                           this.bog = aoU.TARANTULA;
                           break;
                        case "Sven Packmaster":
                           this.bog = aoU.SVEN;
                           break;
                        case "Voidgloom Seraph":
                           this.bog = aoU.VOIDGLOOM;
                           break;
                        case "Inferno Demonlord":
                           this.bog = aoU.INFERNO_DEMONLORD;
                           break;
                        case "Riftstalker Bloodfiend":
                           this.bog = aoU.RIFTSTALKER_BLOODFIEND;
                     }

                     this.boh = var12.group("level");
                  }

                  if ("Slay the boss!".equals(var11)) {
                     this.boq = true;
                  }
               }
            }
         }
      }

      if (this.bog != null && this.boq) {
         this.aGI();
      } else {
         this.boo = null;
         this.bop = null;
      }
   }

   private void aGI() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         String var2 = asA.bbc();

         for (UI var4 : db.minecraft.kA().getEntities()) {
            if (var4.WL() && var4.WM()) {
               String var5 = WY.getTextWithoutFormattingCodes(var4.WN());
               if (var5.startsWith("Spawned by: ")) {
                  String var6 = var5.split(": ")[1];
                  if (var6.equals(var2)) {
                     this.bop = var4;
                     double var7 = var4.lO() - 0.5;
                     double var9 = var4.lP() - 6.0;
                     double var11 = var4.lQ() - 0.5;
                     double var13 = 1.0;
                     double var15 = 5.0;
                     UI var17 = null;
                     double var18 = 100.0;

                     for (UI var21 : db.minecraft.kA().e(var7, var9, var11, var7 + var13, var9 + var15, var11 + var13)) {
                        switch (this.bog) {
                           case REVENANT:
                              if (!var21.Xf()) {
                                 return;
                              }
                              break;
                           case TARANTULA:
                              if (!var21.Xm() && !var21.Xn()) {
                                 return;
                              }
                              break;
                           case SVEN:
                              if (!var21.Xl()) {
                                 return;
                              }
                              break;
                           case VOIDGLOOM:
                              if (!var21.Xk()) {
                                 return;
                              }
                              break;
                           case INFERNO_DEMONLORD:
                              if (!var21.WQ()) {
                                 return;
                              }
                              break;
                           case RIFTSTALKER_BLOODFIEND:
                              if (!var21.Wz() || var21.lb()) {
                                 return;
                              }
                        }

                        double var22 = var21.f(var4);
                        if (var22 < var18) {
                           var18 = var22;
                           var17 = var21;
                        }
                     }

                     if (var17 != null) {
                        this.boo = var17;
                     }
                  }
               }
            }
         }
      }
   }

   public aoU aGJ() {
      return this.bog;
   }

   public String aGK() {
      return this.boh;
   }

   private void hf(String var1) {
      aoU var2 = aoU.fromMobType(var1);
      if (var2 != null) {
         aoV var3 = ais.bhq.aFe().slayerData;
         this.bob = System.currentTimeMillis();
         if (this.boc != -1L && this.boh != null) {
            double var4 = 1.0;
            if (ais.bhL.a(net.badlion.a.amy.c.SLAYER_EXP_BUFF)) {
               var4 += 0.25;
            }

            db.getInstance().getActiveModProfile().getSkyblockAddons().aDu().a(var2, var4 * bnU.get(this.boh).intValue());
         }

         this.bod = -1L;
         this.boc = -1L;
         this.boe = -1L;
         this.bof = -1L;
         this.boh = null;
         this.a(var3.aSp(), var2, 1);
         var3.a(var2);
         ais.bhq.save();
      }
   }

   private void aGL() {
      this.bod = -1L;
      this.boc = -1L;
      this.boh = null;
   }

   public void W(List<amR> var1) {
      this.bnY.removeIf(var0 -> var0.aOz() > 1000L);
      this.bnY.addAll(var1);
      aoV var2 = ais.bhq.aFe().slayerData;
      if (var2.aSr() != null && this.bob != -1L && System.currentTimeMillis() - this.bob <= 30000L) {
         Map var3 = var2.aSq();

         for (amR var5 : this.bnY) {
            if (var5.aOy() >= 1 && var5.aOx() != null) {
               String var6 = var5.aOx().getString("id");

               for (ast var10 : var2.aSr().getDrops()) {
                  if (var10.getSkyblockID().equals(var6)) {
                     if (var10.getExtraId() != null) {
                        switch (var6) {
                           case "RUNE":
                              VN var17 = var5.aOx().en("runes");
                              Set var19 = var17.ady();
                              if (var19.isEmpty() || !var10.getExtraId().equals(var19.iterator().next())) {
                                 continue;
                              }
                              break;
                           case "ENCHANTED_BOOK":
                              VN var16 = var5.aOx().en("enchantments");
                              if (var16 != null) {
                                 Set var18 = var16.ady();
                                 if (var18.size() == 1) {
                                    String var20 = (String)var18.iterator().next();
                                    var20 = var20 + ";" + var16.ek(var20);
                                    if (!var20.equals(var10.getExtraId())) {
                                       continue;
                                    }
                                 }
                              }
                              break;
                           case "POTION":
                              VO var13 = var5.aOx().n("effects", 10);
                              if (var13 != null && var13.adA() == 1) {
                                 VN var14 = var13.cY(0);
                                 String var15 = var14.getString("effect") + ";" + var14.ek("level");
                                 if (!var15.equals(var10.getExtraId())) {
                                    continue;
                                 }
                              }
                        }
                     }

                     this.a(var3, var10, var5.aOy());
                  }
               }
            }
         }

         ais.bhq.save();
         this.bnY.clear();
      }
   }

   private void update() {
      this.bnZ.update();
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd()) {
         long var25 = System.currentTimeMillis() - 15000L;
         Iterator var28 = this.boi.iterator();

         while (var28.hasNext()) {
            I.d var30 = (I.d)var28.next();
            boolean var32 = var30.time < var25 || var30.qw.isDead();
            if (!var32 && !var30.boH.isEmpty()) {
               Iterator var35 = var30.boH.iterator();

               while (var35.hasNext()) {
                  Vector3i var38 = ((I.c)var35.next()).boC;
                  XX var41 = db.minecraft.kA().k(db.minecraft.Vr().T(var38.x, var38.y, var38.z));
                  if (!var41.alW().aax()) {
                     var35.remove();
                  }
               }
            }

            if (var32) {
               var28.remove();
            }
         }

         this.boj.removeIf(var2x -> var2x.time < var25 || var2x.qw.isDead());
         Yc var29 = db.minecraft.kA();
         if (var29 == null) {
            return;
         }

         boolean var31 = var1.alertVoidgloomSkull.isTrue();

         for (UI var36 : var29.getEntities()) {
            if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd() && var36.WL() && var36.f(db.minecraft.UP()) < 100.0) {
               Vg var39 = ((UO)var36).cI(4);
               if (!var39.isEmpty() && var39.aaM()) {
                  VN var42 = var39.aaN();
                  if (var42 != null) {
                     String var44 = null;
                     if (db.getInstance().fr().is1_20_6AndUp()) {
                        if (var42.ej("components") && var42.en("components").ej("minecraft:profile")) {
                           VN var46 = var42.en("components").en("minecraft:profile");
                           if (var46.ej("properties")) {
                              VO var48 = var46.em("properties");
                              if (var48.adA() == 0) {
                                 continue;
                              }

                              var44 = var48.cY(0).getString("value");
                           }
                        }
                     } else if (var42.ej("SkullOwner")) {
                        var44 = var42.en("SkullOwner").en("Properties").n("textures", 10).cY(0).getString("Value");
                     }

                     if (var44 != null) {
                        var44 = new String(Base64.decodeBase64(var44));
                        if (var44.contains("eb07594e2df273921a77c101d0bfdfa1115abed5b9b2029eb496ceba9bdbb4b3")) {
                           if (var1.voidgloomSkullHighlight.isTrue()) {
                              ais.bhF.v(var36);
                           }

                           if (var31 && ais.bha.aFA() == null) {
                              ais.bha.a(u.b.VOIDGLOOM_SKULL, System.currentTimeMillis());
                              db.minecraft.UP().b("random.pop", 1.0F, 1.0F);
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         Iterator var2 = this.bol.iterator();

         while (var2.hasNext()) {
            I.a var3 = (I.a)var2.next();
            if (var3.aGZ()) {
               var2.remove();
            }
         }

         var2 = this.bom.iterator();

         while (var2.hasNext()) {
            I.b var26 = (I.b)var2.next();
            if (var26.aGZ()) {
               var2.remove();
            }
         }

         Yc var24 = db.minecraft.kA();
         UP var27 = db.minecraft.UP();
         if (var24 != null && var27 != null) {
            Iterator var4 = this.bok.iterator();

            while (var4.hasNext()) {
               int var5 = (Integer)var4.next();
               UI var6 = var24.ea(var5);
               if (var6 != null && !var6.isDead() && !(var6.f(var27) > 1600.0)) {
                  if (var1.colorBlazeSlayer.isTrue()) {
                     for (UI var9 : var6.kA().e(var6.lO() - 3.0, var6.lP() - 1.0, var6.lQ() - 3.0, var6.lO() + 3.0, var6.lP() + 3.0, var6.lQ() + 3.0)) {
                        if (var9.WL() && var9.WM()) {
                           String var10 = WY.getTextWithoutFormattingCodes(var9.WN().split(" ")[0]);
                           if (bnX.contains(var10)) {
                              switch (var10) {
                                 case "CRYSTAL":
                                    this.bon.put(var5, WY.AQUA.getModColor());
                                    break;
                                 case "ASHEN":
                                    this.bon.put(var5, WY.GRAY.getModColor());
                                    break;
                                 case "SPIRIT":
                                    this.bon.put(var5, WY.WHITE.getModColor());
                                    break;
                                 case "AURIC":
                                    this.bon.put(var5, WY.YELLOW.getModColor());
                                    break;
                                 case "IMMUNE":
                                    this.bon.remove(var5);
                              }
                           }
                        }
                     }
                  }

                  int var34 = XG.w(var6.lO());
                  int var37 = XG.w(var6.lP());
                  int var40 = XG.w(var6.lQ());
                  byte var43 = 10;
                  byte var11 = 3;
                  int var47 = var43 * 2;
                  int var13 = var11 + 1;
                  Vector3i var14 = new Vector3i();
                  HashSet var15 = new HashSet();
                  if (this.boo != null && !this.boo.zM()) {
                     for (int var16 = 0; var16 < var47; var16++) {
                        for (int var17 = 0; var17 < var13; var17++) {
                           label196:
                           for (int var18 = 0; var18 < var47; var18++) {
                              var14.set(var34 - var43 + var16, var37 - var11 + var17, var40 - var43 + var18);
                              if (var15.add(var14.hashCode())) {
                                 XX var19 = db.minecraft.kA().k(db.minecraft.Vr().T(var14.x, var14.y, var14.z));
                                 if (var19.alW().alb()) {
                                    ArrayList var20 = new ArrayList();
                                    var20.add(new Vector3i(var14.x, var14.y, var14.z));
                                    this.a(var20, var14.x + 1, var14.y, var14.z, var15, var14);
                                    this.a(var20, var14.x - 1, var14.y, var14.z, var15, var14);
                                    this.a(var20, var14.x, var14.y, var14.z + 1, var15, var14);
                                    this.a(var20, var14.x, var14.y, var14.z - 1, var15, var14);
                                    if (var20.size() >= 4) {
                                       for (I.b var22 : this.bom) {
                                          if (var22.boB.equals(var20)) {
                                             continue label196;
                                          }
                                       }

                                       this.bom.add(new I.b(var5, var20, null));
                                       if (var1.alertFirePit.isTrue()) {
                                          ais.bha.a(u.b.FIRE_PIT_ALERT, System.currentTimeMillis());
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  var4.remove();
               }
            }
         } else {
            this.bok.clear();
            this.bon.clear();
         }
      }
   }

   private void a(List<Vector3i> var1, int var2, int var3, int var4, Set<Integer> var5, Vector3i var6) {
      if (var1.size() <= 10) {
         var6.set(var2, var3, var4);
         if (var5.add(var6.hashCode())) {
            XX var7 = db.minecraft.kA().k(db.minecraft.Vr().T(var2, var3, var4));
            if (var7.alW().alb()) {
               var1.add(new Vector3i(var2, var3, var4));
               this.a(var1, var2 + 1, var3, var4, var5, var6);
               this.a(var1, var2 - 1, var3, var4, var5, var6);
               this.a(var1, var2, var3, var4 + 1, var5, var6);
               this.a(var1, var2, var3, var4 - 1, var5, var6);
            }
         }
      }
   }

   @aiG
   private void b(fY var1) {
      asw var2 = asw.getCurrentLocation();
      if (var2 != null) {
         ais var3 = aiP.getSkyblockAddons();
         float var4 = var1.lY();
         this.bnZ.cZ(var4);
         boolean var5;
         if (var2.isInEnd()) {
            var5 = !this.boj.isEmpty();
            if (!var5) {
               for (I.d var7 : this.boi) {
                  if (!var7.boH.isEmpty()) {
                     var5 = true;
                     break;
                  }
               }
            }

            if (this.bor != 0L) {
               var5 = true;
            }
         } else if (var2.isInNether()) {
            var5 = !this.bol.isEmpty() || !this.bom.isEmpty();
         } else {
            var5 = false;
         }

         if (var5) {
            if (var3.voidgloomBeaconHighlight.isTrue() && !this.boi.isEmpty()) {
               HashSet var23 = new HashSet();

               for (I.d var8 : this.boi) {
                  for (I.c var10 : var8.aHc()) {
                     if (var23.add(var10)) {
                        Vector3i var11 = var10.boC;
                        ci.a(var11, var3.voidgloomBeaconColor, true, false, var4);
                     }
                  }
               }
            }

            if (var3.voidgloomSkullHighlight.isTrue() && !this.boj.isEmpty()) {
               for (I.e var31 : this.boj) {
                  double var37 = var31.qw.lO() - 0.5;
                  double var47 = var31.qw.lP() + 0.5;
                  double var12 = var31.qw.lQ() - 0.5;
                  ci.a(var37, var47, var12, 1.0, 1.0, 1.0, var3.voidgloomSkullColor, true, false, var4);
               }
            }

            if (var3.voidgloomBeaconTimer.isTrue()) {
               HashSet var25 = new HashSet();

               for (I.d var38 : this.boi) {
                  for (I.c var48 : var38.aHc()) {
                     if (var25.add(var48)) {
                        Vector3i var50 = var48.boC;
                        double var52 = var50.x + 0.5;
                        double var14 = var50.y + 1.2;
                        double var16 = var50.z + 0.5;
                        long var18 = 5000L - (System.currentTimeMillis() - var48.boD);
                        if (var18 > 0L) {
                           long var20 = var18 / 10L % 100L;
                           String var22 = var18 / 1000L + "." + (var20 < 10L ? "0" : "") + var20;
                           ci.a(var52, var14 + 0.5, var16, var22, false, true, false, true, var4);
                        }
                     }
                  }
               }
            }

            if (var3.firePillarHighlight.isTrue() && !this.bol.isEmpty()) {
               for (I.a var33 : this.bol) {
                  for (Vector3i var43 : var33.boB) {
                     ci.a(var43, var3.firePillarHighlightColor, true, false, var4);
                  }
               }
            }

            if (var3.firePitHighlight.isTrue() && !this.bom.isEmpty()) {
               for (I.b var34 : this.bom) {
                  for (Vector3i var44 : var34.boB) {
                     ci.a(var44, var3.firePitHighlightColor, true, false, var4);
                  }
               }
            }

            if (var3.voidgloomBeaconBeam.isTrue()) {
               HashSet var28 = new HashSet();

               for (I.d var41 : this.boi) {
                  for (I.c var49 : var41.aHc()) {
                     if (var28.add(var49)) {
                        this.a(var49, var3.voidgloomBeaconColor, var3.voidgloomBeaconBeamMode);
                     }
                  }
               }
            }

            if (this.bor != 0L && this.boo != null && var3.showVoidgloomLazerTimer.isTrue()) {
               String var29 = String.format("§a§lLazer: §c§l%.2f", 8.2 - (System.currentTimeMillis() - this.bor) / 1000.0);
               double var36 = this.boo.lO();
               double var46 = this.boo.lP() + 1.2;
               double var51 = this.boo.lQ();
               ci.a(var36, var46, var51, var29, false, true, false, var4);
            }
         }
      }
   }

   private <K> void a(Map<K, Integer> var1, K var2, int var3) {
      var1.put(var2, var1.computeIfAbsent(var2, var0 -> 0) + var3);
   }

   public void b(UI var1, double var2, double var4, double var6) {
      I.d var8 = this.boi.stream().filter(var1x -> var1 == var1x.qw).findFirst().orElse(null);
      if (var8 != null) {
         var8.time = System.currentTimeMillis();
         var8.boI = new Vector3d(var2, var4, var6);
      } else {
         this.boi.add(new I.d(var1, new Vector3d(var2, var4, var6), null));
      }
   }

   public void v(UI var1) {
      for (I.e var3 : this.boj) {
         if (var1 == var3.qw) {
            return;
         }
      }

      this.boj.add(new I.e(var1, null));
   }

   private void a(I.c var1, aCN var2, axJ.b var3) {
      db.iW.aev();
      Vector3dc var4 = db.ja.afe();
      double var5 = var1.boC.x + 0.5 - var4.x() - 0.5;
      double var7 = var1.boC.y - var4.y();
      double var9 = var1.boC.z + 0.5 - var4.z() - 0.5;
      Yc var11 = db.minecraft.kA();
      int var12 = (int)(var11.anc() - var1.boF);
      var1.boF = var11.anc();
      if (var12 > 1) {
         var1.boE = var1.boE - var12 / 40.0F;
         if (var1.boE < 0.0F) {
            var1.boE = 0.0F;
         }
      }

      var1.boE = var1.boE + 0.025F;
      if (var1.boE > 1.0F) {
         var1.boE = 1.0F;
      }

      float var13 = var1.boE;
      db.iW.i(516, 0.1F);
      byte var14 = 0;
      int var15 = 255 - (int)Math.ceil(var7);
      if (var13 > 0.0F) {
         Wf var16 = db.ja;
         if (var3 == axJ.b.MATRIX) {
            db.minecraft.UM().q(axJ.cmO);
         } else {
            db.minecraft.UM().q(axJ.cmN);
         }

         if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glTexParameterf(3553, 10242, 10497.0F);
            GL11.glTexParameterf(3553, 10243, 10497.0F);
         }

         db.iW.adW();
         db.iW.aej();
         db.iW.aea();
         db.iW.dM(true);
         db.iW.n(770, 1, 1, 0);
         double var17 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
         double var19 = XG.x(-var17 * 0.2 - XG.w(-var17 * 0.1));
         float var21 = var2.Ay().getRed() / 255.0F;
         float var22 = var2.Ay().getGreen() / 255.0F;
         float var23 = var2.Ay().getBlue() / 255.0F;
         double var24 = var17 * 0.025 * -1.5;
         double var26 = 0.5 + XG.cos(var24 + (Math.PI * 3.0 / 4.0)) * 0.2;
         double var28 = 0.5 + XG.sin(var24 + (Math.PI * 3.0 / 4.0)) * 0.2;
         double var30 = 0.5 + XG.cos(var24 + (Math.PI / 4)) * 0.2;
         double var32 = 0.5 + XG.sin(var24 + (Math.PI / 4)) * 0.2;
         double var34 = 0.5 + XG.cos(var24 + (Math.PI * 5.0 / 4.0)) * 0.2;
         double var36 = 0.5 + XG.sin(var24 + (Math.PI * 5.0 / 4.0)) * 0.2;
         double var38 = 0.5 + XG.cos(var24 + (Math.PI * 7.0 / 4.0)) * 0.2;
         double var40 = 0.5 + XG.sin(var24 + (Math.PI * 7.0 / 4.0)) * 0.2;
         double var46 = -1.0 + var19;
         double var48 = var15 * var13 * 2.5 + var46;
         if (var3 == axJ.b.BEACON) {
            var16.a(7, Wf.a.POSITION_TEX_COLOR);
            var16.A(var5 + var26, var7 + var14, var9 + var28).b(1.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var26, var7 + var15, var9 + var28).b(1.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var30, var7 + var15, var9 + var32).b(0.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var30, var7 + var14, var9 + var32).b(0.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var38, var7 + var14, var9 + var40).b(1.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var38, var7 + var15, var9 + var40).b(1.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var34, var7 + var15, var9 + var36).b(0.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var34, var7 + var14, var9 + var36).b(0.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var30, var7 + var14, var9 + var32).b(1.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var30, var7 + var15, var9 + var32).b(1.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var38, var7 + var15, var9 + var40).b(0.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var38, var7 + var14, var9 + var40).b(0.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var34, var7 + var14, var9 + var36).b(1.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var34, var7 + var15, var9 + var36).b(1.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var26, var7 + var15, var9 + var28).b(0.0, var46).B(var21, var22, var23, 1.0F).endVertex();
            var16.A(var5 + var26, var7 + var14, var9 + var28).b(0.0, var48).B(var21, var22, var23, 1.0F).endVertex();
            var16.RH();
         }

         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         db.iW.dM(false);
         double var42 = -1.0 + var19;
         double var44 = var15 * var13 + var42;
         var16.a(7, Wf.a.POSITION_TEX_COLOR);
         var16.A(var5 + 0.2, var7 + var14, var9 + 0.2).b(1.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var15, var9 + 0.2).b(1.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var15, var9 + 0.2).b(0.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var14, var9 + 0.2).b(0.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var14, var9 + 0.8).b(1.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var15, var9 + 0.8).b(1.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var15, var9 + 0.8).b(0.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var14, var9 + 0.8).b(0.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var14, var9 + 0.2).b(1.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var15, var9 + 0.2).b(1.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var15, var9 + 0.8).b(0.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.8, var7 + var14, var9 + 0.8).b(0.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var14, var9 + 0.8).b(1.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var15, var9 + 0.8).b(1.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var15, var9 + 0.2).b(0.0, var42).B(var21, var22, var23, 0.125F).endVertex();
         var16.A(var5 + 0.2, var7 + var14, var9 + 0.2).b(0.0, var44).B(var21, var22, var23, 0.125F).endVertex();
         var16.RH();
         db.iW.adV();
         db.iW.aem();
         db.iW.dM(true);
      }

      db.iW.aew();
   }

   public boolean aGM() {
      return this.boi.stream().anyMatch(var0 -> !var0.boH.isEmpty());
   }

   public I.c I(double var1, double var3, double var5) {
      I.c var7 = null;
      double var8 = Double.MAX_VALUE;

      for (I.d var11 : this.boi) {
         for (I.c var13 : var11.boH) {
            double var14 = var13.boC.x - var1;
            double var16 = var13.boC.y - var3;
            double var18 = var13.boC.y - var5;
            double var20 = var14 * var14 + var16 * var16 + var18 * var18;
            if (var7 == null || var20 < var8) {
               var7 = var13;
               var8 = var20;
            }
         }
      }

      return var7;
   }

   public boolean aGN() {
      return !this.boj.isEmpty();
   }

   public void a(ais var1, UI var2, int var3, int var4) {
      int var5 = var2.Wy();

      for (I.a var7 : this.bol) {
         if (var7.boA == var5) {
            var7.b(var3, var4, var1);
            return;
         }
      }

      ArrayList var12 = new ArrayList(4);
      int var13 = (int)var2.lO() - 1;
      int var8 = (int)var2.lP();
      int var9 = (int)var2.lQ() - 1;

      for (int var10 = -1; var10 < 3; var10++) {
         XX var11 = var2.kA().k(db.minecraft.Vr().T(var13, var8 - var10, var9));
         if (var11.ami()) {
            var12.add(new Vector3i(var13, var8 - var10, var9));
         }
      }

      if (!var12.isEmpty()) {
         this.bol.add(new I.a(var5, var12, var3, var4, null));
      }
   }

   public void w(UI var1) {
      this.bok.add(var1.Wy());
   }

   public boolean aGO() {
      return !this.bol.isEmpty();
   }

   public boolean aGP() {
      return !this.bom.isEmpty();
   }

   public boolean aGQ() {
      return this.boq;
   }

   public Optional<UI> aGR() {
      return Optional.ofNullable(this.boo);
   }

   public Optional<UI> aGS() {
      return Optional.ofNullable(this.bop);
   }

   public Map<Integer, aCN> aGT() {
      return this.bon;
   }

   public Set<Integer> aGU() {
      return this.bok;
   }

   public long aGV() {
      return this.boc;
   }

   public long aGW() {
      return this.bod;
   }

   public void H(long var1) {
      this.bod = var1;
   }

   @aiG
   private void b(fR var1) {
      this.bnZ.b(var1);
   }

   @aiG
   private void b(eV var1) {
      if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd()) {
         if (var1.kw().WL() && var1.kw().XB() != null) {
            I.d var2 = null;
            double var3 = Double.POSITIVE_INFINITY;

            for (I.d var6 : this.boi) {
               double var7 = var6.qw.f(var1.kw());
               if (var7 < var3) {
                  var3 = var7;
                  var2 = var6;
               }
            }

            if (!(var3 > 225.0)) {
               var2.aHd().add(new I.f(var1.kw(), var2, null));
            }
         }
      }
   }

   private void aGX() {
      long var1 = System.currentTimeMillis();
      if (this.boc != -1L && this.bod != -1L) {
         if (this.boe == -1L) {
            this.boe = this.bod - this.boc;
         }

         this.bof = var1 - this.bod;
      }

      if (asw.isOnSkyblock() && this.boc != -1L && this.bod == -1L) {
         for (asr.a var4 : asr.aSy()) {
            if (var4.baO().equals("Slay the boss!")) {
               this.bod = var1;
               ais.bhX.b(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.SLAYER_BOSS);
               break;
            }
         }
      }
   }

   @aiG
   private void e(fT var1) {
      this.aGX();

      for (I.d var3 : this.boi) {
         var3.tick();
      }

      if (aoU.VOIDGLOOM.equals(this.aGJ()) && this.boq && this.boo != null) {
         if (this.boo.XM()) {
            if (this.bor == 0L) {
               this.bor = System.currentTimeMillis();
            }
         } else {
            this.bor = 0L;
         }
      }
   }

   @aiG
   private void a(fP var1) {
      if (var1.lG() > 0) {
         aoV var2 = ais.bhq.aFe().slayerData;
         if (var2.aSr() != null && this.bob != -1L && System.currentTimeMillis() - this.bob <= 30000L) {
            Map var3 = var2.aSq();

            for (ast var7 : var2.aSr().getDrops()) {
               if (var1.lK().equals(var7.getSkyblockID())) {
                  this.a(var3, var7, var1.lG());
               }
            }
         }
      }
   }

   public long aGY() {
      return this.bof;
   }

   static {
      bnU.put("I", 5);
      bnU.put("II", 25);
      bnU.put("III", 100);
      bnU.put("IV", 500);
      bnU.put("V", 1500);
   }

   private static class a {
      private final int boA;
      private final List<Vector3i> boB;
      private int time;
      private int bbR;

      private a(int var1, List<Vector3i> var2, int var3, int var4) {
         this.boA = var1;
         this.boB = var2;
         this.time = var3;
         this.bbR = var4;
      }

      private void b(int var1, int var2, ais var3) {
         this.time = var1;
         this.bbR = var2;
         if (var3.alertFirePillar.isTrue()) {
            ais.bha.a(u.b.FIRE_PILLAR_ALERT, System.currentTimeMillis());
            ais.bha.gV(WY.GOLD.toString() + var1 + "s " + WY.RED + var2 + " hits");
         }
      }

      private boolean aGZ() {
         Yc var1 = db.minecraft.kA();
         UP var2 = db.minecraft.UP();
         if (var1 != null && var2 != null) {
            UI var3 = var1.ea(this.boA);
            if (var3 != null && !var3.isDead() && !(var3.f(var2) > 1600.0)) {
               this.boB.removeIf(var1x -> !var1.k(db.minecraft.Vr().T(var1x.x, var1x.y, var1x.z)).ami());
               return this.boB.isEmpty();
            } else {
               return true;
            }
         } else {
            return true;
         }
      }
   }

   private static class b {
      private final int boA;
      private final List<Vector3i> boB;

      private b(int var1, List<Vector3i> var2) {
         this.boA = var1;
         this.boB = var2;
      }

      private boolean aGZ() {
         Yc var1 = db.minecraft.kA();
         if (var1 == null) {
            return true;
         } else {
            UI var2 = var1.ea(this.boA);
            if (var2 != null && !var2.isDead()) {
               boolean var3 = false;

               for (Vector3i var5 : this.boB) {
                  if (!var1.k(db.minecraft.Vr().T(var5.x, var5.y, var5.z)).alW().alb()) {
                     var3 = true;
                  }
               }

               return var3;
            } else {
               return true;
            }
         }
      }
   }

   public static class c {
      private final Vector3i boC;
      private final long boD = System.currentTimeMillis();
      private float boE = 0.0F;
      private long boF = 0L;

      private c(Vector3i var1) {
         this.boC = var1;
      }

      public Vector3i aHa() {
         return this.boC;
      }

      public long aHb() {
         return this.boD;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            I.c var2 = (I.c)var1;
            return Objects.equals(this.boC, var2.boC);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.boC);
      }
   }

   private static class d {
      private final UI qw;
      private final Set<I.f> boG;
      private final Set<I.c> boH;
      private long time;
      private Vector3d boI;

      private d(UI var1, Vector3d var2) {
         this.qw = var1;
         this.time = System.currentTimeMillis();
         this.boI = var2;
         this.boG = new HashSet<>();
         this.boH = new HashSet<>();
      }

      public void tick() {
         this.boG.removeIf(I.f::aHe);
      }

      public Set<I.c> aHc() {
         return this.boH;
      }

      public Set<I.f> aHd() {
         return this.boG;
      }

      @Override
      public String toString() {
         return "VoidgloomBeacon{entity="
            + this.qw
            + ", time="
            + this.time
            + ", entityPosition="
            + this.boI
            + ", thrownBeacons="
            + this.boG
            + ", placedBeacons="
            + this.boH
            + '}';
      }
   }

   private static class e {
      private final long time = System.currentTimeMillis();
      private final UI qw;

      private e(UI var1) {
         this.qw = var1;
      }
   }

   private static class f {
      private final UI qw;
      private final long boJ;
      private final I.d boK;
      private boolean boL;

      private f(UI var1, I.d var2) {
         this.qw = var1;
         this.boK = var2;
         this.boJ = System.currentTimeMillis();
         this.boL = false;
      }

      public boolean aHe() {
         if (!this.boL) {
            if (this.qw.XB() != null && this.qw.XB().kC() != null && this.qw.XB().kC().aax()) {
               this.boL = true;
            } else if (System.currentTimeMillis() - this.boJ > 200L) {
               return true;
            }
         }

         if (!this.qw.isDead()) {
            return false;
         } else if (!this.boL) {
            return true;
         } else {
            ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            int var2 = XG.w(this.qw.lO());
            int var3 = XG.w(this.qw.lP());
            int var4 = XG.w(this.qw.lQ());
            XH var5 = new XH(0, 0, 0);
            byte var6 = 5;

            for (int var7 = 0; var7 < var6 * 2; var7++) {
               for (int var8 = 0; var8 < var6 * 2; var8++) {
                  for (int var9 = 0; var9 < var6 * 2; var9++) {
                     var5.Q(var2 - var6 + var7, var3 - var6 + var8, var4 - var6 + var9);
                     XX var10 = db.minecraft.kA().k(var5);
                     if (var10.alW().aax()) {
                        Vector3i var11 = new Vector3i(var2 - var6 + var7, var3 - var6 + var8, var4 - var6 + var9);
                        I.c var12 = new I.c(var11, null);
                        if (this.boK.aHc().add(var12)) {
                           UP var13 = db.minecraft.UP();
                           if (var13 != null && var1.voidgloomBeaconHighlight.isTrue()) {
                              Vector2d var14 = aKA.m(var13.WJ());
                              Vector2d var15 = new Vector2d(var11.x - var13.lO(), var11.z - var13.lQ());
                              double var16 = var14.angle(var15);
                              if (Math.abs(var16) > Math.PI / 2) {
                                 ais.bha.a(u.b.VOIDGLOOM_BEACON_BEHIND, System.currentTimeMillis());
                                 db.minecraft.UP().b("random.pop", 1.0F, 1.0F);
                              }
                           }
                        }
                     }
                  }
               }
            }

            return true;
         }
      }
   }
}
