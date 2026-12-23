package net.badlion.clientcommon.util;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.XD;
import net.badlion.a.XG;
import net.badlion.a.Xv;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class aP {
   public static final int cGp = 318;
   public static final int cGq = 58;

   public static void a(int var0, int var1, float var2, float var3, float var4, float var5, float var6, MutableBoolean var7) {
      boolean var8 = var7 instanceof az && ((az)var7).bBu();
      a(var0, var1, var2, var3, var4, var5, var6, var7.booleanValue(), var8, null);
   }

   public static void a(int var0, int var1, float var2, float var3, float var4, float var5, float var6, MutableBoolean var7, List<String> var8) {
      boolean var9 = var7 instanceof az && ((az)var7).bBu();
      a(var0, var1, var2, var3, var4, var5, var6, var7.booleanValue(), var9, var8);
   }

   public static void a(int var0, int var1, float var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public static void a(int var0, int var1, float var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8, List<String> var9) {
      byte var10 = 2;
      byte var11 = 22;
      boolean var14 = ap.b(var0, var1, var2, var3, var4, var5);
      int var15;
      if (var8) {
         var15 = -48060;
      } else if (var7) {
         var15 = -9648411;
      } else {
         var15 = -5195326;
      }

      db.iW.aem();
      db.iW.adZ();
      W.bindHexColorRGBA(var15);
      db.jl.a(aR.switchTexture);
      gI.a(var2, var3, 0.0F, 0.0F, var4, var5, var4, var5);
      float var12;
      if (var7 && !var8) {
         var12 = var2 + (var4 - var6 - 2.0F);
      } else {
         var12 = var2 + 2.0F;
      }

      float var13 = var3 + (int)((var5 - var6) / 2.0F);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.jl.a(aR.cGu);
      gI.a(var12, var13, 0.0F, 0.0F, var6, var6, var6, var6);
      if (var14) {
         if (var8) {
            if (var9 == null) {
               var9 = new ArrayList();
            } else {
               var9 = new ArrayList((Collection)var9);
            }

            if (!var9.isEmpty()) {
               var9.add("");
            }

            var9.add("Force Disabled");
         }

         if (var9 != null) {
            a(var2 + (int)(var4 / 2.0F), var3, (List<String>)var9, 22, h.a.TITLE, 0, true);
         }
      }
   }

   public static void a(float var0, float var1, List<String> var2, int var3, h.a var4, int var5, boolean var6) {
      a(var0, var1, var2.toArray(new String[0]), var3, var4, var5, var6);
   }

   public static void a(float var0, float var1, String[] var2, int var3, h.a var4, int var5, boolean var6) {
      boolean var7 = true;
      GL11.glTranslatef(0.0F, 0.0F, 1.0F);
      boolean var8 = GL11.glIsEnabled(3089);
      if (var8) {
         GL11.glDisable(3089);
      }

      byte var9 = 10;
      byte var10 = 2;
      byte var11 = 7;
      int var12 = (int)Math.ceil(7.0 / Math.tan(Math.PI / 4));
      int var13 = 0;

      for (String var17 : var2) {
         int var18 = db.badlionFontRenderer.a(var17, var3, var4);
         if (var18 > var13) {
            var13 = var18;
         }
      }

      int var25 = var3 * var2.length + 2 * (var2.length - 1) + 20;
      int var26 = var13 + 20;
      float var28 = var1 - 7.0F - var25;
      float var27;
      if (var6) {
         var27 = var0 - (int)(var26 / 2.0F);
      } else {
         var27 = var0 - var12 - 6.0F;
      }

      a(var27, var28, var27 + var26, var28 + var25, 6.0F, -871823095);
      db.iW.aen();
      db.iW.adZ();
      db.iW.adT();
      W.bindHexColorRGBA(-871823095);
      db.ja.a(4, Wf.a.POSITION);
      db.ja.A(var0 - var12, var1 - 7.0F, 0.0).endVertex();
      db.ja.A(var0, var1, 0.0).endVertex();
      db.ja.A(var0 + var12, var1 - 7.0F, 0.0).endVertex();
      db.ja.RH();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var29 = var28 + 10.0F - 2.0F;

      for (String var22 : var2) {
         float var23 = var27 + 10.0F;
         if (var6) {
            int var24 = db.badlionFontRenderer.a(var22, var3, var4);
            var23 += (int)Math.ceil((var26 - 20 - var24) / 2.0F);
         }

         db.badlionFontRenderer.a(var23, var29, var22, var3, var4);
         var29 += var3 + 2;
      }

      db.iW.aem();
      db.iW.adZ();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (var8) {
         GL11.glEnable(3089);
      }

      GL11.glTranslatef(0.0F, 0.0F, -1.0F);
   }

   public static void a(int var0, int var1, String var2, int var3, h.a var4) {
      int var5 = db.badlionFontRenderer.a(var2, var3, var4);
      db.badlionFontRenderer.a(var0 - var5 / 2, var1, var2, var3, var4);
   }

   public static void b(int var0, int var1, String var2, int var3, h.a var4) {
      int var5 = db.badlionFontRenderer.a(var2, var3, var4);
      db.badlionFontRenderer.a(var0 - var5, var1, var2, var3, var4);
   }

   public static void a(int var0, int var1, int var2, int var3, float var4, int var5, float var6) {
      byte var7 = 18;
      float var8 = 90.0F / var7;
      float var9 = (var5 >> 24 & 0xFF) / 255.0F;
      float var10 = (var5 >> 16 & 0xFF) / 255.0F;
      float var11 = (var5 >> 8 & 0xFF) / 255.0F;
      float var12 = (var5 & 0xFF) / 255.0F;
      db.iW.aej();
      db.iW.aen();
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.o(770, 771, 1, 0);
      db.iW.color(var10, var11, var12, var9);
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var0 + var4, var1, var6).endVertex();
      db.ja.A(var0 + var4, var3, var6).endVertex();
      db.ja.A(var2 - var4, var1, var6).endVertex();
      db.ja.A(var2 - var4, var3, var6).endVertex();
      db.ja.RH();
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var0, var1 + var4, var6).endVertex();
      db.ja.A(var0 + var4, var1 + var4, var6).endVertex();
      db.ja.A(var0, var3 - var4, var6).endVertex();
      db.ja.A(var0 + var4, var3 - var4, var6).endVertex();
      db.ja.RH();
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var2, var1 + var4, var6).endVertex();
      db.ja.A(var2 - var4, var1 + var4, var6).endVertex();
      db.ja.A(var2, var3 - var4, var6).endVertex();
      db.ja.A(var2 - var4, var3 - var4, var6).endVertex();
      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      float var13 = var2 - var4;
      float var14 = var1 + var4;
      db.ja.A(var13, var14, var6).endVertex();

      for (int var15 = 0; var15 <= var7; var15++) {
         float var16 = var15 * var8;
         db.ja.A((float)(var13 + var4 * XG.cos(Math.toRadians(var16))), (float)(var14 - var4 * XG.sin(Math.toRadians(var16))), var6).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var13 = var0 + var4;
      var14 = var1 + var4;
      db.ja.A(var13, var14, var6).endVertex();

      for (int var23 = 0; var23 <= var7; var23++) {
         float var26 = var23 * var8;
         db.ja.A((float)(var13 - var4 * XG.cos(Math.toRadians(var26))), (float)(var14 - var4 * XG.sin(Math.toRadians(var26))), var6).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var13 = var0 + var4;
      var14 = var3 - var4;
      db.ja.A(var13, var14, var6).endVertex();

      for (int var24 = 0; var24 <= var7; var24++) {
         float var27 = var24 * var8;
         db.ja.A((float)(var13 - var4 * XG.cos(Math.toRadians(var27))), (float)(var14 + var4 * XG.sin(Math.toRadians(var27))), var6).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var13 = var2 - var4;
      var14 = var3 - var4;
      db.ja.A(var13, var14, var6).endVertex();

      for (int var25 = 0; var25 <= var7; var25++) {
         float var28 = var25 * var8;
         db.ja.A((float)(var13 + var4 * XG.cos(Math.toRadians(var28))), (float)(var14 + var4 * XG.sin(Math.toRadians(var28))), var6).endVertex();
      }

      db.ja.RH();
      db.iW.aem();
      db.iW.aei();
      db.iW.aea();
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = (var5 >> 24 & 0xFF) / 255.0F;
      float var7 = (var5 >> 16 & 0xFF) / 255.0F;
      float var8 = (var5 >> 8 & 0xFF) / 255.0F;
      float var9 = (var5 & 0xFF) / 255.0F;
      db.iW.color(var7, var8, var9, var6);
      g(var0, var1, var2, var3, var4);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void g(float var0, float var1, float var2, float var3, float var4) {
      byte var5 = 18;
      float var6 = 90.0F / var5;
      db.iW.aej();
      db.iW.aen();
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.o(770, 771, 1, 0);
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var0 + var4, var1, 0.0).endVertex();
      db.ja.A(var0 + var4, var3, 0.0).endVertex();
      db.ja.A(var2 - var4, var1, 0.0).endVertex();
      db.ja.A(var2 - var4, var3, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var0, var1 + var4, 0.0).endVertex();
      db.ja.A(var0 + var4, var1 + var4, 0.0).endVertex();
      db.ja.A(var0, var3 - var4, 0.0).endVertex();
      db.ja.A(var0 + var4, var3 - var4, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var2, var1 + var4, 0.0).endVertex();
      db.ja.A(var2 - var4, var1 + var4, 0.0).endVertex();
      db.ja.A(var2, var3 - var4, 0.0).endVertex();
      db.ja.A(var2 - var4, var3 - var4, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      float var7 = var2 - var4;
      float var8 = var1 + var4;
      db.ja.A(var7, var8, 0.0).endVertex();

      for (int var9 = 0; var9 <= var5; var9++) {
         float var10 = var9 * var6;
         db.ja.A((float)(var7 + var4 * XG.cos(Math.toRadians(var10))), (float)(var8 - var4 * XG.sin(Math.toRadians(var10))), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var7 = var0 + var4;
      var8 = var1 + var4;
      db.ja.A(var7, var8, 0.0).endVertex();

      for (int var17 = 0; var17 <= var5; var17++) {
         float var20 = var17 * var6;
         db.ja.A((float)(var7 - var4 * XG.cos(Math.toRadians(var20))), (float)(var8 - var4 * XG.sin(Math.toRadians(var20))), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var7 = var0 + var4;
      var8 = var3 - var4;
      db.ja.A(var7, var8, 0.0).endVertex();

      for (int var18 = 0; var18 <= var5; var18++) {
         float var21 = var18 * var6;
         db.ja.A((float)(var7 - var4 * XG.cos(Math.toRadians(var21))), (float)(var8 + var4 * XG.sin(Math.toRadians(var21))), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var7 = var2 - var4;
      var8 = var3 - var4;
      db.ja.A(var7, var8, 0.0).endVertex();

      for (int var19 = 0; var19 <= var5; var19++) {
         float var22 = var19 * var6;
         db.ja.A((float)(var7 + var4 * XG.cos(Math.toRadians(var22))), (float)(var8 + var4 * XG.sin(Math.toRadians(var22))), 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.aem();
      db.iW.aei();
      db.iW.aea();
   }

   public static void e(float var0, float var1, float var2, float var3, float var4, float var5) {
      byte var6 = 18;
      int var7 = 90 / var6;
      db.iW.aej();
      db.iW.aen();
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.o(770, 771, 1, 0);
      if (var5 != 1.0F) {
         GL11.glLineWidth(var5);
      }

      db.ja.a(3, Wf.a.POSITION);
      db.ja.A(var0 + var4, var1, 0.0).endVertex();
      db.ja.A(var2 - var4 - 1.0F, var1, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(3, Wf.a.POSITION);
      db.ja.A(var2, var1 + var4 + 1.0F, 0.0).endVertex();
      db.ja.A(var2, var3 - var4, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(3, Wf.a.POSITION);
      db.ja.A(var2 - var4 - 1.0F, var3, 0.0).endVertex();
      db.ja.A(var0 + var4, var3, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(3, Wf.a.POSITION);
      db.ja.A(var0, var3 - var4, 0.0).endVertex();
      db.ja.A(var0, var1 + var4 + 1.0F, 0.0).endVertex();
      db.ja.RH();
      float var8 = var2 - var4 - 1.0F;
      float var9 = var1 + var4 + 1.0F;
      db.ja.a(3, Wf.a.POSITION);

      for (int var10 = 0; var10 <= var6; var10++) {
         int var11 = 90 - var10 * var7;
         db.ja.A((float)(var8 + var4 * XG.dV(var11)), (float)(var9 - var4 * XG.dU(var11)), 0.0).endVertex();
      }

      db.ja.RH();
      var8 = var2 - var4 - 1.0F;
      var9 = var3 - var4;
      db.ja.a(3, Wf.a.POSITION);

      for (int var18 = 0; var18 <= var6; var18++) {
         int var21 = var18 * var7 + 270;
         db.ja.A((float)(var8 + var4 * XG.dV(var21)), (float)(var9 - var4 * XG.dU(var21)), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(3, Wf.a.POSITION);
      var8 = var0 + var4;
      var9 = var3 - var4;

      for (int var19 = 0; var19 <= var6; var19++) {
         int var22 = var19 * var7 + 90;
         db.ja.A((float)(var8 + var4 * XG.dV(var22)), (float)(var9 + var4 * XG.dU(var22)), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(3, Wf.a.POSITION);
      var8 = var0 + var4;
      var9 = var1 + var4 + 1.0F;

      for (int var20 = 0; var20 <= var6; var20++) {
         int var23 = 270 - var20 * var7;
         db.ja.A((float)(var8 + var4 * XG.dV(var23)), (float)(var9 + var4 * XG.dU(var23)), 0.0).endVertex();
      }

      db.ja.RH();
      if (var5 != 1.0F) {
         GL11.glLineWidth(1.0F);
      }

      db.iW.aem();
      db.iW.aei();
      db.iW.aea();
   }

   public static void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      byte var9 = 18;
      float var10 = 90.0F / var9;
      float var11 = (var8 >> 24 & 0xFF) / 255.0F;
      float var12 = (var8 >> 16 & 0xFF) / 255.0F;
      float var13 = (var8 >> 8 & 0xFF) / 255.0F;
      float var14 = (var8 & 0xFF) / 255.0F;
      db.iW.aej();
      db.iW.aen();
      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.o(770, 771, 1, 0);
      db.iW.color(var12, var13, var14, var11);
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var0 + var4, var1, 0.0).endVertex();
      db.ja.A(var0 + var6, var3, 0.0).endVertex();
      db.ja.A(var2 - var5, var1, 0.0).endVertex();
      db.ja.A(var2 - var7, var3, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var0, var1 + var4, 0.0).endVertex();
      db.ja.A(var0 + var4, var1 + var4, 0.0).endVertex();
      db.ja.A(var0, var3 - var6, 0.0).endVertex();
      db.ja.A(var0 + var6, var3 - var6, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(5, Wf.a.POSITION);
      db.ja.A(var2, var1 + var5, 0.0).endVertex();
      db.ja.A(var2 - var5, var1 + var5, 0.0).endVertex();
      db.ja.A(var2, var3 - var7, 0.0).endVertex();
      db.ja.A(var2 - var7, var3 - var7, 0.0).endVertex();
      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      float var15 = var2 - var5;
      float var16 = var1 + var5;
      db.ja.A(var15, var16, 0.0).endVertex();

      for (int var17 = 0; var17 <= var9; var17++) {
         float var18 = var17 * var10;
         db.ja.A((float)(var15 + var5 * XG.cos(Math.toRadians(var18))), (float)(var16 - var5 * XG.sin(Math.toRadians(var18))), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var15 = var0 + var4;
      var16 = var1 + var4;
      db.ja.A(var15, var16, 0.0).endVertex();

      for (int var25 = 0; var25 <= var9; var25++) {
         float var28 = var25 * var10;
         db.ja.A((float)(var15 - var4 * XG.cos(Math.toRadians(var28))), (float)(var16 - var4 * XG.sin(Math.toRadians(var28))), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var15 = var0 + var6;
      var16 = var3 - var6;
      db.ja.A(var15, var16, 0.0).endVertex();

      for (int var26 = 0; var26 <= var9; var26++) {
         float var29 = var26 * var10;
         db.ja.A((float)(var15 - var6 * XG.cos(Math.toRadians(var29))), (float)(var16 + var6 * XG.sin(Math.toRadians(var29))), 0.0).endVertex();
      }

      db.ja.RH();
      db.ja.a(6, Wf.a.POSITION);
      var15 = var2 - var7;
      var16 = var3 - var7;
      db.ja.A(var15, var16, 0.0).endVertex();

      for (int var27 = 0; var27 <= var9; var27++) {
         float var30 = var27 * var10;
         db.ja.A((float)(var15 + var7 * XG.cos(Math.toRadians(var30))), (float)(var16 + var7 * XG.sin(Math.toRadians(var30))), 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.aem();
      db.iW.aei();
      db.iW.aea();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void T(int var0, int var1, int var2, int var3) {
      b(var0, var1, var2, var3, 0.75F);
   }

   public static void b(int var0, int var1, int var2, int var3, float var4) {
      if (!(var4 < 0.0F) && !(var4 > 1.0F)) {
         var0 += var2;
         db.iW.aen();
         db.iW.adZ();
         db.iW.color(0.0F, 0.0F, 0.0F, var4);
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var0 - var2, var1, 0.0).endVertex();
         db.ja.A(var0 - var2, var1 + var3, 0.0).endVertex();
         db.ja.A(var0, var1 + var3, 0.0).endVertex();
         db.ja.A(var0, var1, 0.0).endVertex();
         db.ja.RH();
         db.iW.aea();
         db.iW.color(0.65F, 0.65F, 0.65F, 0.75F);
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var0 - var2, var1, 0.0).endVertex();
         db.ja.A(var0 - var2 - 1, var1, 0.0).endVertex();
         db.ja.A(var0 - var2 - 1, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 - var2, var1 + var3, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var0 + 1, var1, 0.0).endVertex();
         db.ja.A(var0, var1, 0.0).endVertex();
         db.ja.A(var0, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 + 1, var1 + var3, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var0 - var2, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 - var2, var1 + var3 + 1, 0.0).endVertex();
         db.ja.A(var0, var1 + var3 + 1, 0.0).endVertex();
         db.ja.A(var0, var1 + var3, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var0 - var2, var1 - 1, 0.0).endVertex();
         db.ja.A(var0 - var2, var1, 0.0).endVertex();
         db.ja.A(var0, var1, 0.0).endVertex();
         db.ja.A(var0, var1 - 1, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(var0 - var2 - 1, var1, 0.0).endVertex();
         db.ja.A(var0 - var2, var1, 0.0).endVertex();
         db.ja.A(var0 - var2, var1 - 1, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(var0, var1 - 1, 0.0).endVertex();
         db.ja.A(var0, var1, 0.0).endVertex();
         db.ja.A(var0 + 1, var1, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(var0 - var2 - 1, var1 + var3, 0.0).endVertex();
         db.ja.A(var0 - var2, var1 + var3 + 1, 0.0).endVertex();
         db.ja.A(var0 - var2, var1 + var3, 0.0).endVertex();
         db.ja.RH();
         db.ja.a(4, Wf.a.POSITION);
         db.ja.A(var0, var1 + var3, 0.0).endVertex();
         db.ja.A(var0, var1 + var3 + 1, 0.0).endVertex();
         db.ja.A(var0 + 1, var1 + var3, 0.0).endVertex();
         db.ja.RH();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      } else {
         throw new IllegalArgumentException("Opacity must be between 0.0 and 1.0 inclusive: " + var4);
      }
   }

   public static void a(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = 0.00390625F;
      float var8 = 0.00390625F;
      Wf var9 = db.ja;
      var9.a(7, Wf.a.POSITION_TEX);
      var9.A(var0, var1 + var5, var6).b(var2 * var7, (var3 + var5) * var8).endVertex();
      var9.A(var0 + var4, var1 + var5, var6).b((var2 + var4) * var7, (var3 + var5) * var8).endVertex();
      var9.A(var0 + var4, var1, var6).b((var2 + var4) * var7, var3 * var8).endVertex();
      var9.A(var0, var1, var6).b(var2 * var7, var3 * var8).endVertex();
      var9.RH();
   }

   public static void b(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = 0.00390625F;
      float var8 = 0.01F;
      Wf var9 = db.ja;
      var9.a(7, Wf.a.POSITION_TEX);
      var9.A(var0, var1 + var5, var6).b((var2 + var8) * var7, (var3 + var5 - var8) * var7).endVertex();
      var9.A(var0 + var4, var1 + var5, var6).b((var2 + var4 - var8) * var7, (var3 + var5 - var8) * var7).endVertex();
      var9.A(var0 + var4, var1, var6).b((var2 + var4 - var8) * var7, (var3 + var8) * var7).endVertex();
      var9.A(var0, var1, var6).b((var2 + var8) * var7, (var3 + var8) * var7).endVertex();
      var9.RH();
   }

   public static void a(int var0, int var1, int var2, int var3, boolean var4, String var5, int var6) {
      a(var0, var1, var2, var3, var4, var5, var6, -1);
   }

   public static void a(int var0, int var1, int var2, int var3, boolean var4, String var5, int var6, int var7) {
      int var8 = var3 * 5;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (var4) {
         db.minecraft.UM().q(aR.cGt);
      } else {
         db.minecraft.UM().q(aR.cGs);
      }

      db.iW.adZ();
      db.iW.o(770, 771, 1, 0);
      db.iW.aW(770, 771);
      db.iY.b(var0, var1, 0.0F, 0.0F, 5, var3, var8, var3);
      db.iY.b(var0 + 5, var1, 5.0F, var3, var2 - 10, var3, 1.0F, 1.0F);
      db.iY.b(var0 + var2 - 5, var1, var8 - 5, 0.0F, 5, var3, var8, var3);
      db.iW.aea();
      W.bindHexColorRGBA(var7);
      int var9 = db.badlionFontRenderer.a(var5, var6, h.a.TITLE);
      db.badlionFontRenderer.a(var0 + var2 / 2 - var9 / 2, var1 + Math.abs(var3 - var6) / 2, var5, var6, h.a.TITLE, true, false);
      W.aeq();
   }

   public static void c(double var0, double var2, double var4, double var6, int var8) {
      db.iY.f((int)var0, (int)var2, (int)var4, (int)var6, var8);
   }

   public static void a(double var0, double var2, float var4, float var5, double var6, double var8, float var10, float var11) {
      float var12 = 1.0F / var10;
      float var13 = 1.0F / var11;
      Wf var14 = db.ja;
      var14.a(7, Wf.a.POSITION_TEX);
      var14.A(var0, var2 + var8, 0.0).b(var4 * var12, (var5 + (float)var8) * var13).endVertex();
      var14.A(var0 + var6, var2 + var8, 0.0).b((var4 + (float)var6) * var12, (var5 + (float)var8) * var13).endVertex();
      var14.A(var0 + var6, var2, 0.0).b((var4 + (float)var6) * var12, var5 * var13).endVertex();
      var14.A(var0, var2, 0.0).b(var4 * var12, var5 * var13).endVertex();
      var14.RH();
   }

   public static void a(double var0, double var2, float var4, float var5, double var6, double var8, float var10, float var11, aCN var12) {
      float var13 = 1.0F / var10;
      float var14 = 1.0F / var11;
      Wf var15 = db.ja;
      var15.a(7, Wf.a.POSITION_TEX_COLOR);
      a(var0, var2 + var8, 0.0, var4 * var13, (var5 + (float)var8) * var14, var12);
      a(var0 + var6, var2 + var8, 0.0, (var4 + (float)var6) * var13, (var5 + (float)var8) * var14, var12);
      a(var0 + var6, var2, 0.0, (var4 + (float)var6) * var13, var5 * var14, var12);
      a(var0, var2, 0.0, var4 * var13, var5 * var14, var12);
      var15.RH();
   }

   private static void a(double var0, double var2, double var4, double var6, double var8, aCN var10) {
      int var11 = W.getChromaColor(var10.brd(), var0, var2, var4, W.O(var10));
      db.ja.A(var0, var2, var4).b(var6, var8).p(W.getRed(var11), W.getGreen(var11), W.getBlue(var11), W.getAlpha(var11)).endVertex();
   }

   public static void a(WJ var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var3);
   }

   public static void a(WJ var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (var8 > 0) {
         if (var8 >= var3) {
            var8 = var3;
         }

         int var9 = var3 - (var3 - var8);
         db.iW.adZ();
         db.jl.a(var0);
         if (var8 > 0) {
            db.iY.c(var1, var2, 0.0F, 0.0F, XG.O(var8, 0, var7), var4, var5, var6);
         }

         if (var8 > var3 - var7) {
            db.iY.c(var1 + var3 - var7, var2, var5 - var7, 0.0F, var8 - (var3 - var7), var4, var5, var6);
         }

         if (var8 > var7) {
            var1 += var7;
            int var10 = var8 > var3 - var7 ? var3 - var7 * 2 : var9 - var7;

            while (var10 > 0) {
               int var11 = XG.O(var10, 0, var5 - var7 * 2);
               db.iY.c(var1, var2, var7, 0.0F, var11, var4, var5, var6);
               var1 += var11;
               var10 -= var11;
            }
         }
      }
   }

   public static void h(String var0, int var1, int var2) {
      byte var3 = 20;
      int var4 = db.badlionFontRenderer.a(var0, var3, h.a.TEXT);
      a(aR.cGw, var1 - var4 / 2 - 20, var2, var4 + 40, 58, 318, 58, 20);
      db.badlionFontRenderer.a(var1 - var4 / 2, var2 + 29 - var3 / 2 - 4, var0, var3, h.a.TEXT);
   }

   public static void U(int var0, int var1, int var2, int var3) {
      int var4 = db.minecraft.UH();
      int var5 = db.minecraft.UI();
      if (var0 < 0) {
         var2 += var0;
         var0 = 0;
      }

      if (var1 < 0) {
         var3 += var1;
         var1 = 0;
      }

      if (var0 >= var4) {
         var0 = var4;
         var2 = 0;
      }

      if (var1 >= var5) {
         var1 = var5;
         var3 = 0;
      }

      if (var0 + var2 > var4) {
         var2 -= var4 - (var0 + var2);
      }

      if (var1 + var3 > var5) {
         var3 -= var5 - (var1 + var3);
      }

      GL11.glScissor(var0, var5 - (var1 + var3), var2, var3);
      GL11.glEnable(3089);
   }

   public static void g(int var0, int var1, int var2, int var3, int var4) {
      byte var5 = 10;
      db.iY.f(var0 + 10, var1, var0 + var2 - 10, var1 + 10, var4);
      db.iY.f(var0 + 10, var1 + var3 - 10, var0 + var2 - 10, var1 + var3, var4);
      db.iY.f(var0, var1 + 10, var0 + var2, var1 + var3 - 10, var4);
      db.iW.adZ();
      db.jl.a(aR.cGv);
      W.v(var4, true);
      db.iY.c(var0, var1, 0.0F, 0.0F, 10, 10, 20.0F, 20.0F);
      db.iY.c(var0 + var2 - 10, var1, 10.0F, 0.0F, 10, 10, 20.0F, 20.0F);
      db.iY.c(var0, var1 + var3 - 10, 0.0F, 10.0F, 10, 10, 20.0F, 20.0F);
      db.iY.c(var0 + var2 - 10, var1 + var3 - 10, 10.0F, 10.0F, 10, 10, 20.0F, 20.0F);
      W.aeq();
   }

   public static void bBD() {
      GL11.glDisable(3089);
   }

   public static boolean bBE() {
      return db.jG.k(Xv.a.KEY_LCONTROL) ? true : db.jG.k(Xv.a.KEY_RCONTROL);
   }

   public static boolean bBF() {
      return db.jG.k(Xv.a.KEY_LSHIFT) ? true : db.jG.k(Xv.a.KEY_RSHIFT);
   }

   public static boolean bBG() {
      if (!db.getInstance().fr().is1_14AndUp()) {
         return db.jG.k(Xv.a.KEY_LWIN) ? true : db.jG.k(Xv.a.KEY_RWIN);
      } else {
         return db.jG.k(Xv.a.KEY_LMENU) || db.jG.k(Xv.a.KEY_RMENU);
      }
   }

   public static boolean bBH() {
      boolean var0 = db.jG instanceof XD;
      return db.jG.k(var0 ? Xv.a.KEY_LMENU : Xv.a.KEY_LALT) ? true : db.jG.k(var0 ? Xv.a.KEY_RMENU : Xv.a.KEY_RALT);
   }

   public static boolean bBI() {
      return db.jG.k(Xv.a.KEY_F3);
   }

   public static boolean it(int var0) {
      return var0 == 45 && bBE() && !bBF() && !bBH();
   }

   public static boolean iu(int var0) {
      return var0 == 47 && bBE() && !bBF() && !bBH();
   }

   public static boolean iv(int var0) {
      return var0 == 46 && bBE() && !bBF() && !bBH();
   }

   public static boolean iw(int var0) {
      return var0 == 30 && bBE() && !bBF() && !bBH();
   }

   public static void bBJ() {
      FloatBuffer var0 = BufferUtils.createFloatBuffer(16);
      GL11.glGetFloat(2982, var0);
      ((Buffer)var0).rewind();
      Matrix4f var1 = new Matrix4f();
      var1.load(var0);
      float var2 = var1.m30;
      float var3 = var1.m31;
      float var4 = var1.m32;
      float var5 = (float)Math.sqrt(var1.m00 * var1.m00 + var1.m01 * var1.m01 + var1.m02 * var1.m02);
      System.out.println("x: " + var2);
      System.out.println("y: " + var3);
      System.out.println("z: " + var4);
      System.out.println("scale: " + var5);
   }
}
