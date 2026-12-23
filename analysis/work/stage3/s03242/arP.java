package net.badlion.a;
import mc.*;

import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class arP extends ait {
   private static Ve bUy = db.minecraft.UW().b(UX.STAINED_GLASS_PANE).kC();
   private static final List<String> bUz = Arrays.asList("Chronomatron", "Ultrasequencer", "Superpairs", "Experimentation Table");
   private static final aCN baT = new aCN();
   private static final short bUA = 49;
   private static final short bUB = 4;
   private final transient List<MutableInt> XI = new ArrayList<>();
   private transient UZ bUC;
   private transient arP.a bUD;
   private transient int bUE = 1;
   private final transient int bUF = 10;
   private transient int bUG = 0;
   private transient int bUH = 0;
   private transient List<String> bUI;
   private final transient List<String> bUJ = new arQ(this);
   private transient int[] bUK;
   private transient int bUL = 0;
   private transient boolean bUM = false;
   private transient Vg bUN;
   private transient int bUO = -1;
   private transient Vg[] bUP;
   private transient boolean bUQ = false;
   private transient boolean bUR = false;
   private transient boolean bUS = false;
   private transient List<Integer> bUT = new ArrayList<>();

   public arP() {
      super("Experimentation Solver", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.5F, 0.5F, 170.0F, 405.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      this.bUR = db.getInstance().fr().is1_15AndUp();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableExperimentationSolver.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableExperimentationSolver.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Experimentation Table Solver");
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && asw.isOnSkyblock()) {
         if (var1 instanceof net.badlion.a.fb) {
            this.aUM();
         }

         if (var1 instanceof fd) {
            this.aUL();
         }

         if (var1 instanceof net.badlion.a.fn) {
            this.gJ(((net.badlion.a.fn)var1).kX());
         }

         if (var1 instanceof fT) {
            this.KO();
         }

         if (var1 instanceof fC || var1 instanceof fe) {
            if (var1 instanceof fe) {
               this.aZJ();
            }

            boolean var2 = db.getInstance().fD().isOpen();
            if (!var2 || this.bUI != null && !this.bUI.isEmpty()) {
               if (this.bUD != null && !var2 && this.bUC == null) {
                  this.bUD = null;
                  this.bUI.clear();
                  return;
               }
            } else {
               this.XI.clear();
               this.bUD = arP.a.CHRONOMATRON;
               this.bUI = new ArrayList<>();
               this.bUI.addAll(this.bUJ);
               this.bUE = 3;
            }

            if (this.bUD == null) {
               return;
            }

            switch (this.bUD) {
               case CHRONOMATRON:
                  boolean var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
                  float var4;
                  if (!var3) {
                     var4 = db.minecraft.UO().abU();
                  } else {
                     var4 = 11.0F;
                  }

                  this.aDY();
                  net.badlion.clientcommon.util.bk.b var5 = var2 ? net.badlion.clientcommon.util.bk.b.GUI_INGAME : net.badlion.clientcommon.util.bk.b.CONTAINER;
                  net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 0.0);
                  net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -1000.0F);
                  if (this.XI.isEmpty()) {
                     this.XI.add(new MutableInt(-1));
                  }

                  this.a(var5, this.XI.get(0), 0.0F, 0.0F, "Pattern: ", var3, baT);
                  int var6 = Math.min(this.bUI.size(), (this.bUG + 1) * 10);

                  for (int var7 = this.bUG * 10; var7 < var6; var7++) {
                     String var8 = this.bUI.get(var7);
                     if (this.bUE == var7) {
                        var8 = "> " + var8;
                     }

                     if (var7 % 10 == 10 - 1) {
                        var8 = var8 + " »";
                     }

                     if (this.XI.size() < this.bUI.size() + 1) {
                        this.XI.add(new MutableInt(-1));
                     }

                     this.a(var5, this.XI.get(var7 + 1), 0.0F, (var7 - this.bUG * 10 + 1) * var4, var8, var3, true, baT);
                  }

                  this.aDZ();
                  break;
               case SUPER_PAIRS:
                  this.bUS = true;
                  break;
               case ULTRA_SEQUENCER:
                  this.aZG();
            }
         }
      }
   }

   public void aUM() {
      this.bUI = null;
      this.bUD = null;
      this.bUC = null;
      this.bUP = null;
      this.bUS = false;
      this.bUQ = false;
      this.bUT.clear();
   }

   public void KO() {
      if (this.bUC != null && this.bUD != null) {
         String var1 = WY.getTextWithoutFormattingCodes(this.bUC.ZQ());
         if (var1 != null && (var1.equals("Experiment Over") || var1.contains("Rewards"))) {
            this.aUM();
            return;
         }

         switch (this.bUD) {
            case CHRONOMATRON:
               this.aZF();
               break;
            case SUPER_PAIRS:
               if (this.bUO != -1 && this.bUN != null && this.bUP != null) {
                  Vg var5 = this.bUC.cJ(this.bUO);
                  if (!var5.isEmpty() && !var5.kC().a(this.bUN.kC())) {
                     this.bUP[this.bUO] = var5;
                     if (var5.aaG() && "Instant Find".equals(WY.getTextWithoutFormattingCodes(var5.getDisplayName()))) {
                        this.bUQ = true;
                     } else {
                        this.bUO = -1;
                     }
                  }
               }

               if (this.bUQ && this.bUP != null) {
                  for (int var6 = 9; var6 < this.bUP.length; var6++) {
                     Vg var7 = this.bUC.cJ(var6);
                     if (this.bUP[var6].isEmpty() && !var7.isEmpty() && !var7.aaY() && !bUy.a(var7.kC())) {
                        this.bUP[var6] = var7;
                        this.bUQ = false;
                        return;
                     }
                  }
               }
               break;
            case ULTRA_SEQUENCER:
               Vg var2 = this.bUC.cJ(49);
               if (!var2.isEmpty() && WY.getTextWithoutFormattingCodes(var2.getDisplayName()).equals("Remember the pattern!")) {
                  for (int var3 = 9; var3 < 45; var3++) {
                     Vg var4 = this.bUC.cJ(var3);
                     if (!var4.isEmpty() && WY.getTextWithoutFormattingCodes(var4.getDisplayName()).matches("\\d+")) {
                        this.bUK[var4.getStackSize()] = var3;
                     }
                  }
               }
         }
      }
   }

   public void aUL() {
      if (this.aZI() && this.bUC != null) {
         switch (this.bUD) {
            case CHRONOMATRON:
               this.bUE = 0;
               this.aZF();
               break;
            case SUPER_PAIRS:
               this.aZH();
               break;
            case ULTRA_SEQUENCER:
               this.aZG();
         }
      }
   }

   private void aZF() {
      Vg var1 = this.bUC.cJ(49);
      if (!var1.isEmpty()) {
         Vg var2 = this.bUC.cJ(4);
         if (!var2.isEmpty()) {
            int var3 = var2.getStackSize();
            int var4 = var1.getStackSize();
            if (this.bUH != var3 && var4 == var3 + 2) {
               this.bUH = var3;

               for (int var5 = 9; var5 <= 45; var5++) {
                  Vg var6 = this.bUC.cJ(var5);
                  if (!var6.isEmpty() && var6.aaR()) {
                     this.bUI.add(var6.getDisplayName());
                     break;
                  }
               }
            }
         }
      }
   }

   private void aZG() {
      Vg var1 = this.bUC.cJ(49);
      if (!var1.isEmpty()) {
         if (!WY.getTextWithoutFormattingCodes(var1.getDisplayName()).startsWith("Timer")) {
            this.bUM = false;
            this.bUL = 1;
         } else {
            this.bUM = true;
         }
      }
   }

   private void aZH() {
      if (this.bUP != null && this.bUP.length > 0) {
         for (Vg var4 : this.bUP) {
            if (!var4.isEmpty()) {
               this.aDY();
               net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.adY();
               this.a(var4, 0, 0);
               db.iW.adY();
               this.aDZ();
            }
         }
      }
   }

   public void gJ(int var1) {
      if (this.bUD == arP.a.SUPER_PAIRS && this.bUC != null && this.bUO == -1) {
         Vg var2 = this.bUC.cJ(var1);
         if (!var2.isEmpty() && var2.aaG()) {
            String var3 = WY.getTextWithoutFormattingCodes(var2.getDisplayName());
            if (var3.contains("Click any button")
               || var3.contains("Click a second button")
               || var3.contains("Next button is instantly rewarded")
               || var3.contains("Stained Glass")) {
               this.bUN = var2;
            }
         }
      }
   }

   public Vg b(boolean var1, Vg var2, List<String> var3) {
      if (this.bUD != arP.a.SUPER_PAIRS || this.bUC == null || this.bUO != -1) {
         return var2;
      } else if (!var1 && !var3.isEmpty() && !var2.isEmpty()) {
         String var4 = WY.getTextWithoutFormattingCodes(var2.getDisplayName());
         if (!var4.contains("Click any button")
            && !var4.contains("Click a second button")
            && !var4.contains("Next button is instantly rewarded")
            && !var4.contains("Stained Glass")) {
            return var2;
         } else {
            int var5 = -1;

            for (int var6 = 0; var6 < this.bUC.ZR(); var6++) {
               if (this.bUC.cJ(var6).aaV() == var2.aaV()) {
                  var5 = var6;
                  break;
               }
            }

            if (var5 == -1) {
               return var2;
            } else if (var5 >= this.bUP.length) {
               return var2;
            } else {
               Vg var7 = this.bUP[var5];
               if (var7.isEmpty()) {
                  return var2;
               } else {
                  var3.clear();
                  var3.addAll(var7.dB(false));
                  return var7;
               }
            }
         }
      } else {
         return var2;
      }
   }

   public void gK(int var1) {
      if (var1 != -999 && this.bUD != null && this.bUC != null) {
         switch (this.bUD) {
            case CHRONOMATRON:
               Vg var2 = this.bUC.cJ(49);
               Vg var3 = this.bUC.cJ(var1);
               if (!var2.isEmpty() && var2.aaG() && !var3.isEmpty() && var3.aaG() && this.bUI != null && this.bUE < this.bUI.size()) {
                  boolean var4 = var2.getDisplayName().contains("Timer: ") || var2.getDisplayName().contains("Remember ");
                  if (!var4 || !this.bUI.get(this.bUE).equals(var3.getDisplayName())) {
                     aki.bqW = true;
                  } else if (++this.bUE >= 10 * (this.bUG + 1)) {
                     this.bUG++;
                  }
               }
               break;
            case SUPER_PAIRS:
               Vg var5 = this.bUC.cJ(var1);
               if (this.bUN != null && !var5.isEmpty() && var5.kC().a(this.bUN.kC())) {
                  this.bUO = var1;
                  this.bUT.add(var1);
               }
               break;
            case ULTRA_SEQUENCER:
               if (var1 == this.bUK[this.bUL]) {
                  this.bUL++;
               } else {
                  aki.bqW = true;
               }
         }
      }
   }

   private boolean aZI() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return false;
      } else {
         Va var2 = var1.Zb();
         if (!(var2 instanceof UZ)) {
            return false;
         } else {
            UZ var3 = (UZ)var2;
            if (this.bUC != null && this.bUC.equals(var3)) {
               return true;
            } else {
               if (var3.ZR() > 48) {
                  String var4 = var3.ZQ();
                  if (!Strings.isNullOrEmpty(var4)) {
                     if (var4.contains("Chronomatron")) {
                        this.XI.clear();
                        this.bUE = 0;
                        this.bUH = 0;
                        this.bUI = new ArrayList<>();
                        this.bUD = arP.a.CHRONOMATRON;
                        this.bUC = var3;
                     } else if (var4.contains("Ultrasequencer")) {
                        this.bUL = 1;
                        this.bUK = new int[44];
                        this.bUD = arP.a.ULTRA_SEQUENCER;
                        this.bUC = var3;
                     } else if (var4.contains("Superpairs")) {
                        this.bUN = null;
                        this.bUO = -1;
                        this.bUP = Vm.cT(44);
                        this.bUD = arP.a.SUPER_PAIRS;
                        this.bUC = var3;
                     } else {
                        this.bUD = null;
                     }
                  }
               }

               return this.bUD != null;
            }
         }
      }
   }

   public static boolean c(UZ var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.ZQ();
         if (var1 == null) {
            return false;
         } else {
            for (String var3 : bUz) {
               if (var1.contains(var3)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public void aZJ() {
      boolean var1 = !db.getInstance().fr().is1_12AndUp() || db.getInstance().fr().is1_17AndUp();
      int var2 = var1 ? db.minecraft.US().getGuiLeft() : 0;
      int var3 = var1 ? db.minecraft.US().afT() : 0;
      if (this.bUD == arP.a.SUPER_PAIRS) {
         aCN var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().experimentationSolverColor;
         aCN var5 = new aCN(16777215 ^ var4.brc());

         for (int var6 = 0; var6 < this.bUP.length; var6++) {
            if (!this.bUP[var6].isEmpty()) {
               Vk var7 = this.bUC.cK(var6);
               db.iW.aes();
               db.iW.adX();
               db.iW.adZ();
               Vg var8 = this.bUC.cJ(var6);
               if (!var8.isEmpty() && var8.kC().a(this.bUP[var6].kC())) {
                  this.a(var7.getX() + var2, var7.getY() + var3, "", false, var5);
               } else {
                  this.a(var7.getX() + var2, var7.getY() + var3, "", false, var4);
               }

               short var9 = 140;
               db.iW.s(0.0F, 0.0F, var9);
               this.e(this.bUP[var6], var7.getX() + var2, var7.getY() + var3);
               db.iW.s(0.0F, 0.0F, -var9);
               db.iW.adY();
               db.iW.aea();
               db.iW.aet();
            }
         }
      }

      if (this.bUD == arP.a.CHRONOMATRON) {
         Vg var10 = this.bUC.cJ(49);
         if (!var10.isEmpty() && WY.getTextWithoutFormattingCodes(var10.getDisplayName()).equals("Remember the pattern!")) {
            this.bUE = 0;
            this.bUG = 0;
         } else if (this.bUE < this.bUI.size()) {
            for (int var12 = 9; var12 <= 45; var12++) {
               Vg var14 = this.bUC.cJ(var12);
               if (!var14.isEmpty()) {
                  Vk var16 = this.bUC.cK(var12);
                  aCN var18 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().experimentationSolverColor;
                  if (this.bUE + 1 < this.bUI.size()) {
                     if (this.bUI.get(this.bUE).equals(this.bUI.get(this.bUE + 1))) {
                        if (var14.getDisplayName().equals(this.bUI.get(this.bUE))) {
                           this.a(var16.getX() + var2, var16.getY() + var3, "", false, var18);
                        }
                     } else if (var14.getDisplayName().equals(this.bUI.get(this.bUE))) {
                        this.a(var16.getX() + var2, var16.getY() + var3, "", false, var18);
                     }
                  } else if (var14.getDisplayName().equals(this.bUI.get(this.bUE))) {
                     this.a(var16.getX() + var2, var16.getY() + var3, "", false, var18);
                  }
               }
            }
         }
      }

      if (this.bUD == arP.a.ULTRA_SEQUENCER && this.bUM) {
         Vg var11 = this.bUC.cJ(49);
         if (var11.isEmpty() || WY.getTextWithoutFormattingCodes(var11.getDisplayName()).equals("Remember the pattern!")) {
            return;
         }

         for (int var13 = this.bUL; var13 < this.bUK.length; var13++) {
            if (this.bUK[var13] != 0) {
               Vg var15 = this.bUC.getContents().get(this.bUK[var13]);
               if (var15.aaG() && !var15.getDisplayName().replace("§r", "").equals(" ")) {
                  this.bUL++;
               } else {
                  Vk var17 = this.bUC.cK(this.bUK[var13]);
                  String var19 = String.valueOf(var13);
                  this.a(
                     var17.getX() + var2,
                     var17.getY() + var3,
                     var19,
                     var13 == this.bUL && this.bUM,
                     db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().experimentationSolverColor
                  );
               }
            }
         }
      }
   }

   private void a(int var1, int var2, String var3, boolean var4, aCN var5) {
      if (db.minecraft.US().afN()) {
         int var6 = 0;

         for (int var7 = 0; var7 < var3.length(); var7++) {
            var6 += db.minecraft.UO().h(var3.charAt(var7));
         }

         var6 = var3.length() >= 2 ? var6 / var3.length() / 2 : var6;
         db.iW.aes();
         db.iW.adX();
         db.iW.adZ();
         db.iW.adT();
         if (var4) {
            db.iW.adY();
            db.iW.s(0.0F, 0.0F, 400.0F);
         } else {
            var5 = new aCN(var5.brc());
            var5.dL(var5.getAlpha() * 0.5F);
         }

         db.iY.a(var1, var2, var1 + 16, var2 + 16, var5);
         db.minecraft.UO().c(var3, var1 + var6, var2 + 4, WY.BLACK.getColor(), false);
         if (var4) {
            db.iW.s(0.0F, 0.0F, -400.0F);
            db.iW.adX();
         }

         db.iW.adS();
         db.iW.aea();
         db.iW.adY();
         db.iW.aet();
      }
   }

   public Vg[] aZK() {
      return this.bUP;
   }

   public boolean gL(int var1) {
      return this.isEnabled() && this.bUS && this.bUT.contains(var1);
   }

   public static enum a {
      CHRONOMATRON,
      ULTRA_SEQUENCER,
      SUPER_PAIRS;
   }
}
