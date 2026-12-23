package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public abstract class Pk<T> {
   private static final Logger LOGGER = LogManager.getLogger(Pk.class);
   private static final int aFz = -1;
   protected final String name;
   protected final List<Integer> aFA = new ArrayList<>();
   protected T aFB;

   public Pk(String var1) {
      this.name = var1;
   }

   public void b(OR var1) {
      if (var1.RJ()) {
         int var2 = GL20.glGetUniformLocation(var1.RI(), this.name);
         if (var2 == -1) {
            LOGGER.error("Did not find uniform " + this.name + " found in shader: " + GL20.glGetProgramInfoLog(var1.RI(), 1024));
         }

         this.aFA.add(var2);
      }
   }

   public void r(T var1) {
      this.c((T)var1, true);
   }

   public void c(T var1, boolean var2) {
      if (var2 || !var1.equals(this.aFB)) {
         this.aFB = (T)var1;

         for (Integer var4 : this.aFA) {
            this.d(var4, (T)var1);
         }
      }
   }

   protected abstract void d(int var1, T var2);

   public String getName() {
      return this.name;
   }
}
