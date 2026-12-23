package net.badlion.clientcommon.manager.buffer;
import mc.*;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.aBP;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

@aBP
public class AsyncGLThread implements Executor {
   private static int threadId = 1;
   private final Executor thread = Executors.newSingleThreadExecutor(var1 -> new Thread(() -> {
      this.asyncGlWindowAssigned = false;

      try {
         var1.run();
      } finally {
         if (this.asyncGlWindowAssigned && this.asyncGlWindow != 0L) {
            db.jh.adR();
         }
      }
   }, "AsyncGlThread-" + threadId++));
   private volatile long asyncGlWindow = 0L;
   private boolean asyncGlWindowAssigned = false;

   public void ensureBackgroundGlWindowCreated() {
      if (this.asyncGlWindow == 0L) {
         this.asyncGlWindow = db.jh.adQ();
      }
   }

   @Override
   public void execute(@NotNull Runnable var1) {
      this.ensureBackgroundGlWindowCreated();
      this.thread.execute(() -> {
         this.ensureGlContextCreated();
         var1.run();
      });
   }

   private void ensureGlContextCreated() {
      if (this.asyncGlWindow == 0L) {
         throw new IllegalStateException("Async gl window not created!");
      } else if (!this.asyncGlWindowAssigned) {
         db.jh.p(this.asyncGlWindow);
         glBindVertexArray(glGenVertexArrays());
         this.asyncGlWindowAssigned = true;
      }
   }

   public static int glGenBuffers() {
      return GL15.glGenBuffers();
   }

   public static void glBindBuffer(int var0, int var1) {
      GL15.glBindBuffer(var0, var1);
   }

   public static void glBufferData(int var0, long var1, int var3) {
      GL15.glBufferData(var0, var1, var3);
   }

   public static void glBufferSubData(int var0, ByteBuffer var1) {
      GL15.glBufferSubData(var0, 0L, var1);
   }

   public static void finish() {
      GL11.glFinish();
   }

   public static void glBindVertexArray(int var0) {
      GL30.glBindVertexArray(var0);
   }

   public static int glGenVertexArrays() {
      return GL30.glGenVertexArrays();
   }
}
