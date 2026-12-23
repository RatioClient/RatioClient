package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.aCD;
import net.badlion.a.aCH;
import net.badlion.a.aCI;
import net.badlion.a.aCJ;
import net.badlion.a.aCK;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.abS;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.a.fj;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cB;

public class f extends aiP {
   private static final List<asw> bRc = Arrays.asList(
      asw.JUNGLE_TEMPLE, asw.MINES_OF_DIVAN, asw.GOBLIN_QUEEN_DEN, asw.LOST_PRECURSOR_CITY, asw.KHAZAD_DUM, asw.FAIRY_GROTTO
   );
   private static final List<asw> bRd = Arrays.asList(asw.JUNGLE_TEMPLE, asw.MINES_OF_DIVAN, asw.GOBLIN_QUEEN_DEN, asw.LOST_PRECURSOR_CITY, asw.KHAZAD_DUM);
   private static final List<f.a> bRe = new ArrayList<>();
   private static boolean bRf = false;
   private final transient List<f.a> bRg = new ArrayList<>();
   private transient boolean bRh;
   private transient Yc qA;
   private transient int adj = 0;
   private transient boolean bRi = false;

   public f() {
      this.bRg.add(new f.a(514, 106, 515, asw.CRYSTAL_NUCLEUS));
      this.bRg.add(new f.a(550, 116, 550, asw.PRECURSOR_REMNANTS));
      this.bRg.add(new f.a(475, 116, 552, asw.GOBLIN_HOLDOUT));
      this.bRg.add(new f.a(474, 116, 474, asw.JUNGLE));
      this.bRg.add(new f.a(551, 116, 474, asw.MITHRIL_DEPOSITS));
   }

   @Override
   public boolean isEnabled() {
      asw var1 = asw.getCurrentLocation();
      return super.isEnabled() && aiP.getSkyblockAddons().showCrystalHollowsWaypoints.isTrue() && var1 != null && var1.isCrystalHollows();
   }

   @aiG(
      aDR = true
   )
   private void b(fj var1) {
      aKv.b var2 = var1.kQ();
      if (var2 != null && "SKYBLOCK".equals(var2.bEk()) && "crystal_hollows".equals(var2.getMode())) {
         this.e(var2.getServer(), abS.asi());
      }
   }

   @aiG
   private void c(fY var1) {
      Vw var2 = db.minecraft.getRenderManager();

      for (f.a var4 : this.bRg) {
         this.a(var2, var4);
      }

      for (f.a var6 : bRe) {
         this.a(var2, var6);
      }
   }

   @aiG
   private void f(fT var1) {
      this.adj++;
      if (this.adj > 20) {
         this.adj = 0;
         if (this.bRi) {
            return;
         }

         UP var2 = db.minecraft.UP();
         if (var2 == null) {
            return;
         }

         for (UI var4 : db.minecraft.kA().getEntities()) {
            if (var4.WL() && !(var4.f(var2) > 400.0) && var4.WM() && WY.getTextWithoutFormattingCodes(var4.WN()).equals("King Yolkar")) {
               this.bRi = true;
               f.a var5 = new f.a("§6King Yolkar§r", (int)var4.lO(), (int)var4.lP() + 2, (int)var4.lQ(), gP.yc.nz());
               this.a(var5, "KING_YOLKAR");
               db.jp.b(() -> {
                  bRe.add(var5);
                  Xl var1x = ab.a(ab.b("[Skyblock] ", WY.AQUA, 2), ab.a(LC.b("{0} waypoint was added!", var5.getName()), WY.GREEN));
                  db.minecraft.UP().f(var1x);
               }, 50L);
            }
         }
      }
   }

   private void a(Vw var1, f.a var2) {
      ais var3 = aiP.getSkyblockAddons();
      double var4 = var2.getX() - var1.acs();
      double var6 = var2.getY() - var1.act();
      double var8 = var2.getZ() - var1.acu();
      double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
      WY var12 = var10 > 100.0 ? WY.RED : (var10 > 50.0 ? WY.YELLOW : WY.GREEN);
      String var13 = (var3.dwarvenMinesWaypointsDynamicColor.isTrue() ? var12.toString() : "") + (int)var10 + "m§r";
      double var14 = db.minecraft.getGameSettings().agq() * 12.0;
      if (var10 > var14) {
         var4 = var4 / var10 * var14;
         var6 = var6 / var10 * var14;
         var8 = var8 / var10 * var14;
         var10 = var14;
      }

      float var16 = ((float)var10 * 0.1F + 1.0F) * 0.0266F;
      boolean var17 = var3.dwarvenMinesWaypointsFocusOnAim.isFalse()
         || var3.dwarvenMinesWaypointsFocusOnAim.isTrue() && cB.j(var2.getX(), var2.getY(), var2.getZ(), 10.0);
      aCN var18 = var3.dwarvenMinesWaypointText;
      aCN var19 = var3.dwarvenMinesWaypointBackground;
      ArrayList var20 = new ArrayList();
      if (var3.dwarvenMinesWaypointsDynamicColor.isTrue()) {
         String var21 = (var17 ? var2.getName() + " " : "") + "[" + var13 + "]";
         var20.add(new cB.a(var21, var18));
      } else {
         String var22 = (var17 ? var2.getName() + " " : "") + "[";
         var20.add(new cB.a(var22, var18));
         var22 = WY.getTextWithoutFormattingCodes(var13);
         var20.add(new cB.a(var22, var3.dwarvenMinesWaypointsDistanceColor));
         var22 = "]";
         var20.add(new cB.a(var22, var18));
      }

      cB.a(
         var20, var3.dwarvenMinesWaypointsBadlionFont.booleanValue(), var3.dwarvenMinesWaypointsTextShadow.booleanValue(), var4, var6 + 1.5, var8, var16, var19
      );
   }

