package net.badlion.a;
import mc.*;

public class JJ {
   private static final String version = aKq.bDU() ? "#version 120\n" : "#version 150\n";
   private static final String amZ = aKq.bDU() ? "attribute" : "in";
   private static final String ana = aKq.bDU() ? "varying" : "out";
   public static final String lK = version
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
   public static final String anb = version
      + "\n"
      + (aKq.bDU() ? "varying" : "in")
      + " vec4 vertexColor;\n"
      + (aKq.bDU() ? "varying" : "in")
      + " vec2 outTexCoord;\n\n"
      + (aKq.bDU() ? "\n" : "out vec4 FragColor;\n")
      + "\nuniform vec2 windowSize;\nuniform vec4 rounding;\nuniform float thickness;\nuniform bool gradientColor;\nuniform vec4 topColor;\nuniform vec4 bottomColor;\nuniform vec4 leftColor;\nuniform vec4 rightColor;\n\nfloat roundedBox(vec2 centerCoord, vec2 halfSize, float radius) {\n    return length(max(abs(centerCoord) - halfSize + radius, 0.0)) - radius;\n}\n\nfloat roundedOutline(vec2 centerCoord, vec2 halfSize, float radius, float thickness) {\n    float halfThickness = thickness / 2.0;\n    return max(-roundedBox(centerCoord, halfSize - halfThickness, max(radius - thickness, 1.0)), roundedBox(centerCoord, halfSize, radius));\n}\n\nvoid main()\n{\n    vec2 coords = outTexCoord * windowSize;\n    vec4 c = vertexColor;\n\n    float topLeftRadius = rounding.x;\n    float bottomLeftRadius = rounding.y;\n    float bottomRightRadius = rounding.z;\n    float topRightRadius = rounding.w;\n\n    if (!gradientColor) {\n        if (coords.x < thickness) {\n            c = leftColor;\n        } else if (coords.x > windowSize.x - thickness) {\n            c = rightColor;\n        } else if (coords.y < thickness) {\n            c = topColor;\n        } else if (coords.y > windowSize.y - thickness) {\n            c = bottomColor;\n        }\n    }\n\n    float radius = 0.0F;\n    if (outTexCoord.x > 0.5 && outTexCoord.y > 0.5) {\n        radius = bottomRightRadius;\n    } else if (outTexCoord.x <= 0.5 && outTexCoord.y <= 0.5) {\n        radius = topLeftRadius;\n    } else if (outTexCoord.x > 0.5 && outTexCoord.y <= 0.5) {\n        radius = topRightRadius;\n    } else if (outTexCoord.x <= 0.5 && outTexCoord.y > 0.5) {\n        radius = bottomLeftRadius;\n    }\n\n    vec2 halfSize = 0.5 * windowSize.xy;\n\n    float b = roundedOutline(coords.xy - halfSize, halfSize, radius, thickness);\n    c = mix(c, vec4(c.r, c.g, c.b, 0.0), smoothstep(0.0,1.0,b));\nif (c.a == 0.0) discard;\n\n"
      + (aKq.bDU() ? "gl_FragColor = c;\n" : "FragColor = c;\n")
      + "}";
}
