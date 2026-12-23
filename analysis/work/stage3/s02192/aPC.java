package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.clientcommon.util.Pair;
import org.lwjgl.opengl.APPLEVertexArrayObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class aPC implements VX {
   @Override
   public void glGetFloat(int var1, FloatBuffer var2) {
      GL11.glGetFloat(var1, var2);
   }

   @Override
   public void glUniformMatrix4(int var1, boolean var2, FloatBuffer var3) {
      GL20.glUniformMatrix4(var1, var2, var3);
   }

   @Override
   public void f(int var1, FloatBuffer var2) {
      GL20.glUniform4(var1, var2);
   }

   @Override
   public void a(int var1, int var2, FloatBuffer var3) {
      GL11.glTexParameter(var1, var2, var3);
   }

   @Override
   public void a(int var1, int[] var2, int var3, ByteBuffer var4) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void glDrawElementsBaseVertex(int var1, int var2, int var3, long var4, int var6) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void a(int var1, IntBuffer var2, int var3, ByteBuffer var4, IntBuffer var5) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Pair<Integer, Integer> dc(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void a(Object var1, float var2, float var3, float var4) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void g(int var1, String var2) {
      GL20.glShaderSource(var1, var2);
   }

   @Override
   public void glBindVertexArrayAPPLE(int var1) {
      APPLEVertexArrayObject.glBindVertexArrayAPPLE(var1);
   }

   @Override
   public int glGenVertexArraysAPPLE() {
      return APPLEVertexArrayObject.glGenVertexArraysAPPLE();
   }

   @Override
   public boolean glIsVertexArrayAPPLE(int var1) {
      return APPLEVertexArrayObject.glIsVertexArrayAPPLE(var1);
   }

   @Override
   public void glDeleteVertexArraysAPPLE(int var1) {
      APPLEVertexArrayObject.glDeleteVertexArraysAPPLE(var1);
   }

   @Override
   public void glDrawElements(int var1, int var2, int var3, long var4) {
      GL11.glDrawElements(var1, var2, var3, var4);
   }

   @Override
   public long adQ() {
      return 0L;
   }

   @Override
   public void p(long var1) {
   }

   @Override
   public void adR() {
   }
}
