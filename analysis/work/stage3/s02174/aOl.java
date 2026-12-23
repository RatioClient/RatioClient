package net.badlion.a;
import mc.*;

import mc.io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.realms.RealmsBridge;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

public class aOl implements Us {
   private ave minecraft;
   private Vx cTp;
   private VB cTq;
   public WC cTr;
   private VL rI;
   private XB cTs;
   private axu cTt = null;
   private Wr cTu = null;
   private Wm cTv;
   private aOW cTw;
   private aPH cTx;
   private aOL cTy;
   private aOG cTz;
   private aPn cTA = null;
   private Vy cTB;
   private VU cTC;
   private Yc qA;
   private Vw cTD;
   private Vu cTE;
   private aOU cTF;
   private aEl ctc;
   private VM cTG;
   private Ye bKL;
   private VV cTH;
   private XK cTI;
   private VA cTJ;
   private Vv cTK;
   private final bdg cTL = new bdg();
   private jy cTM = new jy("badlion.spray");
   private jy cTN = new jy("badlion.marker");
   private jy cTO = new jy("note.bass");
   private jy cTP = new jy("random.orb");
   private jy cTQ = new jy("random.levelup");
   private jy cTR = new jy("liquid.lavapop");

   public aOl(ave var1) {
      this.minecraft = var1;
      this.rI = new aPv(this.minecraft.L());
      this.cTs = new aQC(this.minecraft.getTimer());
      this.cTI = new aQB();
      this.cTK = new aPa();
   }

   @Override
   public boolean UC() {
      return this.minecraft.K();
   }

   @Override
   public File UE() {
      return this.minecraft.v;
   }

   @Override
   public int UF() {
      return this.minecraft.d;
   }

   @Override
   public int UG() {
      return this.minecraft.e;
   }

   @Override
   public int UH() {
      return this.minecraft.d;
   }

   @Override
   public int UI() {
      return this.minecraft.e;
   }

   @Override
   public int UJ() {
      return new avr(this.minecraft).a();
   }

   @Override
   public int UK() {
      return new avr(this.minecraft).b();
   }

   @Override
   public WC getGameSettings() {
      if (this.cTr == null) {
         this.cTr = new aQc(this.minecraft.t);
      }

      return this.cTr;
   }

   @Override
   public VL lT() {
      return this.rI;
   }

   @Override
   public void e(VL var1) {
      this.rI = var1;
      this.minecraft.setSession((avm)var1.adv());
   }

   @Override
   public int UL() {
      return ave.ai();
   }

   @Override
   public VB UM() {
      if (this.cTq == null) {
         this.cTq = new aPk(this.minecraft.P());
      }

      return this.cTq;
   }

   @Override
   public WM dG(String var1) {
      return new aQo(var1);
   }

   @Override
   public Vx UN() {
      if (this.cTp == null) {
         this.cTp = new aPc(this.minecraft.Q());
      }

      return this.cTp;
   }

   @Override
   public Vt UO() {
      if (this.cTw == null) {
         this.cTw = new aOW(this.minecraft.k);
      }

      return this.cTw;
   }

   @Override
   public UP UP() {
      return this.minecraft.h == null ? null : this.minecraft.h.getBadlionEntity();
   }

   @Override
   public UP UQ() {
      bpo var1 = this.minecraft.G();
      if (var1 == null) {
         return null;
      } else if (this.minecraft.h == null) {
         return null;
      } else {
         lf var2 = var1.ap().a(this.minecraft.h.aK());
         return var2 == null ? null : var2.getBadlionEntity();
      }
   }

   @Override
   public XB UR() {
      return this.cTs;
   }

   @Override
   public Wr US() {
      if (this.minecraft.m == null) {
         return null;
      } else {
         if (!this.minecraft.m.equals(this.cTt)) {
            this.cTt = this.minecraft.m;
            if (this.minecraft.m instanceof aPQ) {
               this.cTu = (Wr)this.minecraft.m;
            } else {
               this.cTu = new aPS(this.minecraft.m);
            }
         }

         return this.cTu;
      }
   }

   @Override
   public void k(Wr var1) {
      if (var1 == null) {
         this.minecraft.a(null);
      } else if (var1 instanceof aPQ) {
         this.minecraft.a((axu)var1);
      } else {
         this.minecraft.a(((aPS)var1).bJw());
      }
   }

