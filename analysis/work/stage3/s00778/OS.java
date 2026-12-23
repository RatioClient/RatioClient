package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL30;

public final class OS {
   private static final Logger LOGGER = LogManager.getLogger(OS.class);
   private static Map<String, Pk<?>> aEt = new HashMap<>();
   private static Collection<Nd> aEu = new ArrayList<>();
   public static Pr aEv = p(new Pr("glProjectionMatrix"));
   public static Pr aEw = p(new Pr("glModelViewMatrix"));
   public static Pr aEx = p(new Pr("glModelViewMatrixInverse"));
   public static Pr aEy = p(new Pr("glProjectionMatrixInverse"));
   public static Pu aEz = p(new Pu("glCameraPosition"));
   public static Pr aEA = p(new Pr("shadowSpace"));
   public static Nd aEB = p(db.jm.a(db.minecraft.UH(), db.minecraft.UI(), new OT()));
   public static long aEC = -1L;
   public static float aED = 0.0F;

   public static <T> T p(T var0) {
      if (var0 instanceof Pk) {
         Pk var1 = (Pk)var0;
         aEt.put(var1.getName(), var1);
      }

      if (var0 instanceof Nd) {
         Nd var2 = (Nd)var0;
         aEu.add(var2);
      }

      return (T)var0;
   }

   public static <T> Pk<T> dr(String var0) {
      return (Pk<T>)aEt.get(var0);
   }

   public static void a(OR var0) {
      for (Pk var2 : aEt.values()) {
         var2.b(var0);
      }
   }

   public static void aD(int var0, int var1) {
      for (Nd var3 : aEu) {
         var3.as(var0, var1);
      }
   }

   public static void RK() {
      long var0 = System.nanoTime();
      if (aEC == -1L) {
         aEC = var0;
      }

      long var2 = var0 - aEC;
      aED += (float)var2 / 1.0E9F;
      aEC = var0;
   }

   public static void RL() {
      int var0 = db.minecraft.UH();
      int var1 = db.minecraft.UI();
      GL30.glBindFramebuffer(36009, aEB.getId());
      GL30.glBlitFramebuffer(0, 0, var0, var1, 0, 0, var0, var1, 16640, 9728);
      GL30.glBindFramebuffer(36009, db.minecraft.Vv().getId());
   }
}
