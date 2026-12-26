package net.badlion.a;
import mc.*;
import mc.ave;
import mc.b;
import mc.c;
import mc.e;


import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;

public class cC extends net.badlion.clientcommon.util.j {
   static org.apache.logging.log4j.Logger access$000() {
      return LOGGER;
   }

   static Map a(cC var0) {
      return var0.ic;
   }

   private final Map<WJ, cv> ic = new ConcurrentHashMap<>();
   private long ie = 0L;

   public void N(int var1) {
      if (this.cCK) {
         this.eO();
      }

      if (!this.lF) {
         db.iW.cw(var1);
      } else {
         GL11.glBindTexture(3553, var1);
      }
   }

   @Override
   public WJ eN() {
      return an.cCe;
   }

   @Override
   public boolean a(WJ var1) {
      return this.a(var1, false);
   }

   @Override
   public boolean a(WJ var1, boolean var2) {
      if (this.cCK) {
         this.eO();
      }

      if (!this.lF) {
         db.minecraft.UM().q(var1);
         return true;
      } else {
         cv var3 = this.ic.get(var1);
         if (var3 == null) {
            var3 = new cv(((aQl)var1).getResourceLocation());
            this.a(var1, var3, var2);
         } else if (var3.eG() && !var3.eH()) {
            a(var3.eD(), var3.getBuffer(), var3.getWidth(), var3.getHeight(), var3.eI(), var3.eJ());
            var3.o(true);
         }

         db.iW.cw(var3.eE());
         return var3.eH();
      }
   }

   @Override
   public boolean b(WJ var1) {
      cv var2 = this.ic.get(var1);
      if (var2 == null) {
         var2 = new cv(((aQl)var1).getResourceLocation());
         this.a(var1, var2, true);
         return false;
      } else {
         if (var2.eG() && !var2.eH()) {
            if (this.ie + 125L > System.currentTimeMillis()) {
               return false;
            }

            a(var2.eD(), var2.getBuffer(), var2.getWidth(), var2.getHeight(), var2.eI(), var2.eJ());
            var2.o(true);
            this.ie = System.currentTimeMillis();
         }

         return var2.eH();
      }
   }

   @Override
   public net.badlion.clientcommon.util.j.a c(WJ var1) {
      cv var2 = this.ic.get(var1);
      return var2 != null ? var2.eK() : null;
   }

   private void a(WJ var1, cv var2, boolean var3) {
      var2.M(bml.a.b());
      this.ic.put(var1, var2);
      if (var3) {
         db.jp.l(new cD(this, var2, var1));
      } else {
         try {
            var2.c(ave.A().Q());
            a(var2.eD(), var2.getBuffer(), var2.getWidth(), var2.getHeight(), var2.eI(), var2.eJ());
            var2.o(true);
         } catch (IOException var8) {
            net.badlion.clientcommon.util.j.LOGGER.warn("Failed to load texture: " + var1, var8);
            var2.M(bml.a.b());
            this.ic.put(var1, var2);
         } catch (Throwable var9) {
            b var5 = b.a(var9, "Registering texture");
            c var6 = var5.a("Resource location being registered");
            var6.a("Resource location", var1);
            var6.a("Texture object class", new cF(this, var2));
            throw new e(var5);
         }
      }
   }

   @Override
   public void d(WJ var1) {
      cv var2 = this.ic.remove(var1);
      if (var2 != null) {
         var2.eF();
      }
   }

   private void eO() {
      this.cCK = false;
      ContextCapabilities var1 = GLContext.getCapabilities();
      if (var1.OpenGL30) {
         net.badlion.clientcommon.util.j.LOGGER.info("GL30 supported");
         this.lF = true;
      } else {
         net.badlion.clientcommon.util.j.LOGGER.info("GL30 Not Supported. Using fallback texture manager.");
         this.lF = false;
      }
   }
}
