package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayDeque;
import java.util.Queue;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class JK {
   private static final Logger LOGGER = LogManager.getLogger(JK.class);
   public static final int amK = 54;
   private boolean amL = true;
   private int amM;
   private int amN;
   private FloatBuffer amO;
   private net.badlion.clientcommon.util.aK amP;
   private final OP dS;
   private int amQ;
   private int amR;
   private int amS;
   private int anc;
   private int and;
   private int ane;
   private final Vector2f anf = new Vector2f();
   private final Vector4f ang = new Vector4f();
   private float anh;
   private boolean ani;
   private final Vector4f anj = new Vector4f();
   private final Queue<JH> ank = new ArrayDeque<>();

   public JK() {
      this.dS = new OP(JL.lK, JL.anb, false, false);
      if (this.dS.getProgram() == 0) {
         this.amL = false;
         LOGGER.error("Quad Renderer Failed to create program");
      } else {
         GL20.glBindAttribLocation(this.dS.getProgram(), 0, "position");
         GL20.glBindAttribLocation(this.dS.getProgram(), 1, "texCoord");
         GL20.glBindAttribLocation(this.dS.getProgram(), 2, "color");
         this.dS.RE();
         if (this.dS.getProgram() == -1) {
            this.amL = false;
            LOGGER.error("Quad Renderer Failed to link Shader oh no");
         } else {
            this.amO = BufferUtils.createFloatBuffer(54);
            ((Buffer)this.amO).flip();
            this.amP = new net.badlion.clientcommon.util.aK();
            this.amN = GL15.glGenBuffers();
            this.amM = aKt.bDY();
            aKt.iO(this.amM);
            GL15.glBindBuffer(34962, this.amN);
            GL15.glBufferData(34962, this.amO, 35048);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 36, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 2, 5126, false, 36, 12L);
            GL20.glEnableVertexAttribArray(2);
            GL20.glVertexAttribPointer(2, 4, 5126, false, 36, 20L);
            aKt.iO(db.iW.aeI());
            this.dS.enable();
            this.amQ = GL20.glGetUniformLocation(this.dS.getProgram(), "projectionMatrix");
            this.amR = GL20.glGetUniformLocation(this.dS.getProgram(), "windowSize");
            this.amS = GL20.glGetUniformLocation(this.dS.getProgram(), "rounding");
            this.anc = GL20.glGetUniformLocation(this.dS.getProgram(), "blur");
            this.and = GL20.glGetUniformLocation(this.dS.getProgram(), "textured");
            this.ane = GL20.glGetUniformLocation(this.dS.getProgram(), "texOffsets");
            this.dS.disable();
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }
      }
   }

   public void a(JH var1) {
      if (this.JS()) {
         this.ank.add(var1);
      } else {
         this.dS.enable();
         this.b(var1);
         net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
         db.jh.glUniformMatrix4(this.amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
         this.a(var1, true);
         boolean var2 = db.getInstance().fr().is1_17AndUp();
         if (!var2) {
            db.iW.aes();
            GL11.glLoadIdentity();
            db.iW.i(516, 0.0F);
         }

         db.iW.adZ();
         db.iW.adY();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (var1.amE) {
            db.iW.aem();
            if (var1.amF != null) {
               db.minecraft.UM().q(var1.amF);
            } else if (var1.textureKey != null) {
               db.jl.lZ(var1.textureKey);
            }
         }

         aKt.iO(this.amM);
         GL20.glEnableVertexAttribArray(0);
         GL20.glEnableVertexAttribArray(1);
         GL20.glEnableVertexAttribArray(2);
         GL11.glDrawArrays(4, 0, 6);
         GL20.glDisableVertexAttribArray(0);
         GL20.glDisableVertexAttribArray(1);
         GL20.glDisableVertexAttribArray(2);
         aKt.iO(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(34963, db.iW.aeK());
         if (!var2) {
            db.iW.aet();
         }

         this.dS.disable();
      }
   }

   public void JU() {
      if (this.JS() && !this.ank.isEmpty()) {
         this.dS.enable();
         this.amP.clear();

         for (JH var2 : this.ank) {
            this.amP.d(var2.getData());
         }

         this.amP.flip();
         GL15.glBindBuffer(34962, this.amN);
         GL15.glBufferData(34962, this.amP.bBz(), 35048);
         boolean var6 = db.getInstance().fr().is1_17AndUp();
         if (!var6) {
            db.iW.aes();
            GL11.glLoadIdentity();
            db.iW.i(516, 0.0F);
         }

         db.iW.adZ();
         db.iW.adY();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         aKt.iO(this.amM);
         GL20.glEnableVertexAttribArray(0);
         GL20.glEnableVertexAttribArray(1);
         GL20.glEnableVertexAttribArray(2);
         net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
         db.jh.glUniformMatrix4(this.amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
         int var7 = 0;
         boolean var3 = true;

         for (JH var5 : this.ank) {
            this.a(var5, var3);
            if (var5.amy != null) {
               net.badlion.clientcommon.util.cc.V(var5.amy.getX(), var5.amy.getY(), var5.amy.getWidth(), var5.amy.getHeight());
            }

            if (var5.amE) {
               db.iW.aem();
               if (var5.amF != null) {
                  db.minecraft.UM().q(var5.amF);
               } else if (var5.textureKey != null) {
                  db.jl.lZ(var5.textureKey);
               }
            }

            GL11.glDrawArrays(4, var7 * 6, 6);
            if (var5.amy != null) {
               net.badlion.clientcommon.util.cc.bCY();
            }

            var3 = false;
            var7++;
         }

         GL20.glDisableVertexAttribArray(0);
         GL20.glDisableVertexAttribArray(1);
         GL20.glDisableVertexAttribArray(2);
         aKt.iO(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(34963, db.iW.aeK());
         if (!var6) {
            db.iW.aet();
         }

         this.dS.disable();
         this.ank.clear();
      }
   }

   private void b(JH var1) {
      ((Buffer)this.amO).clear();
      this.amO.put(var1.getData());
      ((Buffer)this.amO).flip();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.amO, 35048);
   }

   private void a(JH var1, boolean var2) {
      if (var2 || !XG.a(this.anf, var1.width, var1.height)) {
         this.anf.set(var1.width, var1.height);
         GL20.glUniform2f(this.amR, var1.width, var1.height);
      }

      if (var2 || !XG.a(this.ang, var1.amo, var1.amp, var1.amq, var1.amr)) {
         this.ang.set(var1.amo, var1.amp, var1.amq, var1.amr);
         GL20.glUniform4f(this.amS, var1.amo, var1.amp, var1.amq, var1.amr);
      }

      if (var2 || this.anh != var1.amD) {
         this.anh = var1.amD;
         GL20.glUniform1f(this.anc, var1.amD);
      }

      if (var2 || this.ani != var1.amE) {
         this.ani = var1.amE;
         GL20.glUniform1i(this.and, var1.amE ? 1 : 0);
      }

      if (var2 || !XG.a(this.anj, var1.amG, var1.amH, var1.amI, var1.amJ)) {
         this.anj.set(var1.amG, var1.amH, var1.amI, var1.amJ);
         GL20.glUniform4f(this.ane, var1.amG, var1.amH, var1.amI, var1.amJ);
      }
   }

   private boolean JS() {
      return this.amL && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
   }

   public boolean JV() {
      return gI.tb && this.amO != null;
   }

   public void cS(boolean var1) {
      if (this.dS != null && this.dS.getProgram() != -1) {
         this.amL = var1;
      }
   }
}
