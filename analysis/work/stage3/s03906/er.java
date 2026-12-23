package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.opengl.GL20;

public class er {
   private final OP dS;

   public er() {
      boolean var1 = !SystemUtils.IS_OS_MAC_OSX || db.getInstance().fr().is1_17AndUp();
      boolean var2 = db.iW.aeC() && var1;
      this.dS = new OP(this.C(var2), this.D(var2), false, false);
      int var3 = this.dS.getProgram();
      GL20.glBindAttribLocation(var3, 0, "position");
      GL20.glBindAttribLocation(var3, 1, "normal");
      GL20.glBindAttribLocation(var3, 2, "texCoord");
      GL20.glBindAttribLocation(var3, 3, "jointIndices");
      GL20.glBindAttribLocation(var3, 4, "jointWeights");
      this.dS.RE();
      this.dS.dp("projectionMatrix");
      this.dS.dp("modelViewMatrix");
      this.dS.dp("jointMatrix");
      this.dS.dp("FogStart");
      this.dS.dp("FogEnd");
      this.dS.dp("FogColor");
      this.dS.dp("lightDirection0");
      this.dS.dp("lightDirection1");
      this.dS.dp("lightMapCoords");
      this.dS.dp("enchantOverlay");
      this.dS.dp("enchantOffsets");
      this.dS.dp("ArmorColor");
      this.dS.dp("HasOverlay");
      this.dS.dp("textureSampler");
      this.dS.dp("lightSampler");
      this.dS.dp("OverlayTexture");
      this.dS.enable();
      GL20.glUniform1i(this.dS.dq("textureSampler"), 0);
      GL20.glUniform1i(this.dS.dq("lightSampler"), 1);
      GL20.glUniform1i(this.dS.dq("OverlayTexture"), 4);
      this.dS.disable();
   }

