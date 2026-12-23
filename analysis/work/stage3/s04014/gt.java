package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class gt {
   private static final Logger LOGGER = LogManager.getLogger(gt.class);
   private final Map<d, Float> sm = new HashMap<>();
   public final List<gE> sn = new ArrayList<>();
   private final Set<gq> so = new HashSet<>();
   private final gv kE;
   public gw sp;
   private boolean sq = false;
   private double sr = 0.0;
   private double ss = 0.0;
   private boolean st = false;
   private double su;
   private int sv;
   private int sw;

   public gt(gv var1) {
      this.kE = var1;
   }

   public void r(int var1, int var2) {
      boolean var3 = db.minecraft.cG(0);
      if (this.st && var3) {
         this.s(var1, var2);
      } else if (!this.st && var3) {
         if (db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isTrue()) {
            lC var4 = db.getInstance().fI().r(lB.qS());
            if (var4 != null && var4.qR() != null && var4.qR().H(var1, var2)) {
               return;
            }
         }

         this.st = true;
         this.u(var1, var2);
      } else if (this.st && !var3) {
         this.st = false;
         this.t(var1, var2);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void s(int var1, int var2) {
      if (this.sn.size() > 0) {
         double var3 = var1 - this.su;

         for (gE var6 : this.sn) {
            double var7 = var6.ng() - var3;
            switch (this.sp) {
               case TOP_RIGHT:
               case BOTTOM_RIGHT:
                  var7 = var6.ng() + var3;
               default:
                  int var9 = db.minecraft.UH();
                  if (var7 > var9) {
                     var7 = var9;
                  } else if (var7 < 25.0) {
                     var7 = 25.0;
                  }

                  double var10 = var6.nh() / var6.ng();
                  double var12 = var7 * var10;
                  int var14 = db.minecraft.UI();
                  if (var12 > var14) {
                     var12 = var14;
                     var7 = var12 / var10;
                  }

                  int var15 = (int)Math.round(var7);
                  int var16 = (int)Math.round(var12);
                  if ((var6.ng() != var15 || var6.nh() != var16) && var15 >= 1 && var16 >= 1) {
                     double var17 = var15 - var6.ng();
                     double var19 = var16 - var6.nh();
                     double var21 = var6.ne();
                     double var23 = var6.nf();
                     switch (this.sp) {
                        case TOP_RIGHT:
                           var23 = var6.nf() - var19;
                        case BOTTOM_RIGHT:
                        default:
                           break;
                        case TOP_LEFT:
                           var21 = var6.ne() - var17;
                           var23 = var6.nf() - var19;
                           break;
                        case BOTTOM_LEFT:
                           var21 = var6.ne() - var17;
                     }

                     if (var6.mz() instanceof d) {
                        d var25 = (d)var6.mz();
                        float var26 = this.sm.computeIfAbsent(var25, var0 -> var0.getWidth() / var0.getScale());
                        var25.setScale(var15 / var26);
                     } else {
                        var6.mz().setSize(var15, var16);
                     }

                     this.a(var6.mz(), var21, var23);
                  }
            }
         }
      } else if (this.mL()) {
         this.kE.y(var1, var2);
      }
   }

   public void t(int var1, int var2) {
      if (this.sn.size() > 0) {
         this.sn.clear();
      }

      this.sm.clear();
      if (this.sq) {
         LOGGER.info("Mouse drag selection box finished!");
         this.sq = false;
         double var3 = this.sr;
         double var5 = this.ss;
         double var7 = Math.min(var3, (double)var1);
         double var9 = Math.max(var3, (double)var1);
         double var11 = Math.max(var5, (double)var2);
         double var13 = Math.min(var5, (double)var2);

         for (f var16 : db.getInstance().getModProfileManager().aon().cr()) {
            double var17 = var16.getX();
            double var19 = var16.getY();
            double var21 = var16.getWidth();
            double var23 = var16.getHeight();
            if ((var17 > var7 && var17 < var9 || var17 + var21 > var7 && var17 + var21 < var9)
               && (var19 > var13 && var19 < var11 || var19 + var23 > var13 && var19 + var23 < var11)) {
               this.d(var16);
            }
         }
      }
   }

   private void u(int var1, int var2) {
      boolean var3 = false;
      this.sr = var1;
      this.ss = var2;
      int var4 = this.mJ();
      if (!this.v(var1, var2) && !this.x(var1, var2) && !this.w(var1, var2)) {
         for (int var5 = var4; var5 >= 0; var5--) {
            for (f var7 : db.getInstance().getModProfileManager().aon().cr()) {
               double var8 = var7.getX();
               double var10 = var7.getY();
               double var12 = var7.getWidth();
               double var14 = var7.getHeight();
               if (var1 >= var8 && var1 <= var8 + var12 && var2 >= var10 && var2 <= var10 + var14) {
                  this.su = -(var1 - var8);
                  if (!db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LCONTROL)) && !this.e(var7)) {
                     this.mM();
                  } else {
                     for (gq var17 : this.so) {
                        var17.q(var1, var2);
                     }
                  }

                  this.a(new gq(var7, -(var1 - var8), -(var2 - var10)));
                  this.sv = net.badlion.clientcommon.util.cb.kY();
                  this.sw = net.badlion.clientcommon.util.cb.kZ();
                  var3 = true;
               }

               byte var26 = 8;
               boolean var27 = var2 >= var10 + var14 - var26 && var2 <= var10 + var14 + var26;
               boolean var18 = var2 >= var10 - var26 && var2 <= var10 + var26;
               if (var1 >= var8 - var26 && var1 <= var8 + var26) {
                  if (var18) {
                     this.a(var7, gw.TOP_LEFT, var1, var2);
                     var3 = true;
                  }

                  if (var27) {
                     this.a(var7, gw.BOTTOM_LEFT, var1, var2);
                     var3 = true;
                  }
               }

               if (var1 >= var8 + var12 - var26 && var1 <= var8 + var12 + var26) {
                  if (var18) {
                     this.a(var7, gw.TOP_RIGHT, var1, var2);
                     var3 = true;
                  }

                  if (var27) {
                     this.a(var7, gw.BOTTOM_RIGHT, var1, var2);
                     var3 = true;
                  }

                  if (this.sn.size() > 0) {
                     return;
                  }
               }
            }
         }

         if (this.mL() && !var3) {
            boolean var19 = true;

            for (gq var21 : this.so) {
               double var22 = var21.mz().getX();
               double var23 = var21.mz().getY();
               double var24 = var21.mz().getWidth();
               double var25 = var21.mz().getHeight();
               if (var1 >= var22 && var1 <= var22 + var24 && var2 >= var23 && var2 <= var23 + var25) {
                  var19 = false;
               }
            }

            if (var19) {
               LOGGER.info("Clear selected mods! " + this.so.size());
               this.mM();
            }
         }

         if (!var3) {
            this.sq = true;
         }
      } else {
         this.mM();
      }
   }

   public boolean v(int var1, int var2) {
      if (!db.eX()) {
         return false;
      } else {
         for (f var4 : db.getInstance().getWrapper().getModProfileManager().aon().cr()) {
            int var5 = this.kE.mZ();
            int var6 = this.kE.mY();
            float var7 = this.kE.j(var4.getY(), var4.getHeight());
            int var8 = (int)var4.getX() + var5;
            int var9 = (int)var4.getWidth();
            if (net.badlion.clientcommon.util.ap.b(var1, var2, var8, var7, var6, var6)) {
               Object var16 = (Ys)db.getInstance().getWrapper().getActiveModProfile().getModFromBox(var4);
               Optional var17 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().f(var4);
               if (var16 != null || var17.isPresent()) {
                  String var19 = var17.map(aiQ::aDP).orElse(null);
                  Ys var13 = var16 == null ? null : ((Ys)var16).getParentMod();
                  if (var13 != null) {
                     if (var13 instanceof ais && var16 instanceof ait) {
                        var19 = ((ait)var16).aDP();
                     }

                     var16 = var13;
                  }

                  if (var17.isPresent()) {
                     var16 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                  }

                  db.getInstance().fI().o(lB.qS());
                  nc var14 = (nc)db.getInstance().fI().k(nc.rb());
                  if (var14 != null) {
                     var14.aY(true);
                     if (var19 != null) {
                        if (var13 != null) {
                           var13.setCurrentCategoryShown("");
                        }

                        var14.e((Yq)var16, var19);
                     } else {
                        var14.d((Yq)var16);
                     }
                  }
               }

               return true;
            }

            var8 += var9 - var6 - var5;
            if (net.badlion.clientcommon.util.ap.b(var1, var2, var8, var7, var6, var6)) {
               Ys var10 = (Ys)db.getInstance().getWrapper().getActiveModProfile().getModFromBox(var4);
               Optional var11 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().f(var4);
               if (var10 != null) {
                  Ys var12 = var10.getParentMod();
                  if (var12 != null && !(var12 instanceof ais) && !(var12 instanceof net.badlion.clientcommon.mods.render.aO)) {
                     var10 = var12;
                  }

                  var10.setDisabled();
               } else {
                  var11.ifPresent(aiQ::disable);
               }

               nc var18 = db.getInstance().fI().r(nc.rb());
               if (var18 != null) {
                  var18.sf();
               }

               return true;
            }
         }

         return false;
      }
   }

   private boolean w(int var1, int var2) {
      for (f var4 : db.getInstance().getModProfileManager().aon().cr()) {
         if (var4 instanceof h) {
            h var5 = (h)var4;
            if (var5.isEditable()) {
               int var6 = (int)var5.getX();
               int var7 = (int)var5.getY();
               int var8 = (int)var5.getWidth();
               int var9 = (int)var5.getHeight();
               int var10 = var6 + var8 - 13;
               int var11 = var7 - 13;
               byte var12 = 26;
               byte var13 = 26;
               if (net.badlion.clientcommon.util.ap.l(var1, var2, var10, var11, var12, var13)) {
                  gy.b(var5);
                  return true;
               }

               if (var5.getBoxes().size() > 2) {
                  for (i var15 : var5.getBoxes()) {
                     int var16 = (int)var15.getX();
                     int var17 = (int)var15.getY();
                     int var18 = (int)var15.getWidth();
                     int var19 = (int)var15.getHeight();
                     int var20 = var16 + var18 / 2 - 10;
                     int var21 = var17 + var19 / 2 - 10;
                     byte var22 = 20;
                     byte var23 = 20;
                     if (net.badlion.clientcommon.util.ap.l(var1, var2, var20, var21, var22, var23)) {
                        gy.a(var15);
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean x(int var1, int var2) {
      Set var3 = this.mO();
      if (var3.size() >= 2) {
         int var4 = Integer.MAX_VALUE;
         int var5 = Integer.MIN_VALUE;
         int var6 = Integer.MAX_VALUE;
         int var7 = Integer.MIN_VALUE;
         ArrayList var8 = new ArrayList();

         for (gq var10 : var3) {
            f var11 = var10.mz();
            var4 = (int)Math.min((float)var4, var11.getX());
            var5 = (int)Math.max((float)var5, var11.getX() + var11.getWidth());
            var6 = (int)Math.min((float)var6, var11.getY());
            var7 = (int)Math.max((float)var7, var11.getY() + var11.getHeight());
            var8.add(var11);
         }

         int var13 = var4 + (var5 - var4) / 2 - 13;
         int var14 = var6 + (var7 - var6) / 2 - 13;
         byte var15 = 26;
         byte var12 = 26;
         if (net.badlion.clientcommon.util.ap.l(var1, var2, var13, var14, var15, var12)) {
            gy.g(var8);
            return true;
         }
      }

      return false;
   }

   public int mJ() {
      int var1 = 0;

      for (Yq var3 : db.getInstance().getActiveModProfile().getAllMods()) {
         if (var3.getZIndex() > var1) {
            var1 = var3.getZIndex();
         }
      }

      return var1;
   }

   public void a(f var1, gw var2, int var3, int var4) {
      if (!this.e(var1)) {
         this.mM();
         this.d(var1);
      }

      this.sp = var2;

      for (gq var6 : this.so) {
         this.sn.add(new gE(var6.mz()));
      }

      this.su = var3;
   }

   public List<gE> mK() {
      return this.sn;
   }

   public void a(gq var1) {
      this.so.add(var1);
      if (!db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse()) {
         lC var2 = db.getInstance().fI().r(lB.qS());
         if (var2 != null && var2.qR() != null) {
            var2.af(false);
            boolean var3 = false;
            net.badlion.clientcommon.mods.render.aY var4 = null;
            net.badlion.clientcommon.mods.render.dq var5 = null;

            for (gq var7 : this.mN()) {
               for (Yq var9 : db.getInstance().getActiveModProfile().getAllMods()) {
                  if (var9 != null && var9.isEnabled() && var9 instanceof net.badlion.clientcommon.mods.render.bF) {
                     net.badlion.clientcommon.mods.render.bF var10 = (net.badlion.clientcommon.mods.render.bF)var9;
                     if (var7.mz() == var10.mz()) {
                        if (var10.bfs() == null && var10.bft() == null) {
                           var2.qR().b(null, null);
                           return;
                        }

                        if (!var3) {
                           var4 = var10.bfs();
                           var5 = var10.bft();
                           var3 = true;
                        } else if (var10.bfs() != var4 || var10.bft() != var5) {
                           var2.qR().b(null, null);
                           return;
                        }
                        break;
                     }
                  }
               }
            }

            var2.qR().b(var4, var5);
         }
      }
   }

   public void d(f var1) {
      this.a(new gq(var1, 0.0, 0.0));
   }

   public boolean mL() {
      return !this.so.isEmpty();
   }

   public void mM() {
      this.so.clear();
      if (!db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse()) {
         lC var1 = db.getInstance().fI().r(lB.qS());
         if (var1 != null && var1.qR() != null) {
            var1.qR().b(null, null);
            var1.af(true);
         }
      }
   }

   protected boolean e(f var1) {
      for (gq var3 : this.so) {
         if (var3.mz().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public Set<gq> mN() {
      return this.so;
   }

   public Set<gq> mO() {
      HashSet var1 = new HashSet();

      for (gq var3 : this.so) {
         f var4 = var3.mz();
         if (var4 instanceof h) {
            if (((h)var4).isEditable()) {
               var1.add(var3);
            }
         } else {
            Yq var5 = db.getInstance().getActiveModProfile().getModFromBox(var4);
            if (var5 instanceof net.badlion.clientcommon.mods.render.bF) {
               net.badlion.clientcommon.mods.render.bF var6 = (net.badlion.clientcommon.mods.render.bF)var5;
               if (var6.apI()) {
                  var1.add(var3);
               }
            }
         }
      }

      return var1;
   }

   public boolean mP() {
      return this.sq;
   }

   public double mQ() {
      return this.sr;
   }

   public double mR() {
      return this.ss;
   }

   protected boolean mS() {
      return net.badlion.clientcommon.util.cb.kY() != this.sv || net.badlion.clientcommon.util.cb.kZ() != this.sw;
   }

   public boolean mT() {
      return this.st;
   }

   public void a(f var1, double var2, double var4) {
      int var6 = db.minecraft.UH();
      int var7 = db.minecraft.UI();
      if (var1 instanceof i) {
         i var8 = (i)var1;
         var1 = var8.getParent();
         var2 = ((f)var1).getX() + var2 - var8.getX();
         var4 = ((f)var1).getY() + var4 - var8.getY();
      }

      if (var2 + ((f)var1).getWidth() > var6) {
         var2 -= var2 + ((f)var1).getWidth() - var6;
      } else if (var2 < 0.0) {
         var2 = 0.0;
      }

      if (var4 + ((f)var1).getHeight() > var7) {
         var4 -= var4 + ((f)var1).getHeight() - var7;
      } else if (var4 < 0.0) {
         var4 = 0.0;
      }

      double var17 = var2 + ((f)var1).getWidth() / 2.0;
      double var10 = var4 + ((f)var1).getHeight() / 2.0;
      l var12 = l.fromDisplay(var17, var10);
      float var13 = var12.getRelativeX(var2, ((f)var1).getWidth());
      float var14 = var12.getRelativeY(var4, ((f)var1).getHeight());

      try {
         ((f)var1).setPosition(var12, var13, var14);
      } catch (RuntimeException var16) {
         LOGGER.debug("swidth: " + var6);
         LOGGER.debug("sheight: " + var7);
         LOGGER.debug("center x: " + var17);
         LOGGER.debug("center y: " + var10);
         LOGGER.debug("x: " + var2);
         LOGGER.debug("y: " + var4);
         LOGGER.debug("width: " + ((f)var1).getWidth());
         LOGGER.debug("height: " + ((f)var1).getHeight());
         LOGGER.debug("quadrant: " + var12.name());
         LOGGER.debug("xpercent: " + var13);
         LOGGER.debug("ypercent: " + var14);
         throw var16;
      }
   }
}
