package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.SystemUtils;
import org.joml.Matrix4f;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.GLSync;
import org.lwjgl.util.glu.Project;

public class aPD implements VY {
   private final Map<Long, GLSync> cVH = new HashMap<>();

   @Override
   public void adS() {
      bfl.c();
   }

   @Override
   public void adT() {
      bfl.d();
   }

   @Override
   public void i(int var1, float var2) {
      bfl.a(var1, var2);
   }

   @Override
   public boolean adU() {
      return bfl.b.b;
   }

   @Override
   public void adV() {
      bfl.e();
   }

   @Override
   public void adW() {
      bfl.f();
   }

   @Override
   public void adX() {
      bfl.i();
   }

   @Override
   public void adY() {
      bfl.j();
   }

   @Override
   public void dd(int var1) {
      bfl.c(var1);
   }

   @Override
   public void dM(boolean var1) {
      bfl.a(var1);
   }

   @Override
   public void adZ() {
      bfl.l();
   }

   @Override
   public void aea() {
      bfl.k();
   }

   @Override
   public void aW(int var1, int var2) {
      bfl.b(var1, var2);
   }

   @Override
   public void n(int var1, int var2, int var3, int var4) {
      bfl.a(var1, var2, var3, var4);
   }

   @Override
   public void aeb() {
      bfl.m();
   }

   @Override
   public void aec() {
      bfl.n();
   }

   @Override
   public boolean adC() {
      return bfl.g.a.b;
   }

   @Override
   public VR aed() {
      return VR.fromCapabilityId(bfl.g.b);
   }

   @Override
   public float aee() {
      return bfl.g.d;
   }

   @Override
   public float aef() {
      return bfl.g.e;
   }

   @Override
   public float aeg() {
      return bfl.g.c;
   }

   @Override
   public int aeh() {
      return net.badlion.clientcommon.util.V.RGBA.asFormat(VQ.adG(), VQ.adD(), VQ.adE(), VQ.adF());
   }

   @Override
   public void aei() {
      bfl.o();
   }

   @Override
   public void aej() {
      bfl.p();
   }

   @Override
   public void de(int var1) {
      bfl.e(var1);
   }

   @Override
   public void aek() {
      bfl.q();
   }

   @Override
   public void ael() {
      bfl.r();
   }

   @Override
   public void L(float var1, float var2) {
      bfl.a(var1, var2);
   }

   @Override
   public void aem() {
      bfl.w();
   }

   @Override
   public void aen() {
      bfl.x();
   }

   @Override
   public void df(int var1) {
      bfl.h(var1);
   }

   @Override
   public void cw(int var1) {
      bfl.i(var1);
   }

   @Override
   public void aeo() {
      bfl.B();
   }

   @Override
   public void aep() {
      bfl.C();
   }

   @Override
   public void color(float var1, float var2, float var3, float var4) {
      bfl.c(var1, var2, var3, var4);
   }

   @Override
   public void q(float var1, float var2, float var3) {
      bfl.c(var1, var2, var3);
   }

   @Override
   public void b(boolean var1, boolean var2, boolean var3, boolean var4) {
      bfl.a(var1, var2, var3, var4);
   }

   @Override
   public void z(float var1, float var2, float var3, float var4) {
      bfl.a(var1, var2, var3, var4);
   }

   @Override
   public void aeq() {
      bfl.G();
   }

   @Override
   public void matrixMode(int var1) {
      bfl.n(var1);
   }

   @Override
   public void aer() {
      bfl.D();
   }

   @Override
   public void c(double var1, double var3, double var5, double var7, double var9, double var11) {
      bfl.a(var1, var3, var5, var7, var9, var11);
   }

   @Override
   public void viewport(int var1, int var2, int var3, int var4) {
      bfl.b(var1, var2, var3, var4);
   }

   @Override
   public void aes() {
      bfl.E();
   }

   @Override
   public void aet() {
      bfl.F();
   }

   @Override
   public void A(float var1, float var2, float var3, float var4) {
      bfl.b(var1, var2, var3, var4);
   }

   @Override
   public void r(float var1, float var2, float var3) {
      bfl.a(var1, var2, var3);
   }

   @Override
   public void y(double var1, double var3, double var5) {
      bfl.a(var1, var3, var5);
   }

   @Override
   public void s(float var1, float var2, float var3) {
      bfl.b(var1, var2, var3);
   }

   @Override
   public void z(double var1, double var3, double var5) {
      bfl.b(var1, var3, var5);
   }

   @Override
   public void b(Vector3dc var1) {
      bfl.b(var1.x(), var1.y(), var1.z());
   }

   @Override
   public void o(int var1, int var2, int var3, int var4) {
      bqs.c(var1, var2, var3, var4);
   }

   @Override
   public boolean aeu() {
      return bqs.b();
   }

   @Override
   public void aev() {
      avc.b();
   }

   @Override
   public void aew() {
      avc.a();
   }

   @Override
   public void aex() {
      avc.c();
   }

   @Override
   public void dg(int var1) {
      bfl.j(var1);
   }

