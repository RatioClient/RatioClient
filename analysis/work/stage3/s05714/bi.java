package net.badlion.clientcommon.util;
import mc.*;

import java.nio.FloatBuffer;
import net.badlion.a.df;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public final class bi {
   public static final Matrix4fc cGL = new Matrix4f();
   public static final Vector2fc cGM = new Vector2f();
   public static final Vector2ic cGN = new Vector2i();
   public static final Vector3fc cGO = new Vector3f();
   public static final Vector4fc cGP = new Vector4f();
   public static final Vector3dc cGQ = new Vector3d();

   private bi() {
   }

   public static Vector2f bBO() {
      return bBX().cDG.bAH().zero();
   }

   public static Vector2f ae(float var0, float var1) {
      return bBX().cDG.bAH().set(var0, var1);
   }

   public static Vector2f a(Vector2fc var0) {
      return bBX().cDG.bAH().set(var0);
   }

   public static Vector2i bBP() {
      return bBX().cDH.bAH().zero();
   }

   public static Vector2i cc(int var0, int var1) {
      return bBX().cDH.bAH().set(var0, var1);
   }

   public static Vector2i b(Vector2ic var0) {
      return bBX().cDH.bAH().set(var0);
   }

   public static Vector3f bBQ() {
      return bBX().cDI.bAH().zero();
   }

   public static Vector3f N(float var0, float var1, float var2) {
      return bBX().cDI.bAH().set(var0, var1, var2);
   }

   public static Vector3f i(Vector3fc var0) {
      return bBX().cDI.bAH().set(var0);
   }

   public static Vector3i bBR() {
      return bBX().cDJ.bAH().zero();
   }

   public static Vector3i as(int var0, int var1, int var2) {
      return bBX().cDJ.bAH().set(var0, var1, var2);
   }

   public static Vector3i b(Vector3ic var0) {
      return bBX().cDJ.bAH().set(var0);
   }

   public static Vector3d bBS() {
      return bBX().cDK.bAH().zero();
   }

   public static Vector3d Z(double var0, double var2, double var4) {
      return bBX().cDK.bAH().set(var0, var2, var4);
   }

   public static Vector3d l(Vector3dc var0) {
      return bBX().cDK.bAH().set(var0);
   }

   public static Vector4f bBT() {
      return bBX().cDL.bAH().zero();
   }

   public static Vector4f G(float var0, float var1, float var2, float var3) {
      return bBX().cDL.bAH().set(var0, var1, var2, var3);
   }

   public static Vector4f a(Vector4fc var0) {
      return bBX().cDL.bAH().set(var0);
   }

   public static AxisAngle4f bBU() {
      return bBX().cDN.bAH().set(0.0F, 0.0F, 0.0F, 1.0F);
   }

   public static AxisAngle4f H(float var0, float var1, float var2, float var3) {
      return bBX().cDN.bAH().set(var0, var1, var2, var3);
   }

   public static Quaternionf bBV() {
      return bBX().cDM.bAH().set(0.0F, 0.0F, 0.0F, 1.0F);
   }

   public static Quaternionf a(AxisAngle4f var0) {
      return bBX().cDM.bAH().set(var0);
   }

   public static Matrix4f bBW() {
      return bBX().cDO.bAH().identity();
   }

   public static Matrix4f a(Matrix4fc var0) {
      return bBX().cDO.bAH().set(var0);
   }

   public static Matrix4f e(FloatBuffer var0) {
      return bBX().cDO.bAH().set(var0);
   }

   private static I bBX() {
      return df.gf().kY;
   }
}
