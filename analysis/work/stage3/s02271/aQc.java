package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.lwjgl.opengl.Display;

public class aQc implements WC {
   private final avh cWq;
   private final WD cWr;
   private final WD cWs;
   private final WD cWt;
   private final WD cWu;
   private final WD cWv;
   private final WD cWw;
   private final WD cWx;
   private final WD[] cWy;
   private final WD cWz;
   private final WD cWA;
   private final WD cWB;
   private final WD cWC;
   private final WD cWD;
   private final WD cWE;
   private final WD cWF;
   private final WD cWG;
   private final WD cWH;
   private final WD cWI;
   private final WD cWJ;
   private final WD cWK;
   private final WD cWL;
   private final WD cWM;
   private final WD cWN;
   private final WD cWO;
   private final WD cWP;
   private final Collection<WD> cWQ;
   private boolean cWR = false;
   private boolean cWS = false;
   private boolean ofRenderRegions = false;
   private boolean cWT = false;
   private boolean cWU = false;

   public aQc(avh var1) {
      this.cWq = var1;
      this.cWr = this.cWq.Y.getBadlionKeyBinding();
      this.cWs = this.cWq.Z.getBadlionKeyBinding();
      this.cWt = this.cWq.aa.getBadlionKeyBinding();
      this.cWu = this.cWq.ab.getBadlionKeyBinding();
      this.cWv = this.cWq.ac.getBadlionKeyBinding();
      this.cWw = this.cWq.ad.getBadlionKeyBinding();
      this.cWx = this.cWq.ae.getBadlionKeyBinding();
      this.cWz = this.cWq.af.getBadlionKeyBinding();
      this.cWA = this.cWq.ag.getBadlionKeyBinding();
      this.cWB = this.cWq.ah.getBadlionKeyBinding();
      this.cWC = this.cWq.ai.getBadlionKeyBinding();
      this.cWD = this.cWq.aj.getBadlionKeyBinding();
      this.cWE = this.cWq.ak.getBadlionKeyBinding();
      this.cWF = this.cWq.al.getBadlionKeyBinding();
      this.cWG = this.cWq.am.getBadlionKeyBinding();
      this.cWH = this.cWq.an.getBadlionKeyBinding();
      this.cWI = this.cWq.ao.getBadlionKeyBinding();
      this.cWJ = this.cWq.ap.getBadlionKeyBinding();
      this.cWK = this.cWq.aq.getBadlionKeyBinding();
      this.cWL = this.cWq.ar.getBadlionKeyBinding();
      this.cWM = this.cWq.as.getBadlionKeyBinding();
      this.cWO = this.cWq.at.getBadlionKeyBinding();
      this.cWN = this.cWq.au.getBadlionKeyBinding();
      this.cWP = this.cWq.av.getBadlionKeyBinding();
      this.cWy = new aQh[var1.aw.length];
      int var2 = 0;

      for (avb var6 : var1.aw) {
         this.cWy[var2] = var6.getBadlionKeyBinding();
         var2++;
      }

      this.cWQ = new ArrayList<>();

      for (avb var10 : var1.ax) {
         this.cWQ.add(var10.getBadlionKeyBinding());
      }
   }

   @Override
   public void ago() {
      this.cWq.b();
   }

   @Override
   public int agp() {
      return this.cWq.g;
   }

   @Override
   public void ds(int var1) {
      this.cWq.a(avh.a.i, (float)var1);
   }

   @Override
   public int agq() {
      return this.cWq.c;
   }

   @Override
   public void dt(int var1) {
      this.cWq.c = var1;
   }

   @Override
   public int agr() {
      return 0;
   }

   @Override
   public void du(int var1) {
   }

   @Override
   public boolean ags() {
      return this.cWq.e;
   }

   @Override
   public void dS(boolean var1) {
      this.cWq.e = var1;
   }

   @Override
   public boolean agt() {
      return this.cWq.i;
   }

   @Override
   public boolean agu() {
      return false;
   }

   @Override
   public void dT(boolean var1) {
      this.cWq.i = var1;
   }

