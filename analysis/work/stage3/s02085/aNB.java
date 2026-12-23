package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL20;

public class aNB {
   public static final boolean cTj = db.getInstance().fr().is1_17AndUp();
   public static final String cHc = cTj ? "in " : "attribute ";
   public static final String cTk = cTj ? "in " : "varying ";
   public static final String cTl = cTj ? "out " : "varying ";
   public static final String anw = cTj ? "texture" : "texture2D";
   public static final String VERSION = cTj ? "150" : "120";

   public static String bHa() {
      return "bool b(int var) { return var != 0; }\n";
   }

   public static String O(String var0, int var1) {
      return "mod(" + var0 + " / " + (int)Math.pow(2.0, var1) + ",2.0)";
   }

   public static String am(String var0, String var1) {
      return "mod(floor(" + var0 + " / pow(2.0, " + var1 + ")), 2.0)";
   }

   public static String an(String var0, String var1) {
      return "fog(" + var0 + ", " + var1 + ");\n";
   }

   public static String ao(String var0, String var1) {
      return "linear_fog(" + var0 + ", " + var1 + ", fogStart, fogEnd, fogColor);\n";
   }

   public static String bHb() {
      return "vec4 linear_fog(vec4 vertexColor, float vertexDistance)\n{\n    if (vertexDistance <= fogStart)\n    {\n        return vertexColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(fogColor.rgb, vertexColor.rgb, fogValue * fogColor.a), vertexColor.a);\n}\nvec4 fog(vec4 color, float vertexDistance) {\n    float fogFactor;\n    if (fogType == 0) {\n        return color;\n    } else if (fogType == 1) {\n\t\tfogFactor = (fogEnd - vertexDistance) / (fogEnd - fogStart);\n    } else if (fogType == 2) {\n\t\tfogFactor = exp(-fogDensity * vertexDistance);\n    } else if (fogType == 3) {\n        float fogFactor = exp(-pow((fogDensity * vertexDistance), 2.0));\n    }\n\t fogFactor = clamp(fogFactor, 0.0, 1.0);\n    color.rgb = fogFactor * color.rgb + (1.0 - fogFactor) * fogColor.rgb;\n\t return vec4(color.rgb, color.a);\n}\n";
   }

   public static String bHc() {
      return "vec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\nfloat linear_fog_fade(float vertexDistance, float fogStart, float fogEnd) {\n    if (vertexDistance <= fogStart) {\n        return 1.0;\n    } else if (vertexDistance >= fogEnd) {\n        return 0.0;\n    }\n\n    return smoothstep(fogEnd, fogStart, vertexDistance);\n}";
   }

   public static String ap(String var0, String var1) {
      return "blend(" + var0 + ", " + var1 + ");\n";
   }

   public static String bHd() {
      return "\nvec4 blend(vec4 c1, vec4 c2) {\n   float r = (c1.r * c1.r) + (c2.r);\n   float g = (c1.g * c1.g) + (c2.g);\n   float b = (c1.b * c1.b) + (c2.b);\n   float a = c2.a;\n   return vec4(r, g, b, a);\n}\n";
   }

   public static String aq(String var0, String var1) {
      return "legacyLight(" + var0 + "," + var1 + ");\n";
   }

   public static String bHe() {
      return "vec4 legacyLight(vec3 normal, vec4 primaryColor) {\n    vec4 light0 = max(0.0, dot(normal, normalize(gl_LightSource[0].position.xyz))) * gl_LightSource[0].diffuse;\n    vec4 light1 = max(0.0, dot(normal, normalize(gl_LightSource[1].position.xyz))) * gl_LightSource[1].diffuse;\n    vec4 sceneColor = gl_FrontMaterial.emission + primaryColor * gl_LightModel.ambient;\n    vec4 color = sceneColor + (light0 + light1) * primaryColor;\n    return vec4(clamp(color.xyz, 0.0, 1.0), primaryColor.a);\n}";
   }

