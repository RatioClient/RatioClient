package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yc;
import net.badlion.a.Yr;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.eL;
import net.badlion.a.eM;
import net.badlion.a.eV;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(
   bpW = "3.5"
)
public class z extends bF {
   public static int bZX = 0;
   public static Map<Integer, Pair<Long, Xe>> bZY = new HashMap<>();
   public static Map<Integer, Pair<Integer, String>> bZZ = new HashMap<>();
   private final transient auh aUF;
   private final transient MutableInt bIW = new MutableInt(-1);
   private transient gp bYX = new gp("Blocks");
   @aBP
   private final MutableBoolean reversedText = new MutableBoolean(false);
   @aBP
   private final gm resetCounterKeybind = new gm();

   public z() {
      super(LC.cW("Block Counter"), LC.cW("Counts how many blocks you have placed during your session"), false);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_RIGHT, 0.5703125F, 0.7777778F, 175.0F, 30.0F, 1920, 1080));
      this.bC(180, 1);
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
   }

   @Override
   public void init() {
      this.customModText.b(this);
      super.init();
      auf.registerCallback(this, auf.BLOCK_COUNT, new A(this));
      this.customModText.bhM().a(auf.BLOCK_COUNT, this.graphicModeSettings.ji().bBe()).d(" " + LC.b("Blocks"), this.graphicModeSettings.ji().bBe());
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_PLACE);
      this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_ADDED);
   }

   @Override
   public void reset() {
      this.bYX = new gp("Blocks");
      this.customModText.bhU();
      this.defaultBox.setSize(175.0F, this.defaultBox.getHeight());
      this.reversedText.setValue(false);
      this.resetCounterKeybind.reset();
      super.reset();
   }

   @Override
   public void registerKeybinds(Yr var1) {
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Block Counter"), LC.b("Reset Counter"), this.resetCounterKeybind, new B(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      super.a(var3, var2);
      var3.a(YJ.GENERAL)
         .a(
            this.selectedRenderMode == gb.GRAPHICS ? new Zh(LC.b("Reversed Text"), this.reversedText) : null,
            new Zp(LC.b("Reset Counter Keybind"), this.resetCounterKeybind)
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (!this.isEnabled()) {
         super.onEvent(var1);
      } else {
         if (var1 instanceof eM) {
            eM var2 = (eM)var1;
            if (var2.kC().isBlock()) {
               int var3 = var2.kB().ajm();
               bZY.put(var3, Pair.of(System.currentTimeMillis(), var2.kD()));
               bZZ.put(this.c(var2.kB(), var2.kD()).ajm(), Pair.of(var3, var2.kC().getName()));
            }
         } else if (var1 instanceof eL) {
            eL var8 = (eL)var1;
            int var10 = var8.kx().ajm();
            Pair var4 = bZY.get(var10);
            if (var4 == null) {
               return;
            }

            Long var5 = (Long)var4.getA();
            Xe var6 = (Xe)var4.getB();
            Xk var7 = this.c(var8.kx(), var6);
            net.badlion.a.db.jp.b(() -> {
               XX var3x = net.badlion.a.db.minecraft.kA().k(var7);
               if (!var3x.alW().akK() && var3x.alW().akD().isBlock()) {
                  if (var5 + 1000L > System.currentTimeMillis()) {
                     bdp();
                  }

                  bZY.remove(var10);
                  bZZ.remove(var7.ajm());
               }
            }, 150L);
         } else if (var1 instanceof eV && net.badlion.a.db.minecraft.kA() != null) {
            Runnable var9 = () -> {
               eV var1x = (eV)var1;
               UI var2x = var1x.kw();
               XX var3x = var2x.XP();
               Yc var4x = net.badlion.a.db.minecraft.kA();
               if (var3x != null && var4x != null) {
                  double var5x = var2x.lO();
                  double var7x = var2x.lP();
                  double var9x = var2x.lQ();
                  Xk var11 = net.badlion.a.db.minecraft.Vr().T((int)Math.floor(var5x), (int)Math.floor(var7x), (int)Math.floor(var9x));
                  XX var12 = var4x.k(var11);
                  int var13 = var11.ajm();
                  Pair var14 = bZZ.get(var13);
                  if (var14 != null && var12.alW() != null && var12.alW().akD().isBlock() && ((String)var14.getB()).equals(var12.alW().akD().getName())) {
                     bdp();
                     bZZ.remove(var13);
                     bZY.remove(var14.getA());
                  }
               }
            };
            if (net.badlion.a.db.minecraft.isMainThread()) {
               var9.run();
            } else {
               net.badlion.a.db.jp.m(var9);
            }
         }

         super.onEvent(var1);
      }
   }

   private Xk c(Xk var1, Xe var2) {
      int var3 = var1.getX();
      int var4 = var1.getY();
      int var5 = var1.getZ();
      switch (var2) {
         case EAST:
            var3++;
            break;
         case WEST:
            var3--;
            break;
         case SOUTH:
            var5++;
            break;
         case NORTH:
            var5--;
            break;
         case UP:
            var4++;
            break;
         case DOWN:
            var4--;
      }

      return net.badlion.a.db.minecraft.Vr().T(var3, var4, var5);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         boolean var2 = bZX == 1;
         boolean var3 = net.badlion.a.db.getInstance().fD().isOpen();
         String var4 = this.reversedText.isFalse()
            ? (var3 ? "9999" : bZX) + " " + (var2 ? LC.b("Block") : LC.b("Blocks"))
            : LC.b("Blocks") + ": " + (var3 ? "9999" : bZX);
         boolean var5 = !this.graphicModeSettings.iG().isFalse() || !net.badlion.a.db.jn.Mm() || var1;
         boolean var6 = this.graphicModeSettings.iG().getValue();
         if (this.ccT == gb.TEXT) {
            this.bYX.setValue(String.valueOf(bZX));
            this.a(this.ccN, new gp[]{this.bYX});
         } else if (this.ccT == gb.GRAPHICS) {
            if (this.customModText.bia()) {
               this.customModText.bhR();
               this.c(this.customModText.bhT(), this.customModText.bhS(), var5);
               this.customModText.a(this.aUF, var1);
            } else {
               int var7 = this.ayg();
               int var8 = this.ayf();
               float var9 = this.graphicModeSettings.js().getValue();
               if (var9 > 1.0F) {
                  float var10 = (float)Math.pow(var9 * 2.0F, 2.0);
                  var7 = (int)(var7 + 5.0F * var10);
               }

               this.c((int)(var7 * (this.getScaleY() / this.getScaleX())), var8, var5);
               this.aUF.c(0.0F, 0.0F, var7, var8, this.graphicModeSettings.jg());
               this.a(
                  0,
                  0,
                  (int)(var7 * this.getScaleX()),
                  (int)(var8 * this.getScaleY()),
                  var6,
                  this.graphicModeSettings.jp().booleanValue(),
                  new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bIW, var4, this.graphicModeSettings.ji())}
               );
            }

            this.fe(var5);
         }
      }
   }

   public static void bdp() {
      bZX++;
   }
}
