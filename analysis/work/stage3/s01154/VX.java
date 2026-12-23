package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.clientcommon.util.Pair;

public interface VX {
   @Deprecated
   void glGetFloat(int var1, FloatBuffer var2);

   void glUniformMatrix4(int var1, boolean var2, FloatBuffer var3);

   void f(int var1, FloatBuffer var2);

   void a(int var1, int var2, FloatBuffer var3);

   void a(int var1, int[] var2, int var3, ByteBuffer var4);

   void glDrawElementsBaseVertex(int var1, int var2, int var3, long var4, int var6);

   void a(int var1, IntBuffer var2, int var3, ByteBuffer var4, IntBuffer var5);

   Pair<Integer, Integer> dc(int var1);

   void a(Object var1, float var2, float var3, float var4);

   void g(int var1, String var2);

   void glBindVertexArrayAPPLE(int var1);

   int glGenVertexArraysAPPLE();

   boolean glIsVertexArrayAPPLE(int var1);

   void glDeleteVertexArraysAPPLE(int var1);

   void glDrawElements(int var1, int var2, int var3, long var4);

   long adQ();

   void p(long var1);

   void adR();
}
