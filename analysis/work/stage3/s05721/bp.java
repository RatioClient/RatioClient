package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.OP;
import net.badlion.a.aCN;
import net.badlion.a.aKq;
import net.badlion.a.aKt;
import net.badlion.a.aNB;
import net.badlion.a.auh;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class bp {
   private List<auh> aAw = new ArrayList<>();
   private List<auh> aqk = new ArrayList<>();
   private final int lG;
   private final int amN;
   private final OP dS;
   private final aK aqg;
   private boolean aql = false;

   public bp() {
      this.dS = new OP(bp.a.lK, bp.a.anb, false, false);
      GL20.glBindAttribLocation(this.dS.getProgram(), 0, "position");
      GL20.glBindAttribLocation(this.dS.getProgram(), 1, "texCoord");
      GL20.glBindAttribLocation(this.dS.getProgram(), 2, "color");
      GL20.glBindAttribLocation(this.dS.getProgram(), 3, "outlineColor");
      this.dS.RE();
      this.dS.dp("projectionMatrix");
      this.dS.dp("windowSize");
      this.dS.dp("outlineSize");
      this.dS.dp("rounded");
      this.dS.dp("roundFlags");
      this.aqg = new aK();
      this.aqg.flip();
      this.lG = aKt.bDY();
      aKt.iO(this.lG);
      this.amN = GL15.glGenBuffers();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.aqg.bBz(), 35048);
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 3, 5126, false, 52, 0L);
      GL20.glEnableVertexAttribArray(1);
      GL20.glVertexAttribPointer(1, 2, 5126, false, 52, 12L);
      GL20.glEnableVertexAttribArray(2);
      GL20.glVertexAttribPointer(2, 4, 5126, false, 52, 20L);
      GL20.glEnableVertexAttribArray(3);
      GL20.glVertexAttribPointer(3, 4, 5126, false, 52, 36L);
      aKt.iO(db.iW.aeI());
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public void bCq() {
      if (!this.aAw.isEmpty()) {
         if (this.aql || !this.aqk.isEmpty()) {
            this.Qk();
            this.aql = false;
         }

         db.iW.aen();
         db.iW.adZ();
         this.dS.enable();
         this.updateUniforms();
         aKt.iO(this.lG);

         for (int var1 = 0; var1 < this.aAw.size(); var1++) {
            auh var2 = this.aAw.get(var1);
            var2.aF(this.aAw);
            if (var2.bij() || var2.bik()) {
               GL20.glUniform1i(this.dS.dq("rounded"), var2.bin() ? 1 : 0);
               GL20.glUniform2f(this.dS.dq("windowSize"), var2.getWidth(), var2.getHeight());
               GL20.glUniform1f(this.dS.dq("outlineSize"), var2.bik() ? var2.bip() : 0.0F);
               GL20.glUniform1f(this.dS.dq("roundFlags"), var2.bio());
               GL11.glDrawArrays(4, var1 * 6, 6);
            }
         }

         aKt.iO(db.iW.aeI());
         this.dS.disable();
         db.iW.aem();
         List var3 = this.aAw;
         List var4 = this.aqk;
         this.aqk = var3;
         var4.clear();
         this.aAw = var4;
      }
   }

   public void a(auh var1, float var2, float var3, float var4, float var5, aCN var6) {
      this.aAw.add(var1);
      boolean var7 = var1.b(var2, var3, var4, var5, var6);
      if (var7) {
         this.aql = true;
      }

      boolean var8 = this.aqk.remove(var1);
      if (!var8) {
         this.aql = true;
      }
   }

   private void updateUniforms() {
      int var1 = Math.max(1, db.minecraft.UH());
      int var2 = Math.max(1, db.minecraft.UI());
      float var3 = db.getInstance().fD().isOpen() ? 3000.0F : 0.0F;
      aF.glPushMatrix(false);
      aF.identity(false);
      aF.glOrtho(0.0F, var1, 0.0F, var2, 1000.0F, db.getInstance().fr().is1_20AndUp() ? 25000.0F : 3500.0F + var3, false);
      aF.glTranslatef(0.0F, 0.0F, -1900.0F, false);
      aF.matrixToBuffer(aF.cFV);
      aF.glPopMatrix(false);
      db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, aF.getMatrixBuffer(aF.cFV));
   }

   private void Qk() {
      this.aqg.clear();

      for (auh var2 : this.aAw) {
         this.aqg.d(var2.PF());
      }

      this.aqg.flip();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.aqg.bBz(), 35048);
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   private static class a {
      private static final String VERSION = aKq.bDU() ? "#version 120\n" : "#version 150\n";
      private static final String cHc = aKq.bDU() ? "attribute" : "in";
      private static final String cHd = aKq.bDU() ? "varying" : "out";
      private static final String cHe = aKq.bDU() ? "varying" : "in";
      public static String lK = VERSION
         + "\n"
         + cHc
         + " vec3 position;\n"
         + cHc
         + " vec2 texCoord;\n"
         + cHc
         + " vec4 color;\n"
         + cHc
         + " vec4 outlineColor;\n\n"
         + cHd
         + " vec4 vertexColor;\n"
         + cHd
         + " vec2 outTexCoord;\n"
         + cHd
         + " vec4 ooutlineColor;\n\nuniform mat4 projectionMatrix;\n\nvoid main() {\n    vertexColor = color;\n    outTexCoord = texCoord;\n    ooutlineColor = outlineColor;\n\n    vec4 glPos = projectionMatrix * vec4(position.x, position.y, position.z, 1.0);\n    glPos.y = -glPos.y; // Flipped y coordinates\n\n    gl_Position = glPos;\n}\n";
      public static String anb = VERSION
         + "\n"
         + cHe
         + " vec4 vertexColor;\n"
         + cHe
         + " vec2 outTexCoord;\n"
         + cHe
         + " vec4 ooutlineColor;\n\n"
         + (aKq.bDU() ? "" : "out vec4 fragColor;\n")
         + "\nuniform vec2 windowSize;\nuniform float outlineSize;\nuniform bool rounded;\nuniform float roundFlags;\n\nfloat roundedBox(in vec2 centerCoord, in vec2 halfSize, in float radius) {\n    return length(max(abs(centerCoord) - halfSize + radius, 0.0)) - radius;\n}\n\nvoid main() {\n\t float smallerEdge = min(windowSize.x, windowSize.y);\n    float radius = min(8.0, smallerEdge * 0.4);\n    vec2 coords = outTexCoord * windowSize;\n    vec2 halfSize = 0.5 * windowSize.xy;\n    vec2 center = coords - halfSize;\n    vec2 dirVector = normalize(center);\n    float angle = atan(dirVector.y, dirVector.x) + radians(180.0);\n    angle = floor(angle / radians(360.0) * 4.0);\n    vec4 c = vertexColor;\n\n    if (rounded && "
         + aNB.am("roundFlags", "angle")
         + " == 1.0) {\n        float box = roundedBox(center, halfSize - outlineSize, radius);\n        c = c * smoothstep(0.0, -1.0, box);\n\n        if (outlineSize > 0.0 && box > 0.0) {\n            vec4 col = mix(c, ooutlineColor, smoothstep(-1.0, 0.0, box));\n            box = roundedBox(center, halfSize, radius);\n            c = col * smoothstep(1.0, 0.0, box);\n        }\n    } else {\n        if (coords.x < outlineSize || coords.x > windowSize.x - outlineSize || coords.y < outlineSize || coords.y > windowSize.y - outlineSize) {\n            c = ooutlineColor;\n        } else {\n            c = vertexColor;\n        }\n    }\n\n    if (c.a == 0) discard;\n"
         + (aKq.bDU() ? "gl_FragColor = c;\n" : "fragColor = c;\n")
         + "}";
   }
}
