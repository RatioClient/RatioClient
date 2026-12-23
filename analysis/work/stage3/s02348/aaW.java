package net.badlion.a;
import mc.*;

import java.util.Map;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(
   bpW = "3.7"
)
public class aaW extends Ys {
   private static final boolean aUw = db.getInstance().fr().is1_17AndUp();
   private static final aaW.b aUx = new aaW.b();
   public static aaW.c aUy = null;
   public static aaW.a aUz;
   @aBP
   private final MutableInt hotbarScale = new MutableInt(0);
   @aBP
   private final MutableDouble hotbarBonusScaling = new MutableDouble(0.0);
   @aBP
   private final MutableInt crosshairScale = new MutableInt(0);
   @aBP
   private final MutableDouble crosshairBonusScaling = new MutableDouble(0.0);
   @aBP
   private final MutableInt inventoryScale = new MutableInt(0);
   @aBP
   private final MutableDouble inventoryBonusScaling = new MutableDouble(0.0);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableInt miscInventoryScale = new MutableInt(0);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableDouble miscInventoryBonusScaling = new MutableDouble(0.0);
   @aBP
   private final MutableInt chestScale = new MutableInt(0);
   @aBP
   private final MutableDouble chestBonusScaling = new MutableDouble(0.0);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableInt craftingTableScale = new MutableInt(0);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableDouble craftingTableBonusScaling = new MutableDouble(0.0);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableInt miscContainerScale = new MutableInt(0);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   private final MutableDouble miscContainerBonusScaling = new MutableDouble(0.0);
   @aBP
   @Deprecated
   private final boolean migrated = false;
   @aBP
   private boolean firstTime = true;

