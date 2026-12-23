package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.base.Joiner;
import java.io.Closeable;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Objects;
import net.badlion.a.aBO;
import net.badlion.a.aIt;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix3f;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

@aBO
public class aF {
   private static final Logger LOGGER = LogManager.getLogger(aF.class);
   private static final boolean cFM = db.getInstance().fr().is1_17AndUp();
   private static final aIt cFN = new aIt();
   private static final aIt cFO = new aIt();
   private static final aIt cFP = new aIt();
   private static final aIt cFQ = new aIt();
   public static boolean cFR = false;
   public static boolean cFS = false;
   public static int cFT = 0;
   public static final FloatBuffer cFU = BufferUtils.createFloatBuffer(16);
   public static int cFV;
   public static aIt cFW;
   public static final int[] cFX = new int[4];
   private static final Matrix4f cFY = new Matrix4f();
   public static Vector3f cFZ = new Vector3f();
   public static Vector3f cGa = new Vector3f();
   public static FloatBuffer cGb = BufferUtils.createFloatBuffer(16);
   public static int cGc;
   public static Vector2i cGd = new Vector2i();
   private static final FloatBuffer cGe = BufferUtils.createFloatBuffer(9);
   private static final Matrix3f cGf = new Matrix3f();
   public static boolean cGg;
   private static final aF.b cGh = new aG();
   private static final aF.b cGi = new aH();

   public static void setLightMatrix() {
      FloatBuffer var0 = mapMatrixStack(5888).bzx();
      cGb.put(var0);
      ((Buffer)var0).position(0);
      ((Buffer)cGb).position(0);
   }

   public static void identity() {
      identity(true);
   }

   public static void identity(boolean var0) {
      cFW.bzy().bBy().identity();
      if (var0 && !isBlockingGL()) {
         GL11.glLoadIdentity();
      }
   }

   public static void multMatrix(Matrix4f var0) {
      multMatrix(var0, true);
   }

   public static void multMatrix(Matrix4f var0, boolean var1) {
      aIt var2 = cFW;
      var2.bzy().bBy().mul(var0);
      if (var1 && !isBlockingGL()) {
         var2.bzw();
         db.iW.c(var2.bzx());
      }
   }

   public static void multMatrix(Matrix3x2f var0) {
      multMatrix(var0, true);
   }

   public static void multMatrix(Matrix3x2f var0, boolean var1) {
      aIt var2 = cFW;
      var2.bzy().bBy().mul(var0);
      if (var1 && !isBlockingGL()) {
         var2.bzw();
         db.iW.c(var2.bzx());
      }
   }

   public static void matrixMode(int var0) {
      matrixMode(var0, true);
   }

   public static void matrixMode(int var0, boolean var1) {
      if (cFV != var0) {
         cFV = var0;
         cFW = mapMatrixStack(var0);
      }

      if (var1 && !isBlockingGL()) {
         db.iW.matrixMode(var0);
      }
   }

   public static void matrixToBuffer(int var0) {
      mapMatrixStack(var0).bzw();
   }

   public static FloatBuffer getMatrixBuffer(int var0) {
      return mapMatrixStack(var0).bzx();
   }

   public static Matrix4f getMatrix(int var0) {
      return mapMatrixStack(var0).bzy().bBy();
   }

   public static aF.b push(boolean var0) {
      glPushMatrix(var0);
      return var0 ? cGi : cGh;
   }

   public static aF.b push(String var0, boolean var1) {
      glPushMatrix(var1);
      if (var0 == null) {
         return var1 ? cGi : cGh;
      } else {
         return new aI(var0, var1);
      }
   }

   public static void glPushMatrix() {
      glPushMatrix(true);
   }

   public static void glPushMatrix(boolean var0) {
      glPushMatrix(null, var0);
   }

   public static void glPushMatrix(String var0) {
      glPushMatrix(var0, true);
   }