   @Override
   public List<String> agv() {
      return this.cWq.k;
   }

   @Override
   public void F(List<String> var1) {
      this.cWq.k = var1;
   }

   @Override
   public List<String> agw() {
      return this.cWq.l;
   }

   @Override
   public void G(List<String> var1) {
      this.cWq.l = var1;
   }

   @Override
   public boolean agx() {
      return this.cWq.n;
   }

   @Override
   public void dU(boolean var1) {
      this.cWq.n = var1;
   }

   @Override
   public boolean agy() {
      return this.cWq.o;
   }

   @Override
   public void dV(boolean var1) {
      this.cWq.o = var1;
   }

   @Override
   public boolean agz() {
      return this.cWq.p;
   }

   @Override
   public void dW(boolean var1) {
      this.cWq.p = var1;
   }

   @Override
   public float agA() {
      return this.cWq.q;
   }

   @Override
   public void cm(float var1) {
      this.cWq.q = var1;
   }

   @Override
   public boolean agB() {
      return this.cWq.D;
   }

   @Override
   public void dX(boolean var1) {
      this.cWq.D = var1;
   }

   @Override
   public float agC() {
      return this.cWq.E;
   }

   @Override
   public void cn(float var1) {
      this.cWq.E = var1;
   }

   @Override
   public float agD() {
      return this.cWq.F;
   }

   @Override
   public void co(float var1) {
      this.cWq.F = var1;
   }

   @Override
   public float agE() {
      return this.cWq.G;
   }

   @Override
   public void cp(float var1) {
      this.cWq.G = var1;
   }

   @Override
   public float agF() {
      return this.cWq.H;
   }

   @Override
   public void cq(float var1) {
      this.cWq.H = var1;
   }

   @Override
   public WD agG() {
      return this.cWr;
   }

   @Override
   public WD agH() {
      return this.cWs;
   }

   @Override
   public WD agI() {
      return this.cWt;
   }

   @Override
   public WD agJ() {
      return this.cWu;
   }

   @Override
   public WD agK() {
      return this.cWv;
   }

   @Override
   public WD agL() {
      return this.cWw;
   }

   @Override
   public WD agM() {
      return this.cWx;
   }

   @Override
   public WD[] agN() {
      return this.cWy;
   }

   @Override
   public WD agO() {
      return this.cWz;
   }

   @Override
   public WD agP() {
      return this.cWA;
   }

   @Override
   public WD agQ() {
      return this.cWB;
   }

   @Override
   public WD agR() {
      return this.cWC;
   }

   @Override
   public WD agS() {
      return this.cWD;
   }

   @Override
   public WD agT() {
      return this.cWE;
   }

   @Override
   public WD agU() {
      return this.cWF;
   }

   @Override
   public WD agV() {
      return this.cWG;
   }

   @Override
   public WD agW() {
      return this.cWH;
   }

   @Override
   public WD agX() {
      return this.cWI;
   }

   @Override
   public WD agY() {
      return this.cWJ;
   }

   @Override
   public WD agZ() {
      return this.cWK;
   }

   @Override
   public WD aha() {
      return this.cWL;
   }

   @Override
   public WD ahb() {
      return this.cWM;
   }

   @Override
   public WD ahc() {
      return this.cWN;
   }

   @Override
   public WD ahd() {
      return this.cWP;
   }

   @Override
   public WD ahe() {
      return this.cWO;
   }

   @Override
   public void a(WD var1, int var2, boolean var3) {
      var1.n(var2, var3);
      this.ago();
      avb.b();
   }

   @Override
   public void b(WD var1) {
      qk var2 = new qk(LC.b("Resetting Keybinds"), LC.b("Are you sure you want to reset your keybind?"), LC.b("Yes"), LC.b("No"), new aQd(this, var1));
      db.getInstance().fI().a(var2, true);
   }

   @Override
   public void y(Object var1) {
      this.d(var1, true);
   }

