package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public class OR {
   private static final Logger LOGGER = LogManager.getLogger(OR.class);
   private final Map<String, Pk<?>> aEl = new HashMap<>();
   private final String aEo;
   private final String aEp;
   private final boolean aEq;
   private int aEr;
   private boolean aEs = false;

   public OR(String var1, String var2) {
      this(var1, var2, true);
   }

   public OR(String var1, String var2, boolean var3) {
      this.aEo = var1;
      this.aEp = var2;
      this.aEq = var3;
      this.b(var1, var2, var3);
   }

   public void enable() {
      GL20.glUseProgram(this.aEr);
   }

   public void disable() {
      GL20.glUseProgram(db.iW.aeL());
   }

   protected void b(String var1, String var2, boolean var3) {
      this.aEr = GL20.glCreateProgram();
      int var4 = this.a(35633, var1, var3);
      int var5 = this.a(35632, var2, var3);
      if (var4 != 0) {
         GL20.glAttachShader(this.aEr, var4);
      }

      if (var5 != 0) {
         GL20.glAttachShader(this.aEr, var5);
      }
   }

   public void RE() {
      GL20.glLinkProgram(this.aEr);
      if (GL20.glGetProgrami(this.aEr, 35714) == 0) {
         this.RG();
         LOGGER.error("Could not link shader: {}", GL20.glGetProgramInfoLog(this.aEr, 1024));
         this.RG();
         GL20.glDeleteProgram(this.aEr);
         this.aEr = -1;
      } else {
         this.aEs = true;
      }
   }

   public void validate() {
      if (!SystemUtils.IS_OS_MAC_OSX) {
         GL20.glValidateProgram(this.aEr);
         if (GL20.glGetProgrami(this.aEr, 35715) == 0) {
            this.RG();
            LOGGER.error("Could not validate shader: {}", GL20.glGetProgramInfoLog(this.aEr, 1024));
            this.RG();
            GL20.glDeleteProgram(this.aEr);
            this.aEr = -1;
         }
      }
   }

   public void e(int var1, String var2) {
      if (this.aEs) {
         throw new IllegalStateException("Can not add attributes to the shader after linking the program!");
      } else {
         GL20.glBindAttribLocation(this.aEr, var1, var2);
      }
   }

   private int a(int var1, String var2, boolean var3) {
      if (var2 == null) {
         return 0;
      } else {
         int var4 = GL20.glCreateShader(var1);
         if (var4 == 0) {
            this.RG();
            LOGGER.error("Could not create shader of type {}: {} {}", var1, var3 ? var2 : "", GL20.glGetProgramInfoLog(this.aEr, 1024));
            this.RG();
            return 0;
         } else {
            String var5 = var3 ? this.j(db.jd.dY(var2)) : var2;
            if (var5 == null) {
               GL20.glDeleteShader(var4);
               return 0;
            } else {
               aNB.g(var4, var5);
               GL20.glCompileShader(var4);
               if (GL20.glGetShaderi(var4, 35713) == 0) {
                  this.RG();
                  LOGGER.error("Could not compile shader {}: {}", var3 ? var2 : "", GL20.glGetShaderInfoLog(var4, 1024));
                  this.RG();
                  GL20.glDeleteShader(var4);
                  return 0;
               } else {
                  return var4;
               }
            }
         }
      }
   }

   private String j(WJ var1) {
      StringBuilder var2 = new StringBuilder();
      WI var3 = db.minecraft.UN().o(var1);
      if (var3 == null) {
         LOGGER.error("Could not find shader file: {}", var1);
         return null;
      } else {
         try (BufferedReader var4 = net.badlion.clientcommon.util.x.j(var3.getInputStream())) {
            String var6;
            while ((var6 = var4.readLine()) != null) {
               var2.append(var6);
               var2.append('\n');
            }

            return var2.toString();
         } catch (IOException var19) {
            this.RG();
            LOGGER.error("Could not load shader file: {}", var1, var19);
            this.RG();
            return null;
         }
      }
   }

   private void RG() {
      for (int var1 = 0; var1 < 5; var1++) {
         LOGGER.info("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
      }
   }

   public <T> void a(Pk<T> var1) {
      var1.b(this);
      this.aEl.put(var1.getName(), var1);
   }

   public <T> Pk<T> dr(String var1) {
      return (Pk<T>)this.aEl.get(var1);
   }

   public int RI() {
      return this.aEr;
   }

   public boolean RJ() {
      return this.aEs;
   }

   public void reload() {
      this.cleanup();
      this.b(this.aEo, this.aEp, this.aEq);
   }

   public void cleanup() {
      GL20.glDeleteProgram(this.aEr);
      this.aEr = -1;
      this.aEs = false;
   }
}
