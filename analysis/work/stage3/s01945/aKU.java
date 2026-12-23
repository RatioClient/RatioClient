package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class aKU {
   public final Xk qx;
   public XX bVJ;
   public Xj cLU;
   public boolean cLV;
   public Object cLW = null;
   public Object cLX = null;
   public final WH cLY;
   public Xe cLZ = null;
   public int[] cMa = null;
   private aKW cMb;
   private boolean[][] cMc = (boolean[][])null;
   public boolean cMd = false;
   private boolean[][] cMe = (boolean[][])null;
   private boolean cMf = false;
   private String cMg = null;
   private aLC cMh = null;
   public Xz cMi = null;
   public boolean cMj = false;
   public final aKX cMk = new aKX();
   public boolean cMl = false;
   private final XY cMm;
   private final XY cMn;
   private final XH bYK = new XH();
   private XH cMo = null;
   private final WH cMp;
   private List<WJ> cMq;
   private boolean cMr;
   private Map<Integer, Integer> cMs;
   private aLz cMt;
   private aLr cMu;
   private aLt cMv;
   private aMt cMw;
   private int cMx;
   private boolean aEs;
   private int width;
   private int height;
   private int cMy;
   private aMf cMz;
   private aLs cMA;

   public aKU(Xk var1, Supplier<XY> var2, Supplier<WH> var3) {
      this.qx = var1;
      this.cMm = (XY)var2.get();
      this.cMn = (XY)var2.get();
      this.cLY = (WH)var3.get();
      this.cMp = (WH)var3.get();
   }

   public void reset() {
      this.cLV = db.jY.bEE();
      this.cLW = this.cLX = null;
      this.cLY.z(null);
      this.cLZ = null;
      this.cMa = null;
      this.cMb = null;
      this.cMg = null;
      this.cMi = null;
      this.cMd = this.cMf = false;
      this.cMj = false;
      this.cMk.reset();
      if (this.cMk.cNd != null) {
         this.cMk.cNd.clear();
      }

      this.cMl = false;
   }

   public boolean iS(int var1) {
      return db.jY.a(this.cLW, this.cMb, this, var1) != null;
   }

   public void bEP() {
      if (this.cMt != aLz.OVERLAY && this.cMu != aLr.TILE && this.cMc == null) {
         Xk var1 = this.qx;
         boolean var2 = this.cLV && (this.cMt == aLz.CTM || this.cMt == aLz.CTM_COMPACT || this.cMt == aLz.OVERLAY_CTM);
         int var3 = var1.getX();
         int var4 = var1.getY();
         int var5 = var1.getZ();
         if (this.cMo == null) {
            this.cMo = new XH();
         }

         XH var6 = this.cMo;
         if (this.cMc == null) {
            this.cMc = new boolean[Xe.VALUES.length][4];
         }

         if (var2 && this.cMe == null) {
            this.cMe = new boolean[Xe.VALUES.length][4];
         }

         for (Xe var10 : Xe.VALUES) {
            boolean[] var11 = this.cMc[var10.ordinal()];
            boolean[] var12 = var2 ? this.cMe[var10.ordinal()] : null;
            switch (var10) {
               case DOWN:
                  var11[0] = this.d(var1, Xe.WEST);
                  var11[1] = this.d(var1, Xe.EAST);
                  var11[2] = this.d(var1, Xe.SOUTH);
                  var11[3] = this.d(var1, Xe.NORTH);
                  if (var2) {
                     var6.a(var3, var4, var5, Xe.WEST);
                     var12[0] = this.d(var6, Xe.SOUTH);
                     var12[2] = this.d(var6, Xe.NORTH);
                     var6.a(var3, var4, var5, Xe.EAST);
                     var12[1] = this.d(var6, Xe.SOUTH);
                     var12[3] = this.d(var6, Xe.NORTH);
                  }
                  break;
               case UP:
                  var11[0] = this.d(var1, Xe.WEST);
                  var11[1] = this.d(var1, Xe.EAST);
                  var11[2] = this.d(var1, Xe.NORTH);
                  var11[3] = this.d(var1, Xe.SOUTH);
                  if (var2) {
                     var6.a(var3, var4, var5, Xe.WEST);
                     var12[0] = this.d(var6, Xe.NORTH);
                     var12[2] = this.d(var6, Xe.SOUTH);
                     var6.a(var3, var4, var5, Xe.EAST);
                     var12[1] = this.d(var6, Xe.NORTH);
                     var12[3] = this.d(var6, Xe.SOUTH);
                  }
                  break;
               case NORTH:
                  var11[0] = this.d(var1, Xe.EAST);
                  var11[1] = this.d(var1, Xe.WEST);
                  var11[2] = this.d(var1, Xe.UP);
                  var11[3] = this.d(var1, Xe.DOWN);
                  if (var2) {
                     var6.a(var3, var4, var5, Xe.EAST);
                     var12[0] = this.d(var6, Xe.UP);
                     var12[2] = this.d(var6, Xe.DOWN);
                     var6.a(var3, var4, var5, Xe.WEST);
                     var12[1] = this.d(var6, Xe.UP);
                     var12[3] = this.d(var6, Xe.DOWN);
                  }
                  break;
               case SOUTH:
                  var11[0] = this.d(var1, Xe.WEST);
                  var11[1] = this.d(var1, Xe.EAST);
                  var11[2] = this.d(var1, Xe.UP);
                  var11[3] = this.d(var1, Xe.DOWN);
                  if (var2) {
                     var6.a(var3, var4, var5, Xe.WEST);
                     var12[0] = this.d(var6, Xe.UP);
                     var12[2] = this.d(var6, Xe.DOWN);
                     var6.a(var3, var4, var5, Xe.EAST);
                     var12[1] = this.d(var6, Xe.UP);
                     var12[3] = this.d(var6, Xe.DOWN);
                  }
                  break;
               case WEST:
                  var11[0] = this.d(var1, Xe.NORTH);
                  var11[1] = this.d(var1, Xe.SOUTH);
                  var11[2] = this.d(var1, Xe.UP);
                  var11[3] = this.d(var1, Xe.DOWN);
                  if (var2) {
                     var6.a(var3, var4, var5, Xe.NORTH);
                     var12[0] = this.d(var6, Xe.UP);
                     var12[2] = this.d(var6, Xe.DOWN);
                     var6.a(var3, var4, var5, Xe.SOUTH);
                     var12[1] = this.d(var6, Xe.UP);
                     var12[3] = this.d(var6, Xe.DOWN);
                  }
                  break;
               case EAST:
                  var11[0] = this.d(var1, Xe.SOUTH);
                  var11[1] = this.d(var1, Xe.NORTH);
                  var11[2] = this.d(var1, Xe.UP);
                  var11[3] = this.d(var1, Xe.DOWN);
                  if (var2) {
                     var6.a(var3, var4, var5, Xe.SOUTH);
                     var12[0] = this.d(var6, Xe.UP);
                     var12[2] = this.d(var6, Xe.DOWN);
                     var6.a(var3, var4, var5, Xe.NORTH);
                     var12[1] = this.d(var6, Xe.UP);
                     var12[3] = this.d(var6, Xe.DOWN);
                  }
            }
         }
      }
   }

   public boolean d(Xk var1, Xe var2) {
      int var3 = var1.getX();
      int var4 = var1.getY();
      int var5 = var1.getZ();
      XH var6 = this.bYK;
      var6.a(var3, var4, var5, var2);
      XY var7 = this.cMm;
      this.cLU.a(var7, var6);
      if (!var7.isNull() && !var7.akK()) {
         Object var8 = null;
         boolean var9 = !this.cMj && this.cMt == aLz.OVERLAY;
         if (var9) {
            int var10 = var6.getX();
            int var11 = var6.getY();
            int var12 = var6.getZ();
            var6.a(var3, var4, var5, this.cLZ);
            XY var13 = this.cMn;
            this.cLU.a(var13, var6);
            var6.Q(var10, var11, var12);
            if (!var13.isNull() && !var13.akK() && var13.amn()) {
               return false;
            }

            List var14 = this.cMb.cMK.get();
            if (var14 != null) {
               boolean var15 = false;

               for (aMf var17 : var14) {
                  if (var17.a(var7)) {
                     var15 = true;
                     break;
                  }
               }

               if (!var15) {
                  return false;
               }
            }

            aLv var19 = this.cMb.cMJ.get();
            var8 = this.cLU.a(var7, var6, this.cLZ, null);
            if (var19 != null && var8 != null) {
               this.cMp.z(this.cLU.B(var8));
               if (!var19.B(this.cMp)) {
                  return false;
               }
            }
         }

         boolean var18;
         if (this.cMu == aLr.BLOCK) {
            var18 = var7.e(this.bVJ);
         } else if (this.cMu == aLr.TILE) {
            if (var8 == null) {
               var8 = this.cLU.a(var7, var6, this.cLZ, null);
            }

            var18 = this.cLX == var8;
         } else if (this.cMu == aLr.MATERIAL) {
            var18 = var7.c(this.bVJ);
         } else {
            var18 = var7.d(this.bVJ);
         }

         return var18 ^ var9;
      } else {
         return false;
      }
   }

   public boolean N(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
         case UP:
         case SOUTH:
            return this.d(var1, Xe.WEST);
         case NORTH:
            return this.d(var1, Xe.EAST);
         case WEST:
            return this.d(var1, Xe.NORTH);
         case EAST:
            return this.d(var1, Xe.SOUTH);
         default:
            return false;
      }
   }

   public boolean bEQ() {
      return !this.cMd ? this.N(this.qx) : this.cMc[this.cLZ.ordinal()][0];
   }

   public boolean O(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
         case UP:
         case SOUTH:
            return this.d(var1, Xe.EAST);
         case NORTH:
            return this.d(var1, Xe.WEST);
         case WEST:
            return this.d(var1, Xe.SOUTH);
         case EAST:
            return this.d(var1, Xe.NORTH);
         default:
            return false;
      }
   }

   public boolean bER() {
      return !this.cMd ? this.O(this.qx) : this.cMc[this.cLZ.ordinal()][1];
   }

   public boolean P(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
            return this.d(var1, Xe.SOUTH);
         case UP:
            return this.d(var1, Xe.NORTH);
         case NORTH:
         case SOUTH:
         case WEST:
         case EAST:
            return this.d(var1, Xe.UP);
         default:
            return false;
      }
   }

   public boolean bES() {
      return !this.cMd ? this.P(this.qx) : this.cMc[this.cLZ.ordinal()][2];
   }

   public boolean Q(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
            return this.d(var1, Xe.NORTH);
         case UP:
            return this.d(var1, Xe.SOUTH);
         case NORTH:
         case SOUTH:
         case WEST:
         case EAST:
            return this.d(var1, Xe.DOWN);
         default:
            return false;
      }
   }

   public boolean bET() {
      return !this.cMd ? this.Q(this.qx) : this.cMc[this.cLZ.ordinal()][3];
   }

   public boolean R(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.SOUTH);
         case UP:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.NORTH);
         case NORTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.UP);
         case SOUTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.UP);
         case WEST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.NORTH);
            return this.d(this.bYK, Xe.UP);
         case EAST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.SOUTH);
            return this.d(this.bYK, Xe.UP);
         default:
            return false;
      }
   }

   public boolean bEU() {
      return !this.cMf ? this.R(this.qx) : this.cMe[this.cLZ.ordinal()][0];
   }

   public boolean S(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.SOUTH);
         case UP:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.NORTH);
         case NORTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.UP);
         case SOUTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.UP);
         case WEST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.SOUTH);
            return this.d(this.bYK, Xe.UP);
         case EAST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.NORTH);
            return this.d(this.bYK, Xe.UP);
         default:
            return false;
      }
   }

   public boolean bEV() {
      return !this.cMf ? this.S(this.qx) : this.cMe[this.cLZ.ordinal()][1];
   }

   public boolean T(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.NORTH);
         case UP:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.SOUTH);
         case NORTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.DOWN);
         case SOUTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.DOWN);
         case WEST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.NORTH);
            return this.d(this.bYK, Xe.DOWN);
         case EAST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.SOUTH);
            return this.d(this.bYK, Xe.DOWN);
         default:
            return false;
      }
   }

   public boolean bEW() {
      return !this.cMf ? this.T(this.qx) : this.cMe[this.cLZ.ordinal()][2];
   }

   public boolean U(Xk var1) {
      switch (this.cLZ) {
         case DOWN:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.NORTH);
         case UP:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.SOUTH);
         case NORTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.WEST);
            return this.d(this.bYK, Xe.DOWN);
         case SOUTH:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.EAST);
            return this.d(this.bYK, Xe.DOWN);
         case WEST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.SOUTH);
            return this.d(this.bYK, Xe.DOWN);
         case EAST:
            this.bYK.a(var1.getX(), var1.getY(), var1.getZ(), Xe.NORTH);
            return this.d(this.bYK, Xe.DOWN);
         default:
            return false;
      }
   }

   public boolean bEX() {
      return !this.cMf ? this.U(this.qx) : this.cMe[this.cLZ.ordinal()][3];
   }

   public String bEY() {
      if (this.cMg == null) {
         if (this.cMh == null) {
            this.cMh = new aLC();
         }

         this.cLU.a(this.cMh, this.qx.getX(), this.qx.getY(), this.qx.getZ());
         this.cMg = this.cMh.cNP;
      }

      return this.cMg;
   }

   public aKW bEZ() {
      return this.cMb;
   }

   public void a(aKW var1) {
      this.cMb = var1;
      this.cMq = var1.cMF.get().bFa();
      this.cMr = var1.cMU.get();
      this.cMs = var1.cMQ.get();
      this.cMt = var1.cME.get();
      this.cMu = var1.cMI.get();
      this.cMv = var1.cMX.get();
      this.cMw = var1.cMW.get();
      this.cMx = var1.cMV.get();
      this.aEs = var1.cMY.get();
      this.width = var1.cMZ.get();
      this.height = var1.cNa.get();
      this.cMy = var1.cMR.get();
      this.cMz = var1.cMS.get();
      this.cMA = var1.cMT.get();
   }

   public List<WJ> bFa() {
      return this.cMq;
   }

   public boolean bFb() {
      return this.cMr;
   }

   public Map<Integer, Integer> bFc() {
      return this.cMs;
   }

   public aLz bFd() {
      return this.cMt;
   }

   public aLt bFe() {
      return this.cMv;
   }

   public aMt bFf() {
      return this.cMw;
   }

   public int bFg() {
      return this.cMx;
   }

   public boolean bFh() {
      return this.aEs;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public int bFi() {
      return this.cMy;
   }

   public aMf bFj() {
      return this.cMz;
   }

   public aLs bFk() {
      return this.cMA;
   }

   @Override
   public String toString() {
      String var1 = this.cLZ == null ? "null" : this.cLZ.getDisplayName();
      String var2 = this.cMb == null ? "null" : this.cMb.bGr().toString();
      String var3 = this.cMq == null ? "null" : String.valueOf(this.cMq.size());
      return "CTMContext{currentQuadSpriteLoc="
         + this.cLY
         + ", currentQuadDirection="
         + var1
         + ", properties="
         + var2
         + ", tiles="
         + var3
         + ", method="
         + this.cMt
         + '}';
   }
}
