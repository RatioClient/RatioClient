package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.Collections2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aOu extends aOt implements UP {
   private static final Function<pf, Xy> cUd = new aOv();
   private final wn cUe;
   private final Vi cUf;
   private final Vh cUg;
   private aPY cUh;

   public aOu(wn var1) {
      super(var1);
      this.cUe = var1;
      this.cUf = new aOQ(var1.bi);
      this.cUg = new aOP((xy)var1.bj);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NotNull
   @Override
   public Vg a(UF var1) {
      wn var2 = this.cUe;
      zx var3;
      switch (var1) {
         case MAINHAND:
            var3 = var2.bA();
            break;
         case FEET:
            var3 = var2.q(0);
            break;
         case LEGS:
            var3 = var2.q(1);
            break;
         case CHEST:
            var3 = var2.q(2);
            break;
         case HEAD:
            var3 = var2.q(3);
            break;
         default:
            return aOE.cUp;
      }

      return (Vg)(var3 == null ? aOE.cUp : new aOO(var3));
   }

   @NotNull
   @Override
   public Vg YD() {
      zx var1 = this.cUe.bA();
      return (Vg)(var1 == null ? aOE.cUp : new aOO(var1));
   }

   @NotNull
   @Override
   public Vg YE() {
      zx var1 = this.cUe.bZ();
      return (Vg)(var1 == null ? aOE.cUp : new aOO(var1));
   }

   @Override
   public Vi YF() {
      return this.cUf;
   }

   @Override
   public Vh YG() {
      return this.cUg;
   }

   @Override
   public int YH() {
      return this.cUe.bR();
   }

   @Override
   public int YI() {
      return this.cUe.br();
   }

   @Override
   public void dP(String var1) {
      if (this.cUe instanceof bew) {
         ((bew)this.cUe).e(var1);
      }
   }

   @Override
   public void f(Xl var1) {
      this.cUe.a(((aQu)var1).bJH());
   }

   @Override
   public boolean a(Vj var1) {
      return this.cUe.k(var1.getID());
   }

   @Override
   public Collection<Xy> YJ() {
      Collection var1 = this.cUe.bl();
      return (Collection<Xy>)(var1.isEmpty() ? Collections.emptyList() : Collections2.transform(var1, cUd));
   }

   @Override
   public Xy b(Vj var1) {
      return new aQA(this.cUe.b(((aOS)var1).bJj()));
   }

   @Override
   public boolean YK() {
      return this.cUe.aw();
   }

   @Override
   public boolean lL() {
      return this.cUe.av();
   }

   @Override
   public boolean YL() {
      return this.cUe.bA.b;
   }

   @Override
   public boolean YM() {
      return this.cUe.bS() && this.cUe.bQ().b() == zy.f;
   }

   @Override
   public boolean YN() {
      return this.cUe.bA.d;
   }

   @Override
   public boolean YO() {
      return this.cUe.v();
   }

   @Override
   public boolean b(UP var1) {
      return this.cUe.f(((aOu)var1).cUe);
   }

   @Override
   public boolean YP() {
      return this.cUe.l != null;
   }

   @Override
   public boolean YQ() {
      return this.cUe.l_();
   }

   @Override
   public int YR() {
      return this.cUe.au;
   }

   @Override
   public int YS() {
      return this.cUe.bT();
   }

   @Override
   public String WN() {
      return this.cUe.aM();
   }

   @Override
   public boolean YT() {
      return this.cUe.aO();
   }

   @Override
   public String getName() {
      return this.cUe.e_();
   }

   @Override
   public Xl YU() {
      return new aQu(this.cUe.f_());
   }

   @Override
   public double b(Xk var1) {
      return this.cUe.b((cj)var1.ajl());
   }

   @Override
   public double c(UP var1) {
      return this.cUe.h(((aOu)var1).cUe);
   }

   @Override
   public Wy YV() {
      aPY var1 = this.cUh;
      auo var2 = this.cUe.cp();
      if (var1 == null || var1.agk() != var2) {
         var1 = new aPY(var2);
         this.cUh = var1;
      }

      return var1;
   }

   @Override
   public Wz YW() {
      auq var1 = this.cUe.bO();
      return var1 == null ? null : new aQa(var1);
   }

   @Override
   public float YX() {
      return this.cUe.bA.a();
   }

   @Override
   public void ce(float var1) {
      if (this.cUe.bA != null) {
         this.cUe.bA.a(var1);
      }
   }

   @Override
   public float cf(float var1) {
      return this.cUe.l(var1);
   }

   @Override
   public float YY() {
      return this.cUe.cl().e();
   }

   @Override
   public int getDimension() {
      return this.cUe.am;
   }

   @Override
   public void setAngles(float var1, float var2) {
      this.cUe.c(var1, var2);
   }

   @Override
   public UUID WI() {
      return this.cUe.aK();
   }

   @Override
   public void a(Emote var1, Float var2) {
      this.cUe.controller.a(this.cUe, var1, var2);
   }

   @Override
   public void YZ() {
      this.cUe.controller.v(0);
   }

   @Override
   public void cC() {
      this.cUe.controller.cC();
   }

   @Override
   public boolean cB() {
      return this.cUe.controller.cB();
   }

   @Override
   public Vector3dc o(double var1) {
      auh var3 = this.cUe.a(var1, 0.0F);
      return var3 != null && var3.a == auh.a.b ? new Vector3d(var3.c.a, var3.c.b, var3.c.c) : null;
   }

   @Override
   public Va Zb() {
      xi var1 = this.cUe.bk;
      return var1 == null ? null : var1.getBadlionContainer();
   }

   @Override
   public float Xs() {
      return this.cUe.bn();
   }

   @Override
   public float YB() {
      return this.cUe.bu();
   }

   @Override
   public float Zc() {
      return this.cUe.bA.b();
   }

   @Override
   public UI Zd() {
      ur var1 = this.cUe.bG;
      return var1 == null ? null : var1.getBadlionEntity();
   }

   public wn bJf() {
      return this.cUe;
   }

   @Override
   public boolean Xt() {
      return this.cUe.bJ();
   }

   @Override
   public int Ze() {
      return this.cUe.ae;
   }

   @Override
   public int Zf() {
      return this.cUe.ag;
   }

   @Override
   public float Zg() {
      return this.cUe.bN();
   }

   @Override
   public String Zh() {
      return this.cUe instanceof bew ? ((bew)this.cUe).w() : null;
   }

   @Override
   public void Zi() {
      if (this.cUe instanceof bew) {
         ((bew)this.cUe).n();
      }
   }

   @Override
   public float Zj() {
      return this.cUe.by;
   }

   @Override
   public float Zk() {
      return this.cUe.bZ;
   }

   @Override
   public float Zl() {
      return this.cUe.bz;
   }

   @Override
   public boolean a(UU var1) {
      return this.cUe.a(wo.values()[var1.ordinal()]);
   }

   @NotNull
   @Override
   public Vector3d Zm() {
      aui var1 = this.cUe.e(ave.A().getTimer().c);
      return new Vector3d(var1.a, var1.b - this.cUe.aS(), var1.c);
   }

   @Override
   public Nv Zn() {
      return this.cUe.nameTagHolder.aBu;
   }

   @Override
   public Nv Zo() {
      return this.cUe.nameTagHolder.aBv;
   }

   @Override
   public float Zp() {
      return this.cUe instanceof bet ? ((bet)this.cUe).o() : 0.0F;
   }

   @Override
   public float Zq() {
      return this.cUe.aS();
   }

   @Override
   public boolean dA(boolean var1) {
      biv var2 = ave.A().af().a(this.cUe);
      return var2 instanceof bln && this.cUe instanceof bet ? ((bln)var2).canRenderName((bet)this.cUe, var1) : false;
   }

   @Override
   public aCZ Zr() {
      if (this.cUe instanceof bet) {
         bet var1 = (bet)this.cUe;
         aCZ var2 = var1.cosmeticRenderData;
         if (var2 == null) {
            var1.cosmeticRenderData = var2 = new aCZ(var1.getBadlionEntity());
         }

         return var2;
      } else {
         return null;
      }
   }

   @Override
   public XV Zs() {
      if (this.cUe instanceof bet) {
         bdc var1 = ((bet)this.cUe).b();
         if (var1 != null) {
            return XV.fromMinecraftEnum(var1.b());
         }
      }

      return XV.SURVIVAL;
   }

   @Override
   public List<Vg> Zt() {
      yd var1 = this.cUe.co();
      ArrayList var2 = new ArrayList(var1.o_());

      for (int var3 = 0; var3 < var1.o_(); var3++) {
         var2.add(var1.a(var3).getBadlionItemStack());
      }

      return var2;
   }

   @Override
   public WJ Zu() {
      return this.cUe instanceof bet ? new aQl(((bet)this.cUe).i()) : null;
   }

   @Override
   public String Zv() {
      return this.cUe instanceof bet ? ((bet)this.cUe).l() : "default";
   }

   @Override
   public Wa Zw() {
      biv var1 = ave.A().af().a(this.cUe);
      return var1 instanceof bln ? new aPE(((bln)var1).g()) : null;
   }

   @Override
   public int Zx() {
      return this.cUe.bB;
   }

   @Override
   public float Zy() {
      return 0.0F;
   }

   @Override
   public UA Yv() {
      if (this.cUe.bx != null) {
         alz var1 = this.cUe.o.p(this.cUe.bx);
         if (!(var1.c() instanceof afg)) {
            return UA.SOUTH;
         }

         cq var2 = (cq)var1.b(age.O);
         switch (var2) {
            case d:
               return UA.SOUTH;
            case c:
               return UA.NORTH;
            case e:
               return UA.WEST;
            case f:
               return UA.EAST;
         }
      }

      return super.Yv();
   }
}
