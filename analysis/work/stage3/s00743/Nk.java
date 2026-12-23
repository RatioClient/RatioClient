package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;

public class Nk {
   private static Nk aAA;
   private final FloatBuffer aAB = BufferUtils.createFloatBuffer(16);
   private final FloatBuffer aAC = BufferUtils.createFloatBuffer(16);
   private final OP dS = new OP("blc/shaders/c/hud.glsl", "blc/shaders/c/hudf.glsl");

   public static Nk Ql() {
      if (aAA == null) {
         aAA = new Nk();
      }

      return aAA;
   }

   private Nk() {
      this.dS.dp("projectionMatrix");
      this.dS.dp("modelViewMatrix");
      this.dS.dp("defaultSampler");
   }

   private void updateUniforms() {
      db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, this.aAC);
      db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, this.aAB);
      ((Buffer)this.aAC).rewind();
      ((Buffer)this.aAB).rewind();
      GL20.glUniform1i(this.dS.dq("defaultSampler"), 0);
   }

   public void bind() {
      this.dS.enable();
      this.updateUniforms();
   }

   public void My() {
      GL20.glUseProgram(db.iW.aeL());
   }

   public FloatBuffer Qm() {
      return this.aAC;
   }

   public FloatBuffer Qn() {
      return this.aAB;
   }
}
