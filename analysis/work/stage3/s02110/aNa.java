package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class aNa {
   private final aMV cRU;

   public aNa(aMV var1) {
      this.cRU = var1;
   }

   public int jf(int var1) {
      this.jh(var1++);
      String var2 = GL11.glGetString(7938);
      if (var2 == null) {
         this.c(var1++, "MC_GL_VERSION", db.iW.aeT());
      } else {
         this.c(var1++, "MC_GL_VERSION", this.nk(var2));
      }

      this.c(var1++, "MC_GLSL_VERSION", this.nk(GL11.glGetString(35724)));
      this.ji(var1++);
      this.jj(var1++);
      this.jk(var1++);
      var1 = this.jl(var1);
      var1 = this.jm(var1);
      var1 = this.jg(var1);

      for (aNw var6 : aNw.values()) {
         this.c(var1++, "MC_RENDER_STAGE_" + var6.name(), String.valueOf(var6.ordinal()));
      }

      return var1;
   }

   private int jg(int var1) {
      String var2 = aNj.bGU();
      if (var2 != null) {
         this.c(var1++, "MC_TEXTURE_FORMAT_LAB_PBR", null);
         String[] var3 = var2.split("/");
         if (var3.length > 1) {
            String var4 = var3[1];
            var4 = var4.replace(".", "_");
            this.c(var1++, "MC_TEXTURE_FORMAT_LAB_PBR_" + var4, null);
         }
      }

      return var1;
   }

   private void c(int var1, String var2, String var3) {
      String var4 = "#define " + var2 + (var3 == null ? "" : " " + var3);
      this.cRU.j(var1, var4);
   }

   private void jh(int var1) {
      int var2 = 0;
      String[] var3 = db.getInstance().fr().toFormattedString().split("\\.");
      var2 += Integer.parseInt(var3[0]) * 10000;
      var2 += Integer.parseInt(var3[1]) * 100;
      if (var3.length > 2) {
         var2 += Integer.parseInt(var3[2]);
      }

      this.c(var1, "MC_VERSION", String.valueOf(var2));
   }

   private String nk(String var1) {
      if (var1 == null) {
         return "110";
      } else {
         String[] var2 = var1.split(" ");
         return var2[0].replace(".", "").trim();
      }
   }

   private void ji(int var1) {
      String var2 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
      if (var2.contains("win")) {
         this.c(var1, "MC_OS_WINDOWS", null);
      } else if (var2.contains("mac")) {
         this.c(var1, "MC_OS_MAC", null);
      } else if (var2.contains("linux")) {
         this.c(var1, "MC_OS_LINUX", null);
      } else {
         this.c(var1, "MC_OS_OTHER", null);
      }
   }

   private void jj(int var1) {
      String var2 = GL11.glGetString(7938);
      String var3 = GL11.glGetString(7936);
      if (var2 != null && var2.toLowerCase(Locale.ROOT).contains("mesa")) {
         this.c(var1, "MC_GL_VENDOR_MESA", null);
      } else if (var3 != null) {
         var3 = var3.toLowerCase(Locale.ROOT);
         String var4;
         if (var3.startsWith("amd")) {
            var4 = "MC_GL_VENDOR_AMD";
         } else if (var3.startsWith("ati")) {
            var4 = "MC_GL_VENDOR_ATI";
         } else if (var3.startsWith("intel")) {
            var4 = "MC_GL_VENDOR_INTEL";
         } else if (var3.startsWith("nvidia")) {
            var4 = "MC_GL_VENDOR_NVIDIA";
         } else if (var3.startsWith("x.org")) {
            var4 = "MC_GL_VENDOR_XORG";
         } else {
            var4 = "MC_GL_VENDOR_OTHER";
         }

         this.c(var1, var4, null);
      } else {
         this.c(var1, "MC_GL_VENDOR_OTHER", null);
      }
   }

   private void jk(int var1) {
      String var2 = GL11.glGetString(7937);
      if (var2 != null) {
         var2 = var2.toLowerCase(Locale.ROOT);
         String var3;
         if (var2.startsWith("amd") || var2.startsWith("ati") || var2.startsWith("radeon")) {
            var3 = "MC_GL_RENDERER_RADEON";
         } else if (var2.startsWith("nvidia") || var2.startsWith("geforce")) {
            var3 = "MC_GL_RENDERER_GEFORCE";
         } else if (var2.startsWith("quadro") || var2.startsWith("nvs")) {
            var3 = "MC_GL_RENDERER_QUADRO";
         } else if (var2.startsWith("intel")) {
            var3 = "MC_GL_RENDERER_INTEL";
         } else if (var2.startsWith("gallium")) {
            var3 = "MC_GL_RENDERER_GALLIUM";
         } else if (var2.startsWith("mesa")) {
            var3 = "MC_GL_RENDERER_MESA";
         } else {
            var3 = "MC_GL_RENDERER_OTHER";
         }

         this.c(var1, var3, null);
      } else {
         this.c(var1, "MC_GL_RENDERER_OTHER", null);
      }
   }

   private int jl(int var1) {
      azX var2 = db.getInstance().fK();
      azX var3 = db.getInstance().fM();
      int var4 = var2.C("ofAaLevel", 0);
      boolean var5 = var3.q("normalMapEnabled", false);
      boolean var6 = var3.q("specularMapEnabled", false);
      float var7 = var3.f("renderResMul", 1.0F);
      float var8 = var3.f("shadowResMul", 1.0F);
      float var9 = var3.f("handDepthMul", 1.0F);
      boolean var10 = var3.ac("specularMapEnabled", "default").equals("true");
      boolean var11 = var3.ac("oldLighting", "default").equals("true");
      float var12 = var2.f("ofAfLevel", 1.0F);
      if (var4 > 0) {
         this.c(var1++, "MC_FXAA_LEVEL", String.valueOf(var4));
      }

      if (var5) {
         this.c(var1++, "MC_NORMAL_MAP", null);
      }

      if (var6) {
         this.c(var1++, "MC_SPECULAR_MAP", null);
      }

      this.c(var1++, "MC_RENDER_QUALITY", String.valueOf(var7));
      this.c(var1++, "MC_SHADOW_QUALITY", String.valueOf(var8));
      this.c(var1++, "MC_HAND_DEPTH", String.valueOf(var9));
      if (var10) {
         this.c(var1++, "MC_OLD_HAND_LIGHT", null);
      }

      if (var11) {
         this.c(var1++, "MC_OLD_LIGHTING", null);
      }

      if (var12 > 1.0F) {
         this.c(var1++, "MC_ANISOTROPIC_FILTERING", String.valueOf(var12));
      }

      return var1;
   }

   private int jm(int var1) {
      if (db.iW.aeA()) {
         int var7 = GL11.glGetInteger(33309);

         for (int var8 = 0; var8 < var7; var8++) {
            String var9 = GL30.glGetStringi(7939, var8);
            if (var9 != null) {
               this.c(var1++, "MC_" + var9, null);
            }
         }

         return var1;
      } else {
         String var2 = GL11.glGetString(7939);
         if (var2 != null) {
            for (String var6 : var2.split(" ")) {
               this.c(var1++, "MC_" + var6, null);
            }
         }

         return var1;
      }
   }
}
