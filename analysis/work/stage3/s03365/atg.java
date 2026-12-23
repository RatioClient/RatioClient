package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class atg extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(atg.class);
   @aBP
   private final MutableFloat lineThickness = new MutableFloat(1.0F);
   @aBP
   private final MutableFloat markerOutlineOffset = new MutableFloat(0.02F);
   @aBP
   private final aCN cuboidFirstPos = new aCN(-16711936);
   @aBP
   private final aCN cuboidSecondPos = new aCN(-16776961);
   @aBP
   private final aCN cuboidGrid = new aCN(1090453504);
   @aBP
   private final aCN ellipsoidMarker = new aCN(-5176324);
   @aBP
   private final aCN ellipsoidGrid = new aCN(1090453504);
   @aBP
   private final aCN cylBottom = new aCN(1073742079);
   @aBP
   private final aCN cylTop = new aCN(1073807104);
   @aBP
   private final aCN cylMarker = new aCN(-5176324);
   @aBP
   private final aCN cylGrid = new aCN(1090453504);
   @aBP
   private final aCN polyMarker = new aCN(-15614782);
   @aBP
   private final aCN polyGrid = new aCN(1090453504);
   @aBP
   private final aCN polyhedronFirstMarker = new aCN(-16711936);
   @aBP
   private final aCN polyhedronSecondaryMarker = new aCN(-15614782);
   @aBP
   private final aCN polyhedronLine = new aCN(-65536);
   private static final Map<Integer, atg.c> bYy = new HashMap<>();
   private static final Set<atg.d> bYz = new HashSet<>();
   private static final net.badlion.clientcommon.util.cD bYA = new net.badlion.clientcommon.util.cD();
   private static atg.f bYB = atg.f.CUBOID;
   private static atg.b bYC;
   private static atg.e bYD;
   private static atg.a bYE;
   private static boolean bYF = false;
   private transient boolean Cj = true;

   public atg() {
      super(LC.cW("World Edit CUI"), LC.cW("Visualize your world edit selection"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 129);
      this.forceNoLiteIcon = true;
   }

   @Override
   public void init() {
      super.init();
      this.cuboidFirstPos.e(aCN.a.STATIC);
      this.cuboidSecondPos.e(aCN.a.STATIC);
      this.cuboidGrid.e(aCN.a.STATIC);
      this.ellipsoidMarker.e(aCN.a.STATIC);
      this.ellipsoidGrid.e(aCN.a.STATIC);
      this.cylBottom.e(aCN.a.STATIC);
      this.cylTop.e(aCN.a.STATIC);
      this.cylMarker.e(aCN.a.STATIC);
      this.cylGrid.e(aCN.a.STATIC);
      this.polyMarker.e(aCN.a.STATIC);
      this.polyGrid.e(aCN.a.STATIC);
      this.polyhedronFirstMarker.e(aCN.a.STATIC);
      this.polyhedronSecondaryMarker.e(aCN.a.STATIC);
      this.polyhedronLine.e(aCN.a.STATIC);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.Cj = true;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fY) {
         this.cuboidFirstPos.awq();
         this.cuboidSecondPos.awq();
         this.cuboidGrid.awq();
         this.ellipsoidMarker.awq();
         this.ellipsoidGrid.awq();
         this.cylBottom.awq();
         this.cylTop.awq();
         this.cylMarker.awq();
         this.cylGrid.awq();
         this.polyMarker.awq();
         this.polyGrid.awq();
         this.polyhedronFirstMarker.awq();
         this.polyhedronSecondaryMarker.awq();
         this.polyhedronLine.awq();
         if (this.Cj) {
            try {
               bYA.bDl();
               switch (bYB) {
                  case CUBOID:
                     this.bcc();
                     break;
                  case ELLIPSOID:
                     this.bcd();
                     break;
                  case CYLINDER:
                     this.bce();
                     break;
                  case POLYGON2D:
                     this.bcf();
                     break;
                  case POLYHEDRON:
                     this.bcg();
               }

               bYA.bDm();
            } catch (Throwable var3) {
               bYA.bDl();
               LOGGER.catching(var3);
               db.getInstance().fJ().a(new aHI().lM(LC.b("World Edit CUI")).lN(LC.b("The area has become too big to be rendered")).a(aHH.a.ERROR).byS());
            }

            this.Cj = false;
         }

         bYA.ee(this.lineThickness.getValue());
      }

      if (var1 instanceof fI) {
         bYB = atg.f.CUBOID;
         bYy.clear();
         bYz.clear();
         bYC = null;
         bYD = null;
         bYE = null;
         bYA.bDl();
         bYF = false;
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (var1) {
         this.bcb();
      }
   }

   @Override
   public void reset() {
      this.lineThickness.setValue(1.0F);
      this.markerOutlineOffset.setValue(0.02F);
      this.cuboidFirstPos.setColor(-16711936);
      this.cuboidSecondPos.setColor(-16776961);
      this.cuboidGrid.setColor(1090453504);
      this.ellipsoidMarker.setColor(-5176324);
      this.ellipsoidGrid.setColor(1090453504);
      this.cylBottom.setColor(1073742079);
      this.cylTop.setColor(1073807104);
      this.cylMarker.setColor(-5176324);
      this.cylGrid.setColor(1090453504);
      this.polyMarker.setColor(-15614782);
      this.polyGrid.setColor(1090453504);
      this.polyhedronFirstMarker.setColor(-16711936);
      this.polyhedronSecondaryMarker.setColor(-15614782);
      this.polyhedronLine.setColor(-65536);
      super.reset();
      this.Cj = true;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      ath var5 = new ath(this);
      var4.a(new Zl(LC.b("Line Thickness"), new ati(this), this.lineThickness.floatValue(), 1.0F, 10.0F, 1.0F));
      var4.a(new Zl(LC.b("Marker Outline Offset"), new atj(this), this.markerOutlineOffset.floatValue(), 0.0F, 1.0F, 0.01F));
      YQ var6 = var3.fg(LC.b("Cuboid"));
      var6.a(
         new Zj(LC.b("First Marker"), this.cuboidFirstPos, var5).aoK(),
         new Zj(LC.b("Second Marker"), this.cuboidSecondPos, var5).aoK(),
         new Zj(LC.b("Grid"), this.cuboidGrid, var5).aoK()
      );
      YQ var7 = var3.fg(LC.b("Ellipsoid"));
      var7.a(new Zj(LC.b("Marker"), this.ellipsoidMarker, var5).aoK(), new Zj(LC.b("Grid"), this.ellipsoidGrid, var5).aoK());
      YQ var8 = var3.fg(LC.b("Cylinder"));
      var8.a(
         new Zj(LC.b("Bottom"), this.cylBottom, var5).aoK(),
         new Zj(LC.b("Top"), this.cylTop, var5).aoK(),
         new Zj(LC.b("Marker"), this.cylMarker, var5).aoK(),
         new Zj(LC.b("Grid"), this.cylGrid, var5).aoK()
      );
      YQ var9 = var3.fg(LC.b("Polygon"));
      var9.a(new Zj(LC.b("Marker"), this.polyMarker, var5).aoK(), new Zj(LC.b("Grid"), this.polyGrid, var5).aoK());
      YQ var10 = var3.fg(LC.b("Polyhedron"));
      var10.a(
         new Zj(LC.b("First Marker"), this.polyhedronFirstMarker, var5).aoK(),
         new Zj(LC.b("Secondary Markers"), this.polyhedronSecondaryMarker, var5).aoK(),
         new Zj(LC.b("Lines"), this.polyhedronLine, var5).aoK()
      );
      return var3.r(this);
   }

   public void bcb() {
      if (this.isEnabled() && !bYF) {
         String var1 = "REGISTER";
         String var2 = "WECUI\u0000worldedit:cui";
         if (db.getInstance().fr().is1_14AndUp()) {
            var1 = "minecraft:register";
            var2 = "worldedit:cui";
         }

         db.minecraft.k(var1, var2);
         bYF = true;
      }
   }

   public void kp(String var1) {
      try {
         String[] var2 = var1.split("\\|");
         String var3 = var2[0];
         switch (var3) {
            case "s":
               bYB = atg.f.valueOf(var2[1].toUpperCase(Locale.ROOT));
               bYy.clear();
               bYz.clear();
               bYC = null;
               bYD = null;
               bYE = null;
               break;
            case "p":
               atg.c var8 = new atg.c(Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), Integer.parseInt(var2[3]), Integer.parseInt(var2[4]), null);
               bYy.put(var8.id, var8);
               if (bYB == atg.f.POLYHEDRON) {
                  bYz.clear();
               }
               break;
            case "p2":
               atg.c var5 = new atg.c(Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), 0, Integer.parseInt(var2[3]), null);
               bYy.put(var5.id, var5);
               break;
            case "poly":
               bYz.add(new atg.d(Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), Integer.parseInt(var2[3]), null));
               break;
            case "mm":
               bYC = new atg.b(Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), null);
               break;
            case "e":
               int var6 = Integer.parseInt(var2[1]);
               if (var6 == 0) {
                  bYy.put(0, new atg.c(0, Integer.parseInt(var2[2]), Integer.parseInt(var2[3]), Integer.parseInt(var2[4]), null));
               } else {
                  bYD = new atg.e(Integer.parseInt(var2[2]), Integer.parseInt(var2[3]), Integer.parseInt(var2[4]));
               }
               break;
            case "cyl":
               bYE = new atg.a(
                  Integer.parseInt(var2[1]), Integer.parseInt(var2[2]), Integer.parseInt(var2[3]), Double.parseDouble(var2[4]), Double.parseDouble(var2[5])
               );
         }

         this.Cj = true;
      } catch (Exception var7) {
         LOGGER.error("Received invalid world edit data: " + var1);
      }
   }

   private void bcc() {
      atg.c var1 = bYy.get(0);
      atg.c var2 = bYy.get(1);
      if (var1 != null && var2 != null) {
         bYA.a(var1.bch(), var2.bch(), this.cuboidGrid);
      }

      if (var1 != null) {
         this.a(var1, this.cuboidFirstPos);
      }

      if (var2 != null) {
         this.a(var2, this.cuboidSecondPos);
      }
   }

   private void bcd() {
      if (bYD != null && bYy.size() >= 1) {
         atg.c var1 = bYy.get(0);
         int var2 = var1.x - bYD.bYO;
         int var3 = var1.x + bYD.bYO;
         int var4 = var1.y - bYD.bYP;
         int var5 = var1.y + bYD.bYP;
         int var6 = var1.z - bYD.bYQ;
         int var7 = var1.z + bYD.bYQ;
         Vector3d var8 = new Vector3d(var1.x, var1.y, var1.z);
         Vector3d var9 = new Vector3d(bYD.bYO + 0.5, bYD.bYP + 0.5, bYD.bYQ + 0.5);
         HashSet var10 = new HashSet();

         for (int var11 = var2; var11 <= var3; var11++) {
            for (int var12 = var4; var12 <= var5; var12++) {
               for (int var13 = var6; var13 <= var7; var13++) {
                  Vector3d var14 = new Vector3d(var11, var12, var13);
                  double var15 = var14.sub(var8).div(var9).lengthSquared();
                  if (var15 <= 1.0) {
                     var10.add(new Vector3i(var11, var12, var13));
                  }
               }
            }
         }

         for (Vector3ic var19 : this.a(var10, false)) {
            bYA.a(new XH(var19.x(), var19.y(), var19.z()), this.ellipsoidGrid);
         }

         this.a(var1, this.ellipsoidMarker);
         this.a(new atg.c(0, var1.x + bYD.bYO, var1.y, var1.z, null), this.ellipsoidMarker);
         this.a(new atg.c(0, var1.x, var1.y + bYD.bYP, var1.z, null), this.ellipsoidMarker);
         this.a(new atg.c(0, var1.x, var1.y, var1.z + bYD.bYQ, null), this.ellipsoidMarker);
      }
   }

   private void bce() {
      if (bYE != null && bYC != null) {
         double var1 = bYE.x;
         double var3 = bYE.z;
         double var5 = bYE.bYI + 0.5;
         double var7 = bYE.bYJ;
         int var9 = bYE.x - (int)bYE.bYI;
         int var10 = bYE.x + (int)bYE.bYI;
         int var11 = bYE.z - (int)bYE.bYJ;
         int var12 = bYE.z + (int)bYE.bYJ;
         HashSet var13 = new HashSet();

         for (int var14 = var9; var14 <= var10; var14++) {
            for (int var15 = var11; var15 <= var12; var15++) {
               double var16 = (var14 - var1) / var5;
               double var18 = (var15 - var3) / var7;
               double var20 = var16 * var16 + var18 * var18;
               if (var20 <= 1.0) {
                  var13.add(new Vector3i(var14, 0, var15));
               }
            }
         }

         Set var22 = this.a(var13, true);

         for (int var23 = bYC.min; var23 <= bYC.max; var23++) {
            for (Vector3ic var26 : var22) {
               aCN var17;
               if (var23 == bYC.min) {
                  var17 = this.cylBottom;
               } else if (var23 == bYC.max) {
                  var17 = this.cylTop;
               } else {
                  var17 = this.cylGrid;
               }

               bYA.a(new XH(var26.x(), var23, var26.z()), var17);
            }
         }

         int var24 = (bYC.min + bYC.max) / 2;
         this.a(new atg.c(0, bYE.x, bYC.min, bYE.z, null), this.cylMarker);
         this.a(new atg.c(0, bYE.x, bYC.max, bYE.z, null), this.cylMarker);
         this.a(new atg.c(0, bYE.x, var24, bYE.z, null), this.cylMarker);
         this.a(new atg.c(0, bYE.x + (int)bYE.bYI, var24, bYE.z, null), this.cylMarker);
         this.a(new atg.c(0, bYE.x, var24, bYE.z + (int)bYE.bYI, null), this.cylMarker);
      }
   }

   private void bcf() {
      if (bYC != null) {
         int var1 = Integer.MAX_VALUE;
         int var2 = Integer.MAX_VALUE;
         int var3 = -2147483647;
         int var4 = -2147483647;

         for (atg.c var6 : bYy.values()) {
            var1 = Math.min(var1, var6.x);
            var3 = Math.max(var3, var6.x);
            var2 = Math.min(var2, var6.z);
            var4 = Math.max(var4, var6.z);
         }

         HashSet var8 = new HashSet();

         for (int var10 = var1; var10 <= var3; var10++) {
            for (int var7 = var2; var7 <= var4; var7++) {
               if (this.e(var10, var7)) {
                  var8.add(new Vector3i(var10, bYC.min, var7));
               }
            }
         }

         for (Vector3ic var13 : this.a(var8, true)) {
            bYA.f(var13.x(), bYC.min, var13.z(), var13.x() + 1, bYC.max, var13.z() + 1, this.polyGrid);
         }

         for (atg.c var14 : bYy.values()) {
            bYA.f(var14.x, bYC.min, var14.z, var14.x + 1, bYC.max, var14.z + 1, this.polyMarker);
         }
      }
   }

   private void bcg() {
      for (atg.d var2 : bYz) {
         atg.c var3 = bYy.get(var2.bYL);
         atg.c var4 = bYy.get(var2.bYM);
         atg.c var5 = bYy.get(var2.bYN);
         bYA.h(var3.x + 0.5F, var3.y + 0.5F, var3.z + 0.5F, var4.x + 0.5F, var4.y + 0.5F, var4.z + 0.5F, this.polyhedronLine);
         bYA.h(var4.x + 0.5F, var4.y + 0.5F, var4.z + 0.5F, var5.x + 0.5F, var5.y + 0.5F, var5.z + 0.5F, this.polyhedronLine);
         bYA.h(var5.x + 0.5F, var5.y + 0.5F, var5.z + 0.5F, var3.x + 0.5F, var3.y + 0.5F, var3.z + 0.5F, this.polyhedronLine);
      }

      for (Entry var7 : bYy.entrySet()) {
         this.a((atg.c)var7.getValue(), var7.getKey() == 0 ? this.polyhedronFirstMarker : this.polyhedronSecondaryMarker);
      }
   }

   public void a(atg.c var1, aCN var2) {
      bYA.f(var1.x, var1.y, var1.z, var1.x + 1, var1.y + 1, var1.z + 1, var2);
      bYA.f(
         var1.x - this.markerOutlineOffset.getValue(),
         var1.y - this.markerOutlineOffset.getValue(),
         var1.z - this.markerOutlineOffset.getValue(),
         var1.x + 1 + this.markerOutlineOffset.getValue(),
         var1.y + 1 + this.markerOutlineOffset.getValue(),
         var1.z + 1 + this.markerOutlineOffset.getValue(),
         var2
      );
   }

   private boolean e(long var1, long var3) {
      boolean var5 = false;
      int var6 = bYy.size();
      int var7 = bYy.get(var6 - 1).x;
      int var8 = bYy.get(var6 - 1).z;

      for (int var19 = 0; var19 < var6; var19++) {
         int var9 = bYy.get(var19).x;
         int var10 = bYy.get(var19).z;
         if (var9 == var1 && var10 == var3) {
            return false;
         }

         long var11;
         long var13;
         long var15;
         long var17;
         if (var9 > var7) {
            var11 = var7;
            var15 = var9;
            var13 = var8;
            var17 = var10;
         } else {
            var11 = var9;
            var15 = var7;
            var13 = var10;
            var17 = var8;
         }

         if (var11 <= var1 && var1 <= var15) {
            long var20 = (var3 - var13) * (var15 - var11) - (var17 - var13) * (var1 - var11);
            if (var20 == 0L) {
               if (var13 <= var3 && var3 <= var17) {
                  return true;
               }
            } else if (var20 < 0L && var11 != var1) {
               var5 = !var5;
            }
         }

         var7 = var9;
         var8 = var10;
      }

      return var5;
   }

   private Set<Vector3ic> a(Set<Vector3ic> var1, boolean var2) {
      HashSet var3 = new HashSet();

      for (Vector3ic var5 : var1) {
         int var6 = var5.x();
         int var7 = var5.y();
         int var8 = var5.z();
         boolean var9 = var1.contains(new Vector3i(var6 - 1, var7, var8)) && var1.contains(new Vector3i(var6 + 1, var7, var8));
         boolean var10 = var1.contains(new Vector3i(var6, var7 - 1, var8)) && var1.contains(new Vector3i(var6, var7 + 1, var8));
         boolean var11 = var1.contains(new Vector3i(var6, var7, var8 + 1)) && var1.contains(new Vector3i(var6, var7, var8 - 1));
         if (!var9 || !var2 && !var10 || !var11) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private static final class a {
      private final int x;
      private final int y;
      private final int z;
      private final double bYI;
      private final double bYJ;

      public a(int var1, int var2, int var3, double var4, double var6) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.bYI = var4;
         this.bYJ = var6;
      }
   }

   private static final class b {
      private final int min;
      private final int max;

      private b(int var1, int var2) {
         this.min = var1;
         this.max = var2;
      }
   }

   private static final class c {
      private final int id;
      private final int x;
      private final int y;
      private final int z;
      private final XH bYK;

      private c(int var1, int var2, int var3, int var4) {
         this.id = var1;
         this.x = var2;
         this.y = var3;
         this.z = var4;
         this.bYK = new XH(this.x, this.y, this.z);
      }

      public XH bch() {
         return this.bYK;
      }
   }

   private static final class d {
      private final int bYL;
      private final int bYM;
      private final int bYN;

      private d(int var1, int var2, int var3) {
         this.bYL = var1;
         this.bYM = var2;
         this.bYN = var3;
      }
   }

   private static final class e {
      private final int bYO;
      private final int bYP;
      private final int bYQ;

      public e(int var1, int var2, int var3) {
         this.bYO = var1;
         this.bYP = var2;
         this.bYQ = var3;
      }
   }

   private static enum f {
      CUBOID,
      ELLIPSOID,
      CYLINDER,
      POLYGON2D,
      POLYHEDRON;
   }
}
