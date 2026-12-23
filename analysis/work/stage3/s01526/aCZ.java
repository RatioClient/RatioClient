package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class aCZ {
   private UP ri;
   private UUID playerId;
   private String cty;
   private boolean rB;
   private boolean ctz;
   private boolean ctA;
   private boolean ctB;
   private boolean ctC;
   private boolean cqH;
   private boolean ctD;
   private boolean ctE;
   private boolean ctF;
   private double ctG;
   private double ctH;
   private double ctI;
   private double ctJ;
   private double ctK;
   private double ctL;
   private double ct;
   private double cu;
   private double cv;
   private float ctM;
   private float ctN;
   private double ctO;
   private double ctP;
   private double ctQ;
   private double ctR;
   private boolean ctS;
   private float ctT;
   private float ctU;
   private float ctV;
   private float ctW;
   private final Map<aCW, aDf> ctX = new HashMap<>();
   private final Map<aCW, aDd> ctY = new HashMap<>();
   private int ctZ;
   private boolean cua;
   private int aCp;
   private final Vector3f cub = new Vector3f();
   private final Vector3f cuc = new Vector3f();
   private final Vector3f cud = new Vector3f();
   private final Vector3f cue = new Vector3f();
   private final Vector3f cuf = new Vector3f();
   private final Vector3f cug = new Vector3f();
   private final Vector3f cuh = new Vector3f();
   private final Vector3f cui = new Vector3f();
   private final Quaternionf cuj = new Quaternionf();
   private final Quaternionf cuk = new Quaternionf();
   private final Quaternionf cul = new Quaternionf();
   private final Quaternionf cum = new Quaternionf();
   private final Quaternionf cun = new Quaternionf();
   private final Quaternionf cuo = new Quaternionf();
   private final Quaternionf cup = new Quaternionf();
   private final Quaternionf cuq = new Quaternionf();
   private final Quaternionf cur = new Quaternionf();
   private final Quaternionf cus = new Quaternionf();
   private String cut = null;
   private final Quaternionf cuu = new Quaternionf();

   public aCZ(UP var1) {
      this.ri = var1;
      this.playerId = var1 != null ? var1.WI() : null;
      this.ctS = true;
   }

   public aCZ(
      UP var1, String var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10, boolean var11
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, true);
   }

   public aCZ(
      UP var1,
      String var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12
   ) {
      this.ri = var1;
      this.playerId = var1 != null ? var1.WI() : null;
      this.a(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      this.ctS = var12;
   }

   public void a(UP var1, UUID var2) {
      this.ri = var1;
      this.playerId = var2;
   }

   public aCZ bsU() {
      this.ctS = false;
      return this;
   }

   public void a(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      this.cty = var1;
      this.rB = var2;
      this.ctz = var3;
      this.ctA = var4;
      this.ctB = var5;
      this.ctC = var6;
      this.cqH = var7;
      this.ctD = var8;
      this.ctE = var9;
      this.ctF = var10;
   }

   public aCZ g(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.ctG = var1;
      this.ctH = var3;
      this.ctI = var5;
      this.ctJ = var7;
      this.ctK = var9;
      this.ctL = var11;
      return this;
   }

   public aCZ a(
      double var1,
      double var3,
      double var5,
      float var7,
      float var8,
      double var9,
      double var11,
      double var13,
      double var15,
      float var17,
      float var18,
      float var19,
      float var20
   ) {
      this.ct = var1;
      this.cu = var3;
      this.cv = var5;
      this.ctM = var7;
      this.ctN = var8;
      this.ctO = var9;
      this.ctP = var11;
      this.ctQ = var13;
      this.ctR = var15;
      this.ctT = var17;
      this.ctU = var18;
      this.ctV = var19;
      this.ctW = var20;
      return this;
   }

   public aCZ a(Wa var1, double var2, double var4, double var6, float var8) {
      Wb var9 = var1.a(Wa.a.BIPED_LEFT_ARM);
      Wb var10 = var1.a(Wa.a.BIPED_RIGHT_ARM);
      Wb var11 = var1.a(Wa.a.BIPED_LEFT_LEG);
      Wb var12 = var1.a(Wa.a.BIPED_RIGHT_LEG);
      Wb var13 = var1.a(Wa.a.BIPED_BODY);
      Wb var14 = var1.a(Wa.a.BIPED_HEAD);
      Vector3f var15 = net.badlion.clientcommon.util.bi.bBQ();
      Vector3f var16 = net.badlion.clientcommon.util.bi.bBQ();
      this.cui.set(this.a(var14, net.badlion.clientcommon.util.bi.N(0.0F, -0.4F, 0.0F)));
      this.cub.set(this.a(var9, var15.set(0.6F, 1.6F, 0.0F), var16.set(0.0F, -0.7F, 0.0F)));
      this.cuc.set(this.a(var10, var15.set(-0.6F, 1.6F, 0.0F), var16.set(0.0F, -0.7F, 0.0F)));
      this.cud.set(this.a(var11, net.badlion.clientcommon.util.bi.N(0.0F, 0.7F, 0.0F)));
      this.cue.set(this.a(var12, net.badlion.clientcommon.util.bi.N(0.0F, 0.7F, 0.0F)));
      this.cuf.set(this.a(var13, var15.set(0.0F, 0.95F, -0.2F), var16.set(0.0F, 0.0F, 0.0F)));
      this.cug.set(this.a(var13, var15.set(0.0F, 1.1F, -0.2F), var16.set(0.0F, 0.0F, 0.0F)));
      this.cuh.set(this.a(var13, var15.set(0.0F, 1.2F, 0.0F), var16.set(0.0F, 0.0F, 0.0F)));
      float var17 = this.ctT + (this.ctU - this.ctT) * var8;
      Quaternionf var18 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(-Math.toRadians(var17), 0.0F, 1.0F, 0.0F));
      this.cub.rotate(var18);
      this.cuc.rotate(var18);
      this.cuf.rotate(var18);
      this.cug.rotate(var18);
      this.cuh.rotate(var18);
      this.cuu.set(var18);
      Vector3f var19 = var15.set((float)this.ctG, (float)this.ctH, (float)this.ctI);
      Vector3f var20 = var16.set((float)var2, (float)var4, (float)var6);
      Vector3f var21 = var20.lerp(var19, var8);
      this.cub.add(var21);
      this.cuc.add(var21);
      this.cud.add(var21);
      this.cue.add(var21);
      this.cuf.add(var21);
      this.cug.add(var21);
      this.cuh.add(var21);
      this.cui.add(var21);
      this.cuj.set(var18);
      this.cuk.set(var18);
      this.cun.set(var18);
      this.cuo.set(var18);
      this.cup.set(var18);
      this.cuj.mul(this.c(var9));
      this.cuk.mul(this.c(var10));
      this.cun.mul(this.c(var13));
      this.cuo.mul(this.c(var13));
      this.cup.mul(this.c(var13));
      if (this.ri instanceof aBe) {
         this.cul.set(var18);
         this.cum.set(var18);
         this.cuq.set(var18);
      } else {
         this.cul.set(this.b(var11));
         this.cum.set(this.b(var12));
         this.cuq.set(this.b(var14));
      }

      return this;
   }

   private double k(Vector3dc var1) {
      return var1.x() * var1.x() + var1.z() * var1.z();
   }

   public Vector3f a(Wb var1, Vector3f var2) {
      if (var1 != null && this.ri != null) {
         float var3 = db.minecraft.UR().ake();
         if (db.minecraft.Vs()) {
            var3 = 0.0F;
         }

         Matrix4f var4 = net.badlion.clientcommon.util.bi.bBW();
         boolean var5 = db.minecraft.UP() != this.ri;
         if ((db.getInstance().fr().is1_12AndUp() || var5) && this.ri.lL()) {
            float var6 = -0.125F;
            var4.translate(0.0F, var6, 0.0F);
         }

         float var21 = XG.y(var3, this.ri.Yn(), this.ri.Ym());
         float var7 = XG.y(var3, this.ri.Yy(), this.ri.Yz());
         if (this.ri.XM()) {
            UI var8 = this.ri.Xe();
            if (var8 != null && var8.WA()) {
               var21 = XG.y(var3, ((UO)var8).Yn(), ((UO)var8).Ym());
               float var9 = var7 - var21;
               float var10 = XG.cz(var9);
               if (var10 < -85.0F) {
                  var10 = -85.0F;
               }

               if (var10 >= 85.0F) {
                  var10 = 85.0F;
               }

               var21 = var7 - var10;
               if (var10 * var10 > 2500.0F) {
                  var21 += var10 * 0.2F;
               }
            }
         }

         if (this.ri.YA() && this.ri.Yu()) {
            var4.translate(this.ri.Zj(), this.ri.Zk(), this.ri.Zl());
         }

         if (this.ri.Yx()) {
            var21 += (float)(XG.cos(this.ri.WZ() * 3.25) * java.lang.Math.PI * 0.4F);
         }

         if (!this.ri.Yu()) {
            var4.rotate(Math.toRadians(180.0F - var21), 0.0F, 1.0F, 0.0F);
         }

         if (this.ri.Yo() > 0) {
            float var23 = (this.ri.Yo() + var3 - 1.0F) / 20.0F * 1.6F;
            var23 = Math.sqrt(var23);
            if (var23 > 1.0F) {
               var23 = 1.0F;
            }

            var4.rotate(Math.toRadians(var23 * 90.0F), 0.0F, 0.0F, 1.0F);
         } else if (this.ri.Yt()) {
            var4.rotateX(Math.toRadians(-90.0F - this.ri.WH()));
            var4.rotateY(Math.toRadians((this.ri.WZ() + var3) * -75.0F));
         } else if (this.ri.Yu()) {
            UA var25 = this.ri.Yv();
            float var27 = var25 != null ? UA.sleepDirectionToRotation(var25) : var21;
            var4.rotateY(Math.toRadians(var27));
            var4.rotateZ(Math.toRadians(this.ri.ca(var3)));
            var4.rotateY(Math.toRadians(270.0F));
         }

         float var26 = this.ri.bZ(var3);
         if (this.ri.Yq()) {
            float var28 = this.ri.Yr() + var3;
            float var31 = Math.clamp(0.0F, 1.0F, var28 * var28 / 100.0F);
            if (!this.ri.Yt()) {
               var4.rotateX(Math.toRadians(var31 * (-90.0F - this.ri.WH())));
            }

            Vector3dc var11 = this.ri.bY(var3);
            Vector3dc var12 = this.ri.Yp();
            double var13 = this.k(var12);
            double var15 = this.k(var11);
            if (var13 > 0.0 && var15 > 0.0) {
               double var17 = (var12.x() * var11.x() + var12.z() * var11.z()) / Math.sqrt(var13 * var15);
               double var19 = var12.x() * var11.z() - var12.z() * var11.x();
               var4.rotateY(Math.toRadians((float)(XG.signum(var19) * Math.acos(Math.max(-1.0, Math.min(1.0, var17))))));
            }
         } else if (var26 > 0.0F) {
            float var29 = this.ri.Xg() ? -90.0F - this.ri.WH() : -90.0F;
            float var32 = XG.e(var26, 0.0F, var29);
            var4.rotateX(Math.toRadians(var32));
            if (this.ri.Ys()) {
               var4.translate(0.0F, -1.0F, 0.3F);
            }
         }

         var4.scale(-1.0F, -1.0F, 1.0F);
         var4.scale(0.9375F, 0.9375F, 0.9375F);
         float var30 = -1.5078125F;
         if (db.getInstance().fr().is1_15AndUp()) {
            var30 = -1.501F;
         }

         var4.translate(0.0F, var30, 0.0F);
         if (!db.getInstance().fr().is1_15AndUp() && this.ri.lL()) {
            var4.translate(0.0F, 0.2F, 0.0F);
         }

         float var33 = 0.0625F;
         float var34 = var1.aeZ();
         float var35 = var1.afa();
         float var36 = var1.afb();
         float var14 = var1.aeW();
         float var37 = var1.aeX();
         float var16 = var1.aeY();
         var4.translate(var34 * var33, var35 * var33, var36 * var33);
         if (var16 != 0.0F) {
            var4.rotate(var16, 0.0F, 0.0F, 1.0F);
         }

         if (var37 != 0.0F) {
            var4.rotate(var37, 0.0F, 1.0F, 0.0F);
         }

         if (var14 != 0.0F) {
            var4.rotate(var14, 1.0F, 0.0F, 0.0F);
         }

         Vector4f var38 = net.badlion.clientcommon.util.bi.G(var2.x, var2.y, var2.z, 1.0F);
         var4.transform(var38);
         return net.badlion.clientcommon.util.bi.N(var38.x, var38.y, var38.z);
      } else {
         return var2;
      }
   }

   public Quaternionf b(Wb var1) {
      if (var1 != null && this.ri != null) {
         float var2 = db.minecraft.UR().ake();
         if (db.minecraft.Vs()) {
            var2 = 0.0F;
         }

         Matrix4f var3 = net.badlion.clientcommon.util.bi.bBW();
         float var4 = XG.y(var2, this.ri.Yn(), this.ri.Ym());
         float var5 = XG.y(var2, this.ri.Yy(), this.ri.Yz());
         if (this.ri.XM()) {
            UI var6 = this.ri.Xe();
            if (var6 != null && var6.WA()) {
               var4 = XG.y(var2, ((UO)var6).Yn(), ((UO)var6).Ym());
               float var7 = var5 - var4;
               float var8 = XG.cz(var7);
               if (var8 < -85.0F) {
                  var8 = -85.0F;
               }

               if (var8 >= 85.0F) {
                  var8 = 85.0F;
               }

               var4 = var5 - var8;
               if (var8 * var8 > 2500.0F) {
                  var4 += var8 * 0.2F;
               }
            }
         }

         if (this.ri.Yx()) {
            var4 += (float)(XG.cos(this.ri.WZ() * 3.25) * java.lang.Math.PI * 0.4F);
         }

         if (!this.ri.Yu()) {
            var3.rotate(Math.toRadians(180.0F - var4), 0.0F, 1.0F, 0.0F);
         }

         if (this.ri.Yo() > 0) {
            float var20 = (this.ri.Yo() + var2 - 1.0F) / 20.0F * 1.6F;
            var20 = Math.sqrt(var20);
            if (var20 > 1.0F) {
               var20 = 1.0F;
            }

            var3.rotate(Math.toRadians(var20 * 90.0F), 0.0F, 0.0F, 1.0F);
         } else if (this.ri.Yt()) {
            var3.rotateX(Math.toRadians(-90.0F - this.ri.WH()));
            var3.rotateY(Math.toRadians((this.ri.WZ() + var2) * -75.0F));
         } else if (this.ri.Yu()) {
            UA var22 = this.ri.Yv();
            float var24 = var22 != null ? UA.sleepDirectionToRotation(var22) : var4;
            var3.rotateY(Math.toRadians(var24));
            var3.rotateZ(Math.toRadians(this.ri.ca(var2)));
            var3.rotateY(Math.toRadians(270.0F));
         }

         float var23 = this.ri.bZ(var2);
         var3.scale(-1.0F, 1.0F, -1.0F);
         var3.scale(0.9375F, 0.9375F, 0.9375F);
         if (this.ri.Yq()) {
            float var25 = this.ri.Yr() + var2;
            float var28 = Math.clamp(0.0F, 1.0F, var25 * var25 / 100.0F);
            if (!this.ri.Yt()) {
               var3.rotateX(-Math.toRadians(var28 * (-90.0F - this.ri.WH())));
            }

            Vector3dc var9 = this.ri.bY(var2);
            Vector3dc var10 = this.ri.Yp();
            double var11 = this.k(var10);
            double var13 = this.k(var9);
            if (var11 > 0.0 && var13 > 0.0) {
               double var15 = (var10.x() * var9.x() + var10.z() * var9.z()) / Math.sqrt(var11 * var13);
               double var17 = var10.x() * var9.z() - var10.z() * var9.x();
               var3.rotateY(Math.toRadians((float)(XG.signum(var17) * Math.acos(Math.max(-1.0, Math.min(1.0, var15))))));
            }
         } else if (var23 > 0.0F) {
            float var26 = this.ri.Xg() ? -90.0F - this.ri.WH() : -90.0F;
            float var29 = XG.e(var23, 0.0F, var26);
            var3.rotateX(-Math.toRadians(var29));
         }

         float var27 = var1.aeW();
         float var30 = var1.aeX();
         float var31 = var1.aeY();
         if (var31 != 0.0F) {
            var3.rotate(var31, 0.0F, 0.0F, 1.0F);
         }

         if (var30 != 0.0F) {
            var3.rotate(-var30, 0.0F, 1.0F, 0.0F);
         }

         if (var27 != 0.0F) {
            var3.rotate(var27, 1.0F, 0.0F, 0.0F);
         }

         return net.badlion.clientcommon.util.bi.bBV().setFromNormalized(var3);
      } else {
         return net.badlion.clientcommon.util.bi.bBV();
      }
   }

   private Vector3f a(Wb var1, Vector3f var2, Vector3f var3) {
      float var4 = Math.toRadians(var1 != null ? var1.aeW() : 0.0F);
      float var5 = Math.toRadians(var1 != null ? var1.aeX() : 0.0F);
      float var6 = Math.toRadians(var1 != null ? var1.aeY() : 0.0F);
      return this.a(var4, var5, var6, 16.0F, var2, var3);
   }

   private Vector3f a(float var1, float var2, float var3, float var4, Vector3f var5, Vector3f var6) {
      Quaternionf var7 = this.cur;
      var7.setAngleAxis(var1, var4, 0.0F, 0.0F);
      var6.rotate(var7);
      var7.setAngleAxis(var2, 0.0F, var4, 0.0F);
      var6.rotate(var7);
      var7.setAngleAxis(var3, 0.0F, 0.0F, var4);
      var6.rotate(var7);
      var5.add(var6);
      return var5;
   }

   private Quaternionf c(Wb var1) {
      float var2 = var1 != null ? var1.aeW() : 0.0F;
      float var3 = var1 != null ? var1.aeX() : 0.0F;
      float var4 = var1 != null ? var1.aeY() : 0.0F;
      Quaternionf var5 = this.cur;
      var5.setAngleAxis(var3, 0.0F, 1.0F, 0.0F);
      Quaternionf var6 = this.cus;
      var6.setAngleAxis(var4, 0.0F, 0.0F, 1.0F);
      var6.mul(var5);
      var5.setAngleAxis(var2, 1.0F, 0.0F, 0.0F);
      return var6.mul(var5);
   }

   private Quaternionf aa(float var1, float var2) {
      Quaternionf var3 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(var2, 1.0F, 0.0F, 0.0F));
      Quaternionf var4 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(-var1, 0.0F, 1.0F, 0.0F));
      return var4.mul(var3);
   }

   public boolean hQ(int var1) {
      if (this.ctZ != var1) {
         this.ctZ = var1;
         return true;
      } else {
         return false;
      }
   }

   public UP ls() {
      return this.ri;
   }

   public UUID bsV() {
      return this.playerId;
   }

   public String bsW() {
      return this.cty;
   }

   public boolean lL() {
      return this.rB;
   }

   public boolean bsX() {
      return this.ctz;
   }

   public boolean bsY() {
      return this.ctA;
   }

   public boolean bsZ() {
      return this.ctB;
   }

   public boolean bta() {
      return this.ctC;
   }

   public boolean bpx() {
      return this.cqH;
   }

   public double btb() {
      return this.ctG;
   }

   public double btc() {
      return this.ctH;
   }

   public double btd() {
      return this.ctI;
   }

   public double bte() {
      return this.ct;
   }

   public double btf() {
      return this.cu;
   }

   public double btg() {
      return this.cv;
   }

   public float bth() {
      return this.ctM;
   }

   public float bti() {
      return this.ctN;
   }

   public double btj() {
      return this.ctO;
   }

   public double Xh() {
      return this.ctP;
   }

   public double Xi() {
      return this.ctQ;
   }

   public double Xj() {
      return this.ctR;
   }

   public boolean btk() {
      return this.ctE;
   }

   public boolean cB() {
      return this.ctF;
   }

   public boolean dH() {
      return this.ctS;
   }

   public float btl() {
      return this.ctT;
   }

   public float btm() {
      return this.ctU;
   }

   public float btn() {
      return this.ctV;
   }

   public float bto() {
      return this.ctW;
   }

   public Vector3f btp() {
      return this.cub;
   }

   public Vector3f btq() {
      return this.cuc;
   }

   public Vector3f btr() {
      return this.cud;
   }

   public Vector3f bts() {
      return this.cue;
   }

   public Vector3f btt() {
      return this.cuf;
   }

   public Vector3f btu() {
      return this.cug;
   }

   public Vector3f btv() {
      return this.cuh;
   }

   public Vector3f btw() {
      return this.cui;
   }

   public Quaternionf btx() {
      return this.cuj;
   }

   public Quaternionf bty() {
      return this.cuk;
   }

   public Quaternionf btz() {
      return this.cul;
   }

   public Quaternionf btA() {
      return this.cum;
   }

   public Quaternionf btB() {
      return this.cun;
   }

   public Quaternionf btC() {
      return this.cuo;
   }

   public Quaternionf btD() {
      return this.cup;
   }

   public Quaternionf btE() {
      return this.cuq;
   }

   public void free() {
      for (aDf var2 : this.ctX.values()) {
         var2.free();
      }

      this.ctX.clear();
   }

   public aHp a(aDL.c var1) {
      aDf var2 = this.ctX.get(var1.brK());
      return var2 == null ? null : var2.btU().byE();
   }

   public void a(aDL.c var1, aHp var2) {
      aDf var3 = this.c(var1);
      var3.btU().a(var2);
   }

   public boolean a(aDL.c var1, aDL.b var2) {
      aDf var3 = this.c(var1);
      aHs var4 = var3.btU();
      aHp var5 = (aHp)var4.byE();
      return var2 == null ? var5 != null : var5 == null || !var2.equals(var5.byl());
   }

   public void a(aDL.c var1, int var2) {
      this.c(var1).hS(var2);
   }

   public aHs<aHp> b(aDL.c var1) {
      return this.c(var1).btU();
   }

   public aDf c(aDL.c var1) {
      Map var2 = this.ctX;
      aCW var3 = var1.brK();
      aDf var4 = (aDf)var2.get(var3);
      if (var4 == null) {
         var2.put(var3, var4 = new aDf(var1));
      }

      return var4;
   }

   public aDd c(aCW var1) {
      Map var2 = this.ctY;
      aDd var3 = (aDd)var2.get(var1);
      if (var3 == null) {
         var2.put(var1, var3 = new aDd());
      }

      return var3;
   }

   public void hi(boolean var1) {
      this.cua = var1;
   }

   public boolean btF() {
      return this.cua;
   }

   public void hR(int var1) {
      this.aCp = var1;
   }

   public int bpG() {
      return this.aCp;
   }

   public String btG() {
      return this.cut;
   }

   public void lx(String var1) {
      this.cut = var1;
   }

   public double btH() {
      return this.ctJ;
   }

   public double btI() {
      return this.ctK;
   }

   public double btJ() {
      return this.ctL;
   }

   public Vector3f btK() {
      float var1 = db.minecraft.UR().ake();
      float var2 = (float)this.btb();
      float var3 = (float)this.btc();
      float var4 = (float)this.btd();
      float var5 = (float)this.btH();
      float var6 = (float)this.btI();
      float var7 = (float)this.btJ();
      float var8 = XG.e(var1, var5, var2);
      float var9 = XG.e(var1, var6, var3);
      float var10 = XG.e(var1, var7, var4);
      return net.badlion.clientcommon.util.bi.N(var8, var9, var10);
   }
}