   public static String d(String var0, String var1, String var2, String var3) {
      return "minecraft_mix_light(" + var0 + "," + var1 + "," + var2 + "," + var3 + ");\n";
   }

   public static String bHf() {
      return "vec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}";
   }

   public static String bHg() {
      return "mat4 inverse(mat4 m) {\n        float a = m[0].x * m[1].y - m[0].y * m[1].x;\n        float b = m[0].x * m[1].z - m[0].z * m[1].x;\n        float c = m[0].x * m[1].w - m[0].w * m[1].x;\n        float d = m[0].y * m[1].z - m[0].z * m[1].y;\n        float e = m[0].y * m[1].w - m[0].w * m[1].y;\n        float f = m[0].z * m[1].w - m[0].w * m[1].z;\n        float g = m[2].x * m[3].y - m[2].y * m[3].x;\n        float h = m[2].x * m[3].z - m[2].z * m[3].x;\n        float i = m[2].x * m[3].w - m[2].w * m[3].x;\n        float j = m[2].y * m[3].z - m[2].z * m[3].y;\n        float k = m[2].y * m[3].w - m[2].w * m[3].y;\n        float l = m[2].z * m[3].w - m[2].w * m[3].z;\n        float det = a * l - b * k + c * j + d * i - e * h + f * g;\n        det = 1.0 / det;\n        return mat4(\n            (m[1].y * l + (-m[1].z * k + m[1].w * j)) * det,\n            (-m[0].y * l + (m[0].z * k + (-m[0].w * j))) * det,\n            (m[3].y * f + (-m[3].z * e + m[3].w * d)) * det,\n            (-m[2].y * f + (m[2].z * e + (-m[2].z * d))) * det,\n            (-m[1].x * l + (m[1].z * i + (-m[1].w * h))) * det,\n            (m[0].x * l + (-m[0].z * i + m[0].w * h)) * det,\n            (-m[3].x * f + (m[3].z * c + (-m[3].w * b))) * det,\n            (m[2].x * f + (-m[2].z * c + m[2].w * b)) * det,\n            (m[1].x * k + (-m[1].y * i + m[1].w * g)) * det,\n            (-m[0].x * k + (m[0].y * i + (-m[0].w * g))) * det,\n            (m[3].x * e + (-m[3].y * c + m[3].w * a)) * det,\n            (-m[2].x * e + (m[2].y * c + (-m[2].w * a))) * det,\n            (-m[1].x * j + (m[1].y * h + (-m[1].z * g))) * det,\n            (m[0].x * j + (-m[0].y * h + m[0].z * g)) * det,\n            (-m[3].x * d + (m[3].y * b + (-m[3].z * a))) * det,\n            (m[2].x * d + (-m[2].y * b + (m[2].z * a))) * det\n        );\n    }\n";
   }

   public static String bHh() {
      return "mat3 inverse(mat3 m) {\n    float a = m[1].y * m[2].z - m[1].z * m[2].y;\n    float b = m[1].x * m[2].z - m[1].z * m[2].x;\n    float c = m[1].x * m[2].y - m[1].y * m[2].x;\n    float d = m[0].y * m[2].z - m[0].z * m[2].y;\n    float e = m[0].x * m[2].z - m[0].z * m[2].x;\n    float f = m[0].x * m[2].y - m[0].y * m[2].x;\n    float g = m[0].y * m[1].z - m[0].z * m[1].y;\n    float h = m[0].x * m[1].z - m[0].z * m[1].x;\n    float i = m[0].x * m[1].y - m[0].y * m[1].x;\n    float det = a * i - b * h + c * g;\n    det = 1.0 / det;\n    return mat3(\n        vec3(m[1].y * i - m[2].y * h, m[0].y * i - m[2].y * g, m[0].y * h - m[1].y * g) * det,\n        vec3(m[2].x * h - m[1].x * i, m[0].x * i - m[2].x * g, m[1].x * g - m[0].x * h) * det,\n        vec3(m[1].x * m[2].y - m[2].x * m[1].y, m[2].x * m[0].y - m[0].x * m[2].y, m[0].x * m[1].y - m[1].x * m[0].y) * det\n    );\n}\n";
   }

