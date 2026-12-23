package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class arV extends ait {
   private static final aCN baT = new aCN();
   private static final Logger LOGGER = LogManager.getLogger(arV.class);
   private static final String bVm = "https://assets.badlion.net/mods/waterRoomLayouts.json";
   private static final String bVn = "https://assets.badlion.net/mods/waterRoomLayoutsFast.json";
   private static final UX[] bVo = new UX[]{UX.PURPLE_WOOL, UX.ORANGE_WOOL, UX.BLUE_WOOL, UX.LIME_WOOL, UX.RED_WOOL};
   private static final WY[] bVp = new WY[]{WY.WHITE, WY.AQUA, WY.GOLD, WY.GREEN, WY.DARK_GRAY, WY.RED};
   private static final WY[] bVq = new WY[]{WY.DARK_PURPLE, WY.GOLD, WY.BLUE, WY.GREEN, WY.RED};
   private final transient List<MutableInt> XI = new ArrayList<>();
   private transient int bVr;
   private final transient aCN bVs = new aCN(65280).dL(0.3F);
   private final transient aCN bVt = new aCN(16711680).dL(0.3F);
   private transient Map<Integer, Map<UX, List<Pair<UX, arV.c>>>> bVu = new HashMap<>();
   private transient Map<String, List<Pair<UX, Long>>> bVv = new HashMap<>();
   private final transient List<arV.b> bVw = new ArrayList<>();
   private transient int bVx = -1;
   private transient List<Pair<UX, Long>> bVy = null;
   private transient long bVz = -1L;
   private final transient Map<UX, XH> bVA = new HashMap<>();
   private final transient Map<UX, arV.a> bVB = new HashMap<>();
   private final transient Map<Xk, Boolean> bVC = new HashMap<>();
   private final transient Map<UX, Boolean> bVD = new HashMap<>();
   private transient Xk bKe;
   private transient boolean bVE = false;
   private transient boolean bVF;
   private transient boolean bVG;
   private transient UX bVH;

   public arV() {
      super("Water Board Solver", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 0.5F, 0.5F, 370.0F, 185.0F, 1920, 1080));

      for (int var1 = 0; var1 < 10; var1++) {
         this.XI.add(new MutableInt(-1));
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.aZW();
      this.aZX();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = this.getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableWaterRoomSolver.isTrue() && asw.isInDungeon();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableWaterRoomSolver.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Water Board Solver");
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         this.aZV();
      }
   }

   public void aZP() {
      this.bVH = null;
      this.bVA.clear();
      this.bVB.clear();
      this.bVE = false;
      this.bKe = null;
      this.bVx = -1;
      this.bVy = null;
      this.bVz = -1L;
   }

   public void aZQ() {
      this.bVC.clear();
   }

   public void cM(float var1) {
      if (this.bVE && this.bVH != null && this.bVx != -1) {
         if (!this.getActiveModProfile().getSkyblockAddons().waterPuzzleRenderLever.isFalse() && !(db.minecraft.UP().b(this.bKe) > 720.0)) {
            if (this.bVu.containsKey(this.bVx)) {
               if (this.getActiveModProfile().getSkyblockAddons().enableWaterRoomAdvancedSolver.isTrue() && this.bVy != null && !this.bVy.isEmpty()) {
                  Pair var11 = this.bVy.get(0);
                  Xk var13 = this.g((UX)var11.getA());
                  if (var13 != null) {
                     String var15;
                     if (this.bVz > 0L) {
                        if ((Long)var11.getB() - (System.currentTimeMillis() - this.bVz) < 0L) {
                           var15 = WY.GREEN + "CLICK";
                        } else {
                           var15 = WY.YELLOW + String.format("%.1f", (float)((Long)var11.getB() - (System.currentTimeMillis() - this.bVz)) / 1000.0F) + "s";
                        }
                     } else {
                        var15 = WY.GREEN + "CLICK";
                     }

                     net.badlion.clientcommon.util.ci.a(var13.getX() + 0.5, var13.getY() + 1, var13.getZ() + 0.5, var15, false, true, false, var1);
                     if (this.bVy.size() >= 2) {
                        var11 = this.bVy.get(0);
                        Pair var14 = this.bVy.get(1);
                        Xk var16 = this.g((UX)var11.getA());
                        Xk var17 = this.g((UX)var14.getA());
                        if (var16 == null || var17 == null) {
                           return;
                        }

                        net.badlion.clientcommon.util.ci.a(
                           var16.getX() + 0.5,
                           var16.getY() - 1,
                           var16.getZ() + 0.5,
                           var17.getX() + 0.5,
                           var17.getY() - 1,
                           var17.getZ() + 0.5,
                           new aCN(-65536),
                           2.0F,
                           true,
                           var1
                        );
                        long var19;
                        if (this.bVz > 0L) {
                           var19 = this.bVz;
                        } else {
                           var19 = System.currentTimeMillis();
                        }

                        String var18;
                        if ((Long)var14.getB() - (System.currentTimeMillis() - var19) <= 0L) {
                           var18 = WY.YELLOW + "NEXT";
                        } else {
                           var18 = WY.RED + String.format("%.1f", (float)((Long)var14.getB() - (System.currentTimeMillis() - var19)) / 1000.0F) + "s";
                        }

                        net.badlion.clientcommon.util.ci.a(var17.getX() + 0.5, var17.getY() + 1.3, var17.getZ() + 0.5, var18, false, true, false, var1);
                     }
                  }
               } else {
                  db.iW.aes();
                  db.iW.aen();
                  db.iW.adZ();

                  for (Pair var4 : this.bVu.get(this.bVx).get(this.bVH)) {
                     if (var4 != null) {
                        arV.a var5 = this.bVB.get(var4.getA());
                        if (var5 != null && this.a(UX.LEVER, var5)) {
                           boolean var6 = this.H(var5.ZB());
                           boolean var7 = var4.getB() == arV.c.DOWN;
                           boolean var8 = !var6;
                           boolean var9 = var4.getB() == arV.c.UP;
                           boolean var10 = var6 && var7 || var8 && var9;
                           if (var10) {
                              this.a(var5.ZB(), this.bVs, var1);
                           } else {
                              this.a(var5.ZB(), this.bVt, var1);
                           }
                        }
                     }
                  }

                  db.iW.aem();
                  db.iW.aea();
                  db.iW.aet();
               }
            }
         }
      }
   }

   private Xk g(UX var1) {
      arV.a var2 = this.bVB.get(var1);
      if (var2 == null) {
         return this.bKe == null ? null : this.b(false, 17, this.bKe.getX(), this.bKe.getY() + 5, this.bKe.getZ());
      } else {
         return var2.ZB();
      }
   }

   public void G(Xk var1) {
      if (var1 != null) {
         XX var2 = db.minecraft.kA().k(var1);
         if (var2.alW().alk()) {
            Boolean var3 = this.bVC.get(var1);
            if (var3 == null) {
               var3 = false;
            }

            var3 = !var3;
            this.bVC.put(var1, var3);
         }
      }
   }

   public boolean H(Xk var1) {
      Boolean var2 = this.bVC.get(var1);
      return var2 == null ? false : var2;
   }

   public void run() {
      if (this.bVE && this.bVH != null && this.bVr % 5 == 0) {
         this.aZU();
         this.aZS();
         this.bVr = 0;
      }

      this.bVr++;
   }

   private void aZR() {
      if (this.bKe != null) {
         int var1 = this.bVF ? this.bKe.getX() : this.bKe.getZ();
         ArrayList var2 = new ArrayList();
         if (this.bVG) {
            for (int var3 = var1; var3 < var1 + 8; var3++) {
               this.c(var2, var3);
            }
         } else {
            for (int var9 = var1; var9 > var1 - 8; var9--) {
               this.c(var2, var9);
            }
         }

         int var10 = 0;
         byte var4 = 1;

         for (UX var8 : bVo) {
            if (var2.contains(var8)) {
               var10 += var4;
            }

            var4 *= 2;
         }

         List var11 = this.bVv.get(this.bVx + "-" + var10);
         if (var11 == null) {
            this.bVy = null;
         } else {
            this.bVy = new ArrayList<>();
            this.bVy.addAll(var11);
         }
      }
   }

   private void aZS() {
      boolean var1 = this.aZT();
      if (!this.bVD.containsKey(UX.WATER)) {
         this.bVD.put(UX.WATER, var1);
      } else if (this.bVD.get(UX.WATER) != var1) {
         this.bVD.put(UX.WATER, var1);
         if (this.bVy != null && !this.bVy.isEmpty() && this.bVy.get(0).getA() == UX.WATER) {
            this.bVy.remove(0);
            if (this.bVz == -1L) {
               this.bVz = System.currentTimeMillis();
            }
         }
      }

      for (UX var3 : this.bVB.keySet()) {
         boolean var4 = this.h(var3);
         if (this.bVD.containsKey(var3)) {
            if (this.bVD.get(var3) != var4) {
               this.bVD.put(var3, var4);
               if (this.bVy != null && !this.bVy.isEmpty() && this.bVy.get(0).getA() == var3) {
                  this.bVy.remove(0);
               }
            }
         } else {
            this.bVD.put(var3, var4);
         }
      }
   }

   private boolean aZT() {
      if (this.bKe == null) {
         return false;
      } else {
         Xk var1 = this.b(false, 17, this.bKe.getX(), this.bKe.getY() + 4, this.bKe.getZ());
         return this.H(var1);
      }
   }

   private boolean h(UX var1) {
      arV.a var2 = this.bVB.get(var1);
      if (var2 == null) {
         return false;
      } else {
         return !this.a(UX.LEVER, var2) ? false : this.H(var2.ZB());
      }
   }

   public void j(alH var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null) {
         Xk var3 = db.minecraft.Vr().T(22, 56, 15);
         var3 = akS.a(var3, var1.aLP(), akS.a(var1.aLP(), var1.getComponents()));
         this.bVE = true;
         this.bKe = var3;
         db.jp.b(() -> this.b(var1.aLP()), 500L);
      }
   }

   public Xk b(boolean var1, int var2, int var3, int var4, int var5) {
      boolean var7 = this.bVG;
      if (var1) {
         var7 = !var7;
      }

      if (var7) {
         var2 = Math.abs(var2);
      } else {
         var2 = -var2;
      }

      Xk var6;
      if (this.bVF) {
         var6 = db.minecraft.Vr().T(var3 + var2, var4, var5);
      } else {
         var6 = db.minecraft.Vr().T(var3, var4, var5 + var2);
      }

      return var6;
   }

   public void b(alJ var1) {
      if (this.bKe != null) {
         XX var2 = db.minecraft.kA().k(db.minecraft.Vr().T(this.bKe.getX(), this.bKe.getY(), this.bKe.getZ()));
         switch (var1) {
            case NORTH_WEST:
               this.bVF = true;
               this.bVG = false;
               break;
            case NORTH_EAST:
               this.bVF = false;
               this.bVG = false;
               break;
            case SOUTH_WEST:
               this.bVF = false;
               this.bVG = true;
               break;
            case SOUTH_EAST:
               this.bVF = true;
               this.bVG = true;
         }

         Xk var3 = this.b(true, 4, this.bKe.getX(), this.bKe.getY() + 2, this.bKe.getZ());
         XH var4 = this.a(var3, var2.kD().getClockWise().getOpposite(), 8);
         var4.P(0, 2, 0);
         boolean var5 = false;

         for (arV.b var7 : this.bVw) {
            boolean var8 = var7.b(var4);
            if (var8) {
               this.bVx = var7.aZZ();
               var5 = true;
               break;
            }
         }

         if (!var5) {
            this.bVx = -1;
            LOGGER.debug("Unable to find a layout for water puzzle solver.");
         }

         this.bVB.put(UX.QUARTZ_BLOCK, this.b(this.j(UX.LIME_WOOL), 6));
         this.bVB.put(UX.GOLD_BLOCK, this.b(this.j(UX.LIME_WOOL), 11));
         this.bVB.put(UX.COAL_BLOCK, this.b(this.j(UX.LIME_WOOL), 16));
         this.bVB.put(UX.DIAMOND_BLOCK, this.b(this.j(UX.ORANGE_WOOL), 6));
         this.bVB.put(UX.EMERALD_BLOCK, this.b(this.j(UX.ORANGE_WOOL), 11));
         this.bVB.put(UX.HARDENED_CLAY, this.b(this.j(UX.ORANGE_WOOL), 16));
         this.aZU();
         this.aZR();
      }
   }

   public arV.a b(Xk var1, int var2) {
      XH var5;
      if (this.bVF) {
         var5 = new XH(var1).P(this.bVG ? var2 : -var2, 3, 0);
      } else {
         var5 = new XH(var1).P(0, 3, this.bVG ? var2 : -var2);
      }

      XX var3 = db.minecraft.kA().k(var1 = db.minecraft.Vr().T(var5.getX(), var5.getY(), var5.getZ()));
      arV.a var4 = new arV.a(var3, var1);
      return !this.a(UX.LEVER, var4) ? null : var4;
   }

   public void aZU() {
      if (this.bVu.containsKey(this.bVx)) {
         int var1 = this.bVF ? this.bKe.getX() : this.bKe.getZ();
         ArrayList var2 = new ArrayList();
         if (this.bVG) {
            for (int var3 = var1; var3 < var1 + 8; var3++) {
               this.c(var2, var3);
            }
         } else {
            for (int var7 = var1; var7 > var1 - 8; var7--) {
               this.c(var2, var7);
            }
         }

         if (!var2.isEmpty()) {
            int var8 = 7;

            for (UX var5 : var2) {
               int var6 = this.i(var5);
               if (var6 < var8) {
                  var8 = var6;
                  this.bVH = var5;
               }
            }
         } else {
            this.aZP();
         }
      }
   }

   private int i(UX var1) {
      int var2 = 0;
      Map var3 = this.bVu.get(this.bVx);
      if (var3 != null) {
         for (Pair var6 : (List)var3.get(var1)) {
            if (var6 != null) {
               arV.a var7 = this.bVB.get(var6.getA());
               if (var7 != null && this.a(UX.LEVER, var7)) {
                  boolean var8 = this.H(var7.ZB());
                  boolean var9 = var6.getB() == arV.c.DOWN;
                  boolean var10 = !var8;
                  boolean var11 = var6.getB() == arV.c.UP;
                  boolean var12 = var8 && var9 || var10 && var11;
                  if (!var12) {
                     var2++;
                  }
               }
            }
         }
      }

      return var2;
   }

   private void c(List<UX> var1, int var2) {
      Xk var3;
      XX var4;
      if (this.bVF) {
         var4 = db.minecraft.kA().k(var3 = db.minecraft.Vr().T(var2, this.bKe.getY(), this.bKe.getZ()));
      } else {
         var4 = db.minecraft.kA().k(var3 = db.minecraft.Vr().T(this.bKe.getX(), this.bKe.getY(), var2));
      }

      if (var4 != null && !var4.alW().akK()) {
         for (UX var8 : bVo) {
            if (this.a(var8, new arV.a(var4, var3))) {
               var1.add(var8);
            }
         }
      }
   }

   public XH j(UX var1) {
      XH var2 = this.bVA.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         if (this.bKe != null) {
            Xk var3 = this.b(true, 4, this.bKe.getX(), this.bKe.getY() + 2, this.bKe.getZ());
            XX var4 = db.minecraft.kA().k(this.bKe);
            Xe var5 = var4.kD().getClockWise();
            Xe var6 = var5.getOpposite();
            XH var7 = null;
            switch (var1) {
               case PURPLE_WOOL:
                  var7 = this.a(var3, var6, 9);
                  break;
               case ORANGE_WOOL:
                  var7 = this.a(var3, var6, 5);
                  break;
               case BLUE_WOOL:
                  var7 = new XH(var3);
                  break;
               case LIME_WOOL:
                  var7 = this.a(var3, var5, 5);
                  break;
               case RED_WOOL:
                  var7 = this.a(var3, var5, 9);
            }

            if (var7 != null) {
               this.bVA.put(var1, var7);
               return var7;
            }
         }

         return null;
      }
   }

   public XH a(Xk var1, Xe var2, int var3) {
      boolean var4 = var2.getAxis().getName2().equals("x");
      boolean var5 = var2.getAxisDirection().getOffset() == 1;
      XH var6;
      if (var4) {
         if (var5) {
            var6 = new XH(var1).P(var3, 0, 0);
         } else {
            var6 = new XH(var1).P(-var3, 0, 0);
         }
      } else if (var5) {
         var6 = new XH(var1).P(0, 0, var3);
      } else {
         var6 = new XH(var1).P(0, 0, -var3);
      }

      return var6;
   }

   public Pair<String, WY> k(UX var1) {
      switch (var1) {
         case QUARTZ_BLOCK:
            return Pair.of(LC.b("Quartz Block Lever"), bVp[0]);
         case DIAMOND_BLOCK:
            return Pair.of(LC.b("Diamond Block Lever"), bVp[1]);
         case GOLD_BLOCK:
            return Pair.of(LC.b("Gold Block Lever"), bVp[2]);
         case EMERALD_BLOCK:
            return Pair.of(LC.b("Emerald Block Lever"), bVp[3]);
         case COAL_BLOCK:
            return Pair.of(LC.b("Coal Block Lever"), bVp[4]);
         case HARDENED_CLAY:
            return Pair.of(LC.b("Clay Block Lever"), bVp[5]);
         default:
            return null;
      }
   }

   public Pair<String, WY> l(UX var1) {
      switch (var1) {
         case PURPLE_WOOL:
            return Pair.of(LC.b("Purple Door"), bVq[0]);
         case ORANGE_WOOL:
            return Pair.of(LC.b("Orange Door"), bVq[1]);
         case BLUE_WOOL:
            return Pair.of(LC.b("Blue Door"), bVq[2]);
         case LIME_WOOL:
            return Pair.of(LC.b("Green Door"), bVq[3]);
         case RED_WOOL:
            return Pair.of(LC.b("Red Door"), bVq[4]);
         default:
            return null;
      }
   }

   private boolean a(UX var1, arV.a var2) {
      XX var3 = var2.aZY().a(db.minecraft.kA(), var2.ZB());
      String var4 = var3.alW().e(var2.ZB());
      return var1.name().equals(var4.toUpperCase(Locale.ROOT).replace(" ", "_"));
   }

   public void a(Xk var1, aCN var2, float var3) {
      net.badlion.clientcommon.util.ci.a(var1.getX(), var1.getY(), var1.getZ(), 1.0, 1.0, 1.0, var2, true, true, var3);
   }

   private void aZV() {
      ArrayList var1 = new ArrayList();
      boolean var2 = db.getInstance().fD().isOpen();
      if (var2 || this.bVH != null) {
         if (var2) {
            var1.add(WY.GREEN + WY.BOLD.toString() + LC.b("Example Door"));
            var1.add(WY.GOLD + LC.b("Example Lever") + WY.WHITE + " - " + LC.b("State: "));
            var1.add(WY.AQUA + LC.b("Example Lever") + WY.WHITE + " - " + LC.b("State: "));
            var1.add(WY.RED + LC.b("Example Lever") + WY.WHITE + " - " + LC.b("State: "));
            var1.add(WY.GRAY + LC.b("Example Lever") + WY.WHITE + " - " + LC.b("State: "));
            var1.add(WY.GREEN + LC.b("Example Lever") + WY.WHITE + " - " + LC.b("State: "));
         }

         if (this.bVH != null && !var2 && this.bKe != null && db.minecraft.UP().b(this.bKe) < 720.0) {
            if (this.bVx == -1) {
               var1.add(WY.RED + WY.BOLD.toString() + LC.b("Unable to identify layout"));
               var1.add(WY.WHITE + LC.b("We don't seem to know this puzzle layout."));
               var1.add(WY.WHITE + LC.b("Report it with a screenshot so we can support it!"));
            } else {
               Pair var3 = this.l(this.bVH);
               String var4 = var3.getB() + WY.BOLD.toString() + (String)var3.getA();
               var1.add(var4);
               if (!this.bVu.containsKey(this.bVx)) {
                  return;
               }

               for (Pair var7 : this.bVu.get(this.bVx).get(this.bVH)) {
                  if (var7 != null) {
                     arV.a var8 = this.bVB.get(var7.getA());
                     if (var8 != null && this.a(UX.LEVER, var8)) {
                        boolean var9 = this.H(var8.ZB());
                        boolean var10 = var7.getB() == arV.c.DOWN;
                        boolean var11 = !var9;
                        boolean var12 = var7.getB() == arV.c.UP;
                        boolean var13 = var9 && var10 || var11 && var12;
                        Pair var14 = this.k((UX)var7.getA());
                        var1.add(
                           var14.getB() + (String)var14.getA() + WY.WHITE + " - " + LC.b("State: ") + (var13 ? WY.GREEN : WY.RED) + ((arV.c)var7.getB()).name
                        );
                     }
                  }
               }
            }
         }

         if (!var1.isEmpty()) {
            this.aDY();
            boolean var15 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
            int var16 = 0;
            byte var17 = 5;

            for (String var19 : var1) {
               this.a(this.XI.get(var16), 5.0F, var17 + (int)(3 * var16 / 0.25), var19, var15, true, baT);
               var16++;
            }

            this.aDZ();
         }
      }
   }

   private void aZW() {
      for (int var1 = 1; var1 <= 4; var1++) {
         this.bVw.add(new arW(this, var1, var1));
      }
   }

   private void aZX() {
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/waterRoomLayouts.json", var1 -> {
         if (!var1.isSuccess()) {
            LOGGER.error("An error occurred while trying to load the water room layout file!");
         } else {
            try {
               this.bVu = (Map<Integer, Map<UX, List<Pair<UX, arV.c>>>>)db.iQ.fromJson(var1.getContent(), new arX(this).getType());
               if (this.bVu == null) {
                  this.bVu = new HashMap<>();
               }
            } catch (Exception var3) {
               LOGGER.error("Failed to parse water room layout", var3);
            }
         }
      });
      net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/waterRoomLayoutsFast.json", var1 -> {
         if (!var1.isSuccess()) {
            LOGGER.error("An error occurred while trying to load the water room layout file!");
         } else {
            try {
               this.bVv = (Map<String, List<Pair<UX, Long>>>)db.iQ.fromJson(var1.getContent(), new arY(this).getType());
            } catch (Exception var3) {
               LOGGER.error("Failed to parse water room layout", var3);
            }
         }
      });
   }

   public static class a {
      private final XX bVJ;
      private final Xk qx;

      public a(XX var1, Xk var2) {
         this.bVJ = var1;
         this.qx = var2;
      }

      public XX aZY() {
         return this.bVJ;
      }

      public Xk ZB() {
         return this.qx;
      }
   }

   public abstract static class b {
      private final int bVK;

      public b(int var1) {
         this.bVK = var1;
      }

      public int aZZ() {
         return this.bVK;
      }

      public abstract boolean b(XH var1);
   }

   public static enum c {
      UP(LC.b("Up")),
      DOWN(LC.b("Down"));

      final String name;

      private c(String var3) {
         this.name = var3;
      }
   }
}
