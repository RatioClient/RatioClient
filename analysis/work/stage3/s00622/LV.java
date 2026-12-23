package net.badlion.a;
import mc.*;

public class LV {
   protected static String MU() {
      return "#version 330 core\n\nlayout (location = 0) in vec3 position;\nlayout (location = 1) in vec4 vertexColor;\nlayout (location = 2) in vec2 texCoord;\nlayout (location = 3) in vec2 lightTexCoord;\n\nout vec2 outTexCoord;\nout vec4 outLightColor;\nout float outFogFragCoord;\nout vec4 outVertexColor;\n\nuniform mat4 modelViewMatrix;\nuniform mat4 projectionMatrix;\nuniform vec3 renderView;\nuniform sampler2D lightmapSampler;\n\nvec4 sampleLightMap(sampler2D lightMap, ivec2 uv) {\n    return texture(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvoid main()\n{\n    vec4 pos = vec4(position - renderView, 1.0);\n    gl_Position = projectionMatrix * modelViewMatrix * pos;\n    vec4 eyePos = modelViewMatrix * pos;\n    outFogFragCoord = abs(eyePos.z/eyePos.w);\n    outTexCoord = texCoord;\n    outLightColor = sampleLightMap(lightmapSampler, ivec2(lightTexCoord));\n    outVertexColor = vertexColor;\n}";
   }

   protected static String MV() {
      return "#version 330\n\nout vec4 FragColor;\n\nin vec2 outTexCoord;\nin float outFogFragCoord;\nin vec4 outVertexColor;\nin vec4 outLightColor;\n\nuniform sampler2D defaultSampler;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\nuniform float fogDensity;\nuniform int fogType;\n\n"
         + aNB.bHb()
         + "\nvoid main()\n{\n    vec4 color = texture(defaultSampler, vec2(outTexCoord.x, outTexCoord.y)) * outLightColor * outVertexColor;\n    FragColor = "
         + aNB.an("color", "outFogFragCoord")
         + "}";
   }

   protected static String getVertexShader() {
      return "#version 330 core\n\nlayout (location = 0) in vec3 position;\nlayout (location = 1) in vec4 vertexColor;\nlayout (location = 2) in vec2 texCoord;\nlayout (location = 3) in vec2 lightTexCoord;\n\nout vec2 outTexCoord;\nout vec2 outLightTexCoord;\nout float outFogFragCoord;\n\nout vec4 outVertexColor;\n\nuniform mat4 modelViewMatrix;\nuniform mat4 projectionMatrix;\n\n\nvoid main()\n{\n    vec4 pos = vec4((position.x / 2000.0) + 8.0, (position.y / 2000.0) + 8.0, (position.z / 2000.0) + 8.0, 1.0);\n    gl_Position = projectionMatrix * modelViewMatrix * pos;\n    vec4 eyePos = modelViewMatrix * pos;\n    outFogFragCoord = abs(eyePos.z/eyePos.w);\n    outTexCoord = texCoord;\n    outLightTexCoord = lightTexCoord;\n    outVertexColor = vertexColor;\n}\n";
   }

   protected static String MW() {
      return "#version 330\nout vec4 FragColor;\n\nin vec2 outTexCoord;\nin vec2 outLightTexCoord;\nin float outFogFragCoord;\nin vec4 outVertexColor;\n\nuniform sampler2D defaultSampler;\nuniform sampler2D lightmapSampler;\n\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\nuniform float fogDensity;\nuniform int fogType;\n\n"
         + aNB.bHb()
         + "\nuniform float bedColor;\nuniform vec2 override;\nuniform vec4 uv[5];\nuniform bool skip;\n\nconst vec3 luminance = vec3(0.2126, 0.7152, 0.0722);\n\nvec3 rgb2hsv(vec3 c)\n{\n    vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n    vec4 p = c.g < c.b ? vec4(c.bg, K.wz) : vec4(c.gb, K.xy);\n    vec4 q = c.r < p.x ? vec4(p.xyw, c.r) : vec4(c.r, p.yzx);\n    float d = q.x - min(q.w, q.y);\n    float e = 1.0e-10;\n    return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n}\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\n\nvoid main()\n{\n    vec4 color = texture(defaultSampler, vec2(outTexCoord.x, outTexCoord.y)) * texture(lightmapSampler, outLightTexCoord.xy) * outVertexColor;\n\n    FragColor = "
         + aNB.an("color", "outFogFragCoord")
         + "\n    if (!skip) {\n        if (override.x > 0.) {\n            vec3 grayScale = vec3(dot(color.rgb, luminance));\n            color.rgb = override.y > 0. ? grayScale : vec3(1 - grayScale.x, 1 - grayScale.y, 1 - grayScale.z);\n        } else {\n            vec3 current = rgb2hsv(color.rgb);\n            current.r = 0.;\n            current.r += bedColor;\n            color.rgb = hsv2rgb(current);\n        }\n        for (int i = 0; i < 5; i++) {\n            if (outTexCoord.x > uv[i].x && outTexCoord.x < uv[i].y &&\n            outTexCoord.y > uv[i].z && outTexCoord.y < uv[i].w) {\n                 FragColor = "
         + aNB.an("color", "outFogFragCoord")
         + "            }\n        }\n    }\n}\n";
   }
}