   @Override
   public boolean aey() {
      return GLContext.getCapabilities().OpenGL15;
   }

   @Override
   public boolean aez() {
      return GLContext.getCapabilities().OpenGL21;
   }

   @Override
   public boolean aeA() {
      return GLContext.getCapabilities().OpenGL30;
   }

   @Override
   public boolean aeB() {
      return GLContext.getCapabilities().OpenGL31;
   }

   @Override
   public boolean aeC() {
      return GLContext.getCapabilities().OpenGL32;
   }

   @Override
   public boolean aeD() {
      return GLContext.getCapabilities().OpenGL33;
   }

   @Override
   public boolean aeE() {
      return GLContext.getCapabilities().OpenGL40;
   }

   @Override
   public boolean aeF() {
      return GLContext.getCapabilities().OpenGL43;
   }

   @Override
   public boolean aeG() {
      return GLContext.getCapabilities().OpenGL45;
   }

   @Override
   public boolean aeH() {
      return GLContext.getCapabilities().GL_ARB_framebuffer_object;
   }

   @Override
   public void e(int var1, IntBuffer var2) {
      GL11.glGetInteger(var1, var2);
   }

   @Override
   public void g(int var1, FloatBuffer var2) {
      GL11.glGetFloat(var1, var2);
   }

   @Override
   public void clear(int var1) {
      bfl.m(var1);
   }

   @Override
   public int aeI() {
      return 0;
   }

   @Override
   public int aeJ() {
      return 0;
   }

   @Override
   public int aeK() {
      return 0;
   }

   @Override
   public int aeL() {
      return 0;
   }

   @Override
   public int aeM() {
      return db.minecraft.Vv().getId();
   }

   @Override
   public int aeN() {
      return db.minecraft.Vv().getId();
   }

   @Override
   public void aeO() {
      db.minecraft.Vv().dL(false);
   }

   @Override
   public void ci(float var1) {
      GL11.glLineWidth(var1);
   }

   @Override
   public void dh(int var1) {
      bfl.g(var1);
   }

   @Override
   public void c(FloatBuffer var1) {
      GL11.glLoadMatrix(var1);
   }

   @Override
   public int aeP() {
      return bfl.getBoundTexture();
   }

   @Override
   public void c(Matrix4f var1) {
   }

   @Override
   public void b(Matrix4f var1) {
   }

   @Override
   public void gluPerspective(float var1, float var2, float var3, float var4) {
      Project.gluPerspective(var1, var2, var3, var4);
   }

   @Override
   public void aeQ() {
   }

   @Override
   public void aeR() {
   }

   @Override
   public long aX(int var1, int var2) {
      GLSync var3 = GL32.glFenceSync(var1, var2);
      long var4 = var3.getPointer();
      this.cVH.put(var4, var3);
      return var4;
   }

   @Override
   public void a(long var1, int var3, long var4) {
      GLSync var6 = this.cVH.get(var1);
      if (var6 != null) {
         GL32.glClientWaitSync(var6, var3, var4);
      }
   }

   @Override
   public void q(long var1) {
      GLSync var3 = this.cVH.remove(var1);
      if (var3 != null) {
         GL32.glDeleteSync(var3);
      }
   }

   @Override
   public boolean aeS() {
      return !SystemUtils.IS_OS_MAC && !SystemUtils.IS_OS_MAC_OSX
         ? GLContext.getCapabilities().GL_ARB_vertex_array_object
         : GLContext.getCapabilities().GL_APPLE_vertex_array_object;
   }

   @Override
   public String aeT() {
      return null;
   }

   @Override
   public boolean aeU() {
      return GLContext.getCapabilities().GL_ARB_sync;
   }

   @Override
   public boolean aeV() {
      return GLContext.getCapabilities().GL_ARB_copy_buffer;
   }

   @Override
   public void a(Wj var1) {
      if (var1.afg()) {
         var1.aMj = bfl.e.a.b;
      }

      if (var1.afh()) {
         bfl.b var2 = bfl.e;
         var1.aMk = var2.b;
         var1.aMl = var2.c;
         var1.aMm = var2.d;
         var1.aMn = var2.e;
      }

      if (var1.afi()) {
         var1.aMo = bfl.f.b;
      }

      if (var1.afj()) {
         var1.aMp = bfl.f.a.b;
      }

      if (var1.afl()) {
         var1.aMu = bfl.f.c;
      }

      if (var1.afk()) {
         bfl.g var3 = bfl.s;
         var1.aMq = var3.a;
         var1.aMr = var3.b;
         var1.aMs = var3.c;
         var1.aMt = var3.d;
      }

      if (var1.afm()) {
         var1.aMv = bfl.a.a.b;
      }

      if (var1.afn()) {
         var1.aMw = bfl.b.b;
      }
   }

   @Override
   public Object aY(int var1, int var2) {
      return GL32.glFenceSync(var1, var2);
   }

   @Override
   public int a(Object var1, int var2, long var3) {
      return GL32.glClientWaitSync((GLSync)var1, var2, var3);
   }
}
