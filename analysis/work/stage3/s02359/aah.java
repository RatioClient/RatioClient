package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class aah extends Ys {
   @aBX(
      bpW = "3.12"
   )
   @aBP
   private final MutableBoolean outline = new MutableBoolean(true);
   @aBP
   private final aCN outlineColor = new aCN(-1);
   @aBX(
      bpW = "3.12"
   )
   @aBP
   private final MutableBoolean fill = new MutableBoolean(true);
   @aBP
   private final aCN fillColor = new aCN(619640052);
   @aBP
   private final MutableDouble thickness = new MutableDouble(2.0);
   @aBP
   private final MutableBoolean oneSideOnly = new MutableBoolean(false);
   @aBP
   private final net.badlion.clientcommon.util.az useBlockModels = new net.badlion.clientcommon.util.az(true);
   private final transient Cache<Object, List<aah.a>> modelToProcessedLinesCache = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
   private final transient Cache<Object, List<VD>> quadCache = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
   private final transient List<VD> cubeQuads = aah.b.apq();
   private final transient List<aah.a> cubeLines = this.calculateLines(null, new ArrayList<>(), this.cubeQuads);

   public aah() {
      super(LC.cW("Block Overlay"), LC.cW("Change colors when hovering on a block"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931820-Block-Overlay-Mod");
      this.names.add("Border");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      if (db.getInstance().fr() == aBS.v1_7) {
         this.useBlockModels.a(false, "Accurate block models are not available on Minecraft 1.7.");
      } else {
         this.useBlockModels.Z(null);
      }

      if (!this.fillColor.isEnabled() || !this.outlineColor.isEnabled()) {
         this.outlineColor.setEnabled(true);
         this.fillColor.setEnabled(true);
      }

      super.init();
   }

   @Override
   public void reset() {
      this.outline.setValue(true);
      this.outlineColor.setColor(-1);
      this.outlineColor.d(aCN.a.STATIC);
      this.fill.setValue(true);
      this.fillColor.setColor(619640052);
      this.fillColor.d(aCN.a.STATIC);
      this.thickness.setValue(2.0);
      this.oneSideOnly.setValue(false);
      this.useBlockModels.setValue(true);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zj(LC.b("Outline"), this.outlineColor).O(this.outline).aoK(),
            new Zj(LC.b("Fill"), this.fillColor).O(this.fill).aoK(),
            new Zh(LC.b("Focused Side Only"), this.oneSideOnly),
            new Zh(LC.b("Accurate Block Model"), this.useBlockModels),
            new Zl(LC.b("Thickness"), this.thickness, 1.0F, 10.0F, 0.1F)
         );
      this.outlineColor.init();
      this.fillColor.init();
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.fillColor.awq();
         this.outlineColor.awq();
      }

      super.onEvent(var1);
   }

   protected void finishRendering(boolean var1) {
      GL11.glDepthRange(0.0, 0.9999F);
      GL11.glEnable(2848);
      boolean var2 = db.getInstance().fr().legacyGL();
      if (var2) {
         db.iW.dg(7425);
      }

      if (var1) {
         db.jb.RH();
      } else {
         db.ja.RH();
      }

      if (var2) {
         db.iW.dg(7424);
      }

      GL11.glDisable(2848);
      GL11.glDepthRange(0.0, 1.0);
   }

   private void addEdge(double var1, double var3, double var5, double var7, double var9, double var11, aCN var13) {
      net.badlion.clientcommon.util.U var14 = this.getColorAtPosition(var1, var3, var5, var13);
      net.badlion.clientcommon.util.U var15 = this.getColorAtPosition(var7, var9, var11, var13);
      db.ja.A(var1, var3, var5).p(var14.getRed(), var14.getGreen(), var14.getBlue(), var14.getAlpha()).endVertex();
      db.ja.A(var7, var9, var11).p(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha()).endVertex();
   }

   private net.badlion.clientcommon.util.U getColorAtPosition(double var1, double var3, double var5, aCN var7) {
      if (var7.brj()) {
         int var8 = var7 == this.fillColor ? 25 : 100;
         net.badlion.clientcommon.util.U var9 = new net.badlion.clientcommon.util.U(
            net.badlion.clientcommon.util.W.getChromaColor(var7.brd(), var1 * var8, var3 * var8, var5 * var8)
         );
         var9.setAlpha((int)(var7.getAlpha() * 255.0F));
         return var9;
      } else {
         return var7.Ay();
      }
   }

   public MutableBoolean getOneSideOnly() {
      return this.oneSideOnly;
   }

   private boolean isCustomModel(XX var1) {
      return var1.alW().akR()
         || var1.alW().alc()
         || var1.alW().aar()
         || var1.alW().alf()
         || var1.alW().ale()
         || var1.alW().ald()
         || var1.alW().aku()
         || var1.alW().akO()
         || var1.alW().alk()
         || var1.alW().alQ()
         || var1.alW().alR()
         || var1.alW().alS()
         || var1.alW().alT()
         || var1.alW().alg();
   }

   public boolean renderBlockOverlay(XX var1, Xk var2, Xi var3) {
      db.iW.adZ();
      db.iW.adT();
      db.iW.i(516, 0.0F);
      db.iW.n(770, 771, 1, 0);
      db.iW.aen();
      db.iW.aej();
      db.iW.dM(false);
      if (db.iV.isPresent()) {
         db.iV.get().Wb();
      }

      double var4 = db.minecraft.getRenderManager().acs();
      double var6 = db.minecraft.getRenderManager().act();
      double var8 = db.minecraft.getRenderManager().acu();
      if (this.isEnabled()) {
         db.jb.p(this.thickness.floatValue());
         Vector3dc var10 = db.minecraft.UU().ajW();
         if (this.fill.booleanValue()) {
            if (this.oneSideOnly.isFalse()) {
               this.drawBoxFromBlockModel(var1, var2, var4, var6, var8, false, var3);
            } else {
               this.renderUsingHitVec(var10, var2, var1, (float)var4, (float)var6, (float)var8, false, var3);
            }
         }

         if (this.outline.booleanValue()) {
            if (this.oneSideOnly.isFalse()) {
               this.drawBoxFromBlockModel(var1, var2, var4, var6, var8, true, var3);
            } else {
               this.renderUsingHitVec(var10, var2, var1, (float)var4, (float)var6, (float)var8, true, var3);
            }
         }

         db.jb.p(1.0);
      }

      net.badlion.clientcommon.hooks.b.a(var1, var2, var4, var6, var8);
      db.iW.aei();
      db.iW.dM(true);
      db.iW.aem();
      db.iW.aea();
      db.iW.i(516, 0.1F);
      if (db.iV.isPresent()) {
         db.iV.get().Wc();
      }

      return this.isEnabled();
   }

   public void drawBoxFromBlockModel(XX var1, Xk var2, double var3, double var5, double var7, boolean var9, Xi var10) {
      boolean var11 = this.useBlockModels.isTrue() && this.isCustomModel(var1);
      boolean var12 = var10 != null || var11;
      if (var11) {
         var10 = null;
      }

      Object var13 = var10 == null ? db.minecraft.a(var1, db.minecraft.kA(), var2).getModel() : var10;
      boolean var14 = false;
      Object var15;
      if (var9 && var12) {
         var15 = new ArrayList();
         List var16 = (List)this.modelToProcessedLinesCache.getIfPresent(var13);
         if (var16 != null) {
            var14 = true;
            var15 = var16;
         }
      } else {
         var15 = this.cubeLines;
      }

      List var35;
      if (var12) {
         var35 = (List)this.quadCache.getIfPresent(var13);
         if (var35 == null) {
            var35 = this.buildQuadList(var1, var2, var10);
            this.quadCache.put(var13, var35);
         }
      } else {
         var35 = this.cubeQuads;
      }

      Wf var17 = db.ja;
      if (var9) {
         db.jb.m(1, true);
         if (!var14 && var12) {
            var15 = this.calculateLines(var1, (List<aah.a>)var15, var35);
            this.modelToProcessedLinesCache.put(var13, var15);
         }

         for (aah.a var19 : var15) {
            float var20 = var19.x1;
            float var21 = var19.x2;
            float var22 = var19.y1;
            float var23 = var19.y2;
            float var24 = var19.avh;
            float var25 = var19.aSU;
            var20 = (float)(var20 + (var2.getX() - var3));
            var22 = (float)(var22 + (var2.getY() - var5));
            var24 = (float)(var24 + (var2.getZ() - var7));
            var21 = (float)(var21 + (var2.getX() - var3));
            var23 = (float)(var23 + (var2.getY() - var5));
            var25 = (float)(var25 + (var2.getZ() - var7));
            net.badlion.clientcommon.util.U var26 = this.getColorAtPosition(var20, var22, var24, this.outlineColor);
            net.badlion.clientcommon.util.U var27 = this.getColorAtPosition(var21, var23, var25, this.outlineColor);
            db.jb.a(var20, var22, var24, var21, var23, var25, var26, var27);
         }
      } else {
         var17.a(7, Wf.a.POSITION_COLOR);

         for (VD var37 : var35) {
            int[] var39 = var37.acO();
            int var41 = var39.length / 4;
            int var43 = 0;
            float var47 = Float.intBitsToFloat(var39[var43]);
            float var50 = Float.intBitsToFloat(var39[var43 + 1]);
            float var53 = Float.intBitsToFloat(var39[var43 + 2]);
            float var55 = Float.intBitsToFloat(var39[var41]);
            float var57 = Float.intBitsToFloat(var39[var41 + 1]);
            float var28 = Float.intBitsToFloat(var39[var41 + 2]);
            var43 = var41 * 2;
            float var29 = Float.intBitsToFloat(var39[var43]);
            float var30 = Float.intBitsToFloat(var39[var43 + 1]);
            float var31 = Float.intBitsToFloat(var39[var43 + 2]);
            var43 = var41 * 3;
            float var32 = Float.intBitsToFloat(var39[var43]);
            float var33 = Float.intBitsToFloat(var39[var43 + 1]);
            float var34 = Float.intBitsToFloat(var39[var43 + 2]);
            var47 = (float)(var47 + (var2.getX() - var3));
            var50 = (float)(var50 + (var2.getY() - var5));
            var53 = (float)(var53 + (var2.getZ() - var7));
            var55 = (float)(var55 + (var2.getX() - var3));
            var57 = (float)(var57 + (var2.getY() - var5));
            var28 = (float)(var28 + (var2.getZ() - var7));
            var29 = (float)(var29 + (var2.getX() - var3));
            var30 = (float)(var30 + (var2.getY() - var5));
            var31 = (float)(var31 + (var2.getZ() - var7));
            var32 = (float)(var32 + (var2.getX() - var3));
            var33 = (float)(var33 + (var2.getY() - var5));
            var34 = (float)(var34 + (var2.getZ() - var7));
            this.addEdge(var47, var50, var53, var55, var57, var28, this.fillColor);
            this.addEdge(var29, var30, var31, var32, var33, var34, this.fillColor);
         }
      }

      this.finishRendering(var9);
   }

   public List<aah.a> calculateLines(XX var1, List<aah.a> var2, List<VD> var3) {
      for (VD var5 : var3) {
         int[] var6 = var5.acO();
         int var7 = var6.length / 4;
         Xe var8 = var5.acP();
         int var9 = 0;
         float var10 = Float.intBitsToFloat(var6[var9]);
         float var11 = Float.intBitsToFloat(var6[var9 + 1]);
         float var12 = Float.intBitsToFloat(var6[var9 + 2]);
         float var13 = Float.intBitsToFloat(var6[var7]);
         float var14 = Float.intBitsToFloat(var6[var7 + 1]);
         float var15 = Float.intBitsToFloat(var6[var7 + 2]);
         var9 = var7 * 2;
         float var16 = Float.intBitsToFloat(var6[var9]);
         float var17 = Float.intBitsToFloat(var6[var9 + 1]);
         float var18 = Float.intBitsToFloat(var6[var9 + 2]);
         var9 = var7 * 3;
         float var19 = Float.intBitsToFloat(var6[var9]);
         float var20 = Float.intBitsToFloat(var6[var9 + 1]);
         float var21 = Float.intBitsToFloat(var6[var9 + 2]);
         subDivideAndAddLines(var2, var8, var10, var11, var12, var13, var14, var15);
         subDivideAndAddLines(var2, var8, var13, var14, var15, var16, var17, var18);
         subDivideAndAddLines(var2, var8, var16, var17, var18, var19, var20, var21);
         subDivideAndAddLines(var2, var8, var19, var20, var21, var10, var11, var12);
      }

      HashSet var27 = Sets.newHashSet();
      if (var1 != null && var1.alW().akt()) {
         Xe var28 = var1.kD();
         if (var1.alW().aku() && var1.ama()) {
            var28 = var28.getClockWise();
         }

         var27.add(var28);
         var27.add(var28.getOpposite());
      }

      Iterator var29 = var2.iterator();

      while (var29.hasNext()) {
         aah.a var31 = (aah.a)var29.next();
         int var33 = 0;

         for (aah.a var39 : var2) {
            if (var31 != var39 && var31.a(var39)) {
               var33++;
            }
         }

         if (var33 > 0) {
            if (var27.size() > 0) {
               if (!var27.contains(var31.kJ())) {
                  var29.remove();
               }
            } else {
               var29.remove();
            }
         }
      }

      var29 = var2.iterator();

      while (var29.hasNext()) {
         aah.a var32 = (aah.a)var29.next();
         Xe.a var34 = var32.aph();
         Xe var36 = var32.kJ();
         boolean var40 = false;
         boolean var41 = false;
         boolean var42 = var34 == Xe.a.Y;
         boolean var43 = !var42 && var36.getAxis() != Xe.a.Y;
         boolean var44 = !var42 && var36.getAxis() == Xe.a.Y;

         for (VD var46 : var3) {
            if (var36 == var46.acP()) {
               Xe.a var47 = var46.acP().getAxis();
               int[] var48 = var46.acO();
               int var49 = var48.length / 4;
               int var50 = 0;
               float var52 = Float.intBitsToFloat(var48[var50]);
               float var53 = Float.intBitsToFloat(var48[var50 + 1]);
               float var22 = Float.intBitsToFloat(var48[var50 + 2]);
               var50 = var49 * 2;
               float var23 = Float.intBitsToFloat(var48[var50]);
               float var24 = Float.intBitsToFloat(var48[var50 + 1]);
               float var25 = Float.intBitsToFloat(var48[var50 + 2]);
               if (var42) {
                  if (var47 == Xe.a.X) {
                     if (isFloatAlmostEqual(var32.x1, var52)) {
                        float var26 = var32.apk() + (var32.apn() - var32.apk()) / 2.0F;
                        if (var26 >= Math.min(var53, var24) && var26 <= Math.max(var53, var24)) {
                           if (isFloatAlmostEqual(var32.avh, var22)) {
                              var41 = true;
                           }

                           if (isFloatAlmostEqual(var32.avh, var25)) {
                              var40 = true;
                           }
                        }
                     }
                  } else if (var47 == Xe.a.Z && isFloatAlmostEqual(var32.avh, var22)) {
                     float var54 = var32.apk() + (var32.apn() - var32.apk()) / 2.0F;
                     if (var54 >= Math.min(var53, var24) && var54 <= Math.max(var53, var24)) {
                        if (isFloatAlmostEqual(var32.x1, var52)) {
                           var41 = true;
                        }

                        if (isFloatAlmostEqual(var32.x1, var23)) {
                           var40 = true;
                        }
                     }
                  }
               } else if (var43) {
                  if (var47 == Xe.a.X) {
                     if (isFloatAlmostEqual(var32.x1, var52)) {
                        float var55 = var32.apl() + (var32.apo() - var32.apl()) / 2.0F;
                        if (var55 >= Math.min(var22, var25) && var55 <= Math.max(var22, var25)) {
                           if (isFloatAlmostEqual(var32.y1, var53)) {
                              var41 = true;
                           }

                           if (isFloatAlmostEqual(var32.y1, var24)) {
                              var40 = true;
                           }
                        }
                     }
                  } else if (var47 == Xe.a.Z && isFloatAlmostEqual(var32.avh, var22)) {
                     float var56 = var32.apj() + (var32.apm() - var32.apj()) / 2.0F;
                     if (var56 >= Math.min(var52, var23) && var56 <= Math.max(var52, var23)) {
                        if (isFloatAlmostEqual(var32.y1, var53)) {
                           var41 = true;
                        }

                        if (isFloatAlmostEqual(var32.y1, var24)) {
                           var40 = true;
                        }
                     }
                  }
               } else if (var44) {
                  if (var34 == Xe.a.X) {
                     if (isFloatAlmostEqual(var32.y1, var53)) {
                        float var57 = var32.apj() + (var32.apm() - var32.apj()) / 2.0F;
                        if (var57 >= Math.min(var52, var23) && var57 <= Math.max(var52, var23)) {
                           if (isFloatAlmostEqual(var32.avh, var22)) {
                              var41 = true;
                           }

                           if (isFloatAlmostEqual(var32.avh, var25)) {
                              var40 = true;
                           }
                        }
                     }
                  } else if (var34 == Xe.a.Z && isFloatAlmostEqual(var32.y1, var53)) {
                     float var58 = var32.apl() + (var32.apo() - var32.apl()) / 2.0F;
                     if (var58 >= Math.min(var22, var25) && var58 <= Math.max(var22, var25)) {
                        if (isFloatAlmostEqual(var32.x1, var52)) {
                           var41 = true;
                        }

                        if (isFloatAlmostEqual(var32.x1, var23)) {
                           var40 = true;
                        }
                     }
                  }
               }
            }
         }

         if (var40 && var41) {
            var29.remove();
         }
      }

      return var2;
   }

   public static void subDivideAndAddLines(List<aah.a> var0, Xe var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = 0.0625F;
      boolean var9 = false;
      float var10 = 0.0F;
      boolean var11 = !isFloatAlmostEqual(var2, var5);
      boolean var12 = !isFloatAlmostEqual(var3, var6);
      boolean var13 = !isFloatAlmostEqual(var4, var7);
      if ((!var11 || !var12) && (!var11 || !var13) && (!var12 || !var13)) {
         if (var11) {
            if (!isFloatAlmostEqual(var2 * 16.0F % 1.0F, 0.0F, 1.0F)) {
               var0.add(new aah.a(var1, var2, var3, var4, var5, var6, var7));
               return;
            }
         } else if (var12) {
            if (!isFloatAlmostEqual(var3 * 16.0F % 1.0F, 0.0F, 1.0F)) {
               var0.add(new aah.a(var1, var2, var3, var4, var5, var6, var7));
               return;
            }
         } else if (var13 && !isFloatAlmostEqual(var4 * 16.0F % 1.0F, 0.0F, 1.0F)) {
            var0.add(new aah.a(var1, var2, var3, var4, var5, var6, var7));
            return;
         }

         Xe.a var14 = null;
         if (var11) {
            var14 = Xe.a.X;
            var9 = var2 > var5;
            var10 = var9 ? var2 - var5 : var5 - var2;
         } else if (var12) {
            var14 = Xe.a.Y;
            var9 = var3 > var6;
            var10 = var9 ? var3 - var6 : var6 - var3;
         } else if (var13) {
            var14 = Xe.a.Z;
            var9 = var4 > var7;
            var10 = var9 ? var4 - var7 : var7 - var4;
         }

         if (var14 != null) {
            int var15 = (int)(var10 / var8);

            for (int var16 = 0; var16 < var15; var16++) {
               if (var14 == Xe.a.X) {
                  float var17 = var9 ? var2 - var16 * var8 : var2 + var16 * var8;
                  float var18 = var9 ? var17 - var8 : var17 + var8;
                  var0.add(new aah.a(var1, var17, var3, var4, var18, var6, var7));
               } else if (var14 == Xe.a.Y) {
                  float var19 = var9 ? var3 - var16 * var8 : var3 + var16 * var8;
                  float var21 = var9 ? var19 - var8 : var19 + var8;
                  var0.add(new aah.a(var1, var2, var19, var4, var5, var21, var7));
               } else {
                  float var20 = var9 ? var4 - var16 * var8 : var4 + var16 * var8;
                  float var22 = var9 ? var20 - var8 : var20 + var8;
                  var0.add(new aah.a(var1, var2, var3, var20, var5, var6, var22));
               }
            }
         }
      } else {
         var0.add(new aah.a(var1, var2, var3, var4, var5, var6, var7));
      }
   }

   private static boolean isFloatAlmostEqual(float var0, float var1) {
      return Math.abs(var0 - var1) < 1.0E-4F;
   }

   private static boolean isFloatAlmostEqual(float var0, float... var1) {
      for (float var5 : var1) {
         if (Math.abs(var0 - var5) < 1.0E-4F) {
            return true;
         }
      }

      return false;
   }

   public void renderUsingHitVec(Vector3dc var1, Xk var2, XX var3, float var4, float var5, float var6, boolean var7, Xi var8) {
      boolean var9 = this.useBlockModels.isTrue() && this.isCustomModel(var3);
      boolean var10 = var8 != null || var9;
      if (var9) {
         var8 = null;
      }

      Object var11 = var8 == null ? db.minecraft.a(var3, db.minecraft.kA(), var2).getModel() : var8;
      List var12;
      if (var10) {
         var12 = (List)this.quadCache.getIfPresent(var11);
         if (var12 == null) {
            var12 = this.buildQuadList(var3, var2, var8);
            this.quadCache.put(var11, var12);
         }
      } else {
         var12 = this.cubeQuads;
      }

      VZ var13 = db.jb;
      if (var7) {
         var13.m(1, true);
         List var14;
         if (var10) {
            var14 = (List)this.modelToProcessedLinesCache.getIfPresent(var11);
            if (var14 == null) {
               var14 = this.calculateLines(var3, new ArrayList<>(), var12);
               this.modelToProcessedLinesCache.put(var11, var14);
            }
         } else {
            var14 = this.cubeLines;
         }

         for (aah.a var16 : var14) {
            float var17 = var16.x1;
            float var18 = var16.x2;
            float var19 = var16.y1;
            float var20 = var16.y2;
            float var21 = var16.avh;
            float var22 = var16.aSU;
            var17 += var2.getX();
            var19 += var2.getY();
            var21 += var2.getZ();
            var18 += var2.getX();
            var20 += var2.getY();
            var22 += var2.getZ();
            boolean var23 = isFloatAlmostEqual(var17, (float)var1.x()) && isFloatAlmostEqual(var18, (float)var1.x());
            boolean var24 = isFloatAlmostEqual(var19, (float)var1.y()) && isFloatAlmostEqual(var20, (float)var1.y());
            boolean var25 = isFloatAlmostEqual(var21, (float)var1.z()) && isFloatAlmostEqual(var22, (float)var1.z());
            if (var23 || var24 || var25) {
               Xe var26 = var16.kJ();
               float var27 = 0.002F;
               if (var26 == Xe.DOWN) {
                  var19 -= var27;
                  var20 -= var27;
               } else if (var26 == Xe.UP) {
                  var19 += var27;
                  var20 += var27;
               } else if (var26 == Xe.NORTH) {
                  var21 -= var27;
                  var22 -= var27;
               } else if (var26 == Xe.SOUTH) {
                  var21 += var27;
                  var22 += var27;
               } else if (var26 == Xe.EAST) {
                  var17 += var27;
                  var18 += var27;
               } else if (var26 == Xe.WEST) {
                  var17 -= var27;
                  var18 -= var27;
               }

               var17 -= var4;
               var19 -= var5;
               var21 -= var6;
               var18 -= var4;
               var20 -= var5;
               var22 -= var6;
               net.badlion.clientcommon.util.U var28 = this.getColorAtPosition(var17, var19, var21, this.outlineColor);
               net.badlion.clientcommon.util.U var29 = this.getColorAtPosition(var18, var20, var22, this.outlineColor);
               var13.a(var17, var19, var21, var18, var20, var22, var28, var29);
            }
         }
      } else {
         db.ja.a(7, Wf.a.POSITION_COLOR);

         for (VD var37 : var12) {
            int[] var38 = var37.acO();
            Xe var41 = var37.acP();
            int var44 = var38.length / 4;
            int var47 = 0;
            float var52 = Float.intBitsToFloat(var38[var47]);
            float var56 = Float.intBitsToFloat(var38[var47 + 1]);
            float var60 = Float.intBitsToFloat(var38[var47 + 2]);
            float var62 = Float.intBitsToFloat(var38[var44]);
            float var64 = Float.intBitsToFloat(var38[var44 + 1]);
            float var66 = Float.intBitsToFloat(var38[var44 + 2]);
            var47 = var44 * 2;
            float var68 = Float.intBitsToFloat(var38[var47]);
            float var70 = Float.intBitsToFloat(var38[var47 + 1]);
            float var72 = Float.intBitsToFloat(var38[var47 + 2]);
            var47 = var44 * 3;
            float var74 = Float.intBitsToFloat(var38[var47]);
            float var30 = Float.intBitsToFloat(var38[var47 + 1]);
            float var31 = Float.intBitsToFloat(var38[var47 + 2]);
            var52 += var2.getX();
            var56 += var2.getY();
            var60 += var2.getZ();
            var62 += var2.getX();
            var64 += var2.getY();
            var66 += var2.getZ();
            var68 += var2.getX();
            var70 += var2.getY();
            var72 += var2.getZ();
            var74 += var2.getX();
            var30 += var2.getY();
            var31 += var2.getZ();
            boolean var32 = isFloatAlmostEqual(var52, (float)var1.x())
               && isFloatAlmostEqual(var62, (float)var1.x())
               && isFloatAlmostEqual(var68, (float)var1.x())
               && isFloatAlmostEqual(var74, (float)var1.x());
            boolean var33 = isFloatAlmostEqual(var56, (float)var1.y())
               && isFloatAlmostEqual(var64, (float)var1.y())
               && isFloatAlmostEqual(var70, (float)var1.y())
               && isFloatAlmostEqual(var30, (float)var1.y());
            boolean var34 = isFloatAlmostEqual(var60, (float)var1.z())
               && isFloatAlmostEqual(var66, (float)var1.z())
               && isFloatAlmostEqual(var72, (float)var1.z())
               && isFloatAlmostEqual(var31, (float)var1.z());
            if (var32 || var33 || var34) {
               float var35 = 1.0E-4F;
               if (var41 == Xe.DOWN) {
                  var56 -= var35;
                  var64 -= var35;
                  var70 -= var35;
                  var30 -= var35;
               } else if (var41 == Xe.UP) {
                  var56 += var35;
                  var64 += var35;
                  var70 += var35;
                  var30 += var35;
               } else if (var41 == Xe.NORTH) {
                  var60 -= var35;
                  var66 -= var35;
                  var72 -= var35;
                  var31 -= var35;
               } else if (var41 == Xe.SOUTH) {
                  var60 += var35;
                  var66 += var35;
                  var72 += var35;
                  var31 += var35;
               } else if (var41 == Xe.EAST) {
                  var52 += var35;
                  var62 += var35;
                  var68 += var35;
                  var74 += var35;
               } else if (var41 == Xe.WEST) {
                  var52 -= var35;
                  var62 -= var35;
                  var68 -= var35;
                  var74 -= var35;
               }

               this.addEdge(var52 - var4, var56 - var5, var60 - var6, var62 - var4, var64 - var5, var66 - var6, this.fillColor);
               this.addEdge(var68 - var4, var70 - var5, var72 - var6, var74 - var4, var30 - var5, var31 - var6, this.fillColor);
            }
         }
      }

      this.finishRendering(var7);
   }

   private List<VD> buildQuadList(XX var1, Xk var2, Xi var3) {
      Object var4;
      if (var3 == null) {
         VC var5 = db.minecraft.a(var1, db.minecraft.kA(), var2);
         var4 = new ArrayList<>(var5.a(var1, null, 0L));

         for (Xe var9 : Xe.values()) {
            var4.addAll(var5.a(var1, var9, 0L));
         }
      } else {
         var4 = aah.b.d(var3);
      }

      Iterator var10 = var4.iterator();

      while (var10.hasNext()) {
         VD var11 = (VD)var10.next();
         boolean var12 = false;

         for (VD var14 : var4) {
            if (var11 != var14 && Arrays.equals(var11.acO(), var14.acO())) {
               var12 = true;
               break;
            }
         }

         if (var12) {
            var10.remove();
         }
      }

      return (List<VD>)var4;
   }

   private static class a {
      private final Xe facing;
      private final float x1;
      private final float y1;
      private final float avh;
      private final float x2;
      private final float y2;
      private final float aSU;

      public a(Xe var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.facing = var1;
         this.x1 = var2;
         this.y1 = var3;
         this.avh = var4;
         this.x2 = var5;
         this.y2 = var6;
         this.aSU = var7;
      }

      public Xe kJ() {
         return this.facing;
      }

      public boolean ape() {
         return aah.isFloatAlmostEqual(this.y1, this.y2);
      }

      public boolean apf() {
         return aah.isFloatAlmostEqual(this.x1, this.x2);
      }

      public boolean apg() {
         return aah.isFloatAlmostEqual(this.avh, this.aSU);
      }

      public Xe.a aph() {
         if (!this.apf()) {
            return Xe.a.X;
         } else if (!this.ape()) {
            return Xe.a.Y;
         } else {
            return !this.apg() ? Xe.a.Z : null;
         }
      }

      public float api() {
         return Math.max(this.x1 - this.x2, Math.max(Math.abs(this.y1 - this.y2), Math.abs(this.avh - this.aSU)));
      }

      public float apj() {
         return Math.min(this.x1, this.x2);
      }

      public float apk() {
         return Math.min(this.y1, this.y2);
      }

      public float apl() {
         return Math.min(this.avh, this.aSU);
      }

      public float apm() {
         return Math.max(this.x1, this.x2);
      }

      public float apn() {
         return Math.max(this.y1, this.y2);
      }

      public float apo() {
         return Math.max(this.avh, this.aSU);
      }

      public boolean a(aah.a var1) {
         return aah.isFloatAlmostEqual(this.apj(), var1.apj())
            && aah.isFloatAlmostEqual(this.apm(), var1.apm())
            && aah.isFloatAlmostEqual(this.apk(), var1.apk())
            && aah.isFloatAlmostEqual(this.apn(), var1.apn())
            && aah.isFloatAlmostEqual(this.apl(), var1.apl())
            && aah.isFloatAlmostEqual(this.apo(), var1.apo());
      }
   }

   private static class b implements VD {
      private final Xe aSV;
      private final int[] aSW;

      public b(Xe var1) {
         this.aSV = var1;
         this.aSW = this.app();
      }

      public b(Xe var1, Xi var2) {
         this.aSV = var1;
         this.aSW = this.c(var2);
      }

      private int[] app() {
         int var1 = 0;
         int[] var2 = new int[12];
         switch (this.aSV) {
            case DOWN:
            default:
               var1 += this.a(var2, 0.0F, 0.0F, 1.0F, var1);
               var1 += this.a(var2, 0.0F, 0.0F, 0.0F, var1);
               var1 += this.a(var2, 1.0F, 0.0F, 0.0F, var1);
               this.a(var2, 1.0F, 0.0F, 1.0F, var1);
               break;
            case UP:
               var1 += this.a(var2, 0.0F, 1.0F, 0.0F, var1);
               var1 += this.a(var2, 0.0F, 1.0F, 1.0F, var1);
               var1 += this.a(var2, 1.0F, 1.0F, 1.0F, var1);
               this.a(var2, 1.0F, 1.0F, 0.0F, var1);
               break;
            case EAST:
               var1 += this.a(var2, 1.0F, 1.0F, 1.0F, var1);
               var1 += this.a(var2, 1.0F, 0.0F, 1.0F, var1);
               var1 += this.a(var2, 1.0F, 0.0F, 0.0F, var1);
               this.a(var2, 1.0F, 1.0F, 0.0F, var1);
               break;
            case WEST:
               var1 += this.a(var2, 0.0F, 1.0F, 0.0F, var1);
               var1 += this.a(var2, 0.0F, 0.0F, 0.0F, var1);
               var1 += this.a(var2, 0.0F, 0.0F, 1.0F, var1);
               this.a(var2, 0.0F, 1.0F, 1.0F, var1);
               break;
            case NORTH:
               var1 += this.a(var2, 1.0F, 1.0F, 0.0F, var1);
               var1 += this.a(var2, 1.0F, 0.0F, 0.0F, var1);
               var1 += this.a(var2, 0.0F, 0.0F, 0.0F, var1);
               this.a(var2, 0.0F, 1.0F, 0.0F, var1);
               break;
            case SOUTH:
               var1 += this.a(var2, 0.0F, 1.0F, 1.0F, var1);
               var1 += this.a(var2, 0.0F, 0.0F, 1.0F, var1);
               var1 += this.a(var2, 1.0F, 0.0F, 1.0F, var1);
               this.a(var2, 1.0F, 1.0F, 1.0F, var1);
         }

         return var2;
      }

      private int[] c(Xi var1) {
         int var2 = 0;
         int[] var3 = new int[12];
         float var4 = (float)var1.aje();
         float var5 = (float)var1.ajf();
         float var6 = (float)var1.ajg();
         float var7 = (float)var1.ajh();
         float var8 = (float)var1.aji();
         float var9 = (float)var1.ajj();
         switch (this.aSV) {
            case DOWN:
            default:
               var2 += this.a(var3, var4, var5, var9, var2);
               var2 += this.a(var3, var4, var5, var6, var2);
               var2 += this.a(var3, var7, var5, var6, var2);
               this.a(var3, var7, var5, var9, var2);
               break;
            case UP:
               var2 += this.a(var3, var4, var8, var6, var2);
               var2 += this.a(var3, var4, var8, var9, var2);
               var2 += this.a(var3, var7, var8, var9, var2);
               this.a(var3, var7, var8, var6, var2);
               break;
            case EAST:
               var2 += this.a(var3, var7, var8, var9, var2);
               var2 += this.a(var3, var7, var5, var9, var2);
               var2 += this.a(var3, var7, var5, var6, var2);
               this.a(var3, var7, var8, var6, var2);
               break;
            case WEST:
               var2 += this.a(var3, var4, var8, var6, var2);
               var2 += this.a(var3, var4, var5, var6, var2);
               var2 += this.a(var3, var4, var5, var9, var2);
               this.a(var3, var4, var8, var9, var2);
               break;
            case NORTH:
               var2 += this.a(var3, var7, var8, var6, var2);
               var2 += this.a(var3, var7, var5, var6, var2);
               var2 += this.a(var3, var4, var5, var6, var2);
               this.a(var3, var4, var8, var6, var2);
               break;
            case SOUTH:
               var2 += this.a(var3, var4, var8, var9, var2);
               var2 += this.a(var3, var4, var5, var9, var2);
               var2 += this.a(var3, var7, var5, var9, var2);
               this.a(var3, var7, var8, var9, var2);
         }

         return var3;
      }

      private int a(int[] var1, float var2, float var3, float var4, int var5) {
         var1[var5] = Float.floatToRawIntBits(var2);
         var1[var5 + 1] = Float.floatToRawIntBits(var3);
         var1[var5 + 2] = Float.floatToRawIntBits(var4);
         return 3;
      }

      @Override
      public int[] acO() {
         return this.aSW;
      }

      @Override
      public Xe acP() {
         return this.aSV;
      }

      @Override
      public String acQ() {
         return null;
      }

      @Override
      public Object acR() {
         return null;
      }

      public static List<VD> apq() {
         return Arrays.asList(new aah.b(Xe.DOWN), new aah.b(Xe.UP), new aah.b(Xe.NORTH), new aah.b(Xe.SOUTH), new aah.b(Xe.WEST), new aah.b(Xe.EAST));
      }

      public static List<VD> d(Xi var0) {
         return Arrays.asList(
            new aah.b(Xe.DOWN, var0),
            new aah.b(Xe.UP, var0),
            new aah.b(Xe.NORTH, var0),
            new aah.b(Xe.SOUTH, var0),
            new aah.b(Xe.WEST, var0),
            new aah.b(Xe.EAST, var0)
         );
      }
   }
}
