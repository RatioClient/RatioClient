package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class OQ {
   private static final Logger LOGGER = LogManager.getLogger(OQ.class);
   private int amM = -1;

   public OQ() {
      if (aKt.isSupported()) {
         FloatBuffer var1 = BufferUtils.createFloatBuffer(18);
         float[] var2 = new float[]{-1.0F, -1.0F, 0.0F, 1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, -1.0F, 1.0F, 0.0F, -1.0F, -1.0F, 0.0F};
         var1.put(var2);
         ((Buffer)var1).flip();
         int var3 = GL15.glGenBuffers();
         this.amM = aKt.bDY();
         aKt.iO(this.amM);
         GL15.glBindBuffer(34962, var3);
         GL15.glBufferData(34962, var1, 35044);
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
         GL15.glBindBuffer(34962, db.iW.aeJ());
         aKt.iO(db.iW.aeI());
      } else {
         LOGGER.error("Cannot create a vertex array object for initialization!");
      }
   }

   public void RH() {
      aKt.iO(this.amM);
      GL11.glDrawArrays(4, 0, 6);
      aKt.iO(db.iW.aeI());
   }
}
