package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class LT {
   private final List<LT.a> atB = new ArrayList<>();
   private LT.a atC;
   private final LZ atD;
   private int atE = 0;
   net.badlion.clientcommon.util.aM atF = new net.badlion.clientcommon.util.aM(Me.aur);
   net.badlion.clientcommon.util.aJ atG = new net.badlion.clientcommon.util.aJ(Me.aur);
   net.badlion.clientcommon.util.aM atH = new net.badlion.clientcommon.util.aM(Me.aur);
   private final boolean atI;

   public LT(LZ var1, boolean var2) {
      this.atD = var1;
      this.atI = var2;
   }

   public void a(int var1, double var2, double var4, double var6, boolean var8) {
      Pair var9 = null;
      if (this.atD != LZ.TRANSLUCENT) {
         var9 = db.jh.dc(this.atE);
      }

      IntBuffer var10 = this.atF.bBA();
      ByteBuffer var11 = this.atG.getByteBuffer();
      IntBuffer var12 = this.atH.bBA();
      int var13 = 0;

      for (LT.a var15 : this.atB) {
         Vector3i var16 = var15.atK;
         if (var8) {
            OW var17 = db.jx.q(this.atD);
            OX var18 = db.jw.c(var17);
            var18.s(-(var2 - var16.x * 16 * LW.atU), -(var4 - var16.y * 16 * LW.atU), -(var6 - var16.z * 16 * LW.atU));
         } else {
            GL20.glUniform3f(var1, (float)(-(var2 - var16.x * 16 * LW.atU)), (float)(-(var4 - var16.y * 16 * LW.atU)), (float)(-(var6 - var16.z * 16 * LW.atU)));
         }

         GL30.glBindVertexArray(var15.lG);
         if (this.atD == LZ.TRANSLUCENT) {
            GL15.glBindBuffer(34963, var15.atJ);
         } else {
            GL15.glBindBuffer(34963, (Integer)var9.getA());
         }

         int var24 = this.atD == LZ.TRANSLUCENT ? 5125 : (Integer)var9.getB();
         if (this.atI) {
            int var25 = 0;

            for (int var19 = var15.atL; var25 < var19; var25++) {
               int var20 = var10.get(var25 + var13);
               long var21 = var11.getLong((var25 + var13) * 8);
               int var23 = var12.get(var25 + var13);
               db.jh.glDrawElementsBaseVertex(4, var20, var24, var21, var23);
            }
         } else {
            ((Buffer)var12).limit(var13 + var15.atL);
            ((Buffer)var12).position(var13);
            ((Buffer)var10).limit(var13 + var15.atL);
            ((Buffer)var10).position(var13);
            ((Buffer)var11).limit((var13 + var15.atL) * 8);
            ((Buffer)var11).position(var13 * 8);
            db.jh.a(4, var10, var24, var11, var12);
         }

         var13 += var15.atL;
      }

      GL30.glBindVertexArray(db.iW.aeI());
      GL15.glBindBuffer(34963, db.iW.aeK());
   }

   public void clear() {
      this.atB.clear();
      this.atE = 0;
      this.atF.clear();
      this.atG.clear();
      this.atH.clear();
   }

   public void a(int var1, int var2, Vector3i var3) {
      LT.a var4 = new LT.a(var1, var2, var3);
      this.atC = var4;
      this.atB.add(var4);
   }

   public void a(int var1, long var2, int var4) {
      this.atF.addInt(var1);
      this.atG.aG(var2);
      this.atH.addInt(var4);
      this.atC.atL++;
      this.atE = Math.max(this.atE, var1);
   }

   public LZ MS() {
      return this.atD;
   }

   public static class a {
      final int lG;
      final int atJ;
      final Vector3i atK;
      int atL;

      public a(int var1, int var2, Vector3i var3) {
         this.lG = var1;
         this.atJ = var2;
         this.atK = var3;
      }
   }
}
