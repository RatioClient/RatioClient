package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public abstract class JN extends OR {
   public static final String anq = aKq.bDU() ? "#version 120" : "#version 150";
   public static final String anr = aKq.bDU() ? "attribute " : "in ";
   public static final String ans = aKq.bDU() ? "varying " : "out ";
   public static final String ant = aKq.bDU() ? "varying " : "in ";
   public static final String anu = aKq.bDU() ? "" : "out vec4 FragColor;";
   public static final String anv = aKq.bDU() ? "gl_FragColor" : "FragColor";
   public static final String anw = aKq.bDU() ? "texture2D" : "texture";
   private static final String lK = anq
      + "\n"
      + anr
      + "vec3 vertexPos;\n"
      + anr
      + "vec2 vertexUv;\n"
      + ans
      + "vec2 fragmentUv;\nuniform mat4 projectionMatrix;\nvoid main()\n{\n    gl_Position = projectionMatrix * vec4(vertexPos, 1.0);\n    fragmentUv = vertexUv;\n}";
   private int lG;
   private int anx;
   private final FloatBuffer amO = BufferUtils.createFloatBuffer(30);
   private final float[] any = new float[30];
   private float anz;
   private float anA;
   private float anB;
   private float anC;
   private float anD;
   private final boolean anE;
   private final Vector2f anF = new Vector2f();

   protected JN(String var1) {
      super(lK, var1, false);
      this.anE = var1.contains("iResolution");
      if (this.RI() != 0) {
         this.e(0, "vertexPos");
         this.e(1, "vertexUv");
         this.RE();
         if (this.RJ()) {
            this.lG = aKt.bDY();
            this.anx = GL15.glGenBuffers();
            aKt.iO(this.lG);
            GL15.glBindBuffer(34962, this.anx);
            GL15.glBufferData(34962, this.amO, 35048);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 20, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 2, 5126, false, 20, 12L);
            aKt.iO(db.iW.aeI());
            GL15.glBindBuffer(34962, db.iW.aeJ());
            this.a(new Pr("projectionMatrix"));
            if (this.anE) {
               this.a(new Pt("iResolution"));
            }

            this.JW();
            this.validate();
         }
      }
   }

   public void r(float var1, float var2, float var3, float var4) {
      this.enable();
      GL15.glBindBuffer(34962, this.anx);
      if (this.anz != var1 || this.anA != var2 || this.anB != gI.tc || this.anC != var3 || this.anD != var4) {
         this.anF.set(var3, var4);
         this.anz = var1;
         this.anA = var2;
         this.anB = gI.tc;
         this.anC = var3;
         this.anD = var4;
         this.any[0] = var1;
         this.any[1] = var2;
         this.any[2] = gI.tc;
         this.any[3] = 0.0F;
         this.any[4] = 0.0F;
         this.any[5] = var1;
         this.any[6] = var2 + var4;
         this.any[7] = gI.tc;
         this.any[8] = 0.0F;
         this.any[9] = 1.0F;
         this.any[10] = var1 + var3;
         this.any[11] = var2 + var4;
         this.any[12] = gI.tc;
         this.any[13] = 1.0F;
         this.any[14] = 1.0F;
         this.any[15] = var1 + var3;
         this.any[16] = var2 + var4;
         this.any[17] = gI.tc;
         this.any[18] = 1.0F;
         this.any[19] = 1.0F;
         this.any[20] = var1 + var3;
         this.any[21] = var2;
         this.any[22] = gI.tc;
         this.any[23] = 1.0F;
         this.any[24] = 0.0F;
         this.any[25] = var1;
         this.any[26] = var2;
         this.any[27] = gI.tc;
         this.any[28] = 0.0F;
         this.any[29] = 0.0F;
         ((Buffer)this.amO).clear();
         this.amO.put(this.any);
         ((Buffer)this.amO).flip();
         GL15.glBufferData(34962, this.amO, 35048);
      }

      this.<Matrix4f>dr("projectionMatrix").r(net.badlion.clientcommon.util.aF.getMatrix(5889));
      if (this.anE) {
         this.<Vector2f>dr("iResolution").r(this.anF);
      }

      this.updateUniforms();
      if (!db.getInstance().fr().is1_17AndUp()) {
         db.iW.aes();
         db.iW.aer();
         db.iW.i(516, 0.0F);
      }

      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.adY();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      aKt.iO(this.lG);
      GL20.glEnableVertexAttribArray(0);
      GL20.glEnableVertexAttribArray(1);
      GL11.glDrawArrays(4, 0, 6);
      GL20.glDisableVertexAttribArray(0);
      GL20.glDisableVertexAttribArray(1);
      aKt.iO(db.iW.aeI());
      GL15.glBindBuffer(34962, db.iW.aeJ());
      if (!db.getInstance().fr().is1_17AndUp()) {
         db.iW.aet();
      }

      this.disable();
   }

   protected abstract void JW();

   protected abstract void updateUniforms();

   public void destroy() {
      this.cleanup();
      aKt.iP(this.lG);
      this.lG = -1;
      GL15.glDeleteBuffers(this.anx);
      this.anx = -1;
   }

   public float JX() {
      return this.anC;
   }

   public float JY() {
      return this.anD;
   }
}
