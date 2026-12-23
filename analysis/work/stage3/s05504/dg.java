package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Map;
import net.badlion.a.AY;
import net.badlion.a.Aw;
import net.badlion.a.FH;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Wh;
import net.badlion.a.YJ;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yt;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.eX;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class dg extends Ys implements Yt {
   public static boolean ceP = false;
   @aBP
   @Deprecated
   private I.e textColor = I.e.WHITE;
   @aBP
   private aCN tagTextColor = new aCN(-1);
   @aBP
   private MutableBoolean dynamicMode = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   private MutableBoolean allowModApi = new MutableBoolean(true);
   @aBP
   private MutableBoolean roundedCorners = new MutableBoolean();
   @aBP
   @aBX(
      bpW = "4.4.4"
   )
   private MutableBoolean showBackgroundColor = new MutableBoolean(true);
   private transient int ceQ;
   private transient long ceR;
   private transient boolean ceS;
   private transient HashSet<Integer> ceT = new HashSet<>();
   private final transient aCN ceU = new aCN(-5636096);
   private final transient aCN ceV = new aCN(-43691);
   private final transient aCN ceW = new aCN(-171);
   private final transient aCN ceX = new aCN(-11141291);
   private transient int ceY = 0;

   public dg() {
      super(LC.cW("TNT Time"), LC.cW("Shows the remaining time before tnt detonates."), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(100, 100);
      this.names.add("Hypixel");
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_DEATH);
   }

   @Override
   public void reset() {
      this.tagTextColor.setColor(-1);
      this.tagTextColor.d(aCN.a.STATIC);
      this.dynamicMode.setValue(false);
      this.allowModApi.setValue(true);
      this.roundedCorners.setValue(false);
      this.showBackgroundColor.setTrue();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      Map var3 = super.getSettings(var1, var2);
      Map var4 = Ys.addOrSetCategory(var3, YJ.GENERAL);
      String var5 = LC.b("Text Color");
      var4.put(new FH(var2, var5, new AY(this.tagTextColor)), var5);
      String var6 = LC.b("Dynamic Color");
      var4.put(new FH(var2, var6, new Aw(this.dynamicMode)), var6);
      String var7 = LC.b("Allow Mod API");
      String var8 = LC.b("Allow for other servers to hook into this mod to make it more accurate.");
      var4.put(new FH(var2, var7, var8, this, "allowModApi", new Aw(this.allowModApi)), var7);
      String var9 = LC.b("Rounded Corners");
      var4.put(new FH(var2, var9, new Aw(this.roundedCorners)), var9);
      String var10 = LC.b("Show Background");
      var4.put(
         new FH(
            var2,
            var10,
            LC.b("If this is turned off, no background is rendered,{0}otherwise the setting in nametags mod (if enabled){0}is used.", "\n"),
            new Aw(this.showBackgroundColor)
         ),
         var10
      );
      return var3;
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            this.KO();
         } else if (var1 instanceof fY) {
            this.tagTextColor.awq();

            try {
               ceP = true;
               this.dw(net.badlion.a.db.minecraft.UR().ake());
            } finally {
               ceP = false;
            }
         } else if (var1 instanceof eX) {
            eX var2 = (eX)var1;
            int var3 = var2.kw().Wy();
            this.ceT.remove(var3);
         }

         super.onEvent(var1);
      }
   }

   private void KO() {
      UP var1 = net.badlion.a.db.minecraft.UP();
      if (var1 != null) {
         Vg var2 = var1.YE();
         if (var2.isEmpty() || var2.kC() == null) {
            return;
         }

         if (!var2.aaG()) {
            return;
         }

         String var3 = var2.getDisplayName();
         if (var3.contains("Superboom TNT") && this.ceS) {
            if (var2.getStackSize() != this.ceQ) {
               this.ceS = false;
               this.ceR = System.currentTimeMillis();
            } else {
               this.ceQ = var2.getStackSize();
            }
         }
      }

      if (this.ceR > 250L) {
         this.ceS = true;
      }
   }

   private void dw(float var1) {
      Yc var2 = net.badlion.a.db.minecraft.kA();
      if (var2 != null) {
         for (UI var4 : var2.getEntities()) {
            if (var4.Xx() != -1) {
               if (var4.Xx() == 80 && !this.ceS) {
                  this.ceT.add(var4.Wy());
               }

               aCN var5 = this.bD(var4.Xx(), var4.Wy());
               String var6 = this.O((var4.Xx() + this.getOffset(var4.Wy())) / 20.0F);
               if (net.badlion.a.db.kG.a(null) && !this.roundedCorners.getValue()) {
                  double var19 = net.badlion.a.db.minecraft.getRenderManager().acs();
                  double var9 = net.badlion.a.db.minecraft.getRenderManager().act();
                  double var11 = net.badlion.a.db.minecraft.getRenderManager().acu();
                  double var13 = var4.Xu() + (var4.lO() - var4.Xu()) * var1;
                  double var15 = var4.Xv() + (var4.lP() - var4.Xv()) * var1;
                  double var17 = var4.Xw() + (var4.lQ() - var4.Xw()) * var1;
                  if (net.badlion.a.db.getInstance().fr() != aBS.v1_7) {
                     var15 += 0.5;
                  }

                  net.badlion.a.db.kG
                     .a(
                        var4.WI(),
                        var4.XF().aBu,
                        net.badlion.clientcommon.util.ab.mp(var6),
                        var13 - var19,
                        var15 - var9 + var4.getHeight(),
                        var17 - var11,
                        var5.brc(),
                        false,
                        this.tagTextColor.brj()
                     );
               } else {
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  Wh.k(var4);
                  int var7 = net.badlion.a.db.minecraft.getRenderManager().i(var4);
                  aCN var8 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic();
                  if (this.showBackgroundColor.isFalse()) {
                     var8 = aCN.csq;
                  }

                  Wh.a(
                     net.badlion.clientcommon.util.ab.mp(var6),
                     0,
                     0,
                     false,
                     var5.brc(),
                     var5.brc(),
                     var7,
                     this.roundedCorners.isTrue() ? 1.0F : 0.0F,
                     false,
                     var8
                  );
                  net.badlion.clientcommon.util.aF.glPopMatrix();
               }
            }
         }
      }
   }

   private aCN bD(int var1, int var2) {
      if (this.dynamicMode.isFalse()) {
         return this.tagTextColor;
      } else if (var1 < 10) {
         return this.ceU;
      } else {
         int var3 = 80 + this.getOffset(var2);
         double var4 = (double)var1 / var3;
         if (var4 < 0.33) {
            return this.ceV;
         } else {
            return var4 < 0.66 ? this.ceW : this.ceX;
         }
      }
   }

   private int getOffset(int var1) {
      if (this.ceY != 0) {
         return this.ceY;
      } else {
         UP var2 = net.badlion.a.db.minecraft.UP();
         aKv var3 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
         if (var2 != null && var3.atA()) {
            aKv.b var4 = var3.bEb();
            if (var4 != null) {
               if (var4.bEk() != null) {
                  if (var4.bEk().equalsIgnoreCase("BEDWARS") && !net.badlion.a.db.getInstance().fr().is1_8AndUp()) {
                     return -29;
                  }

                  if (var4.bEk().equalsIgnoreCase("SKYBLOCK") && this.ceT.contains(var1)) {
                     return -38;
                  }
               }

               if (var4.getMode() != null && var4.getMode().equalsIgnoreCase("PVP_CTW")) {
                  return -38;
               }
            }
         }

         return 0;
      }
   }

   private String O(double var1) {
      long var3 = (int)Math.round(var1 * 100.0);
      long var5 = var3 % 100L;
      if (var5 == 0L) {
         return var3 / 100L + ".00";
      } else if (var5 % 10L == 0L) {
         return var3 / 100L + "." + var5;
      } else {
         StringBuilder var7 = new StringBuilder(var3 / 100L + ".");
         if (var5 < 10L) {
            var7.append("0").append(var5);
         } else {
            var7.append(var5);
         }

         return var7.toString();
      }
   }

   @Override
   public void h(JsonObject var1) {
      if (this.allowModApi.isTrue()) {
         this.ceY = var1.get("fuseOffset").getAsInt();
      }
   }

   @Override
   public void anD() {
      this.ceY = 0;
   }

   public MutableBoolean bgt() {
      return this.showBackgroundColor;
   }

   public static dg bgu() {
      return net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getTntTime();
   }
}
