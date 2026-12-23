package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class JI {
   public static int amK = 54;
   private boolean amL = true;
   private int amM;
   private int amN;
   private FloatBuffer amO;
   private net.badlion.clientcommon.util.aK amP;
   private final OP dS;
   private int amQ;
   private int amR;
   private int amS;
   private int thickness;
   private int amT;
   private int amU;
   private int amV;
   private int amW;
   private int amX;
   private final List<JG> amY = new ArrayList<>();

   public JI() {
      this.dS = new OP(JJ.lK, JJ.anb, false, false);
      if (this.dS.getProgram() == 0) {
         this.amL = false;
      } else {
         GL20.glBindAttribLocation(this.dS.getProgram(), 0, "position");
         GL20.glBindAttribLocation(this.dS.getProgram(), 1, "texCoord");
         GL20.glBindAttribLocation(this.dS.getProgram(), 2, "color");
         this.dS.RE();
         if (this.dS.getProgram() == -1) {
            this.amL = false;
         } else {
            this.amO = BufferUtils.createFloatBuffer(amK);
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
            this.thickness = GL20.glGetUniformLocation(this.dS.getProgram(), "thickness");
            this.amT = GL20.glGetUniformLocation(this.dS.getProgram(), "gradientColor");
            this.amU = GL20.glGetUniformLocation(this.dS.getProgram(), "topColor");
            this.amV = GL20.glGetUniformLocation(this.dS.getProgram(), "bottomColor");
            this.amW = GL20.glGetUniformLocation(this.dS.getProgram(), "leftColor");
            this.amX = GL20.glGetUniformLocation(this.dS.getProgram(), "rightColor");
            this.dS.disable();
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }
      }
   }

   public void a(JG var1) {
      if (this.JS()) {
         this.amY.add(var1);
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
            db.iW.aej();
            db.iW.adT();
            db.iW.i(516, 0.0F);
         }

         db.iW.adZ();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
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

   public void JR() {
      if (this.JS() && !this.amY.isEmpty()) {
         this.dS.enable();
         this.amP.clear();
         List var1 = this.amY;
         int var2 = 0;

         for (int var3 = var1.size(); var2 < var3; var2++) {
            this.amP.d(((JG)var1.get(var2)).getData());
         }

         this.amP.flip();
         GL15.glBindBuffer(34962, this.amN);
         GL15.glBufferData(34962, this.amP.bBz(), 35048);
         boolean var9 = db.getInstance().fr().is1_17AndUp();
         if (!var9) {
            db.iW.aes();
            GL11.glLoadIdentity();
            db.iW.i(516, 0.0F);
            db.iW.adS();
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
         int var10 = 0;
         boolean var4 = true;
         List var5 = this.amY;
         int var6 = 0;

         for (int var7 = var5.size(); var6 < var7; var6++) {
            JG var8 = (JG)var5.get(var6);
            this.a(var8, var4);
            if (var8.amy != null) {
               net.badlion.clientcommon.util.cc.V(var8.amy.getX(), var8.amy.getY(), var8.amy.getWidth(), var8.amy.getHeight());
            }

            GL11.glDrawArrays(4, var10 * 6, 6);
            if (var8.amy != null) {
               net.badlion.clientcommon.util.cc.bCY();
            }

            var4 = false;
            var10++;
         }

         GL20.glDisableVertexAttribArray(0);
         GL20.glDisableVertexAttribArray(1);
         GL20.glDisableVertexAttribArray(2);
         aKt.iO(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(34963, db.iW.aeK());
         if (!var9) {
            db.iW.adT();
            db.iW.aet();
         }

         this.dS.disable();
         this.amY.clear();
      }
   }

   private void b(JG var1) {
      ((Buffer)this.amO).clear();
      this.amO.put(var1.getData());
      ((Buffer)this.amO).flip();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.amO, 35048);
   }

   private void a(JG var1, boolean var2) {
      GL20.glUniform2f(this.amR, var1.width, var1.height);
      GL20.glUniform4f(this.amS, var1.amo, var1.amp, var1.amq, var1.amr);
      GL20.glUniform1f(this.thickness, var1.thickness);
      GL20.glUniform1i(this.amT, var1.amx ? 1 : 0);
      if (!var1.amx) {
         GL20.glUniform4f(this.amU, var1.ams.bqZ(), var1.ams.bra(), var1.ams.brb(), var1.ams.getAlpha());
         GL20.glUniform4f(this.amV, var1.amu.bqZ(), var1.amu.bra(), var1.amu.brb(), var1.amu.getAlpha());
         GL20.glUniform4f(this.amW, var1.amv.bqZ(), var1.amv.bra(), var1.amv.brb(), var1.amv.getAlpha());
         GL20.glUniform4f(this.amX, var1.amw.bqZ(), var1.amw.bra(), var1.amw.brb(), var1.amw.getAlpha());
      }
   }

   private boolean JS() {
      return this.amL && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
   }

   public void cS(boolean var1) {
      if (this.dS != null && this.dS.getProgram() != -1) {
         this.amL = var1;
      }
   }

   public boolean JT() {
      return this.amL;
   }
}
