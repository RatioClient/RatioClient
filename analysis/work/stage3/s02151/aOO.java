package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aOO implements Vg {
   private static final Logger LOGGER = LogManager.getLogger(aOO.class);
   private final zx cUy;
   private final Ve qC;
   private aPx cUz;

   public aOO(zx var1) {
      this.cUy = var1;
      this.qC = this.cUy != null && this.cUy.b() != null ? new aOI(this.cUy.b()) : null;
      if (this.cUy != null && this.cUy.b() == null) {
         LOGGER.debug("ItemStack with null item created!");
      }
   }

   public zx bJi() {
      return this.cUy;
   }

   @Override
   public Ve kC() {
      return this.qC;
   }

   @NotNull
   @Override
   public String aaF() {
      if (this.qC != null) {
         zw var1 = (zw)this.qC.getItem();
         return ((jy)zw.e.c(var1)).a();
      } else {
         LOGGER.debug("ItemStack is null");
         return "";
      }
   }

   @Override
   public int aaH() {
      return this.cUy == null ? 0 : this.cUy.j();
   }

   @Override
   public int aaI() {
      return this.cUy == null ? 0 : this.cUy.h();
   }

   @Override
   public void cP(int var1) {
      this.cUy.b(var1);
   }

   @Override
   public int aaJ() {
      return this.cUy == null ? 0 : this.cUy.c;
   }

   @Override
   public int getStackSize() {
      return this.cUy == null ? 0 : this.cUy.b;
   }

   @Override
   public void cQ(int var1) {
      this.cUy.b = var1;
   }

   @Override
   public List<String> dB(boolean var1) {
      return this.cUy != null && this.cUy.b() != null ? this.cUy.a(ave.A().h, var1) : Collections.emptyList();
   }

   @Override
   public String aaK() {
      return this.cUy == null ? "" : this.cUy.u().e + "";
   }

   @Override
   public boolean isEmpty() {
      zx var1 = this.cUy;
      if (var1 != null && var1.b > 0) {
         zw var2 = var1.b();
         if (var2 == null) {
            return true;
         } else if (var2 instanceof yo && ((yo)var2).d() == afi.a) {
            return true;
         } else {
            int var3 = var1.h();
            return var3 < -32768 || var3 > 65535;
         }
      } else {
         return true;
      }
   }

   @Override
   public void c(VN var1) {
      this.cUy.c(((aPx)var1).bJp());
   }

   @Override
   public void d(VN var1) {
      this.cUy.b(((aPx)var1).bJp());
   }

   @NotNull
   @Override
   public Vg aaL() {
      return this.cUy.k().getBadlionItemStack();
   }

   @Override
   public boolean l(Vg var1) {
      zx var2 = ((aOO)var1).cUy;
      return this.cUy == null ? var2 == null : this.cUy.a(var2);
   }

   @Override
   public boolean m(Vg var1) {
      zx var2 = ((aOO)var1).cUy;
      return var2 != null && this.cUy != null && this.cUy.b() == var2.b();
   }

   @Override
   public int getMaxStackSize() {
      return this.cUy == null ? 0 : this.cUy.c();
   }

   @Override
   public boolean aaM() {
      return this.cUy != null && this.cUy.n();
   }

   @Override
   public VN aaN() {
      dn var1 = this.cUy.o();
      if (var1 == null) {
         this.cUz = null;
         return null;
      } else {
         if (this.cUz == null || var1 != this.cUz.bJp()) {
            this.cUz = new aPx(var1);
         }

         return this.cUz;
      }
   }

   @Override
   public Optional<VN> aaO() {
      VN var1 = this.aaN();
      return var1 != null && var1.ej("ExtraAttributes") ? Optional.ofNullable(var1.en("ExtraAttributes")) : Optional.empty();
   }

   @Override
   public VN aaP() {
      return new aPx(this.cUy.b(new dn()));
   }

   @Override
   public String getDisplayName() {
      return this.cUy.q();
   }

   @Override
   public Xl aaQ() {
      return new aQu(this.cUy.C());
   }

   @Override
   public boolean aaG() {
      return this.qC != null && this.cUy.b() != null && this.cUy.s();
   }

   @Override
   public boolean aaR() {
      return this.cUy.w();
   }

   @Override
   public boolean aaS() {
      return this.cUy.g();
   }

   @Override
   public boolean aaT() {
      return this.cUy.e();
   }

   @Override
   public void dR(String var1) {
      this.cUy.c(var1);
   }

   @Override
   public void cR(int var1) {
      if (this.cUy.b() == zy.T || this.cUy.b() == zy.S || this.cUy.b() == zy.R || this.cUy.b() == zy.Q) {
         ((yj)this.cUy.b()).b(this.cUy, var1);
      }
   }

   @Override
   public void l(String var1, String var2) {
   }

   @Override
   public void aaU() {
      dn var1 = this.cUy.o();
      if (var1 != null) {
         var1.o("ench");
      }
   }

   @Override
   public int b(UY var1) {
      if (this.aaR()) {
         int var2 = db.minecraft.UX().a(var1).ZX();
         dn var3 = this.cUy.o();
         du var4 = var3.c("ench", 10);

         for (int var5 = 0; var5 < var4.c(); var5++) {
            dn var6 = var4.b(var5);
            if (var6.e("id") == var2) {
               return var6.e("lvl");
            }
         }
      }

      return 0;
   }

   @Override
   public Object aaV() {
      return this.cUy;
   }

   @Override
   public boolean aaW() {
      return this.cUy.b() == zy.aW && this.cUy.h() == 10;
   }

   @Override
   public boolean aaX() {
      return this.cUy.b() == zy.aW && this.cUy.h() == 8;
   }

   @Override
   public boolean aaY() {
      zw var1 = this.cUy.b();
      return var1 instanceof yo && ((yo)var1).d() == afi.cG && this.cUy.h() == 9;
   }

   @Override
   public boolean aaZ() {
      zw var1 = this.cUy.b();
      return var1 instanceof yo && ((yo)var1).d() == afi.cG;
   }

   @Override
   public void k(String var1, int var2) {
      this.cUy.a(aci.b(var1), var2);
   }

   @Override
   public void e(VN var1) {
      this.cUz = (aPx)var1;
      this.cUy.d(this.cUz.bJp());
   }

   @Override
   public Yk aba() {
      atg var1 = zy.bd.a(this.cUy, ave.A().f);
      return var1 == null ? null : new aQP(var1);
   }

   @Override
   public List<Xl> abb() {
      List var1 = this.cUy.a(ave.A().h, false);

      for (int var2 = 0; var2 < var1.size(); var2++) {
         if (var2 == 0) {
            var1.set(var2, this.cUy.u().e + (String)var1.get(var2));
         } else {
            var1.set(var2, a.h + (String)var1.get(var2));
         }
      }

      ais.bhm.a(this, var1);
      ArrayList var5 = new ArrayList();

      for (String var4 : var1) {
         var5.add(net.badlion.clientcommon.util.ab.mr(var4));
      }

      return var5;
   }

   @Override
   public VO abc() {
      return this.cUy.b() == zy.cd ? new aPy(((zi)this.cUy.b()).h(this.cUy)) : new aPy(this.cUy.p());
   }

   @Nullable
   @Override
   public Map<String, Integer> abd() {
      return null;
   }

   @Override
   public void dC(boolean var1) {
   }

   @Override
   public List<Vg> abe() {
      throw new UnsupportedOperationException("1.20.6+ method");
   }

   @Override
   public boolean abf() {
      return this.cUy.b() instanceof za;
   }

   @Override
   public int abg() {
      throw new UnsupportedOperationException("1.16+");
   }

   @Override
   public float abh() {
      return 0.0F;
   }

   @Override
   public int abi() {
      return this.cUy.A();
   }

   @Override
   public float a(XX var1) {
      return this.cUy.a(((ama)var1).c());
   }
}
