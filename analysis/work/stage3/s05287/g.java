package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.Yc;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fq;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;

public class g extends ait {
   private transient List<g.a> bGb;
   private transient UP ri;
   private transient Vector3d bGc;
   private transient int adj = 0;
   private transient Yc qA;
   private transient ais skyblockAddons;

   public g() {
      super("Breadcrumbs", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableBreadCrumbs.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableBreadCrumbs.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Enable Breadcrumbs");
   }

   private boolean aTa() {
      if (asw.getCurrentLocation() == null) {
         return false;
      } else {
         boolean var1 = asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT;
         boolean var2 = asw.getCurrentLocation().isCrystalHollows();
         if (this.skyblockAddons != null
            && (this.skyblockAddons.enableBreadCrumbsOnlyDwarvenMines.isTrue() || this.skyblockAddons.enableBreadCrumbsOnlyCrystalHollows.isTrue())) {
            return this.skyblockAddons.enableBreadCrumbsOnlyDwarvenMines.isTrue() && var1 && !var2
               ? true
               : this.skyblockAddons.enableBreadCrumbsOnlyCrystalHollows.isTrue() && var2;
         } else {
            return true;
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (this.aTa()) {
         if (var1 instanceof fY) {
            this.aTb();
         }

         if (var1 instanceof fq) {
            if (this.qA == null) {
               this.qA = db.minecraft.kA();
            } else if (this.qA != db.minecraft.kA()) {
               if (this.bGb != null) {
                  this.bGb.clear();
               }

               this.qA = db.minecraft.kA();
               this.ri = null;
            }

            if (this.ri == null) {
               this.ri = db.minecraft.UP();
            }

            Vector3d var2 = new Vector3d(this.ri.lO(), this.ri.lP(), this.ri.lQ());
            if (this.bGc == null) {
               this.bGc = var2;
            } else if (((fq)var1).lh() && this.bGc.distance(var2) >= 1.0) {
               this.bGc = var2;
               this.aTc();
            }
         }

         if (var1 instanceof fT) {
            if (this.skyblockAddons == null) {
               this.skyblockAddons = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            }

            this.adj++;
         }

         super.onEvent(var1);
      }
   }

   private void aTb() {
      if (this.bGb != null) {
         db.iW.aes();
         db.iW.aen();
         db.iW.dM(false);
         db.iW.adT();
         db.iW.adZ();
         db.iW.aW(770, 771);
         Vector3d var1 = bi.l(db.ja.afe());
         db.iW.b(var1.negate());
         Wf var2 = db.ja;
         aCN var3 = this.skyblockAddons.breadCrumbsColor;
         double var4 = this.skyblockAddons.breadCrumbsSize.doubleValue();
         Iterator var6 = this.bGb.iterator();
         g.a var7 = null;

         while (var6.hasNext()) {
            g.a var8 = (g.a)var6.next();
            if (var8.bGe <= this.adj) {
               var6.remove();
            } else {
               if (this.skyblockAddons.breadCrumbsLine.isTrue() && var7 != null) {
                  this.a(var7.bGd, var8.bGd);
               }

               Vector3d var9 = var8.bGd;
               ass var10 = new ass(var9.x, var9.y, var9.z, var9.x + var4, var9.y + 0.5 * var4, var9.z + var4);
               var2.a(7, Wf.a.POSITION_COLOR);
               var2.A(var10.maxX, var10.minY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.maxY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.maxY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.minY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.minY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.maxY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.maxY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.minY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.maxY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.maxY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.maxY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.maxY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.minY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.minY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.minY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.minY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.minY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.minY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.maxY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.maxX, var10.maxY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.minY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.minY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.maxY, var10.maxZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.A(var10.minX, var10.maxY, var10.minZ).B(var3.bqZ(), var3.bra(), var3.brb(), var3.getAlpha()).endVertex();
               var2.RH();
               var7 = var8;
            }
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aea();
         db.iW.adT();
         db.iW.aem();
         db.iW.dM(true);
         db.iW.adY();
         db.iW.aet();
      }
   }

   private void a(Vector3d var1, Vector3d var2) {
      net.badlion.clientcommon.util.U var3 = this.skyblockAddons.breadCrumbsLineColor.Ay();
      Wf var4 = db.ja;
      double var5 = this.skyblockAddons.breadCrumbsSize.doubleValue();
      GL11.glLineWidth(this.skyblockAddons.breadCrumbsLineThickness.intValue());
      db.iW.color(var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, var3.getAlpha() / 255.0F);
      var4.a(3, Wf.a.POSITION);
      var4.A(var1.x + var5 / 2.0, var1.y + 0.25 * var5, var1.z + var5 / 2.0).endVertex();
      var4.A(var2.x + var5 / 2.0, var2.y + 0.25 * var5, var2.z + var5 / 2.0).endVertex();
      var4.RH();
   }

   private void aTc() {
      if (this.bGb == null) {
         this.bGb = new ArrayList<>();
      }

      if (!this.bGb.isEmpty()) {
         if (this.bGb.get(this.bGb.size() - 1).bGd.distance(this.bGc) >= this.skyblockAddons.breadCrumbsDistance.intValue()) {
            this.bGb.add(new g.a(this.bGc, this.adj + this.skyblockAddons.breadCrumbsDuration.intValue() * 20));
         }
      } else {
         this.bGb.add(new g.a(this.bGc, this.adj + this.skyblockAddons.breadCrumbsDuration.intValue() * 20));
      }
   }

   private static class a {
      public Vector3d bGd;
      public int bGe;

      public a(Vector3d var1, int var2) {
         this.bGd = var1;
         this.bGe = var2;
      }
   }
}