   public static void glPushMatrix(String var0, boolean var1) {
      aF.a var2 = cFW.bzy();
      aF.a var3 = cFW.bzz();
      var3.cGk.set(var2.cGk);
      var3.id = var0;
      if (var1 && !isBlockingGL()) {
         db.iW.aes();
      }
   }

   public static void glPopMatrix() {
      glPopMatrix(true);
   }

   public static void glPopMatrix(boolean var0) {
      glPopMatrix(null, var0);
   }

   public static void glPopMatrix(String var0) {
      glPopMatrix(var0, true);
   }

   public static void glPopMatrix(String var0, boolean var1) {
      if (cFW.cBs >= 0) {
         aF.a var2 = cFW.bzy();
         if (!Objects.equals(var2.id, var0)) {
            reportMatrixIdMismatch(var0, var2);
            return;
         }
      }

      if (--cFW.cBs < 0) {
         LOGGER.error(new IllegalStateException("GL stack underflow!!!"));
      }

      if (var1 && !isBlockingGL()) {
         db.iW.aet();
      }
   }

   public static void glScalef(float var0, float var1, float var2) {
      glScalef(var0, var1, var2, true);
   }

   public static void glScalef(float var0, float var1, float var2, boolean var3) {
      if (var0 != 1.0F || var1 != 1.0F || var2 != 1.0F) {
         cFW.bzy().L(var0, var1, var2);
         if (var3 && !isBlockingGL()) {
            db.iW.r(var0, var1, var2);
         }
      }
   }

   public static void glScaled(double var0, double var2, double var4) {
      glScaled(var0, var2, var4, true);
   }

   public static void glScaled(double var0, double var2, double var4, boolean var6) {
      if (var0 != 1.0 || var2 != 1.0 || var4 != 1.0) {
         cFW.bzy().L((float)var0, (float)var2, (float)var4);
         if (var6 && !isBlockingGL()) {
            db.iW.y(var0, var2, var4);
         }
      }
   }

   public static void glTranslated(Vector3dc var0) {
      glTranslated(var0.x(), var0.y(), var0.z());
   }

   public static void glTranslated(double var0, double var2, double var4) {
      glTranslated(var0, var2, var4, true);
   }

   public static void glTranslated(double var0, double var2, double var4, boolean var6) {
      cFW.bzy().M((float)var0, (float)var2, (float)var4);
      if (var6 && !isBlockingGL()) {
         db.iW.z(var0, var2, var4);
      }
   }

   public static void glTranslatef(Vector3fc var0) {
      glTranslatef(var0.x(), var0.y(), var0.z());
   }

   public static void glTranslatef(float var0, float var1, float var2) {
      glTranslatef(var0, var1, var2, true);
   }

   public static void glTranslatef(float var0, float var1, float var2, boolean var3) {
      cFW.bzy().M(var0, var1, var2);
      if (var3 && !isBlockingGL()) {
         db.iW.s(var0, var1, var2);
      }
   }

   public static void glRotatef(float var0, float var1, float var2, float var3) {
      glRotatef(var0, var1, var2, var3, true);
   }

   public static void glRotatef(float var0, float var1, float var2, float var3, boolean var4) {
      cFW.bzy().F(var0, var1, var2, var3);
      if (var4 && !isBlockingGL()) {
         db.iW.A(var0, var1, var2, var3);
      }
   }

   public static void glPerspective(float var0, float var1, float var2, float var3) {
      glPerspective(var0, var1, var2, var3, true);
   }

   public static void glPerspective(float var0, float var1, float var2, float var3, boolean var4) {
      float var5 = var0 / 2.0F * (float) Math.PI / 180.0F;
      float var6 = var3 - var2;
      float var7 = (float)Math.sin(var5);
      if (var6 != 0.0F && var7 != 0.0F && var1 != 0.0F) {
         float var8 = (float)Math.cos(var5) / var7;
         Matrix4f var9 = cFY;
         var9.m00(var8 / var1);
         var9.m11(var8);
         var9.m22(-(var3 + var2) / var6);
         var9.m32(-2.0F * var2 * var3 / var6);
         multMatrix(var9, var4);
      }
   }