   @Override
   public boolean isUnicode() {
      return this.minecraft.d();
   }

   @Override
   public Xw UU() {
      return this.minecraft.s == null ? null : new aQz(this.minecraft.s);
   }

   @Override
   public Wm UT() {
      if (this.cTv == null) {
         this.cTv = new aPN(this.minecraft.q);
      }

      return this.cTv;
   }

   public aPH bJc() {
      if (this.cTx == null) {
         this.cTx = new aPH(this.minecraft.ag());
      }

      return this.cTx;
   }

   public aOL bJd() {
      if (this.cTy == null) {
         this.cTy = new aOL(this.minecraft);
      }

      return this.cTy;
   }

   @Override
   public Vc UX() {
      if (this.cTz == null) {
         this.cTz = new aOG(this.minecraft);
      }

      return this.cTz;
   }

   @Override
   public VF UY() {
      if (this.minecraft.u() == null) {
         return null;
      } else {
         if (this.cTA == null || !this.minecraft.u().equals(this.cTA.bJn())) {
            this.cTA = new aPn(this.minecraft.u());
         }

         return this.cTA;
      }
   }

   @Override
   public Vy UZ() {
      if (this.cTB == null) {
         this.cTB = new aPd(this.minecraft.R());
      }

      return this.cTB;
   }

   @Override
   public VU Va() {
      if (this.cTC == null) {
         this.cTC = new aPz(this.minecraft.o);
      }

      return this.cTC;
   }

   @Override
   public String d(String var1, Object... var2) {
      return bnq.a(var1, var2);
   }

   @Override
   public boolean dH(String var1) {
      return bns.a.has(var1);
   }

   @Override
   public Yc kA() {
      return this.qA;
   }

   @Override
   public void Vb() {
      bdb var1 = this.minecraft.f;
      if (var1 == null) {
         this.qA = null;
      } else {
         this.qA = new aQG(var1);
         bF.onLoad(var1);
      }
   }

   @Override
   public Vw getRenderManager() {
      if (this.cTD == null) {
         this.cTD = new aPb(this.minecraft.af());
      }

      return this.cTD;
   }

   @Override
   public VT Vc() {
      throw new IllegalStateException("BlockRenderDispatcher not yet implemented in 1.8.9!");
   }

   @Override
   public long Vd() {
      return ave.J();
   }

   @Override
   public Vu Ve() {
      if (this.cTE == null) {
         this.cTE = new aOZ();
      }

      return this.cTE;
   }

   @Override
   public boolean Vf() {
      return this.minecraft.ac() instanceof wn;
   }

   @Override
   public void Vg() {
      this.minecraft.g.a();
   }

   @Override
   public void Vh() {
      this.minecraft.e();
   }

   @Override
   public void a(aAg var1) {
      try {
         bni var2 = this.minecraft.Q();
         if (var1.a(aAf.MODEL_BAKERY)) {
            this.minecraft.aP.a(var2);
         } else if (var1.a(aAf.TEXTURE_MAP)) {
            bot var3 = this.minecraft.aP.modelBakery;
            var3.j();
            var3.l();
            var3.f();
         }
      } catch (Exception var4) {
         LogManager.getLogger().error("Caught exception while reloading resources", var4);
         this.minecraft.e();
      }
   }

   @Override
   public void shutdown() {
      this.minecraft.m();
   }

   @Override
   public boolean Vi() {
      return this.minecraft.w;
   }

   @Override
   public UI Vj() {
      return this.minecraft.ac().getBadlionEntity();
   }

   @Override
   public void d(UI var1) {
      this.minecraft.a(((aOq)var1).bJe());
      afR var2 = db.getInstance().fC();
      if (var2.ayv()) {
         for (pk var4 : this.minecraft.f.f) {
            if (var4 instanceof ahX) {
               var4.H().b(10, ((aOq)var1).bJe().H().a(10));
               break;
            }
         }
      }
   }

   @Override
   public void Vk() {
      this.minecraft.g.m();
   }

   @Override
   public Vq Vl() {
      if (this.cTF == null) {
         this.cTF = new aOU();
      }

      return this.cTF;
   }

