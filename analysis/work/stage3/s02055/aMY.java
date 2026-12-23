package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class aMY {
   public static final Set<String> cSa = new HashSet<>(
      Arrays.asList(
         "shadowMapResolution",
         "shadowDistance",
         "shadowDistanceRenderMul",
         "shadowIntervalSize",
         "generateShadowMipmap",
         "generateShadowColorMipmap",
         "shadowHardwareFiltering",
         "shadowHardwareFiltering0",
         "shadowHardwareFiltering1",
         "shadowtex0Mipmap",
         "shadowtexMipmap",
         "shadowtex1Mipmap",
         "shadowcolor0Mipmap",
         "shadowColor0Mipmap",
         "shadowcolor1Mipmap",
         "shadowColor1Mipmap",
         "shadowtex0Nearest",
         "shadowtexNearest",
         "shadow0MinMagNearest",
         "shadowtex1Nearest",
         "shadow1MinMagNearest",
         "shadowcolor0Nearest",
         "shadowColor0Nearest",
         "shadowColor0MinMagNearest",
         "shadowcolor1Nearest",
         "shadowColor1Nearest",
         "shadowColor1MinMagNearest",
         "wetnessHalflife",
         "drynessHalflife",
         "eyeBrightnessHalflife",
         "centerDepthHalflife",
         "sunPathRotation",
         "ambientOcclusionLevel",
         "superSamplingLevel",
         "noiseTextureResolution"
      )
   );

   public aMR nj(String var1) {
      if (!var1.contains("#define") && !var1.contains("const")) {
         return null;
      } else {
         String[] var2 = var1.split("//");
         String var3 = null;
         String var4 = null;
         String var5 = null;
         boolean var6 = false;

         for (String var10 : var2) {
            var10 = var10.replaceAll("\\s+", " ").trim();
            if (!var10.isEmpty()) {
               if (var3 == null) {
                  String[] var11 = var10.split("\\s+");
                  String var12 = var11[0];
                  if (var12.startsWith("#define")) {
                     if (var11.length == 1) {
                        return null;
                     }

                     var3 = var11[1];
                     var3 = var3.replaceAll("\\s+", "");
                     var4 = var11.length == 2 ? (var1.startsWith("//") ? "OFF" : "ON") : var11[2];
                     var4 = var4.replaceAll("\\s+", "");
                     var6 = var11.length == 2;
                  } else if (var12.startsWith("const")) {
                     var11 = var10.split("=");
                     if (var11.length == 1) {
                        return null;
                     }

                     String var13 = var11[0];
                     String[] var14 = var13.split("\\s+");
                     if (var14.length < 3) {
                        return null;
                     }

                     var3 = var14[2].replaceAll("\\s+", "");
                     String var15 = var11[1];
                     int var16 = var15.indexOf(";");
                     if (var16 == -1) {
                        return null;
                     }

                     var4 = var15.substring(0, var16).replaceAll("\\s+", "");
                  }
               }

               if (var5 == null) {
                  var5 = var10;
               } else {
                  var5 = var5 + "//" + var10;
               }
            }
         }

         if (var3 == null) {
            return null;
         } else {
            var5 = var5.replaceAll("\\s+", " ").trim();
            int var21 = var6 ? -1 : var5.indexOf(var4);
            if (var21 != -1) {
               var5 = var5.substring(var21 + var4.length());
            } else if ((var21 = var5.indexOf(var3)) != -1) {
               var5 = var5.substring(var21 + var3.length());
            }

            String[] var23 = null;
            if (!var6) {
               if (!var5.contains("[") || !var5.contains("]")) {
                  return null;
               }

               String var25 = var5.substring(var5.lastIndexOf("[") + 1);
               int var29 = var25.indexOf("]");
               if (var29 == -1) {
                  return null;
               }

               var25 = var25.substring(0, var29);
               var5 = var5.replace(var25, "").replaceAll("\\s+", " ").replace("[]", "");
               var25 = var25.replaceAll("\\s+", " ").trim();
               var23 = var25.split("\\s+");
               boolean var31 = false;

               for (String var39 : var23) {
                  if (var4.equals(var39)) {
                     var31 = true;
                     break;
                  }
               }

               if (!var31) {
                  String[] var33 = new String[var23.length + 1];
                  var33[0] = var4;
                  System.arraycopy(var23, 0, var33, 1, var23.length);
                  var23 = var33;
               }

               ArrayList var34 = new ArrayList();

               for (String var41 : var23) {
                  if (!var34.contains(var41)) {
                     var34.add(var41);
                  }
               }

               var23 = var34.toArray(new String[0]);
            }

            var5 = var5.replaceAll("\\s+", " ").trim();

            while (var5.startsWith(";")) {
               var5 = var5.substring(1);
            }

            while (var5.startsWith("//")) {
               var5 = var5.substring(2);
            }

            if (var5.isEmpty()) {
               var5 = null;
            }

            return new aMR(var3, var4, var5, var23);
         }
      }
   }

   @Nullable
   public Pair<String, aMR> a(String var1, @Nullable azX var2) {
      var1 = var1.trim();
      aMR var3 = this.nj(var1);
      if (var3 == null) {
         return null;
      } else {
         if (var2 != null) {
            String var4 = var2.ac(var3.fieldName, var3.defaultValue);
            var3.setValue(var4);
            if (!var3.defaultValue.equals(var4)) {
               if (var3.cRJ == null) {
                  boolean var5 = "ON".equals(var4);
                  boolean var6 = var1.startsWith("//");
                  if (var5 && var6) {
                     var1 = var1.substring(2);
                  } else if (!var5 && !var6) {
                     var1 = "//" + var1;
                  }
               } else {
                  String[] var13 = var1.split("\\s+");
                  int var14 = 2;
                  if ("const".equals(var13[0])) {
                     for (int var7 = var14; var7 < var13.length; var7++) {
                        String var8 = var13[var7];
                        if ("=".equals(var8)) {
                           var14 = var7 + 1;
                           break;
                        }

                        if ("=".startsWith(var8)) {
                           var14 = var7;
                           break;
                        }
                     }
                  }

                  StringBuilder var15 = new StringBuilder();

                  for (int var16 = 0; var16 < var13.length; var16++) {
                     String var9 = var13[var16];
                     if (var16 == var14) {
                        boolean var10 = var9.startsWith("=");
                        boolean var11 = var9.endsWith(";");
                        var9 = var4;
                        if (var10) {
                           var9 = "=" + var4;
                        }

                        if (var11) {
                           var9 = var9 + ";";
                        }
                     }

                     var15.append(var9).append(" ");
                  }

                  var1 = var15.toString();
               }
            }
         }

         return Pair.of(var1, var3);
      }
   }
}
