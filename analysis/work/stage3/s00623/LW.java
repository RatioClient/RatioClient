package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class LW implements LU {
   private final Map<MutableInt, Mg> atM = new HashMap<>();
   private final MutableInt atN = new MutableInt();
   private boolean atO;
   private VR atP;
   private float atQ;
   private float atR = 0.0F;
   private float atS = 0.0F;
   private int atT;
   private final OP dS;
   public static int atU = 10;

   public LW() {
      if (!db.iW.aeD()) {
         this.dS = null;
      } else {
         this.dS = new OP(LV.MU(), LV.MV(), false);
         if (this.dS.getProgram() != -1) {
            this.dS.enable();
            this.dS.dp("projectionMatrix");
            this.dS.dp("modelViewMatrix");
            this.dS.dp("renderView");
            this.dS.dp("defaultSampler");
            this.dS.dp("lightmapSampler");
            this.dS.dp("fogStart");
            this.dS.dp("fogEnd");
            this.dS.dp("fogColor");
            this.dS.dp("fogType");
            this.dS.dp("fogDensity");
            GL20.glUniform1i(this.dS.dq("defaultSampler"), 0);
            GL20.glUniform1i(this.dS.dq("lightmapSampler"), 1);
            this.dS.disable();
         }
      }
   }

   @Override
   public void a(Vector3i var1, Vector3i var2) {
      for (Mg var5 : this.atM.values()) {
         var5.a(var1, var2);
      }
   }

   @Override
   public void MT() {
      for (Mg var3 : this.atM.values()) {
         var3.MT();
      }
   }

   @Override
   public void a(ByteBuffer var1, Vector3i var2, int var3, int[] var4) {
      MutableInt var5 = this.atN;
      var5.setValue(var3);
      Mg var6 = this.atM.get(var5);
      if (var6 == null) {
         this.atM.put(new MutableInt(var3), var6 = new Mg());
      }

      var6.a(var1, var2, var3, var4);
   }

   @Override
   public void a(Vector3i var1, int var2) {
      MutableInt var3 = this.atN;
      var3.setValue(var2);
      Mg var4 = this.atM.get(var3);
      if (var4 != null) {
         var4.a(var1, var2);
      }
   }

   @Override
   public void a(List<Vector3i> var1, int var2, double var3, double var5, double var7) {
      MutableInt var9 = this.atN;
      var9.setValue(var2);
      Mg var10 = this.atM.get(var9);
      if (var10 != null) {
         this.dS.enable();
         if (this.atT != db.iW.aeh()) {
            this.atT = db.iW.aeh();
            GL20.glUniform4f(this.dS.dq("fogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
         }

         if (db.iW.aee() != this.atR) {
            this.atR = db.iW.aee();
            GL20.glUniform1f(this.dS.dq("fogStart"), this.atR);
         }

         if (db.iW.aef() != this.atS) {
            this.atS = db.iW.aef();
            GL20.glUniform1f(this.dS.dq("fogEnd"), this.atS);
         }

         if (db.iW.aed() != this.atP || VQ.adC() != this.atO) {
            this.atP = db.iW.aed();
            this.atO = VQ.adC();
            GL20.glUniform1i(this.dS.dq("fogType"), !this.atO ? 0 : this.atP.ordinal());
         }

         if (db.iW.aeg() != this.atQ) {
            this.atQ = db.iW.aeg();
            GL20.glUniform1f(this.dS.dq("fogDensity"), this.atQ);
         }

         net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
         db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
         net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
         db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
         if (var2 == 3) {
            this.a(var1, var3, var5, var7, var10);
         } else {
            var10.a(var1, var2, var3, var5, var7);
         }

         this.dS.disable();
      }
   }

   public void a(List<Vector3i> var1, double var2, double var4, double var6, Mg var8) {
      Mf var9 = null;
      Vector3i var10 = null;
      ArrayList var11 = new ArrayList();
      LW var12 = (LW)db.jq.Ni();
      int var13 = var12.getShaderProgram().dq("renderView");
      Vector3i var14 = new Vector3i();

      for (Vector3i var16 : var1) {
         Mf.a(var16.x, var16.y, var16.z, atU, var14);
         Mf var17 = var8.auW.get(var14);
         if (var17 != null) {
            if (var9 == null) {
               var9 = var17;
               var10 = new Vector3i(var14);
            }

            if (!var10.equals(var14)) {
               Vector3i var18 = var9.Nz();
               GL20.glUniform3f(var13, (float)(var2 - var18.x * 16 * atU), (float)(var4 - var18.y * 16 * atU), (float)(var6 - var18.z * 16 * atU));
               var9.x(var11);
               var11.clear();
               var9 = var17;
               var10 = new Vector3i(var14);
            }

            var11.add(var16);
         }
      }

      if (!var11.isEmpty()) {
         Vector3i var19 = var9.Nz();
         GL20.glUniform3f(var13, (float)(var2 - var19.x * 16 * atU), (float)(var4 - var19.y * 16 * atU), (float)(var6 - var19.z * 16 * atU));
         var9.x(var11);
      }
   }

   public OP getShaderProgram() {
      return this.dS;
   }

   public static void MX() {
      if (db.getInstance().fr().is1_18AndUp()) {
         byte var0 = 32;
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, var0, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 4, 5121, true, var0, 12L);
         GL20.glEnableVertexAttribArray(2);
         GL20.glVertexAttribPointer(2, 2, 5126, false, var0, 16L);
         byte var1 = 0;
         if (db.getInstance().ft()) {
            var1 = 1;
         }

         GL20.glEnableVertexAttribArray(3 + var1);
         GL30.glVertexAttribIPointer(3 + var1, 2, 5122, var0, 24L);
         GL20.glEnableVertexAttribArray(4 + var1);
         GL20.glVertexAttribPointer(4 + var1, 4, 5120, true, var0, 28L);
      } else {
         byte var2 = 28;
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, var2, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 4, 5121, true, var2, 12L);
         GL20.glEnableVertexAttribArray(2);
         GL20.glVertexAttribPointer(2, 2, 5126, false, var2, 16L);
         GL20.glEnableVertexAttribArray(3);
         GL20.glVertexAttribPointer(3, 2, 5122, false, var2, 24L);
      }
   }
}