   public static String bHi() {
      return "#define MINECRAFT_LIGHT_POWER   (0.6)\n#define MINECRAFT_AMBIENT_LIGHT (0.4)\n";
   }

   public static String bHj() {
      return "\nvec4 uncompressQuat(vec3 data) {\n    float wxyzL = data.x;\n    float yxzL = data.y;\n    float zx = data.z;\n    float z = sin(zx);\n    float x = cos(zx);\n    float y = sin(yxzL);\n    float zxL = cos(yxzL);\n    x *= zxL;\n    z *= zxL;\n    float w = sin(wxyzL);\n    float xyzL = cos(wxyzL);\n    x *= xyzL;\n    y *= xyzL;\n    z *= xyzL;\n    return vec4(x, y, z, w);\n}\nmat4 quatToMat(vec4 quat) {\n    float w2 = quat.w * quat.w;\n    float x2 = quat.x * quat.x;\n    float y2 = quat.y * quat.y;\n    float z2 = quat.z * quat.z;\n    float zw = quat.z * quat.w;\n    float dzw = zw + zw;\n    float xy = quat.x * quat.y;\n    float dxy = xy + xy;\n    float xz = quat.x * quat.z;\n    float dxz = xz + xz;\n    float yw = quat.y * quat.w;\n    float dyw = yw + yw;\n    float yz = quat.y * quat.z;\n    float dyz = yz + yz;\n    float xw = quat.x * quat.w;\n    float dxw = xw + xw;\n    vec4 col1 = vec4(w2 + x2 - z2 - y2, dxy + dzw, dxz - dyw, 0.0);\n    vec4 col2 = vec4(-dzw + dxy, y2 - z2 + w2 - x2, dyz + dxw, 0.0);\n    vec4 col3 = vec4(dyw + dxz, dyz - dxw, z2 - y2 - x2 + w2, 0.0);\n    return mat4(col1, col2, col3, vec4(0.0, 0.0, 0.0, 1.0));\n}\n\nvec4 slerp(vec4 from, vec4 to, float alpha) {\n    float cosom = from.x * to.x + from.y * to.y + from.z * to.z + from.w * to.w;\n    float absCosom = abs(cosom);\n    float scale0 = 0.0;\n    float scale1 = 0.0;\n    if (1.0 - absCosom > 0.000001) {\n        float sinSqr = 1.0 - absCosom * absCosom;\n        float sinom = 1.0 / sqrt(sinSqr);\n        float omega = atan(sinSqr * sinom, absCosom);\n        scale0 = sin((1.0 - alpha) * omega) * sinom;\n        scale1 = sin(alpha * omega) * sinom;\n    } else {\n        scale0 = 1.0 - alpha;\n        scale1 = alpha;\n    }\n    scale1 = cosom >= 0.0 ? scale1 : -scale1;\n    return vec4(scale0 * from.x + scale1 * to.x, scale0 * from.y + scale1 * to.y, scale0 * from.z + scale1 * to.z, scale0 * from.w + scale1 * to.w);\n}\n\n";
   }

   public static String ar(String var0, String var1) {
      return "scale(" + var0 + ", " + var1 + ");\n";
   }

   public static String as(String var0, String var1) {
      return "translate(" + var0 + ", " + var1 + ");\n";
   }

   public static String l(String var0, String var1, String var2) {
      return "rotate(" + var0 + ", " + var1 + ", " + var2 + ");\n";
   }