   public void a(net.badlion.a.eq var1, em var2) {
      ((Buffer)var2.pg).clear();

      for (int var3 = 0; var3 < var2.pc.pH.length; var3++) {
         var2.pc.pH[var3].get(var3 * 16, var2.pg);
      }

      net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
      db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      db.jh.glUniformMatrix4(this.dS.dq("jointMatrix"), false, var2.pg);
      GL20.glUniform1f(this.dS.dq("FogStart"), VQ.adC() ? db.iW.aee() : 20000.0F);
      GL20.glUniform1f(this.dS.dq("FogEnd"), db.iW.aef());
      GL20.glUniform4f(this.dS.dq("FogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
      GL20.glUniform3f(
         this.dS.dq("lightDirection0"), net.badlion.clientcommon.util.aF.cFZ.x, net.badlion.clientcommon.util.aF.cFZ.y, net.badlion.clientcommon.util.aF.cFZ.z
      );
      GL20.glUniform3f(
         this.dS.dq("lightDirection1"), net.badlion.clientcommon.util.aF.cGa.x, net.badlion.clientcommon.util.aF.cGa.y, net.badlion.clientcommon.util.aF.cGa.z
      );
      GL20.glUniform2i(this.dS.dq("lightMapCoords"), net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
      GL20.glUniform1i(this.dS.dq("HasOverlay"), var1 != null && var1.po == null ? 0 : 1);
      if (var1 != null) {
         int var7 = var1.color;
         float var4 = (var7 >> 16 & 0xFF) / 255.0F;
         float var5 = (var7 >> 8 & 0xFF) / 255.0F;
         float var6 = (var7 & 0xFF) / 255.0F;
         GL20.glUniform4f(this.dS.dq("ArmorColor"), var4, var5, var6, var1.alpha);
         GL20.glUniform1i(this.dS.dq("enchantOverlay"), var1.pq ? 1 : 0);
         GL20.glUniform2f(this.dS.dq("enchantOffsets"), var1.cH, var1.cI);
      } else {
         GL20.glUniform1i(this.dS.dq("enchantOverlay"), 0);
         GL20.glUniform2f(this.dS.dq("enchantOffsets"), 0.0F, 0.0F);
      }
   }

   public OP getShaderProgram() {
      return this.dS;
   }

   private String C(boolean var1) {
      return (var1 ? "#version 150\n" : "#version 120\n")
         + "const int MAX_JOINTS = 20;\nconst int MAX_WEIGHTS = 4;\n\n"
         + (var1 ? "in" : "attribute")
         + " vec4 position;\n"
         + (var1 ? "in" : "attribute")
         + " vec3 normal;\n"
         + (var1 ? "in" : "attribute")
         + " vec2 texCoord;\n"
         + (var1 ? "in" : "attribute")
         + " vec4 jointIndices;\n"
         + (var1 ? "in" : "attribute")
         + " vec4 jointWeights;\n\n"
         + (var1 ? "out" : "varying")
         + " vec3 outNormal;\n"
         + (var1 ? "out" : "varying")
         + " vec2 outTexCoord;\n"
         + (var1 ? "out" : "varying")
         + " float vertexDistance;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform mat4 jointMatrix[MAX_JOINTS];\n\n"
         + (!var1 ? aNB.bHh() : "")
         + "\n\nvoid main()\n{\n\n    vec4 resultVertex = vec4(0.0);\n    vec3 resultNormal = vec3(0.0);\n\n    int count = 0;\n\n    for (int w = 0; w < MAX_WEIGHTS; w++)\n    {\n        float weight = jointWeights[w];\n\n        if (weight > 0)\n        {\n            int index = int(jointIndices[w]);\n            mat4 matrix = jointMatrix[index];\n            resultVertex += matrix * vec4(position.xyz, 1.0) * weight;\n\n            resultNormal += mat3(matrix) * normal * weight;\n            count++;\n        }\n    }\n\n    if (count == 0) {\n        resultVertex = vec4(position.xyz, 1.0);\n        resultNormal = normal;\n    }\n\n    outNormal = transpose(inverse(mat3(modelViewMatrix))) * resultNormal;\n    outTexCoord = texCoord;\n    vertexDistance = length((modelViewMatrix * position).xyz);\n\n    gl_Position = projectionMatrix * modelViewMatrix * resultVertex;\n}";
   }

   private String D(boolean var1) {
      return (var1 ? "#version 150\n" : "#version 120\n")
         + "\n#define MINECRAFT_LIGHT_POWER   (0.6)\n#define MINECRAFT_AMBIENT_LIGHT (0.4)\n\n"
         + (var1 ? "in" : "varying")
         + " vec3 outNormal;\n"
         + (var1 ? "in" : "varying")
         + " vec2 outTexCoord;\n"
         + (var1 ? "in" : "varying")
         + " float vertexDistance;\n\n"
         + (var1 ? "out vec4 fragColor;\n" : "\n")
         + "\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\nuniform vec4 ArmorColor;\nuniform sampler2D OverlayTexture;\nuniform bool HasOverlay;\n\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\n\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return "
         + (var1 ? "texture" : "texture2D")
         + "(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main()\n{\n    if (enchantOverlay) {\n        vec4 color = "
         + (var1 ? "texture" : "texture2D")
         + "(textureSampler, (outTexCoord + enchantOffsets) / 5.0).rgba;\n        if (color.a == 0.0) {\n            discard;\n        }\n\n        if (HasOverlay) {\n            vec4 overlayTexture = "
         + (var1 ? "texture" : "texture2D")
         + "(OverlayTexture, outTexCoord);\n            color = mix(color, overlayTexture, overlayTexture.a);\n        }\n\n"
         + (var1 ? "fragColor" : "gl_FragColor")
         + " = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    } else {\n        vec4 color = "
         + (var1 ? "texture" : "texture2D")
         + "(textureSampler, outTexCoord).rgba * ArmorColor;\n        if (color.a == 0.0) {\n            discard;\n        }\n\n        if (HasOverlay) {\n            vec4 overlayTexture = "
         + (var1 ? "texture" : "texture2D")
         + "(OverlayTexture, outTexCoord);\n            color = mix(color, overlayTexture, overlayTexture.a);\n        }\n\n        vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n        color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, normalize(outNormal), color);\n"
         + (var1 ? "fragColor" : "gl_FragColor")
         + " = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    }\n}";
   }
}