   @Override
   public void UD() {
      this.minecraft.q();
   }

   @Override
   public String Vm() {
      return this.minecraft.g.f().split("D:")[0];
   }

   @Override
   public File Vn() {
      return this.minecraft.ak;
   }

   @Override
   public int kY() {
      return Mouse.getX();
   }

   @Override
   public int kZ() {
      return Mouse.getY();
   }

   @Override
   public boolean cG(int var1) {
      return Mouse.isButtonDown(var1);
   }

   @Override
   public boolean isKeyDown(int var1) {
      if (var1 > 255) {
         return false;
      } else {
         return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : Keyboard.isKeyDown(var1);
      }
   }

   @Override
   public String getKeyName(int var1) {
      if (var1 < 0) {
         var1 += 100;
         if (var1 == 0) {
            return LC.b("Left Click");
         } else if (var1 == 1) {
            return LC.b("Right Click");
         } else {
            return var1 == 2 ? LC.b("Middle Click") : LC.b("Mouse {0}", var1 + 1);
         }
      } else if (var1 > 255) {
         return "Invalid Key";
      } else {
         String var2 = Keyboard.getKeyName(var1);
         String var3 = Xv.KEYNAME_TO_KEYCHAR.get(var2);
         return var3 == null ? var2 : var3;
      }
   }

   @Override
   public void dw(boolean var1) {
      Keyboard.enableRepeatEvents(var1);
   }

   @Override
   public void setCursorPosition(int var1, int var2) {
      Mouse.setCursorPosition(var1, var2);
   }

   @Override
   public int Vo() {
      return Mouse.getEventDWheel();
   }

   @Override
   public void dI(String var1) {
      try {
         Class var2 = Class.forName("java.awt.Desktop");
         Object var3 = var2.getMethod("getDesktop").invoke(null);
         var2.getMethod("browse", URI.class).invoke(var3, new URI(var1));
      } catch (Throwable var4) {
         LogManager.getLogger().info("Error:" + var4.getMessage());
      }
   }

   @Override
   public void b(URI var1) {
      try {
         Class var2 = Class.forName("java.awt.Desktop");
         Object var3 = var2.getMethod("getDesktop").invoke(null);
         var2.getMethod("browse", URI.class).invoke(var3, var1);
      } catch (Throwable var4) {
         LogManager.getLogger().info("Error:" + var4.getMessage());
      }
   }

   @Override
   public void k(File var1) {
      String var2 = var1.getAbsolutePath();
      if (XR.akk() == XR.a.OSX) {
         try {
            LogManager.getLogger().info(var2);
            Runtime.getRuntime().exec(new String[]{"/usr/bin/open", var2});
            return;
         } catch (IOException var8) {
            LogManager.getLogger().error("Couldn't open file", var8);
         }
      } else if (XR.akk() == XR.a.WINDOWS) {
         String var3 = String.format(Locale.ROOT, "cmd.exe /C start \"Open file\" \"%s\"", var2);

         try {
            Runtime.getRuntime().exec(var3);
            return;
         } catch (IOException var7) {
            LogManager.getLogger().error("Couldn't open file", var7);
         }
      }

      boolean var9 = false;

      try {
         Class var4 = Class.forName("java.awt.Desktop");
         Object var5 = var4.getMethod("getDesktop").invoke(null);
         var4.getMethod("browse", URI.class).invoke(var5, var1.toURI());
      } catch (Throwable var6) {
         LogManager.getLogger().error("Couldn't open link", var6);
         var9 = true;
      }

      if (var9) {
         LogManager.getLogger().info("Opening via system class!");
         Sys.openURL("file://" + var2);
      }
   }

   @Override
   public VM Vp() {
      if (this.cTG == null) {
         this.cTG = new aPw();
      }

      return this.cTG;
   }

   @Override
   public Yb Vq() {
      throw new UnsupportedOperationException("Templates are a 1.12+ feature");
   }

   @Override
   public Ye Vr() {
      if (this.bKL == null) {
         this.bKL = new aQJ();
      }

      return this.bKL;
   }

   @Override
   public boolean Vs() {
      return this.minecraft.V();
   }

   @Override
   public boolean Vt() {
      return this.minecraft.F();
   }