   public static void glOrtho(float var0, float var1, float var2, float var3, float var4, float var5) {
      glOrtho(var0, var1, var2, var3, var4, var5, true);
   }

   public static void glOrtho(float var0, float var1, float var2, float var3, float var4, float var5, boolean var6) {
      cFW.bzy().bBy().ortho(var0, var1, var2, var3, var4, var5);
      if (var6 && !isBlockingGL()) {
         GL11.glOrtho(var0, var1, var2, var3, var4, var5);
      }
   }

   public static void viewport(int var0, int var1, int var2, int var3) {
      viewport(var0, var1, var2, var3, true);
   }

   public static void viewport(int var0, int var1, int var2, int var3, boolean var4) {
      cFX[0] = var0;
      cFX[1] = var1;
      cFX[2] = var2;
      cFX[3] = var3;
      if (var4 && !isBlockingGL()) {
         GL11.glViewport(var0, var1, var2, var3);
      }
   }

   public static void reset() {
      cFW.cBs = 0;
   }

   public static void updateProjectionMatrix() {
      db.iW.c(getMatrix(5889));
   }

   public static void updateModelViewMatrix() {
      db.iW.b(getMatrix(5888));
   }

   public static FloatBuffer getNormalMatrixBuffer() {
      return cGe;
   }

   public static void setupNormalMatrixForHud() {
      cGf.get(cGe);
   }

   public static void bindLightmap() {
      net.badlion.clientcommon.mods.render.aL var0 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
      if (var0.useFullbright()) {
         db.minecraft.UM().q(var0.getFullbrightLightmapTexture());
      } else {
         db.iW.cw(cGc);
      }
   }

   public static FloatBuffer createDirectFloatBuffer(int var0) {
      return db.je.createDirectFloatBuffer(var0);
   }

   public static boolean isBlockingGL() {
      return cFM || cFR;
   }

   private static void reportMatrixIdMismatch(String var0, aF.a var1) {
      ArrayList var2 = new ArrayList();

      for (aF.a var6 : cFW.bzA()) {
         var2.add(var6.id == null ? "null" : var6.id);
      }

      String var7 = "matrices: " + Joiner.on(",").join(var2);
      if (db.jZ != null && !db.jZ.isEmpty()) {
         db.jZ = db.jZ + var7;
      } else {
         db.jZ = var7;
         throw new IllegalStateException("Mismatched opengl push / pop: " + var1.id + " -> " + var0);
      }
   }

   private static aIt mapMatrixStack(int var0) {
      switch (var0) {
         case 5888:
            return cFN;
         case 5889:
            return cFO;
         case 5890:
            return cFP;
         default:
            if (var0 == 6144) {
               return cFQ;
            } else {
               throw new IllegalArgumentException("Unknown matrix mode: " + var0);
            }
      }
   }

   static {
      matrixMode(5888, false);
      cFY.identity().m23(-1.0F).m33(0.0F);
   }

   public static class a {
      private final Matrix4f cGk;
      private String id = null;

      public a() {
         this.cGk = new Matrix4f();
         this.cGk.identity();
      }

      public a(aF.a var1) {
         this.cGk = new Matrix4f();
         this.cGk.set(var1.cGk);
         this.id = var1.id;
      }

      public void L(float var1, float var2, float var3) {
         this.cGk.scale(var1, var2, var3);
      }

      public void M(float var1, float var2, float var3) {
         this.cGk.translate(var1, var2, var3);
      }

      public Matrix4f bBy() {
         return this.cGk;
      }

      public String getId() {
         return this.id;
      }

      public void F(float var1, float var2, float var3, float var4) {
         float var5 = (float)(1.0 / Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4));
         var2 *= var5;
         var3 *= var5;
         var4 *= var5;
         this.cGk.rotate((float)Math.toRadians(var1), var2, var3, var4);
      }
   }

   public interface b extends Closeable {
      @Override
      void close();
   }
}