   public aaW() {
      super(LC.cW("GUI"), LC.cW("Allows you to change scale of GUI components"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(96, 95);
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      super.init();
      if (this.firstTime) {
         this.setDefaultValues();
         this.firstTime = false;
      }
   }

   @Override
   public void reset() {
      this.hotbarBonusScaling.setValue(0.0);
      this.crosshairBonusScaling.setValue(0.0);
      this.inventoryBonusScaling.setValue(0.0);
      this.chestBonusScaling.setValue(0.0);
      this.craftingTableBonusScaling.setValue(0.0);
      this.miscInventoryBonusScaling.setValue(0.0);
      this.miscContainerBonusScaling.setValue(0.0);
      this.setDefaultValues();
      super.reset();
   }

   private void setDefaultValues() {
      int var1 = db.minecraft.getGameSettings().aho();
      if (var1 < 0 || var1 > 3) {
         var1 = 3;
      }

      this.hotbarScale.setValue(var1);
      this.crosshairScale.setValue(var1);
      this.inventoryScale.setValue(var1);
      this.chestScale.setValue(var1);
      this.miscInventoryScale.setValue(var1);
      this.miscContainerScale.setValue(var1);
      this.craftingTableScale.setValue(var1);
   }

   private net.badlion.clientcommon.mods.render.crosshair.b ed(int var1) {
      return net.badlion.clientcommon.mods.render.crosshair.b.values()[var1];
   }

   private int c(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      return var1.ordinal();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var3.a(YJ.GENERAL)
         .a(
            new Zn(LC.b("Hotbar Scale"), this.hotbarBonusScaling, -0.5F, 0.5F, 0.01F).a(this.ed(this.hotbarScale.getValue())).N(new aaX(this)),
            new Zn(LC.b("Vanilla Crosshair Scale"), this.crosshairBonusScaling, -0.5F, 0.5F, 0.01F).a(this.ed(this.crosshairScale.getValue())).N(new aaY(this)),
            new Zn(LC.b("Inventory Scale"), this.inventoryBonusScaling, -0.5F, 0.5F, 0.01F).a(this.ed(this.inventoryScale.getValue())).N(new aaZ(this)),
            new Zn(LC.b("Misc. Inventory Scale"), this.miscInventoryBonusScaling, -0.5F, 0.5F, 0.01F)
               .a(this.ed(this.miscInventoryScale.getValue()))
               .N(new aba(this)),
            new Zn(LC.b("Chest Scale"), this.chestBonusScaling, -0.5F, 0.5F, 0.01F).a(this.ed(this.chestScale.getValue())).N(new abb(this)),
            new Zn(LC.b("Crafting Table Scale"), this.craftingTableBonusScaling, -0.5F, 0.5F, 0.01F)
               .a(this.ed(this.craftingTableScale.getValue()))
               .N(new abc(this)),
            new Zn(LC.b("Misc. Container Scale"), this.miscContainerBonusScaling, -0.5F, 0.5F, 0.01F)
               .a(this.ed(this.miscContainerScale.getValue()))
               .N(new abd(this))
         );
      return var3.r(this);
   }

   public int aqe() {
      return this.hotbarScale.intValue();
   }

   public double aqf() {
      return this.hotbarBonusScaling.doubleValue();
   }

   public int aqg() {
      return this.crosshairScale.intValue();
   }

   public double aqh() {
      return this.crosshairBonusScaling.doubleValue();
   }

   public int aqi() {
      return this.inventoryScale.intValue();
   }

   public double aqj() {
      return this.inventoryBonusScaling.doubleValue();
   }

   public int aqk() {
      return this.chestScale.intValue();
   }

   public double aql() {
      return this.chestBonusScaling.doubleValue();
   }

   public int aqm() {
      return this.craftingTableScale.intValue();
   }

   public double aqn() {
      return this.craftingTableBonusScaling.doubleValue();
   }

   public int aqo() {
      return this.miscInventoryScale.intValue();
   }

   public double aqp() {
      return this.miscInventoryBonusScaling.doubleValue();
   }

   public int aqq() {
      return this.miscContainerScale.intValue();
   }

   public double aqr() {
      return this.miscContainerBonusScaling.doubleValue();
   }

   public void bf(int var1, int var2) {
      int var3 = net.badlion.clientcommon.util.F.ig(this.aqo());
      float var4 = (float)db.minecraft.UH() / var1;
      int var5 = (var1 - 320) / 2 * var3;
      int var6 = (var2 - 240) / 2 * var3;
      int var7 = 320 * var3;
      int var8 = 240 * var3;
      var5 = (int)(var5 * var4);
      var6 = (int)(var6 * var4);
      var7 = (int)(var7 * var4);
      var8 = (int)(var8 * var4);
      var7 /= var3;
      var8 /= var3;
      var5 /= var3;
      var6 /= var3;
      db.iW.viewport(var5, var6, var7, var8);
   }

   public static boolean a(aaW.c var0) {
      aaW.b var1 = d(var0);
      boolean var2 = b(var1);
      if (!var2) {
         return false;
      } else {
         aUy = var0;
         a(var1);
         return true;
      }
   }

   public static void a(aaW.b var0) {
      if (aUw) {
         aUz.c(var0);
      } else {
         net.badlion.clientcommon.util.F var1 = new net.badlion.clientcommon.util.F(var0.aUC, var0.scale);
         db.iW.matrixMode(5889);
         db.iW.aer();
         db.iW.c(0.0, (int)var1.bAG(), (int)var1.bAF(), 0.0, 1000.0, 3000.0);
         db.iW.matrixMode(5888);
         db.iW.aer();
         db.iW.s(0.0F, 0.0F, -2000.0F);
      }
   }

   public static void eG(boolean var0) {
      if (var0) {
         aUy = null;
         if (aUw) {
            aUz.adJ();
         } else {
            db.iW.matrixMode(5889);
            db.iW.aer();
            db.iW.c(0.0, net.badlion.clientcommon.util.cb.bCV(), net.badlion.clientcommon.util.cb.bCX(), 0.0, 1000.0, 3000.0);
            db.iW.matrixMode(5888);
            db.iW.aer();
            db.iW.s(0.0F, 0.0F, -2000.0F);
         }
      }
   }

   public static int b(aaW.c var0) {
      aaW.b var1 = d(var0);
      double var2 = var1.aUC;
      int var4 = var1.scale;
      if (var4 == 0) {
         var4 = net.badlion.clientcommon.util.F.ig(var4);
      }

      int var5 = db.minecraft.UH();
      int var6 = (int)((double)var5 / var4);
      double var7 = (double)var5 / var4 > var6 ? var6 + 1 : var6;
      return (int)(var7 - (int)(var7 * var2));
   }

   public static int c(aaW.c var0) {
      aaW.b var1 = d(var0);
      double var2 = var1.aUC;
      int var4 = var1.scale;
      if (var4 == 0) {
         var4 = net.badlion.clientcommon.util.F.ig(var4);
      }

      int var5 = db.minecraft.UI();
      int var6 = (int)((double)var5 / var4);
      double var7 = (double)var5 / var4 > var6 ? var6 + 1 : var6;
      return (int)(var7 - (int)(var7 * var2));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static aaW.b d(aaW.c var0) {
      aaW var1 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
      double var2 = 0.0;
      int var4 = db.minecraft.getGameSettings().aho();
      int var5 = var4;
      aaW.b var6 = aUx;
      if (var1.isEnabled() && (aqe.bNv || !ais.bia.aVU() || var0 == aaW.c.HOTBAR || var0 == aaW.c.CROSSHAIR)) {
         switch (var0) {
            case CHEST:
               var2 = var1.aql();
               var5 = var1.aqk();
               break;
            case CROSSHAIR:
               var2 = var1.aqh();
               var5 = var1.aqg();
               break;
            case INVENTORY:
               var2 = var1.aqj();
               var5 = var1.aqi();
               break;
            case CRAFTING_TABLE:
               var2 = var1.aqn();
               var5 = var1.aqm();
               break;
            case HOTBAR:
               var2 = var1.aqf();
               var5 = var1.aqe();
               break;
            case MISC_INVENTORY:
               var2 = var1.aqp();
               var5 = var1.aqo();
               break;
            case MISC_CONTAINER:
               var2 = var1.aqr();
               var5 = var1.aqq();
         }

         var6.aUC = var2;
         var6.scale = var5;
         return var6;
      } else {
         var6.aUC = var2;
         var6.scale = var4;
         return var6;
      }
   }

   public static int ee(int var0) {
      aaW var1 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
      return var1.isEnabled() && aUy != null ? b(aUy) : var0;
   }

   public static int ef(int var0) {
      aaW var1 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
      return var1.isEnabled() && aUy != null ? c(aUy) : var0;
   }

   public static boolean e(aaW.c var0) {
      return b(d(var0));
   }

   public static boolean b(aaW.b var0) {
      return var0.aUC != 0.0 || var0.scale != db.minecraft.getGameSettings().aho();
   }

   public interface a {
      void c(aaW.b var1);

      void adJ();
   }

   public static final class b {
      public double aUC;
      public int scale;
   }

   public static enum c {
      CHEST,
      CROSSHAIR,
      CRAFTING_TABLE,
      INVENTORY,
      MISC_INVENTORY,
      MISC_CONTAINER,
      HOTBAR;
   }
}