   @Override
   public boolean Vu() {
      return this.Vt() && this.minecraft.G().b();
   }

   @Override
   public void a(String var1, String var2, String var3, String var4, Xh var5) {
      this.minecraft.a(new awy(new aOm(this, var5), var1, "", var3, var4, 0));
   }

   @Override
   public VV Vv() {
      if (this.cTH == null) {
         this.cTH = new aPA(this.minecraft.b());
      }

      return this.cTH;
   }

   @Override
   public XK Vw() {
      return this.cTI;
   }

   @Override
   public void frameResize(int var1, int var2) {
      this.minecraft.frameResize(var1, var2);
   }

   @Override
   public void frameReset() {
      this.minecraft.frameReset();
   }

   @Override
   public void tick() {
      try {
         this.minecraft.s();
      } catch (Exception var2) {
      }
   }

   @Override
   public void cT(boolean var1) {
      this.minecraft.af = var1;
   }

   @Override
   public VA Vx() {
      if (this.cTJ == null) {
         this.cTJ = new aPi(this.minecraft.ab());
      }

      return this.cTJ;
   }

   @Override
   public void n(float var1, float var2, float var3) {
      this.minecraft.W().a(new bpf(this.cTM, 1.0F, 1.0F, var1, var2, var3));
   }

   @Override
   public void o(float var1, float var2, float var3) {
      this.minecraft.W().a(new bpf(this.cTN, 1.0F, 1.0F, var1, var2, var3));
   }

   @Override
   public void a(WJ var1, float var2) {
      UP var3 = db.minecraft.UP();
      bpf var4 = new bpf((jy)var1.getResourceLocation(), var2, 1.0F, (float)var3.lO(), (float)var3.lP(), (float)var3.lQ());
      this.minecraft.W().a(var4);
      if (asI.bXA) {
         asI.bXz.put(var1, var4);
         asI.bXA = false;
      }
   }

   @Override
   public void a(WJ var1, float var2, float var3, float var4, float var5, float var6) {
      bpf var7 = new bpf((jy)var1.getResourceLocation(), var2, var3, var4, var5, var6);
      this.minecraft.W().a(var7);
   }

   @Override
   public boolean b(WJ var1, float var2) {
      UP var3 = db.minecraft.UP();
      Object var4 = asI.bXz.getIfPresent(var1);
      Object var5 = null;
      if (var4 instanceof bpj) {
         var5 = (bpj)var4;
      } else {
         var5 = new bpf((jy)var1.getResourceLocation(), var2, 1.0F, (float)var3.lO(), (float)var3.lP(), (float)var3.lQ());
      }

      return this.minecraft.W().c((bpj)var5);
   }

   @Override
   public void c(WJ var1, float var2) {
      UP var3 = db.minecraft.UP();
      Object var4 = asI.bXz.getIfPresent(var1);
      Object var5 = null;
      if (var4 instanceof bpj) {
         var5 = (bpj)var4;

         try {
            asI.bXz.invalidate(var1);
         } catch (Exception var7) {
         }
      } else {
         var5 = new bpf((jy)var1.getResourceLocation(), var2, 1.0F, (float)var3.lO(), (float)var3.lP(), (float)var3.lQ());
      }

      this.minecraft.W().b((bpj)var5);
   }

   @Override
   public void a(net.badlion.clientcommon.util.ck var1, float var2) {
      jy var3 = null;
      switch (var1) {
         case BASS:
            var3 = this.cTO;
            break;
         case XP_ORB:
            var3 = this.cTP;
            break;
         case LAVADROP:
            var3 = this.cTR;
            break;
         case LVLUP:
            var3 = this.cTQ;
            break;
         case CREEPER_PRIMED:
            var3 = new jy("creeper.primed");
      }

      if (var3 != null) {
         this.minecraft.W().a(bpf.a(var3, var2));
      }
   }

   @Override
   public void q(Runnable var1) {
      if (this.minecraft.aJ()) {
         var1.run();
      } else {
         db.jp.m(var1);
      }
   }

