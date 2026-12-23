package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public class OP {
   private static final Logger LOGGER = LogManager.getLogger(OP.class);
   public static boolean aEk = false;
   private final Map<String, Integer> aEl = new HashMap<>();
   private final ArrayList<String> aEm = new ArrayList<>();
   private int program;
   private boolean aEn = true;
   private boolean validate = true;
   private List<String> attributes;

   public OP(String var1, String var2, String... var3) {
      Collections.addAll(this.aEm, var3);
      this.b(var1, var2, true);
   }

   public OP(String var1, String var2) {
      this(var1, var2, true);
   }

   public OP(String var1, String var2, boolean var3) {
      this.b(var1, var2, var3);
   }

   public OP(String var1, String var2, boolean var3, boolean var4) {
      this(var1, var2, var3, var4, true);
   }

   public OP(String var1, String var2, boolean var3, boolean var4, boolean var5) {
      this.aEn = var4;
      this.validate = var5;
      this.b(var1, var2, var3);
   }

   public OP(String var1, String var2, List<String> var3) {
      this.validate = false;
      this.attributes = var3;
      this.b(var1, var2, false);
   }

   public void enable() {
      GL20.glUseProgram(this.program);
   }

   public void disable() {
      GL20.glUseProgram(db.iW.aeL());
   }

   public int getProgram() {
      return this.program;
   }

   private void b(String var1, String var2, boolean var3) {
      this.program = GL20.glCreateProgram();
      int var4 = this.a(35633, var1, var3);
      int var5 = this.a(35632, var2, var3);
      if (var4 != 0) {
         GL20.glAttachShader(this.program, var4);
      }

      if (var5 != 0) {
         GL20.glAttachShader(this.program, var5);
      }

      if (this.attributes != null) {
         int var6 = 0;

         for (String var8 : this.attributes) {
            GL20.glBindAttribLocation(this.program, var6, var8);
            var6++;
         }
      }

      if (this.aEn) {
         this.RE();
      }
   }

   public void RE() {
      GL20.glLinkProgram(this.program);
      if (GL20.glGetProgrami(this.program, 35714) == 0) {
         this.RG();
         String var1 = GL20.glGetProgramInfoLog(this.program, 1024);
         LOGGER.error("Could not link shader: {}", var1);
         db.jZ = "\nLinking " + var1;
         this.RG();
         GL20.glDeleteProgram(this.program);
         this.program = -1;
      } else {
         if (!SystemUtils.IS_OS_MAC_OSX && this.validate) {
            this.RF();
         }
      }
   }

   public void RF() {
      GL20.glValidateProgram(this.program);
      if (GL20.glGetProgrami(this.program, 35715) == 0) {
         this.RG();
         String var1 = GL20.glGetProgramInfoLog(this.program, 1024);
         LOGGER.error("Could not validate shader: {}", var1);
         db.jZ = db.jZ + "\nValidation " + var1;
         this.RG();
         GL20.glDeleteProgram(this.program);
         this.program = -1;
      }
   }

   private int a(int var1, String var2, boolean var3) {
      if (var2 == null) {
         return 0;
      } else {
         int var4 = GL20.glCreateShader(var1);
         if (var4 == 0) {
            this.RG();
            String var7 = GL20.glGetProgramInfoLog(this.program, 1024);
            LOGGER.error("Could not create shader of type {}: {}, {}", var1, var3 ? var2 : "", var7);
            db.jZ = "\nCreate " + var2 + "\n" + var7;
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
                  String var6 = GL20.glGetShaderInfoLog(var4, 1024);
                  LOGGER.error("Could not compile shader {}: {}", var3 ? var2 : "", var6);
                  db.jZ = "\nCompile " + var2 + "\n" + var6;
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
               if (!this.aEm.isEmpty() && var6.contains("#version ")) {
                  for (String var8 : this.aEm) {
                     var2.append(var8).append("\n");
                  }
               }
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

   public void dp(String var1) {
      int var2 = GL20.glGetUniformLocation(this.getProgram(), var1);
      this.aEl.put(var1, var2);
   }

   public void delete() {
      GL20.glDeleteProgram(this.program);
   }

   public Integer dq(String var1) {
      return this.aEl.get(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         OP var2 = (OP)var1;
         return this.program == var2.program;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.program);
   }
}