   @Override
   public void d(Object var1, boolean var2) {
      avb var3 = (avb)var1;
      if (var2) {
         qk var4 = new qk(LC.b("Resetting Keybinds"), LC.b("Are you sure you want to reset your keybind?"), LC.b("Yes"), LC.b("No"), new aQe(this, var3));
         db.getInstance().fI().a(var4, true);
      } else {
         ave.A().t.a(var3, var3.h());
         avb.b();
      }
   }

   @Override
   public void md() {
      qk var1 = new qk(
         LC.b("Resetting Keybinds"), LC.b("Are you sure you want to reset all your controls?"), LC.b("Yes"), LC.b("No"), qk.a.DELETE, new aQf(this)
      );
      db.getInstance().fI().a(var1, true);
   }

   @Override
   public boolean isHideGUI() {
      return this.cWq.aA;
   }

   @Override
   public void dY(boolean var1) {
      this.cWq.aA = var1;
   }

   @Override
   public int ahf() {
      return this.cWq.aB;
   }

   @Override
   public void dv(int var1) {
      this.cWq.aB = var1;
   }

   @Override
   public boolean ahg() {
      return this.cWq.aC;
   }

   @Override
   public void dZ(boolean var1) {
      this.cWq.aC = var1;
   }

   @Override
   public boolean ahh() {
      return this.cWq.aD;
   }

   @Override
   public void ea(boolean var1) {
      this.cWq.aD = var1;
   }

   @Override
   public boolean ahi() {
      return this.cWq.aE;
   }

   @Override
   public void eb(boolean var1) {
      this.cWq.aE = var1;
   }

   @Override
   public String ahj() {
      return this.cWq.aF;
   }

   @Override
   public void eu(String var1) {
      this.cWq.aF = var1;
   }

   @Override
   public boolean ahk() {
      return this.cWq.aG;
   }

   @Override
   public void ec(boolean var1) {
      this.cWq.aG = var1;
   }

   @Override
   public boolean ahl() {
      return this.cWq.aH;
   }

   @Override
   public void ed(boolean var1) {
      this.cWq.aH = var1;
   }

   @Override
   public float ahm() {
      return this.cWq.aI;
   }

   @Override
   public void cr(float var1) {
      this.cWq.aI = var1;
   }

   @Override
   public float ahn() {
      return this.cWq.aJ;
   }

   @Override
   public void cs(float var1) {
      this.cWq.aJ = var1;
   }

   @Override
   public float Cv() {
      return this.cWq.aK;
   }

   @Override
   public void av(float var1) {
      this.cWq.aK = var1;
   }

   @Override
   public int aho() {
      return this.cWq.aL;
   }

   @Override
   public void dw(int var1) {
      this.cWq.aL = var1;
   }

   @Override
   public int ahp() {
      return this.cWq.aM;
   }

   @Override
   public void dx(int var1) {
      this.cWq.aM = var1;
   }

   @Override
   public String getLanguage() {
      return this.cWq.aN;
   }

   @Override
   public void ev(String var1) {
      this.cWq.aN = var1;
   }

   @Override
   public boolean ahq() {
      return this.cWq.y;
   }

   @Override
   public void ee(boolean var1) {
      this.cWq.y = var1;
   }

   @Override
   public boolean UC() {
      return this.cWq.s;
   }

   @Override
   public void setFullscreen(boolean var1) {
      this.cWq.s = var1;
   }

   @Override
   public int ahr() {
      return this.cWq.h;
   }

   @Override
   public void dy(int var1) {
   }

   @Override
   public String ahs() {
      return null;
   }

   @Override
   public void aht() {
   }

   @Override
   public void ef(boolean var1) {
      this.cWq.u = var1;
   }

   @Override
   public boolean ahu() {
      return this.cWq.u;
   }

   @Override
   public boolean ahv() {
      return this.cWq.b;
   }

   @Override
   public void eg(boolean var1) {
      this.cWq.b = var1;
   }

   @Override
   public boolean ahw() {
      return this.cWq.A;
   }

   @Override
   public void eh(boolean var1) {
      this.cWq.A = var1;
   }

