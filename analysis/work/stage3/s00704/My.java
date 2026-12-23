package net.badlion.a;
import mc.*;

public class My {
   public static String Op() {
      return "#version 430 compatibility\n\nlayout (location = 0) in vec3 position;\nlayout (location = 1) in vec2 texCoord;\nlayout (location = 2) in vec3 normals;\nlayout (location = 3) in int matrixIndex;\nlayout (location = 4) in vec4 lightCoord;\nlayout (location = 5) in float textureIndex;\nlayout (location = 6) in vec4 colorModulator;\nlayout (location = 7) in vec4 glintColor;\nlayout (location = 8) in float glintTexMatrixMultiplier;\n\nlayout (std430, binding = 9) readonly buffer matrixBuffer\n{\n    mat4 matrices[];\n};\n\nuniform int first;\nuniform sampler2D lightTexture;\nuniform mat4 projectionMatrix;\nuniform mat4 viewMatrix;\nuniform bool hasOverlay;\nuniform int capeBoxID;\nuniform bool useTextureArray;\n\nuniform float lerp;\n\nout vec2 tex;\nout vec2 tex0;\nout vec2 tex1;\nout vec4 lightColor;\nout float outTextureIndex;\nout vec4 brightness;\nout vec4 overlayBrightness;\nout vec4 outGlintColor;\nout float vertexDistance;\nflat out int glintFlag;\nflat out int hitColorFlag;\nflat out int spectator;\nflat out int invisible;\nflat out int capeIndex;\n\n"
         + aNB.bHj()
         + "\n"
         + aNB.bHk()
         + "\n"
         + aNB.bHe()
         + "\nvoid main() {\n    int modelIndex = (gl_VertexID - first) / 24;\n    int actualIndex = matrixIndex + modelIndex;\n    mat4 renderData = matrices[actualIndex];\n    vec4 prevQuat = uncompressQuat(renderData[0].xyz);\n    vec4 currentQuat = uncompressQuat(renderData[2].xyz);\n    vec4 lerpedQuat = slerp(prevQuat, currentQuat, lerp);\n    vec3 lerpedTranslate = renderData[1].xyz + (renderData[3].xyz - renderData[1].xyz) * lerp;\n    mat4 modelMatrix = quatToMat(lerpedQuat);\n    modelMatrix[0].xyz *= renderData[0].w;\n    modelMatrix[1].xyz *= renderData[1].w;\n    modelMatrix[2].xyz *= renderData[2].w;\n    modelMatrix[3].xyz += lerpedTranslate;\n    mat4 modelViewMatrix = viewMatrix * modelMatrix;\n    vertexDistance = length((modelViewMatrix * vec4(position, 1.0)).xyz);\n\t mat4 modelViewProjectionMatrix = projectionMatrix * modelViewMatrix;\n    gl_Position = modelViewProjectionMatrix * vec4(position, 1.0);\n    tex = texCoord;\n    outTextureIndex = textureIndex;\n    lightColor = texelFetch(lightTexture, ivec2(lightCoord.xy / 16.0), 0);\n    brightness = "
         + aNB.aq("normalize(transpose(inverse(mat3(modelViewMatrix))) * normals)", "colorModulator")
         + "    outGlintColor = glintColor;\n    glintFlag = int(mod(lightCoord.z, 2.0));\n    hitColorFlag = int("
         + aNB.O("lightCoord.z", 1)
         + ");\n    spectator = int("
         + aNB.O("lightCoord.z", 2)
         + ");\n    invisible = int("
         + aNB.O("lightCoord.z", 3)
         + ");\n    if (useTextureArray && modelIndex == capeBoxID && mod(lightCoord.w, 2.0) == 1) {\n        capeIndex = int(lightCoord.w) / 2;\n    } else {\n        capeIndex = -1;\n    }\n    if (glintFlag == 1) {\n        for (int i = 0; i < 2; i++) {\n            mat4 texMatrix = mat4(1.0);\n            "
         + aNB.ar("texMatrix", "vec3(1.0 / 3.0)")
         + "            "
         + aNB.l("texMatrix", "30 - float(i) * 60.0", "vec3(0.0, 0.0, 1.0)")
         + "            "
         + aNB.as("texMatrix", "vec3(0.0, glintTexMatrixMultiplier * (0.001 + float(i) * 0.003) * 20.0, 0.0)")
         + "            if (i == 0) {\n                tex0 = (texMatrix * vec4(tex.x, tex.y, 1.0, 1.0)).xy;\n            } else {\n                tex1 = (texMatrix * vec4(tex.x, tex.y, 1.0, 1.0)).xy;\n            }\n        }\n    }\n    \n    if (hasOverlay) {\n        overlayBrightness = "
         + aNB.aq("normalize(transpose(inverse(mat3(modelViewMatrix))) * normals)", "vec4(1.0)")
         + "    }\n}\n";
   }