   public void h(asw var1) {
      if (this.isEnabled() && var1.isCrystalHollows()) {
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            Yc var3 = var2.kA();
            if (var3 != null) {
               if (bRc.contains(var1)) {
                  boolean var4 = false;

                  for (f.a var6 : bRe) {
                     if (var1 == asw.FAIRY_GROTTO && this.q(var2)) {
                        var4 = true;
                        break;
                     }

                     if (var6.aXQ() != null && var6.aXQ() == var1) {
                        var4 = true;
                        break;
                     }
                  }

                  if (!var4) {
                     if (!bRf) {
                        bRf = true;
                        db.jp.l(() -> this.a(var3, var2, var1));
                     }
                  }
               }
            }
         }
      }
   }

   private void a(Yc var1, UP var2, asw var3) {
      Xk var4 = this.i(var3);
      gN var5 = null;
      switch (var3) {
         case JUNGLE_TEMPLE:
            var5 = gP.yb;
            break;
         case MINES_OF_DIVAN:
            var5 = gP.xY;
            break;
         case GOBLIN_QUEEN_DEN:
            var5 = gP.xV;
            break;
         case LOST_PRECURSOR_CITY:
            var5 = gP.ya;
            break;
         case KHAZAD_DUM:
            var5 = gP.xX;
            break;
         case FAIRY_GROTTO:
            var5 = gP.xW;
            break;
         case DRAGONS_LAIR:
            var5 = gP.xZ;
      }

      String var7 = var5 == null ? "" : var5.nz();
      f.a var6;
      if (var4 != null) {
         var6 = new f.a(var1, var4.getX(), var4.getY(), var4.getZ(), var3, var7);
      } else {
         var6 = new f.a(var1, (int)var2.lO(), (int)var2.lP(), (int)var2.lQ(), var3, var7);
      }

      f.a var8 = var6;
      if (bRd.contains(var3)) {
         this.a(var8, var3.name());
      }

      db.jp.b(() -> {
         bRe.add(var8);
         Xl var1x = ab.a(ab.b("[Skyblock] ", WY.AQUA, 2), ab.a(LC.b("{0} waypoint was added!", var8.getName()), WY.GREEN));
         db.minecraft.UP().f(var1x);
         bRf = false;
      }, 50L);
   }

   private boolean q(UP var1) {
      for (f.a var3 : bRe) {
         if (var3.aXQ() == asw.FAIRY_GROTTO) {
            Xk var4 = db.minecraft.Vr().T(var3.getX(), var3.getY(), var3.getZ());
            if (var1.b(var4) < 40000.0) {
               return true;
            }
         }
      }

      return false;
   }

   public List<f.a> aXO() {
      return bRe;
   }

   private Xk i(asw var1) {
      UP var2 = db.minecraft.UP();
      Yc var3 = var2.kA();
      String var4 = "";
      String var5 = "";
      String var6 = "";
      byte var7 = -1;
      byte var8 = 0;
      byte var9 = 0;
      byte var10 = 0;
      boolean var11 = db.getInstance().fr().is1_14AndUp();
      switch (var1) {
         case JUNGLE_TEMPLE:
            var4 = "minecraft:" + (var11 ? "polished_granite" : "stone");
            var5 = "minecraft:jungle_fence";
            var7 = 2;
            var10 = -1;
            break;
         case MINES_OF_DIVAN:
            var4 = "minecraft:" + (var11 ? "lime_wool" : "wool");
            var5 = "minecraft:quartz_block";
            var6 = "lime";
            var10 = -1;
            break;
         case GOBLIN_QUEEN_DEN:
            var4 = "minecraft:cauldron";
            var5 = "minecraft:" + (var11 ? "acacia_wood" : "log2");
            var9 = -1;
            break;
         case LOST_PRECURSOR_CITY:
            var4 = "minecraft:" + (var11 ? "gray_terracotta" : "stained_hardened_clay");
            var5 = "minecraft:stone_button";
            var6 = "gray";
            var8 = -1;
            break;
         case KHAZAD_DUM:
         case FAIRY_GROTTO:
         case DRAGONS_LAIR:
            return null;
      }

      if (var11) {
         var6 = "";
         var7 = -1;
      }

      for (Xk var15 : XH.b(
         new XH((int)var2.lO() - 100, (int)var2.lP() - 100, (int)var2.lQ() - 100), new XH((int)var2.lO() + 100, (int)var2.lP() + 100, (int)var2.lQ() + 100)
      )) {
         XX var16 = var3.k(var15);
         if (var16 != null) {
            XW var17 = var16.alW();
            if (var17 != null
               && !var17.akK()
               && var16.alW().akY().equals(var4)
               && (var11 || !var6.isEmpty() && var16.amk() != null && var16.amk().getName().equals(var6) || var7 != -1 && var16.amf() == var7 || var7 == -1)) {
               XH var13 = new XH(var15.getX() + var8, var15.getY() + var9, var15.getZ() + var10);
               if (var3.k(var13).alW().akY().equals(var5)) {
                  return var15;
               }
            }
         }
      }

      return null;
   }

   @aiG
   private void c(fX var1) {
      Yc var2 = db.minecraft.kA();
      if (this.qA == null) {
         this.qA = var2;
      } else if (!this.qA.equals(var2)) {
         bRe.clear();
         this.qA = var2;
      }

      this.aXP();
   }

   private void a(f.a var1, String var2) {
      aKv.b var3 = db.iS.bEb();
      if (var3 != null) {
         String var4 = var3.getServer();
         if (var4 != null) {
            aCD var5 = new aCD(var4, var2, var1.x, var1.y, var1.z);
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("CH_ADD_WAYPOINT", new aCI(var5, abS.asi()));
         }
      }
   }

   private void aXP() {
      if (this.bRh) {
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("CH_LEFT_SERVER", new aCH());
         this.bRh = false;
      }
   }

   private void e(String var1, long var2) {
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("CH_JOINED_SERVER", new aCK(var1, var2));
      this.bRh = true;
   }

   private boolean jH(String var1) {
      for (f.a var3 : bRe) {
         if (var1.equals(var3.name)) {
            return true;
         }
      }

      return false;
   }

   private boolean j(asw var1) {
      for (f.a var3 : bRe) {
         if (var3.bRj == var1) {
            return true;
         }
      }

      return false;
   }

   public void c(String var1, JsonObject var2) {
      aCJ var3 = (aCJ)db.iR.fromJson(var2, aCJ.class);
      db.jp.b(() -> {
         Iterator var2x = var3.bmu().iterator();

         while (true) {
            f.a var6;
            while (true) {
               if (!var2x.hasNext()) {
                  return;
               }

               aCD var3x = (aCD)var2x.next();
               String var4 = var3x.getName();
               gN var5 = null;
               switch (var4) {
                  case "JUNGLE_TEMPLE":
                     var5 = gP.yb;
                     break;
                  case "MINES_OF_DIVAN":
                     var5 = gP.xY;
                     break;
                  case "GOBLIN_QUEEN_DEN":
                     var5 = gP.xV;
                     break;
                  case "LOST_PRECURSOR_CITY":
                     var5 = gP.ya;
                     break;
                  case "KHAZAD_DUM":
                     var5 = gP.xX;
                  case "KING_YOLKAR":
                     break;
                  default:
                     continue;
               }

               int var14 = (int)var3x.getX();
               int var8 = (int)var3x.getY();
               int var9 = (int)var3x.getZ();
               if (var5 == null) {
                  String var15 = "§6King Yolkar§r";
                  if (!this.jH(var15)) {
                     var6 = new f.a(var15, var14, var8, var9, gP.yc.nz());
                     break;
                  }
               } else {
                  String var10 = var5.nz();

                  asw var11;
                  try {
                     var11 = asw.valueOf(var4);
                     if (this.j(var11)) {
                        continue;
                     }
                  } catch (IllegalArgumentException var13) {
                     continue;
                  }

                  var6 = new f.a(this.qA, var14, var8, var9, var11, var10);
                  break;
               }
            }

            bRe.add(var6);
         }
      }, 50L);
   }

   public static class a {
      private Yc qA = null;
      private final int x;
      private final int y;
      private final int z;
      private asw bRj = null;
      private String bRk = null;
      private String name = null;

      public a(int var1, int var2, int var3, asw var4) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.bRj = var4;
         this.bRk = "";
      }

      public a(Yc var1, int var2, int var3, int var4, asw var5, String var6) {
         this.qA = var1;
         this.x = var2;
         this.y = var3;
         this.z = var4;
         this.bRj = var5;
         this.bRk = var6;
      }

      public a(String var1, int var2, int var3, int var4, String var5) {
         this.name = var1;
         this.x = var2;
         this.y = var3;
         this.z = var4;
         this.bRk = var5;
      }

      public asw aXQ() {
         return this.bRj;
      }

      public String getName() {
         return this.name != null ? this.name : DwarvenMinesScoreboard.jJ(this.bRj.name().toLowerCase().replace("_", " "));
      }

      public int getX() {
         return this.x;
      }

      public int getY() {
         return this.y;
      }

      public int getZ() {
         return this.z;
      }

      public Yc kA() {
         return this.qA;
      }

      public String aXR() {
         return this.bRk;
      }
   }
}
