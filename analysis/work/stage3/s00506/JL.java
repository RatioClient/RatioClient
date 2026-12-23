package net.badlion.a;
import mc.*;

public class JL {
   private static final String version = aKq.bDU() ? "#version 120\n" : "#version 150\n";
   private static final String amZ = aKq.bDU() ? "attribute" : "in";
   private static final String ana = aKq.bDU() ? "varying" : "out";
   private static final String texture = aKq.bDU() ? "texture2D" : "texture";
   public static String lK = version
      + "\n"
      + amZ
      + " vec3 position;\n"
      + amZ
      + " vec2 texCoord;\n"
      + amZ
      + " vec4 color;\n\n"
      + ana
      + " vec4 vertexColor;\n"
      + ana
      + " vec2 outTexCoord;\n\nuniform mat4 projectionMatrix;\n\nvoid main()\n{\n    vertexColor = color;\n    outTexCoord = texCoord;\n\n    gl_Position = projectionMatrix * vec4(position.x, position.y, position.z, 1.0);\n}\n";
   public static String anb = version
      + "\n"
      + (aKq.bDU() ? "varying" : "in")
      + " vec4 vertexColor;\n"
      + (aKq.bDU() ? "varying" : "in")
      + " vec2 outTexCoord;\n\n"
      + (aKq.bDU() ? "\n" : "out vec4 FragColor;\n")
      + "\nuniform sampler2D textureSampler;\nuniform vec2 windowSize;\nuniform vec4 rounding;\nuniform float blur;\nuniform bool textured;\nuniform vec4 texOffsets;\n\nfloat roundedBox(vec2 centerCoord, vec2 halfSize, float radius) {\n    return length(max(abs(centerCoord) - halfSize + radius, 0.0)) - radius;\n}\n\nvoid main() {\n    vec4 c = vertexColor;\n    vec2 coords = outTexCoord * windowSize;\n\n    if (textured) {\n        c = c * "
      + texture
      + "(textureSampler, texOffsets.xy + (outTexCoord * (texOffsets.zw - texOffsets.xy)));\n    }\n\n    float topLeftRadius = rounding.x + 1;\n    float bottomLeftRadius = rounding.y + 1;\n    float bottomRightRadius = rounding.z + 1;\n    float topRightRadius = rounding.w + 1;\n\n    float radius = 0.0F;\n    if (outTexCoord.x > 0.5 && outTexCoord.y > 0.5) {\n        radius = bottomRightRadius;\n    } else if (outTexCoord.x <= 0.5 && outTexCoord.y <= 0.5) {\n        radius = topLeftRadius;\n    } else if (outTexCoord.x > 0.5 && outTexCoord.y <= 0.5) {\n        radius = topRightRadius;\n    } else if (outTexCoord.x <= 0.5 && outTexCoord.y > 0.5) {\n        radius = bottomLeftRadius;\n    }\n\n    vec2 halfSize = 0.5 * windowSize.xy;\n\n    float box = roundedBox(coords.xy - halfSize, halfSize, radius);\n    c = mix(c, vec4(c.r, c.g, c.b, 0.0), smoothstep(0.0, 1.0, box));\n\n    if (blur > 0.0) {\n        float opacity = 1.0;\n        opacity *= min(coords.x / blur, 1.0);\n        opacity *= min(coords.y / blur, 1.0);\n        opacity *= min((windowSize.x - coords.x) / blur, 1.0);\n        opacity *= min((windowSize.y - coords.y) / blur, 1.0);\n        c = vec4(c.r, c.g, c.b, c.a * smoothstep(0.0, 1.0, opacity));\n    }\n\nif (c.a == 0.0) discard;\n"
      + (aKq.bDU() ? "gl_FragColor = c;\n" : "FragColor = c;\n")
      + "}\n";
}
