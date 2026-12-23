package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL20;

public class bW {
   private static final ave gG = ave.A();
   private int program;

   public bW(String var1, String var2, String var3) {
      try {
         this.a(var1, var2, var3);
         if (this.program > 0) {
            GL20.glUseProgram(this.program);
            GL20.glUniform1i(GL20.glGetUniformLocation(this.program, "texture"), 0);
            GL20.glUseProgram(0);
         }
      } catch (Exception var5) {
         LogManager.getLogger().error("Could not initialize shader program!", var5);
         this.program = 0;
      }
   }

   private void a(String var1, String var2, String var3) {
      if (!bqs.O) {
         this.program = 0;
      } else {
         this.program = GL20.glCreateProgram();
         int var4 = this.a(var1, var2, 35633);
         int var5 = this.a(var1, var3, 35632);
         if (var4 != 0) {
            GL20.glAttachShader(this.program, var4);
         }

         if (var5 != 0) {
            GL20.glAttachShader(this.program, var5);
         }

         GL20.glLinkProgram(this.program);
         if (GL20.glGetProgrami(this.program, 35714) == 0) {
            LogManager.getLogger().error("Could not link shader: {}", GL20.glGetProgramInfoLog(this.program, 1024));
            GL20.glDeleteProgram(this.program);
            this.program = 0;
         } else {
            GL20.glValidateProgram(this.program);
            if (GL20.glGetProgrami(this.program, 35715) == 0) {
               LogManager.getLogger().error("Could not validate shader: {}", GL20.glGetProgramInfoLog(this.program, 1024));
               GL20.glDeleteProgram(this.program);
               this.program = 0;
            }
         }
      }
   }

   private int a(String var1, String var2, int var3) {
      if (var2 == null) {
         return 0;
      } else {
         int var4 = GL20.glCreateShader(var3);
         if (var4 == 0) {
            LogManager.getLogger().error("Could not create shader of type {} for {}: {}", var3, var2, GL20.glGetProgramInfoLog(this.program, 1024));
            return 0;
         } else {
            String var5 = this.g(new jy(var1, var2));
            if (var5 == null) {
               GL20.glDeleteShader(var4);
               return 0;
            } else {
               GL20.glShaderSource(var4, var5);
               GL20.glCompileShader(var4);
               if (GL20.glGetShaderi(var4, 35713) == 0) {
                  LogManager.getLogger().error("Could not compile shader {}: {}", var2, GL20.glGetShaderInfoLog(this.program, 1024));
                  GL20.glDeleteShader(var4);
                  return 0;
               } else {
                  return var4;
               }
            }
         }
      }
   }

   private String g(jy var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         InputStream var3 = gG.Q().a(var1).b();
         BufferedReader var4 = new BufferedReader(new InputStreamReader(var3));

         String var5;
         while ((var5 = var4.readLine()) != null) {
            var2.append(var5);
            var2.append('\n');
         }

         var4.close();
         return var2.toString();
      } catch (Exception var6) {
         LogManager.getLogger().error("Could not load shader file!", var6);
         return null;
      }
   }

   public int getProgram() {
      return this.program;
   }
}
