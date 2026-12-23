package net.badlion.a;
import mc.*;

import java.io.File;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Us {
   boolean UC();

   void UD();

   File UE();

   int UF();

   int UG();

   int UH();

   int UI();

   int UJ();

   int UK();

   @aBP
   WC getGameSettings();

   VL lT();

   void e(VL var1);

   int UL();

   VB UM();

   WM dG(String var1);

   Vx UN();

   Vt UO();

   UP UP();

   UP UQ();

   XB UR();

   @Nullable
   Wr US();

   void k(Wr var1);

   Wm UT();

   Xw UU();

   boolean isUnicode();

   Wd UV();

   Vf UW();

   Vc UX();

   VF UY();

   Vy UZ();

   VU Va();

   String d(String var1, Object... var2);

   boolean dH(String var1);

   Yc kA();

   void Vb();

   @aBP
   Vw getRenderManager();

   VT Vc();

   long Vd();

   Vu Ve();

   boolean Vf();

   void Vg();

   void Vh();

   void a(aAg var1);

   void shutdown();

   boolean Vi();

   UI Vj();

   void d(UI var1);

   void Vk();

   Vq Vl();

   String Vm();

   File Vn();

   int kY();

   int kZ();

   boolean cG(int var1);

   boolean isKeyDown(int var1);

   String getKeyName(int var1);

   void dw(boolean var1);

   void setCursorPosition(int var1, int var2);

   int Vo();

   void dI(String var1);

   void b(URI var1);

   void k(File var1);

   VM Vp();

   Yb Vq();

   Ye Vr();

   boolean Vs();

   boolean Vt();

   boolean Vu();

   void a(String var1, String var2, String var3, String var4, Xh var5);

   VV Vv();

   XK Vw();

   void frameResize(int var1, int var2);

   void frameReset();

   void tick();

   void cT(boolean var1);

   VA Vx();

   void n(float var1, float var2, float var3);

   void o(float var1, float var2, float var3);

   void a(WJ var1, float var2);

   void a(WJ var1, float var2, float var3, float var4, float var5, float var6);

   boolean b(WJ var1, float var2);

   void c(WJ var1, float var2);

   void a(net.badlion.clientcommon.util.ck var1, float var2);

   void q(Runnable var1);

   String Vy();

   int Vz();

   void dx(boolean var1);

   @aBP
   boolean isMainThread();

   VC a(XX var1, Yc var2, Xk var3);

   Vv VA();

   void a(String var1, String var2, Object var3, aJs var4, aJt var5, aJr var6, boolean var7, boolean var8, boolean var9);

   String dJ(String var1);

   void VB();

   boolean VC();

   void cH(int var1);

   void b(String var1, byte[] var2);

   void k(String var1, String var2);

   UL VD();

   Vp VE();

   void VF();

   Collection<UJ> VG();

   boolean VH();

   int VI();

   int VJ();

   int getProtocolVersion();

   String getVersionName();

   InetSocketAddress j(String var1, int var2);

   String VK();

   VI VL();

   UC VM();

   void dK(String var1);

   String[] VN();

   String VO();

   boolean dL(String var1);

   void VP();

   void VQ();

   boolean VR();

   @NotNull
   int[] VS();

   void aQ(int var1, int var2);

   void a(@Nullable Xl var1, @Nullable Xl var2, int var3, int var4, int var5);

   int k(WJ var1);

   XU e(UI var1);

   void a(Yf var1, int var2);

   void a(XU var1, @Nullable float[] var2);

   float VT();

   int VU();

   List<String> VV();

   Optional<Xk> VW();

   List<asO.a> a(int var1, Vg var2, boolean var3);

   WB VX();

   default int VY() {
      return 0;
   }
}
