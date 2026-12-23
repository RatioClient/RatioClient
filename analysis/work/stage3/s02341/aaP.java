package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class aaP extends net.badlion.clientcommon.mods.render.bF {
   @aBP
   private final MutableBoolean showBossBar = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showBossText = new MutableBoolean(true);
   @aBP
   MutableBoolean customBar = new MutableBoolean(false);
   @aBP
   private aCN barColor = new aCN(-9633582);
   @aBP
   private aCN backgroundColor = new aCN(-13041620);
   @aBP
   private aCN barOutlineColor = new aCN(-14811079);
   @aBP
   private aCN textColor = new aCN(-1);
   @aBP
   private MutableDouble textPos = new MutableDouble(0.5);
   private transient int aTN = 182;
   private transient List<Pair<Xl, Float>> aTO = null;
   private transient boolean aTP;
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> aTQ = new aaQ(this);

   public aaP() {
      super(LC.cW("Boss Bar"), LC.cW("Custom Ender Dragon/Wither boss bar"), true, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991599-BossBar-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(111, 78);
      this.names.addAll(Arrays.asList("Ender Dragon bar", "Countdown", "Timer"));
      this.h(new net.badlion.a.b(l.TOP_CENTER, 0.5F, 0.0F, 364.0F, 38.0F, 1920, 1080));
      this.a(new gb[]{gb.GRAPHICS});
      this.forceAddMod = true;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zh(LC.b("Boss Bar"), this.showBossBar, this.aTQ), new Zh(LC.b("Boss Text"), this.showBossText, this.aTQ));
      var3.fg(LC.b("Custom")).a(new Zh(LC.b("Custom Bar"), this.customBar, this.aTQ));
      if (this.customBar.isTrue()) {
         var3.fg(LC.b("Custom"))
            .a(
               new Zs(LC.b("Text"), this.textColor),
               new Zj(LC.b("Background"), this.backgroundColor).aoK(),
               new Zj(LC.b("Outline"), this.barOutlineColor).aoK(),
               new Zj(LC.b("Bar"), this.barColor).aoK(),
               new Zl(LC.b("Text Position"), this.textPos, 0.0F, 1.0F, 0.1F)
            );
      }

      return var3.r(this);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.apJ() && db.getInstance().fD().isOpen()) {
         this.apF();
      }
   }

   private void apF() {
      this.barOutlineColor.awq();
      this.barColor.awq();
      this.backgroundColor.awq();
      if (this.textColor.isEnabled()) {
         this.textColor.awq();
      }

      this.aDY();
      net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
      byte var1 = 0;
      int var2 = 0;
      if (db.getInstance().fD().isOpen()) {
         ArrayList var4 = new ArrayList();
         var4.add(new Pair<>(net.badlion.clientcommon.util.ab.mp("Wither"), 0.5F));
         this.aTO = var4;
         if (this.apL()) {
            Xl var3 = net.badlion.clientcommon.util.ab.mp("Wither");
            int var5 = (int)((this.aTN + 3 - db.minecraft.UO().g(var3)) * 0.5);
            db.minecraft.UO().a(var3, var1 + var5, var2 + 2, null, true);
            var2 += 10;
         }

         if (this.apK()) {
            net.badlion.clientcommon.util.aP.a(var1, var2 + 1, var1 + this.aTN, var2 + 3 + 3, 2.0F, -14286818);
            net.badlion.clientcommon.util.aP.a(var1 + 1, var2 + 2, this.aTN - 1, var2 + 3 + 2, 2.0F, -11993031);
            net.badlion.clientcommon.util.aP.a(var1 + 1, var2 + 2, (int)(var1 + this.aTN * 0.5F) - 1, var2 + 3 + 2, 2.0F, -11992948);
         }
      } else {
         if (this.aTO == null) {
            this.aTO = this.dr();
         }

         int var10 = this.aTO.size();
         this.aTO = this.dr();
         if (this.aTO.size() != var10) {
            yM var11 = db.getInstance().fI().r(nc.rb());
            if (var11 == null || nc.Gl == this) {
               this.aTQ.update(null);
            }
         }

         for (Pair var6 : this.aTO) {
            if (db.getInstance().getActiveModProfile().getSkyblockAddons().aDb().isEnabled()
               && asw.getCurrentLocation() != null
               && (asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT)) {
               db.getInstance().getActiveModProfile().getSkyblockAddons().aDb().jI(((Xl)var6.getA()).ajq());
            }

            if (this.apL()) {
               Xl var9 = (Xl)var6.getA();
               if (this.textColor.isEnabled()) {
                  Xl var7 = WY.getTextOnlyWithFormatting(var9);
                  int var8 = (int)((this.aTN - db.minecraft.UO().g(var9)) * this.textPos.getValue());
                  db.minecraft.UO().a(var7, var1 + var8, var2 + 2, this.textColor, true);
               } else {
                  int var13 = (int)((this.aTN - db.minecraft.UO().g(var9)) * this.textPos.getValue());
                  db.minecraft.UO().a(var9, var1 + var13, var2 + 2, this.textColor, true);
               }

               var2 += db.minecraft.UO().h(var9) + 1 + 2;
            }

            if (this.apK()) {
               net.badlion.clientcommon.util.aP.a(var1, var2 + 2, var1 + this.aTN, var2 + 3 + 4, 2.0F, this.barOutlineColor.brc());
               net.badlion.clientcommon.util.aP.a(var1 + 1, var2 + 3, var1 + this.aTN - 1, var2 + 3 + 3, 2.0F, this.backgroundColor.brc());
               if ((Float)var6.getB() != 0.0F) {
                  net.badlion.clientcommon.util.aP.a(
                     var1 + 1, var2 + 3, (int)(var1 + this.aTN * (Float)var6.getB()) - 1, var2 + 3 + 3, 2.0F, this.barColor.brc()
                  );
               }

               var2 += 5;
            }

            var2 += 2;
         }
      }

      this.aDZ();
   }

   private int apG() {
      int var1 = 0;
      int var2 = this.aTO == null ? 0 : this.aTO.size();
      if (this.showBossText.isTrue()) {
         var1 += 22 * var2;
      }

      if (this.showBossBar.isTrue()) {
         var1 += 14 * var2;
      }

      return var1 == 0 ? 38 : var1;
   }

   @Override
   public void reset() {
      this.setEnabled(true);
      this.showBossBar.setValue(true);
      this.showBossText.setValue(true);
      this.customBar.setValue(false);
      this.barColor = new aCN(-9633582);
      this.backgroundColor = new aCN(-13041620);
      this.barOutlineColor = new aCN(-14811079);
      this.textColor = new aCN(-1);
      this.textPos = new MutableDouble(0.5);
      this.aTO = null;
      this.defaultBox.setSize(364.0F, 38.0F);
      this.apM();
      super.reset();
      this.aTQ.update(null);
   }

   @Override
   public void init() {
      this.offsetX = -2;
      if (!this.customBar.getValue()) {
         this.bfr();
      }

      super.init();
      this.aTP = false;
      this.aTQ.update(new MutableBoolean(true));
   }

   @Override
   public boolean apH() {
      return this.customBar.booleanValue();
   }

   @Override
   public boolean apI() {
      return false;
   }

   public List<Pair<Xl, Float>> dr() {
      return db.getInstance().fF().dr();
   }

   public boolean apJ() {
      return this.customBar.isTrue();
   }

   public boolean apK() {
      return this.showBossBar.isTrue() && this.isEnabled();
   }

   public boolean apL() {
      return this.showBossText.isTrue() && this.isEnabled();
   }

   private void apM() {
      if (this.isEnabled()) {
         Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
         if (this.apH() && !var1.isBoxRegistered(this.box)) {
            var1.registerBox(this.box);
         } else if (!this.apH() && var1.isBoxRegistered(this.box)) {
            var1.unregisterBox(this.box);
         }
      }
   }

   public static boolean apN() {
      if (db.getInstance().fD().isOpen()) {
         return true;
      } else {
         Yl var0 = db.getInstance().getActiveModProfile();
         if (var0 == null) {
            return false;
         } else {
            aaP var1 = var0.getBossBar();
            if (!var1.apJ()) {
               return false;
            } else {
               var1.apF();
               return true;
            }
         }
      }
   }
}