   @Override
   public String Vy() {
      bcy var1 = this.minecraft.u();
      if (var1 != null && var1.a().g()) {
         bpo var2 = this.minecraft.G();
         if (var2 != null && !var2.b()) {
            return LC.b("Singleplayer");
         } else if (this.minecraft.al()) {
            return LC.b("Realms");
         } else {
            bde var3 = this.minecraft.D();
            if (var2 == null && (var3 == null || !var3.d())) {
               return var3 == null ? LC.b("Unknown") : var3.b;
            } else {
               return LC.b("LAN");
            }
         }
      } else {
         return LC.b("Not Connected");
      }
   }

   @Override
   public int Vz() {
      bcy var1 = this.minecraft.u();
      if (var1 != null && var1.a().g()) {
         bpo var2 = this.minecraft.G();
         if (var2 != null && !var2.b()) {
            return 1;
         } else if (this.minecraft.al()) {
            return 0;
         } else {
            bde var3 = this.minecraft.D();
            if (var2 == null && (var3 == null || !var3.d())) {
               try {
                  this.cTL.a(var3);
               } catch (UnknownHostException var5) {
                  var5.printStackTrace();
               }

               int var4 = Integer.parseInt(a.a(var3.c).split("/")[0]);
               return var3 == null ? 0 : var4;
            } else {
               return 0;
            }
         }
      } else {
         return 0;
      }
   }

   @Override
   public void dx(boolean var1) {
   }

   @Override
   public boolean isMainThread() {
      return this.minecraft.aJ();
   }

   @Override
   public VC a(XX var1, Yc var2, Xk var3) {
      return new aPl(this.minecraft.ae().a(((aQE)var1).bJL(), ((aQG)var2).bJN(), ((aQt)var3).bJG()));
   }

   @Override
   public Vv VA() {
      return this.cTK;
   }

   @Override
   public void a(String var1, String var2, Object var3, aJs var4, aJt var5, aJr var6, boolean var7, boolean var8, boolean var9) {
      ave var10 = ave.A();
      boolean var11 = var4 == aJs.HARDCORE;
      long var12 = new Random().nextLong();
      String var14 = var2;
      if (!StringUtils.isEmpty(var2)) {
         try {
            long var15 = Long.parseLong(var14);
            if (var15 != 0L) {
               var12 = var15;
            }
         } catch (NumberFormatException var17) {
            var12 = var2.hashCode();
         }
      }

      adp.a var18 = var4 == aJs.HARDCORE ? adp.a.b : adp.a.valueOf(var4.name());
      adp var16 = new adp(var12, var18, var7, var4 == aJs.HARDCORE, adr.a(var5.getMcName()));
      var16.a(var3 == null ? var1 : (String)var3);
      if (var8 && !var11) {
         var16.a();
      }

      if (var9 && !var11) {
         var16.b();
      }

      var10.a(null);
      var10.a(this.dJ(var1), var1.trim(), var16);
   }

   @Override
   public String dJ(String var1) {
      String var2 = var1.trim();

      for (char var6 : f.a) {
         var2 = var2.replace(var6, '_');
      }

      if (StringUtils.isEmpty(var2)) {
         var2 = "World";
      }

      return axb.a(ave.A().f(), var2);
   }

   @Override
   public void VB() {
      ave var1 = ave.A();
      boolean var2 = var1.E();
      boolean var3 = var1.al();
      var1.f.H();
      var1.a(null);
      if (var2) {
         var1.a(new aPT(yQ.Aj()));
      } else if (var3) {
         RealmsBridge var4 = new RealmsBridge();
         var4.switchToRealms(new aPT(yQ.Aj()));
      } else {
         var1.a(new aPT(pJ.class));
      }
   }

   @Override
   public boolean VC() {
      return false;
   }

   @Override
   public void cH(int var1) {
      this.minecraft.c.a(this.minecraft.h.bk.d, var1, 0, 0, this.minecraft.h);
   }

   @Override
   public void b(String var1, byte[] var2) {
      bcy var3 = this.minecraft.u();
      if (var3 != null) {
         em var4 = new em(Unpooled.buffer());
         var4.writeBytes(var2);
         var3.a(new im(var1, var4));
      }
   }

   @Override
   public void k(String var1, String var2) {
      this.b(var1, var2.getBytes(StandardCharsets.UTF_8));
   }

   @Override
   public UL VD() {
      return null;
   }