   public static String bHk() {
      return "\n#define PI 3.1415926535\n\nvoid scale(inout mat4 matrix, vec3 scale) {\n    matrix[0] *= scale.x;\n    matrix[1] *= scale.y;\n    matrix[2] *= scale.z;\n}\n\nvoid rotate(inout mat4 m, float angle, vec3 rotation) {\n    float x = rotation.x;\n    float y = rotation.y;\n    float z = rotation.z;\n    float ang = radians(angle);\n    float s = sin(ang);\n    float c = cos(ang);\n    float C = 1.0 - c;\n    float xx = x * x, xy = x * y, xz = x * z;\n    float yy = y * y, yz = y * z;\n    float zz = z * z;\n    float rm00 = xx * C + c;\n    float rm01 = xy * C + z * s;\n    float rm02 = xz * C - y * s;\n    float rm10 = xy * C - z * s;\n    float rm11 = yy * C + c;\n    float rm12 = yz * C + x * s;\n    float rm20 = xz * C + y * s;\n    float rm21 = yz * C - x * s;\n    float rm22 = zz * C + c;\n    float nm00 = m[0].x * rm00 + m[1].x * rm01 + m[2].x * rm02;\n    float nm01 = m[0].y * rm00 + m[1].y * rm01 + m[2].y * rm02;\n    float nm02 = m[0].z * rm00 + m[1].z * rm01 + m[2].z * rm02;\n    float nm03 = m[0].w * rm00 + m[1].w * rm01 + m[2].w * rm02;\n    float nm10 = m[0].x * rm10 + m[1].x * rm11 + m[2].x * rm12;\n    float nm11 = m[0].y * rm10 + m[1].y * rm11 + m[2].y * rm12;\n    float nm12 = m[0].z * rm10 + m[1].z * rm11 + m[2].z * rm12;\n    float nm13 = m[0].w * rm10 + m[1].w * rm11 + m[2].w * rm12;\n    m[2].x = m[0].x * rm20 + m[1].x * rm21 + m[2].x * rm22;\n    m[2].y = m[0].y * rm20 + m[1].y * rm21 + m[2].y * rm22;\n    m[2].z = m[0].z * rm20 + m[1].z * rm21 + m[2].z * rm22;\n    m[2].w = m[0].w * rm20 + m[1].w * rm21 + m[2].w * rm22;\n    m[0].x = nm00;\n    m[0].y = nm01;\n    m[0].z = nm02;\n    m[0].w = nm03;\n    m[1].x = nm10;\n    m[1].y = nm11;\n    m[1].z = nm12;\n    m[1].w = nm13;\n}\n\nvoid translate(inout mat4 m, vec3 translation) {\n    float x = translation.x;\n    float y = translation.y;\n    float z = translation.z;\n    m[3].x = m[0].x * x + m[1].x * y + m[2].x * z + m[3].x;\n    m[3].y = m[0].y * x + m[1].y * y + m[2].y * z + m[3].y;\n    m[3].z = m[0].z * x + m[1].z * y + m[2].z * z + m[3].z;\n    m[3].w = m[0].w * x + m[1].w * y + m[2].w * z + m[3].w;\n}\n\nmat4 translate(mat4 m, float x, float y, float z) {\n    vec4 lastColumn = vec4(m[0].x * x + m[1].x * y + m[2].x * z + m[3].x, m[0].y * x + m[1].y * y + m[2].y * z + m[3].y, m[0].z * x + m[1].z * y + m[2].z * z + m[3].z, m[0].w * x + m[1].w * y + m[2].w * z + m[3].w);\n    return mat4(m[0], m[1], m[2], lastColumn);\n}\n";
   }

   public static String bHl() {
      return "vec3 rgb2hsv(vec3 c)\n{\n    vec4 K = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);\n    vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));\n    vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));\n    float d = q.x - min(q.w, q.y);\n    float e = 1.0e-10;\n    return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);\n}\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}";
   }

   public static void g(int var0, String var1) {
      if (db.getInstance().fr().is1_16AndUp()) {
         db.jh.g(var0, var1);
      } else {
         GL20.glShaderSource(var0, var1);
      }
   }
}