   public static String Oq() {
      return "#version 430\n\nin vec2 tex;\nin vec2 tex0;\nin vec2 tex1;\nin vec4 lightColor;\nin float outTextureIndex;\nin vec4 brightness;\nin vec4 overlayBrightness;\nin vec4 outGlintColor;\nflat in int glintFlag;\nflat in int hitColorFlag;\nflat in int spectator;\nflat in int invisible;\nflat in int capeIndex;\nin float vertexDistance;\n\nout vec4 FragColor;\n\nuniform sampler2D entityTexture;\nuniform bool useTextureArray;\nuniform sampler2DArray playerTextures;\nuniform sampler2D overlayTexture;\nuniform sampler2D glintTexture;\nuniform sampler2DArray capeTextures;\nuniform bool hasOverlay;\nuniform bool eyesOverlay;\nuniform vec4 hitColor;\nuniform bool isSpectating;\n\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\nuniform float fogDensity;\nuniform int fogType;\n\n"
         + aNB.bHd()
         + "\n"
         + aNB.bHb()
         + "\n"
         + aNB.bHa()
         + "\nvoid main() {\n    vec4 lightCol = lightColor;\n    if (eyesOverlay) {\n        vec4 overlay = texture(overlayTexture, tex);\n        if (overlay.a > 0) {\n            FragColor = overlay * brightness;\n            FragColor.a = bool(spectator) ? 0.5 : 1;        } else {\n            if (invisible == 0) {\n               vec4 color = texture(entityTexture, tex);\n               if (b(hitColorFlag)) {\n                   color = vec4(hitColor.rgb * hitColor.a + color.rgb * (1-hitColor.a), color.a);\n               }\n               FragColor = color * lightCol * brightness;\n           }       }\n    } else if (useTextureArray) {\n        vec4 color = capeIndex != -1 ? texture(capeTextures, vec3(tex, capeIndex)) : texture(playerTextures, vec3(tex, outTextureIndex));\n        if (b(hitColorFlag)) {\n           color = vec4(hitColor.rgb * hitColor.a + color.rgb * (1-hitColor.a), color.a);\n        }\n        if (capeIndex != -1) {\n            FragColor = color * lightCol;\n        } else {\n            FragColor = color * lightCol * brightness;\n        }\n    } else {\n       vec4 color = texture(entityTexture, tex);\n       if (b(hitColorFlag)) {\n           color = vec4(hitColor.rgb * hitColor.a + color.rgb * (1-hitColor.a), color.a);\n       }\n       color *= lightCol * brightness;\n       if (hasOverlay) {\n           vec4 overlay = texture(overlayTexture, tex) * lightCol * overlayBrightness;\n           color = overlay * overlay.a + color * (1 - overlay.a);\n       }\n       if (b(glintFlag)) {\n           vec4 glint = texture(glintTexture, tex0) * outGlintColor;\n           vec4 glint2 = texture(glintTexture, tex1) * outGlintColor;\n           vec4 blend1 = blend(glint * lightCol, color);\n           blend1 = blend(glint2 * lightCol, blend1);\n           color = blend1;\n       }\n       FragColor = color;\n    }\n    if (b(invisible) && isSpectating) {\n       FragColor.a = 0.15;\n    }\n    FragColor = "
         + aNB.an("FragColor", "vertexDistance")
         + "}\n";
   }
}
