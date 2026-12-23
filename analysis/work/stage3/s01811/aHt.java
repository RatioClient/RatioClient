package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

public final class aHt {
   private static final Logger LOGGER = LogManager.getLogger(aHt.class);
   private final aHr.b cAY;
   private final List<Vector3f> cAZ;
   private final List<Vector2f> cBa;
   private final List<Vector3f> cBb;
   private final List<aHu> pX;
   public ByteBuffer buffer;
   public IntBuffer cBc;
   public int aZz;
   public int axg;
   public int cBd;
   public boolean cBe;
   private Boolean cBf;

   public aHt(aHr.b var1) {
      this.cAY = var1;
      int var2 = var1.byr();
      this.cAZ = new ArrayList<>(var2);
      this.cBa = new ArrayList<>(var2);
      this.cBb = new ArrayList<>(var2);
      List var3 = var1.bys();
      ArrayList var4 = new ArrayList(var3.size());
      int var5 = 0;

      for (int var6 = var3.size(); var5 < var6; var5++) {
         var4.add(new aHu((aHr.d)var3.get(var5)));
      }

      this.pX = var4;
   }

   public void free() {
      int var1 = this.aZz;
      if (var1 != 0) {
         GL15.glDeleteBuffers(var1);
         this.aZz = 0;
      }

      int var2 = this.axg;
      if (var2 != 0) {
         GL15.glDeleteBuffers(var2);
         this.axg = 0;
      }

      int var3 = this.cBd;
      if (var3 != 0) {
         GL30.glDeleteVertexArrays(var3);
         this.cBd = 0;
      }
   }

   public void a(boolean var1, List<aHr.a> var2) {
      if (this.cBf == null) {
         this.cBf = var1;
      } else if (this.cBf != var1) {
         if (var1) {
            aHr.a(this, var2);
            ((Buffer)this.buffer).clear();
            this.byF();
            ((Buffer)this.buffer).flip();
            GL15.glBindBuffer(34962, this.aZz);
            GL15.glBufferSubData(34962, 0L, this.buffer);
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }

         this.cBf = var1;
      }
   }

   public void byF() {
      aHr.b var1 = this.cAY;
      List var2 = var1.bys();
      List var3 = var1.byt();
      ByteBuffer var4 = this.buffer;
      int var5 = 0;

      for (int var6 = var2.size(); var5 < var6; var5++) {
         Vector3f var7 = this.cAZ.get(var5);
         Vector3f var8 = this.cBb.get(var5);
         Vector2f var9 = this.cBa.get(var5);
         aHr.d var10 = (aHr.d)var2.get(var5);
         var4.putFloat(var7.x);
         var4.putFloat(var7.y);
         var4.putFloat(var7.z);
         var4.putFloat(var8.x);
         var4.putFloat(var8.y);
         var4.putFloat(var8.z);
         var4.putFloat(var9.x);
         var4.putFloat(var9.y);
         int var11 = var10.byx();
         if (var11 > 8) {
            LOGGER.error("skeleton exceeds uniform array size");
         }

         for (int var12 = 0; var12 < 8; var12++) {
            if (var12 >= var11) {
               var4.putFloat(-1.0F);
            } else {
               aHr.e var13 = (aHr.e)var3.get(var10.byy() + var12);
               var4.putFloat(var13.byA());
            }
         }

         for (int var14 = 0; var14 < 8; var14++) {
            if (var14 >= var11) {
               var4.putInt(-1);
            } else {
               aHr.e var15 = (aHr.e)var3.get(var10.byy() + var14);
               var4.putInt(var15.byz());
            }
         }
      }
   }

   public aHr.b byG() {
      return this.cAY;
   }

   public List<Vector3f> byH() {
      return this.cAZ;
   }

   public List<Vector2f> byI() {
      return this.cBa;
   }

   public List<Vector3f> byJ() {
      return this.cBb;
   }

   public int byK() {
      return this.aZz;
   }

   public int byL() {
      return this.axg;
   }

   public IntBuffer byM() {
      return this.cBc;
   }

   public int byN() {
      return this.cBd;
   }

   public ByteBuffer getBuffer() {
      return this.buffer;
   }

   public List<aHu> bys() {
      return this.pX;
   }

   public Boolean byO() {
      return this.cBf;
   }
}
