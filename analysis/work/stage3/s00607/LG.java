package net.badlion.a;
import mc.*;

public class LG {
   public static String getVertexShader() {
      return "#version 430\n\nlayout (location = 0) in vec3 position;\nlayout (location = 1) in vec2 texCoord;\nlayout (location = 2) in vec3 normals;\n// instance variables \n\nlayout (location = 3) in vec4 lightTexCoord;\nlayout (location = 4) in int indexOrColor;\nlayout (location = 5) in int vertexIdOffset;\nlayout (location = 6) in int glintColor;\n\nlayout (std430, binding = 7) readonly buffer colorBuffer\n{\n    uint colors[];\n};\n\nout vec2 outTexCoord;\nout vec4 outLightColor;\nout vec4 outVertexColor;\nflat out int glintFlag;\nout vec4 outGlintColor;\nout vec2 glintTex1;\nout vec2 glintTex2;\nout float vertexDistance;\n\nuniform mat4 viewMatrix;\nuniform mat4 modelMatrix;\nuniform mat4 glintMatrixFirst;\nuniform mat4 glintMatrixSecond;\nuniform mat4 projectionMatrix;\n\nuniform sampler2D lightmapSampler;\n\n#define lightPower   (0.6)\n#define ambientLight (0.4)\nconst vec3 lightDir0 = normalize(vec3(0.20000000298023224, 1.0, -0.699999988079071));\nconst vec3 lightDir1 = normalize(vec3(-0.20000000298023224, 1.0, 0.699999988079071));\n\nvec4 minecraft_mix_light(vec3 normal, vec4 color) {\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * lightPower + ambientLight);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main() {\n    vec4 eyePos = viewMatrix * modelMatrix * vec4(position, 1.0);\n    vertexDistance = length(eyePos.z / eyePos.w);\n    glintFlag = int(lightTexCoord.z);\n    gl_Position = projectionMatrix * eyePos;\n    outTexCoord = texCoord;\n    outGlintColor = unpackUnorm4x8(glintColor);\n    outLightColor = texelFetch(lightmapSampler, ivec2(lightTexCoord.xy), 0);\n    int quadOffset = (gl_VertexID - vertexIdOffset) / 4;\n    vec4 color = int(lightTexCoord.w) == 0 ? unpackUnorm4x8(indexOrColor) : unpackUnorm4x8(colors[quadOffset + indexOrColor]);\n    outVertexColor = minecraft_mix_light(normalize(mat3(modelMatrix) * normals), color);\n    if (lightTexCoord.z == 1.0) {\n        vec4 texCoord4 = vec4(texCoord.x, texCoord.y, 1.0, 1.0);\n        glintTex1 = (glintMatrixFirst * texCoord4).xy;\n        glintTex2 = (glintMatrixSecond * texCoord4).xy;\n    }\n}";
   }

   public static String getFragmentShader() {
      return "#version 430\nout vec4 fragColor;\n\nin vec2 outTexCoord;\nin vec4 outLightColor;\nin vec4 outVertexColor;\nflat in int glintFlag;\nin vec4 outGlintColor;\nin vec2 glintTex1;\nin vec2 glintTex2;\nin float vertexDistance;\n\nuniform sampler2D defaultSampler;\nuniform sampler2D glintTexture;\n\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\nuniform float fogDensity;\nuniform int fogType;\n\n"
         + aNB.bHd()
         + "\n"
         + aNB.bHb()
         + "\nvoid main() {\n    vec4 color = texture(defaultSampler, outTexCoord);\n    if (color.a < 0.1) {\n        discard;\n    }\n    color *= outVertexColor;\n    color *= outLightColor;\n    \n    if (glintFlag == 1) {\n        vec4 glintColor1 = texture(glintTexture, glintTex1) * outGlintColor;\n        vec4 glintColor2 = texture(glintTexture, glintTex2) * outGlintColor;\n        vec4 glintBlend1 = "
         + aNB.ap("glintColor1 * outLightColor", "color")
         + "        color = "
         + aNB.ap("glintColor2 * outLightColor", "glintBlend1")
         + "    }\n    fragColor = "
         + aNB.an("color", "vertexDistance")
         + "}";
   }
}