   @Override
   public Vp<axu> VE() {
      return this.minecraft.getLoadingScreenManager();
   }

   @Override
   public void VF() {
      this.minecraft.W().a(bpf.a(new jy("gui.button.press"), 1.0F));
   }

   @Override
   public Collection<UJ> VG() {
      ArrayList var1 = new ArrayList();

      for (List[] var5 : this.minecraft.j.c) {
         for (List var9 : var5) {
            for (int var10 = 0; var10 < var9.size(); var10++) {
               beb var11 = (beb)var9.get(var10);
               if (var11 != null) {
                  var1.add(var11.getBadlionEntity());
               }
            }
         }
      }

      return var1;
   }

   @Override
   public boolean VH() {
      return this.minecraft.c.l() == adp.a.b;
   }

   @Override
   public int VI() {
      return this.minecraft.u.a;
   }

   @Override
   public int VJ() {
      return this.minecraft.u.b;
   }

   @Override
   public int getProtocolVersion() {
      return 47;
   }

   @Override
   public String getVersionName() {
      return "1.8.9";
   }

   @Override
   public InetSocketAddress j(String var1, int var2) {
      return null;
   }

   @Override
   public String VK() {
      bpo var1 = this.minecraft.G();
      return var1 == null ? null : var1.U();
   }

   @Override
   public VI VL() {
      bda var1 = this.minecraft.c;
      return var1 == null ? null : var1.badlionController;
   }

   @Override
   public UC VM() {
      throw new IllegalStateException("Datapack manager is not implemented in this version.");
   }

   @Override
   public void dK(String var1) {
      Display.setTitle(var1);
   }

   @Override
   public String[] VN() {
      try {
         DisplayMode[] var1 = Display.getAvailableDisplayModes();
         String[] var2 = new String[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            var2[var3] = var1[var3].toString();
         }

         return var2;
      } catch (Exception var4) {
         var4.printStackTrace();
         return new String[]{"Unknown"};
      }
   }

   @Override
   public String VO() {
      return Display.getDisplayMode().toString();
   }

   @Override
   public boolean dL(String var1) {
      return false;
   }

   @Override
   public void VP() {
   }

   @Override
   public void VQ() {
      if (this.minecraft.m != null) {
         avr var1 = new avr(this.minecraft);
         this.minecraft.m.a(this.minecraft, var1.a(), var1.b());
      }
   }

   @Override
   public boolean VR() {
      return this.minecraft.g.l.isEmpty();
   }

   @NotNull
   @Override
   public int[] VS() {
      return new int[0];
   }

   @Override
   public void aQ(int var1, int var2) {
   }

   @Override
   public void a(@Nullable Xl var1, @Nullable Xl var2, int var3, int var4, int var5) {
      String var7 = null;
      String var6;
      if (var1 != null) {
         var6 = var1.ajq();
      } else {
         var6 = "";
      }

      if (var2 != null) {
         var7 = var2.ajq();
      }

      this.minecraft.q.a(var6, var7, var3, var4, var5);
   }

   @Override
   public int k(WJ var1) {
      return 0;
   }

   @Override
   public XU e(UI var1) {
      return null;
   }

   @Override
   public void a(Yf var1, int var2) {
   }

   @Override
   public void a(XU var1, @Nullable float[] var2) {
   }

   @Override
   public float VT() {
      return this.minecraft.getTimer().c;
   }

   @Override
   public int VU() {
      int var1 = 0;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 2; var3++) {
            var1 += this.minecraft.j.c[var2][var3].size();
         }
      }

      return var1;
   }

   @Override
   public List<String> VV() {
      return this.minecraft.W().e.a.keySet().stream().<String>map(jy::a).collect(Collectors.toList());
   }

   @Override
   public Optional<Xk> VW() {
      return Optional.empty();
   }

   @Override
   public List<asO.a> a(int var1, Vg var2, boolean var3) {
      return ack.a((zx)var2.aaV())
         .entrySet()
         .stream()
         .map(var0 -> new asO.a(new aOF(aci.c((Integer)var0.getKey())), (Integer)var0.getValue()))
         .collect(Collectors.toList());
   }

   @Override
   public WB VX() {
      bpo var1 = this.minecraft.G();
      return var1 != null ? aQb.cWp : null;
   }
}