   @Override
   public float ahx() {
      return this.cWq.a;
   }

   @Override
   public void ct(float var1) {
      this.cWq.a = var1;
   }

   @Override
   public boolean ahy() {
      return false;
   }

   @Override
   public void ei(boolean var1) {
   }

   @Override
   public boolean ahz() {
      return false;
   }

   @Override
   public void ej(boolean var1) {
   }

   @Override
   public double ahA() {
      return 0.0;
   }

   @Override
   public void q(double var1) {
   }

   @Override
   public boolean ahB() {
      return false;
   }

   @Override
   public void ek(boolean var1) {
   }

   @Override
   public WD et(String var1) {
      avh var2 = this.cWq;

      for (int var3 = 0; var3 < var2.ax.length; var3++) {
         avb var4 = var2.ax[var3];
         if (var4.g().equals(var1)) {
            return var4.getBadlionKeyBinding();
         }
      }

      return null;
   }

   @Override
   public Collection<WD> ahC() {
      return this.cWQ;
   }

   @Override
   public Map<String, ArrayList<WD>> ahD() {
      TreeMap var1 = new TreeMap<>(new aQg(this));

      for (WD var3 : this.cWQ) {
         String var4 = bnq.a(var3.mq(), new Object[0]);
         ArrayList var5 = (ArrayList)var1.get(var4);
         if (var5 == null) {
            var5 = new ArrayList();
            var1.put(var4, var5);
         }

         var5.add(var3);
      }

      return var1;
   }

   @Override
   public Set<UU> ahE() {
      EnumSet var1 = EnumSet.noneOf(UU.class);
      UU[] var2 = UU.values();

      for (wo var4 : this.cWq.d()) {
         var1.add(var2[var4.b()]);
      }

      return var1;
   }

   @Override
   public int ahF() {
      return 0;
   }

   @Override
   public void dz(int var1) {
   }

   @Override
   public int ahG() {
      return this.cWq.i ? 1 : 0;
   }

   @Override
   public void dA(int var1) {
      this.cWq.i = var1 >= 1;
   }

   @Override
   public int ahH() {
      return 0;
   }

   @Override
   public void dB(int var1) {
   }

   @Override
   public void dC(int var1) {
      this.cWq.j = var1;
   }

   @Override
   public int ahI() {
      return this.cWq.j;
   }

   @Override
   public boolean ahJ() {
      return this.cWq.t;
   }

   @Override
   public void el(boolean var1) {
      this.cWq.t = var1;
      Display.setVSyncEnabled(var1);
   }

   @Override
   public boolean ahK() {
      return this.cWq.d;
   }

   @Override
   public void em(boolean var1) {
      this.cWq.d = var1;
   }

   @Override
   public int ahL() {
      return 0;
   }

   @Override
   public void dD(int var1) {
   }

   @Override
   public void r(double var1) {
   }

   @Override
   public double ahM() {
      return 0.0;
   }

   @Override
   public int ahN() {
      return this.cWq.J;
   }

   @Override
   public void dE(int var1) {
      this.cWq.J = var1;
   }

   @Override
   public boolean ahO() {
      return this.cWq.W;
   }

   @Override
   public void en(boolean var1) {
      this.cWq.W = var1;
   }

   @Override
   public double ahP() {
      return 0.0;
   }

   @Override
   public void s(double var1) {
   }

   @Override
   public double ahQ() {
      return 0.0;
   }

   @Override
   public void t(double var1) {
   }

   @Override
   public boolean ahR() {
      return false;
   }

   @Override
   public void eo(boolean var1) {
   }

   @Override
   public void ep(boolean var1) {
   }

   @Override
   public boolean ahS() {
      return false;
   }

   @Override
   public boolean ahT() {
      return this.cWq.b(avh.a.E);
   }

   @Override
   public void ahU() {
   }

   @Override
   public void updateVSync() {
   }

   @Override
   public boolean ahV() {
      return false;
   }

   @Override
   public void eq(boolean var1) {
   }
}
