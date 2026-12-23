package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.Pair;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class K {
   public static boolean dr = true;
   public static boolean ds = false;
   public static boolean dt = false;
   private static final Vector3f du = new Vector3f();
   private static final Matrix4f dv = new Matrix4f();

   public static boolean w(pk var0) {
      if (var0 instanceof wn) {
         aCX var1 = db.getInstance().eY();
         List var2 = var0.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var0.aK());
         if (var2 != null) {
            for (aCU var4 : var2) {
               aNM var5 = var1.a(var4.brK());
               if (var5 != null) {
                  if (var5.bHQ() || var5.bHR()) {
                     return false;
                  }

                  aNO var6 = var5.bHA();
                  if (var6 != null && var6.bHY()) {
                     return false;
                  }
               }
            }
         }
      }

      return !(var0 instanceof pr) || !R.shouldRecolorEntity((pr)var0);
   }

   public static MC a(bbo var0, Class<?> var1, UI var2, String var3) {
      return a(var0, var1, var2, var3, null, false, 0.0F, null);
   }

   public static MC a(bbo var0, Class<?> var1, UI var2, String var3, Vector4f var4, boolean var5, float var6, Mv var7) {
      boolean var8 = false;
      MC var9 = var2 != null ? var2.XG() : null;
      if (var9 != null && var9.getTexture() == var3) {
         var8 = true;
      }

      if (!var8 && !Mx.Ok().b(var1, var3)) {
         int var10 = -1;
         List var11 = var0.s;

         for (int var12 = 0; var12 < var11.size(); var12++) {
            bct var13 = (bct)var11.get(var12);
            List var14 = var13.l;
            if (!var14.isEmpty()) {
               var10 = ((bcr)var14.get(0)).boxID;
               break;
            }
         }

         if (var10 == -1) {
            ByteBuffer var21 = Mx.Oi();

            for (bct var25 : var0.s) {
               for (bcr var16 : var25.l) {
                  ((Buffer)var21).clear();
                  var16.draw(var21, 0.0625F);
                  var16.boxID = Mx.Ok().a(var21, var1, var3);
               }
            }

            if (var1 == wn.class) {
               Mx.b var23 = Mx.Ok().c(var1, var3);
               if (var2 instanceof UP && var23 != null) {
                  ArrayList var26 = new ArrayList();
                  bbr var27 = (bbr)var0;
                  ArrayList var28 = new ArrayList();
                  var28.addAll(var27.f.l);
                  var28.addAll(var27.c.l);
                  var28.addAll(var27.d.l);
                  var28.addAll(var27.a.l);
                  var28.addAll(var27.b.l);
                  var28.addAll(var27.v.l);

                  for (bcr var18 : var28) {
                     var26.add(var18.boxID);
                  }

                  int[] var29 = new int[var26.size()];
                  int var30 = 0;

                  for (Integer var20 : var26) {
                     var29[var30] = var20;
                     var30++;
                  }

                  var23.f(var29);
                  var23.bQ(var27.i.l.get(0).boxID - 1);
                  var23.b(Pair.of(var27.e.l.get(0).boxID, var27.f.l.get(0).boxID));
               }
            }

            if (var1 == bkx.class) {
               Mx.b var24 = Mx.Ok().c(var1, var3);
               if (var24 != null) {
                  var24.bR(((bbj)var0).e.l.get(0).boxID);
               }
            }
         } else {
            Mx.Ok().a(var1, var10, var3);
         }
      }

      return Mx.Ok().a(var1, var2, var3, var4, var5, var6, var7);
   }

   public static boolean a(pr var0, bjl<pr> var1, String var2, double var3, double var5, double var7, float var9, boolean var10) {
      float var11 = db.minecraft.UR().ake();
      int var12 = var0.b(var11);
      if (var0.at()) {
         var12 = 15728880;
      }

      int var13 = var12 % 65536;
      int var14 = var12 / 65536;
      net.badlion.clientcommon.util.aF.cGd.x = var13;
      net.badlion.clientcommon.util.aF.cGd.y = var14;
      bqs.a(bqs.r, var13, var14);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      biu var15 = ave.A().af();
      double var16 = var15.o;
      double var18 = var15.p;
      double var20 = var15.q;
      boolean var22 = false;
      if (var0.W == 0) {
         var22 = true;
      } else {
         UP var23;
         if (!(var23 = db.minecraft.UP()).YO() || var23 != var0.getBadlionEntity() && !var0.ax()) {
            if (var0 instanceof vn) {
               vn var24 = (vn)var0;
               if (var24.n() || var24.a(var11) > 0.0F) {
                  var22 = true;
               }
            } else if (var0 instanceof ug || var0 instanceof wb || var0 instanceof vs || var0 instanceof tw) {
               var22 = true;
            } else if (var0 instanceof wn) {
               wn var34 = (wn)var0;
               if (var34.cc() && var15.c != var34) {
                  var22 = true;
               } else {
                  WJ var25 = db.getInstance().fa().G(var0.aK());
                  boolean var26 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowHighDefSkins().booleanValue();
                  if (var25 != null && var26 || var34.controller.cB()) {
                     var22 = true;
                  }
               }
            } else if (var0 instanceof we) {
               we var35 = (we)var0;
               if (var35.co()) {
                  var22 = true;
               } else if (var0.getClass() == we.class) {
                  bkm var38 = (bkm)var15.a(var35);
                  var38.b(var35);
               }
            } else if (var0 instanceof vt) {
               var22 = true;
            } else if (var0 instanceof ps) {
               ps var36 = (ps)var0;
               if (var36.cd() != null) {
                  var22 = true;
               }
            }
         } else {
            var22 = true;
         }
      }

      bbo var37 = var1.b();
      if (!var37.s.isEmpty() && var37.s.get(0).l.isEmpty()) {
         var22 = true;
      }

      if (var22) {
         N.dD = true;
         int var40 = net.badlion.clientcommon.util.aF.cFW.cBs;
         boolean var42 = var15.a(var0, var3 - var16, var5 - var18, var7 - var20, var9, var11, var10);
         int var43;
         if ((var43 = net.badlion.clientcommon.util.aF.cFW.cBs - var40) != 0) {
            throw a("Rendering normally 0", var43, var0, var2, null);
         } else {
            N.dD = false;
            return var42;
         }
      } else {
         Class var39 = var0.getClass();
         String var41 = var2;
         if (var0 instanceof wn) {
            var39 = wn.class;
            var41 = ((bbr)var37).y ? "slim" : "default";
         }

         MC var27 = a(var37, var39, var0.getBadlionEntity(), var41);
         if (var27.OG() && !var0.ax()) {
            var27.invalidate();
         }

         if (var0 instanceof wn) {
            var27.dc(var2);
         }

         boolean var28 = false;
         if (var27.Ox()) {
            var11 = 1.0F;
            Mx.Ok().q(-var3 + var16 + var0.s, -var5 + var18 + var0.t, -var7 + var20 + var0.u);
            net.badlion.clientcommon.util.aF.cFR = true;
            bfl.E();
            net.badlion.clientcommon.util.aF.glPushMatrix(false);
            net.badlion.clientcommon.util.aF.getMatrix(5888).identity();
            List var30 = b(var37);
            int var31 = net.badlion.clientcommon.util.aF.cFW.cBs;
            var15.a(var0, var3 - var16, var5 - var18, var7 - var20, var9, var11, var10);
            int var32;
            if ((var32 = net.badlion.clientcommon.util.aF.cFW.cBs - var31) != 0) {
               throw a("Capturing transforms", var32, var0, var2, var27);
            }

            a(var30, var37);
            bfl.F();
            net.badlion.clientcommon.util.aF.glPopMatrix(false);
            net.badlion.clientcommon.util.aF.cFR = false;
            var11 = var11;
            var28 = true;
         }

         Mx.Ok().Oh().OY();
         if (!var27.OC()) {
            N.dD = true;
            int var45 = net.badlion.clientcommon.util.aF.cFW.cBs;
            boolean var47 = var15.a(var0, var3 - var16, var5 - var18, var7 - var20, var9, var11, var10);
            int var48;
            if ((var48 = net.badlion.clientcommon.util.aF.cFW.cBs - var45) != 0) {
               throw a("Rendering normally 1", var48, var0, var2, var27);
            } else {
               N.dD = false;
               return var47;
            }
         } else {
            if (var28) {
               dr = false;
            }

            ds = true;
            int var44 = net.badlion.clientcommon.util.aF.cFW.cBs;
            a(var0, var3 - var16, var5 - var18, var7 - var20, var9, var11, var1, var27, var10);
            int var46;
            if ((var46 = net.badlion.clientcommon.util.aF.cFW.cBs - var44) != 0) {
               throw a("Rendering essentials", var46, var0, var2, var27);
            } else {
               dr = true;
               ds = false;
               return true;
            }
         }
      }
   }

   public static RuntimeException a(String var0, int var1, pk var2, String var3, MC var4) {
      return a(var0, var1, var2, var3, var4, null);
   }

   public static RuntimeException a(String var0, int var1, pk var2, String var3, MC var4, Throwable var5) {
      String var6 = ave.A().u().a().b().toString();
      aKv var7 = Wrapper.getInstance().getActiveModProfile().getHypixelDetector();
      aKv.b var8 = var7.bEb();
      db.jZ = var0
         + (var1 > 0 ? " overflowed " + var1 : " underflowed " + var1)
         + " entity type: "
         + var2.getClass().getName()
         + " texturelocation: "
         + var3
         + " renderinstance: "
         + var4
         + " server: "
         + var6
         + " hypixel location: "
         + var8;
      if (var5 != null) {
         db.jZ = var5.getMessage();
         return new RuntimeException(var5);
      } else {
         return new RuntimeException(db.jZ);
      }
   }

   public static List<Pair<Vector3f, Vector3f>> b(bbo var0) {
      ArrayList var1 = new ArrayList();

      for (bct var3 : var0.s) {
         var1.add(Pair.of(new Vector3f(var3.c, var3.d, var3.e), new Vector3f(var3.f, var3.g, var3.h)));
      }

      return var1;
   }

   public static void a(List<Pair<Vector3f, Vector3f>> var0, bbo var1) {
      for (int var2 = 0; var2 < var1.s.size(); var2++) {
         bct var3 = var1.s.get(var2);
         Pair var4 = (Pair)var0.get(var2);
         Vector3f var5 = (Vector3f)var4.getA();
         Vector3f var6 = (Vector3f)var4.getB();
         var3.c = var5.x;
         var3.d = var5.y;
         var3.e = var5.z;
         var3.f = var6.x;
         var3.g = var6.y;
         var3.h = var6.z;
      }
   }

   public static <T extends pr> void a(T var0, double var1, double var3, double var5, float var7, float var8, bjl<T> var9, MC var10, boolean var11) {
      biu var12 = ave.A().af();
      boolean var13 = var12.r;
      var9.a(var13);
      var9.a(var0, var1, var3, var5, var7, var8);
      if (!var13) {
         if (var0 instanceof um) {
            if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideArmorStands().isTrue()) {
               return;
            }

            if (!var10.OP()) {
               return;
            }

            if (var0.ax()) {
               boolean var14 = false;

               for (zx var18 : var0.as()) {
                  if (var18 != null) {
                     var14 = true;
                     break;
                  }
               }

               if (!var14) {
                  return;
               }
            }
         }

         if (var10 != null) {
            X.cY().a(var0, var1, var3, var5, var8, var9);
            if (var12.t && !var0.ax() && !var11) {
               P.cV().b(var0, var1, var3, var5, var7, var8);
            }

            if (var0 != ave.A().h && !dt) {
               boolean var30 = false;
               List var32 = var9.getLayerRenderers();
               int var34 = var9 instanceof bln ? -1 : 0;
               int var36 = 0;

               for (int var38 = var32.size() + var34; var36 < var38; var36++) {
                  if (U.a((blb<?>)var32.get(var36), (pk)var0)) {
                     var30 = true;
                     break;
                  }
               }

               if (!var30) {
                  U.a(var0, var10);
                  Mx.Ok().Oh().OZ();
                  return;
               }
            }

            if (var0 instanceof wn && ((wn)var0).v()) {
               Mx.Ok().Oh().OZ();
               return;
            }

            float var31 = var0.aA + (var0.aB - var0.aA) * var8;
            float var33 = var0.aC - var0.aB * (1.0F - var8);
            float var35 = XG.y(var8, var0.aJ, var0.aI);
            float var37 = XG.y(var8, var0.aL, var0.aK);
            float var39 = var37 - var35;
            float var19 = var0.B + (var0.z - var0.B) * var8;
            float var20 = var0.W + var8;
            bbo var21 = var9.b();
            var21.p = var0.l(var8);
            var21.q = var0.au();
            var21.r = var0.j_();
            var21.a(var33, var31, var20, var39, var19, 0.0625F, var0);
            Matrix4f var22 = dv.identity();
            if (!var10.OK()) {
               String var40 = ave.A().u().a().b().toString();
               aKv var42 = Wrapper.getInstance().getActiveModProfile().getHypixelDetector();
               aKv.b var44 = var42.bEb();
               throw new RuntimeException("Layer matrix not available " + var10 + " server: " + var40 + " hypixel location " + var44);
            }

            var10.b(var8, var22);
            Vector3f var23 = null;
            if (var0 instanceof wn && var0 == ave.A().h) {
               bct var24 = ((bbr)var21).e;
               Matrix4f var25 = new Matrix4f(var22);
               if (var0.j_()) {
                  var25.scale(0.75F);
                  var25.translate(0.0F, 1.0F, 0.0F);
               } else if (var0.av()) {
                  var25.translate(0.0F, 0.2F, 0.0F);
               }

               var25.translate(var24.o, var24.p, var24.q);
               Pair var26 = var10.Oz().axj;
               float var27 = 0.0625F;
               if (var24.f != 0.0F || var24.g != 0.0F || var24.h != 0.0F) {
                  var25.translate(var24.c * var27, var24.d * var27, var24.e * var27);
                  if (var24.h != 0.0F) {
                     var25.rotate((float)Math.toRadians(var24.h * (180.0F / (float)Math.PI)), 0.0F, 0.0F, 1.0F);
                  }

                  if (var24.g != 0.0F) {
                     var25.rotate((float)Math.toRadians(var24.g * (180.0F / (float)Math.PI)), 0.0F, 1.0F, 0.0F);
                  }

                  if (var24.f != 0.0F) {
                     var25.rotate((float)Math.toRadians(var24.f * (180.0F / (float)Math.PI)), 1.0F, 0.0F, 0.0F);
                  }

                  var23 = du.zero();
                  net.badlion.clientcommon.util.bj.a(var25, var23);
                  var10.a((Integer)var26.getA(), var23);
                  var10.a((Integer)var26.getB(), var23);
               } else if (var24.c == 0.0F && var24.d == 0.0F && var24.e == 0.0F) {
                  var23 = du.zero();
                  net.badlion.clientcommon.util.bj.a(var25, var23);
                  var10.a((Integer)var26.getA(), var23);
                  var10.a((Integer)var26.getB(), var23);
               } else {
                  var25.translate(var24.c * var27, var24.d * var27, var24.e * var27);
                  var23 = du.zero();
                  net.badlion.clientcommon.util.bj.a(var25, var23);
                  var10.a((Integer)var26.getA(), var23);
                  var10.a((Integer)var26.getB(), var23);
               }
            }

            Matrix4f var41 = net.badlion.clientcommon.util.aF.getMatrix(5888);
            var41.mul(var22, var22);
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.cFW.bzy().bBy().set(var22);
            net.badlion.clientcommon.util.aF.cFW.bzw();
            GL11.glLoadMatrix(net.badlion.clientcommon.util.aF.cFW.bzx());
            var9.a(var0, var33, var31, var8, var20, var39, var19, 0.0625F);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            Mx.Ok().Oh().OZ();
            if (var23 != null) {
               MC[] var43 = var10.OA();
               if (var43 != null) {
                  MC var45 = var10.OA()[Mv.HEAD.ordinal()];
                  if (var45 != null && var45.OC()) {
                     int var47 = var45.Oz().Om();
                     var45.a(var47, var23);
                  }
               }

               MC var46 = var10.OF();
               if (var46 != null && var46.OC()) {
                  Mx.b var48 = var46.Oz();
                  int var28 = var48.On();

                  for (int var29 = 0; var29 < var28; var29++) {
                     var46.a(var29, var23);
                  }
               }
            }
         }
      }
   }

   public static MC b(bct var0) {
      if (var0.v.s.get(0) != var0) {
         return null;
      } else {
         Class<bbi> var1 = bbi.class;
         if (var0.b == 32.0F) {
            var1 = bbz.class;
         }

         String var2 = Mx.awT;
         boolean var3 = false;
         if (var2.startsWith("skins") || var2.equals("textures/entity/steve.png") || var2.equals("textures/entity/alex.png")) {
            var2 = "playerSkulls";
            var3 = true;
         }

         if (!Mx.Ok().b(var1, var2)) {
            int var4 = var0.l.get(0).boxID;
            if (var4 == -1) {
               ByteBuffer var5 = Mx.Oi();

               for (bct var7 : var0.v.s) {
                  for (bcr var9 : var7.l) {
                     ((Buffer)var5).clear();
                     var9.draw(var5, 0.0625F);
                     var9.boxID = Mx.Ok().a(var5, var1, var2);
                  }
               }
            } else {
               Mx.Ok().a(var1, var4, var2);
            }
         }

         MC var10 = Mx.Ok().a(var1, null, var2, null, false, 0.0F, null);
         if (var10 != null && var3) {
            var10.dd(Mx.awT);
         }

         return var10;
      }
   }

   public static void a(bet var0, float var1, bln var2) {
      jy var3;
      if (var0.a() && !var0.ax() && var0.a(wo.a) && (var3 = var0.k()) != null) {
         bfl.E();
         bfl.b(0.0F, 0.0F, 0.125F);
         double var4 = var0.bq + (var0.bt - var0.bq) * var1 - (var0.p + (var0.s - var0.p) * var1);
         double var6 = var0.br + (var0.bu - var0.br) * var1 - (var0.q + (var0.t - var0.q) * var1);
         double var8 = var0.bs + (var0.bv - var0.bs) * var1 - (var0.r + (var0.u - var0.r) * var1);
         float var10 = var0.aJ + (var0.aI - var0.aJ) * var1;
         double var11 = XG.sin(var10 * (float) Math.PI / 180.0F);
         double var13 = -XG.cos(var10 * (float) Math.PI / 180.0F);
         float var15 = (float)var6 * 10.0F;
         var15 = XG.v(var15, -6.0F, 32.0F);
         float var16 = (float)(var4 * var11 + var8 * var13) * 100.0F;
         float var17 = (float)(var4 * var13 - var8 * var11) * 100.0F;
         if (var16 < 0.0F) {
            var16 = 0.0F;
         }

         if (var16 > 165.0F) {
            var16 = 165.0F;
         }

         if (var15 < -5.0F) {
            var15 = -5.0F;
         }

         float var18 = var0.bn + (var0.bo - var0.bn) * var1;
         var15 = (float)(var15 + XG.sin((var0.L + (var0.M - var0.L) * var1) * 6.0F) * 32.0 * var18);
         if (var0.av()) {
            var15 += 25.0F;
            bfl.b(0.0F, 0.142F, -0.0178F);
         }

         bfl.b(6.0F + var16 / 2.0F + var15, 1.0F, 0.0F, 0.0F);
         bfl.b(var17 / 2.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(-var17 / 2.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
         MC var19 = Mx.Ok().Oh().Ph();
         var19.db(var3.a());
         var2.g().c(0.0625F);
         bfl.F();
      }
   }

   public static boolean e(bet var0) {
      jy var1;
      String var2 = (var1 = var0.k()) != null ? var1.a() : null;
      if (var2 != null && !var2.startsWith("capeof")) {
         dF var3 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         if (!var3.getShowCloaks().getValue()) {
            return true;
         } else {
            List var4;
            if (var0.aK().equals(db.minecraft.UP().WI())) {
               var4 = db.getInstance().eY().bsd();
            } else {
               var4 = db.getInstance().eY().H(var0.aK());
            }

            if (var4 == null) {
               return true;
            } else {
               for (int var5 = 0; var5 < var4.size(); var5++) {
                  aCU var6 = (aCU)var4.get(var5);
                  if (var6.brv() == aNH.CAPE && var6.bru() > 1) {
                     return false;
                  }
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }
}
