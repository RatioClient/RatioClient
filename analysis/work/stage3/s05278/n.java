package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.XU;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.cB;
import org.apache.commons.lang3.time.FastDateFormat;

public class n extends Ys {
   private static final FastDateFormat bRJ = FastDateFormat.getInstance("mm:ss", Locale.ROOT);
   private final transient List<n.b> bRK = new ArrayList<>();
   private transient Yc qA;
   private transient int adj;

   public n() {
      super("GemStoneMineTracker", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      asw var2 = asw.getCurrentLocation();
      return var1.isEnabled() && var1.trackGemstoneMine.isTrue() && var2 != null && var2.isCrystalHollows();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            this.adj++;
            if (this.adj % 20 == 0) {
               this.adj = 0;
               Iterator var2 = this.bRK.iterator();

               while (var2.hasNext()) {
                  n.b var3 = (n.b)var2.next();
                  var3.aYg();
                  if (var3.isExpired()) {
                     var2.remove();
                  }
               }
            }
         } else if (var1 instanceof fY) {
            this.aYd();
         } else if (var1 instanceof eL) {
            eL var4 = (eL)var1;
            this.a(var4.kx(), var4.ky(), var4.kz());
         }

         super.onEvent(var1);
      }
   }

   private void a(Xk var1, XX var2, XX var3) {
      UP var4 = db.minecraft.UP();
      if (var4 != null && !(var4.b(var1) > 10.0)) {
         if (var3.alW().akK()) {
            if (var2.alW().aaZ()) {
               Iterator var5 = this.bRK.iterator();
               boolean var6 = false;

               while (var5.hasNext()) {
                  n.b var7 = (n.b)var5.next();
                  boolean var8 = "NOW".equals(var7.bRN);
                  boolean var9 = var7.E(var1);
                  if (var9 && var8) {
                     var6 = false;
                     var5.remove();
                  } else if (var9) {
                     var6 = true;
                  }
               }

               if (!var6) {
                  this.bRK.add(new n.b(var1.getX(), var1.getY(), var1.getZ(), System.currentTimeMillis(), var2.amk(), null));
               }
            }
         }
      }
   }

   private void aYd() {
      ais var1 = this.getActiveModProfile().getSkyblockAddons();

      for (n.b var3 : this.bRK) {
         List var4 = var3.getText();
         cB.a(var4, var1.fancyFont.booleanValue(), false, var3.x + 0.5, var3.y + 1.0, var3.z + 0.5, true);
      }
   }

   public void aYe() {
      Yc var1 = db.minecraft.kA();
      if (this.qA == null) {
         this.qA = var1;
      } else if (!this.qA.equals(var1)) {
         this.bRK.clear();
         this.qA = var1;
      }
   }

   private static class a {
      private final Xk qx;
      private final XU bRL;

      private a(Xk var1, XU var2) {
         this.qx = var1;
         this.bRL = var2;
      }
   }

   private static class b {
      private static final long bRM = 300000L;
      private final double x;
      private final double y;
      private final double z;
      private final long time;
      private final aCN color;
      private String bRN = "05:00";

      private b(int var1, int var2, int var3, long var4, XU var6) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.time = var4;
         this.color = var6.modColor().brk();
         this.color.dL(1.0F);
      }

      private boolean E(Xk var1) {
         double var2 = this.x - var1.getX();
         double var4 = this.y - var1.getY();
         double var6 = this.z - var1.getZ();
         return var2 * var2 + var4 * var4 + var6 * var6 <= 25.0;
      }

      private void aYg() {
         long var1 = System.currentTimeMillis() - this.time;
         long var3 = 300000L - var1;
         if (var3 < 0L) {
            if (var3 < -300000L) {
               this.bRN = "REMOVE";
            } else {
               this.bRN = "NOW";
            }
         } else {
            this.bRN = n.bRJ.format(var3);
         }
      }

      private boolean isExpired() {
         return "REMOVE".equals(this.bRN);
      }

      private List<cB.a> getText() {
         cB.a var1 = new cB.a("Gem Stone " + this.bRN, this.color);
         return Collections.singletonList(var1);
      }
   }
}
