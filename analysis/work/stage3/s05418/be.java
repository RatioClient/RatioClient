package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YK;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.nc;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class be extends bF {
   private static be.a[] cbW = new be.a[]{
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.IMPOSSIBLE,
      be.a.BOTH,
      be.a.BOTH,
      be.a.BOTH,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.BOTH,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.BOTH,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.BOTH,
      be.a.IMPOSSIBLE,
      be.a.BOTH,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.BOTH,
      be.a.IMPOSSIBLE,
      be.a.BOTH,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.BOTH,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.JUMP,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.IMPOSSIBLE,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP,
      be.a.WALK_OFF,
      be.a.IMPOSSIBLE,
      be.a.JUMP
   };
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private transient auh aUF = new auh(this);
   private transient be.a cbX = be.a.IMPOSSIBLE;
   private transient long cbY = System.currentTimeMillis();
   private final transient gp bYX = new gp("MLGCobweb");
   @aBP
   private boolean useNewSize = false;

   public static be.a ar(double var0) {
      Vector3dc var2 = net.badlion.a.db.minecraft.UP().o(160.0);
      return var2 == null ? null : as(var0 - var2.y());
   }

   public static be.a as(double var0) {
      var0 -= 4.0;
      return !(var0 < 0.0) && !(var0 >= cbW.length) ? cbW[(int)var0] : null;
   }

   public be() {
      super(LC.cW("MLG Cobweb"), LC.cW("Display MLG cobweb helper"), false, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360014155319-MLG-Cobweb-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 80);
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_RIGHT, 0.5F, 1.0F, 130.0F, 30.0F, 1920, 1080));
      this.bC(240, 1);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.ccW = true;
      this.ccY = true;
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.MLG_COBWEB, new bf(this));
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         this.defaultBox.setSize(130.0F, this.defaultBox.getHeight());
      } else {
         this.defaultBox.setSize(150.0F, this.defaultBox.getHeight());
      }

      super.init();
      this.customModText.bhM().a(auf.MLG_COBWEB, this.graphicModeSettings.ji().bBe());
   }

   @Override
   public Set<YK> getModTags() {
      HashSet var1 = new HashSet();
      var1.add(YK.MINIGAME);
      return var1;
   }

   @Override
   public void reset() {
      this.getGraphicModeSettings().ji().bBf();
      this.getGraphicModeSettings().jg().bBf();
      this.getGraphicModeSettings().iG().setValue(false);
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.useNewSize = true;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      super.a(var3, var2);
      return var3.r(this);
   }

   public String gn(boolean var1) {
      be.a var2 = this.cbX;
      if (net.badlion.a.db.getInstance().fD().isOpen() || var1 && (net.badlion.a.db.getInstance().fI().p(nc.rb()) || this.customModText.isEditing())) {
         var2 = be.a.IMPOSSIBLE;
      }

      return var2 == null ? "" : LC.translate(var2.label);
   }

   @Override
   public void onEvent(Event var1) {
      this.iconDimension = new net.badlion.clientcommon.util.aU(110, 110);
      if (var1 instanceof fC) {
         this.getGraphicModeSettings().ji().awq();
         this.getGraphicModeSettings().jg().awq();
         if (!this.gn(true).isEmpty()) {
            this.customModText.bhQ();
         }
      }

      if (var1 instanceof fq) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.cbY > 500L) {
            this.cbY = var2;
            this.cbX = ar(((fq)var1).lf());
         }
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (!this.gn(var1).isEmpty()) {
            switch (this.ccT) {
               case TEXT:
                  this.bYX.setValue(this.gn(var1));
                  this.a(var1, new gp[]{this.bYX});
                  break;
               case GRAPHICS:
                  boolean var2 = this.getGraphicModeSettings().iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
                  if (this.customModText.bia()) {
                     this.customModText.bhR();
                     this.c(this.customModText.bhT(), this.customModText.bhS(), var2);
                     this.customModText.a(this.aUF, var1);
                     this.fe(var2);
                  } else {
                     String var3 = this.gn(var1);
                     boolean var4 = net.badlion.a.db.getInstance().fD().isOpen();
                     int var5 = this.ayg();
                     int var6 = this.ayf();
                     if (!var4) {
                        float var7 = this.graphicModeSettings.js().getValue();
                        if (var7 > 1.0F) {
                           float var8 = (float)Math.pow(var7 * 2.0F, 2.0);
                           var5 = (int)(var5 + 10.0F * var8);
                        }
                     } else {
                        var3 = "MLG Web";
                     }

                     this.c((int)(var5 * (this.getScaleY() / this.getScaleX())), var6, var2);
                     this.aUF.c(0.0F, 0.0F, var5, var6, this.graphicModeSettings.jg());
                     this.a(
                        0,
                        0,
                        (int)(var5 * this.getScaleX()),
                        this.getHeight(),
                        new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, var3)}
                     );
                     this.fe(var2);
                  }
            }
         }
      }
   }

   public static enum a {
      BOTH(LC.cW("Both")),
      WALK_OFF(LC.cW("Walk off")),
      JUMP(LC.cW("Jumping")),
      IMPOSSIBLE(LC.cW("Impossible"));

      public final String label;

      private a(String var3) {
         this.label = var3;
      }
   }
}
