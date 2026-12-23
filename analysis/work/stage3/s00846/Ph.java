package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class Ph {
   private static final float[] aFn = new float[]{
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      -1.0F,
      1.0F,
      1.0F,
      -1.0F,
      1.0F
   };
   private final int amM;

   public Ph() {
      FloatBuffer var1 = BufferUtils.createFloatBuffer(this.getVertexCount());
      var1.put(aFn);
      ((Buffer)var1).flip();
      int var2 = GL15.glGenBuffers();
      this.amM = GL30.glGenVertexArrays();
      GL30.glBindVertexArray(this.amM);
      GL15.glBindBuffer(34962, var2);
      GL15.glBufferData(34962, var1, 35044);
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
      GL15.glBindBuffer(34962, db.iW.aeJ());
      GL30.glBindVertexArray(db.iW.aeI());
   }

   public int SE() {
      return this.amM;
   }

   public int getVertexCount() {
      return aFn.length;
   }
}
