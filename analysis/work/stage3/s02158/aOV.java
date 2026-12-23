package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.InputStream;
import java.util.Objects;

public class aOV implements Vs {
   private final Vz cUG = new aPf();
   private final Wv cUH = new aPV();

   @Override
   public Xy K(int var1, int var2, int var3) {
      return new aQA(new pf(var1, var2, var3));
   }

   @Override
   public Xl dU(String var1) {
      return new aQu(new fa(var1));
   }

   @Override
   public Xl e(String var1, Object... var2) {
      return new aQu(new fb(var1, var2));
   }

   @Override
   public Xl dV(String var1) {
      return this.dU(var1);
   }

   @Override
   public Xl m(String var1, String var2) {
      return new aQu(new ex(var1, var2));
   }

   @Override
   public Xl b(String var1, Xl var2) {
      return new aQu(new ey(var1));
   }

   @Override
   public Xl w(Object var1) {
      if (var1 instanceof Xl) {
         return (Xl)var1;
      } else {
         return (Xl)(var1 instanceof eu ? new aQu((eu)var1) : net.badlion.clientcommon.util.ab.mp(Objects.toString(var1)));
      }
   }

   @Override
   public Xl dW(String var1) {
      return new aQu(eu.a.a(var1));
   }

   @Override
   public Xu abN() {
      return new aQx(new ez());
   }

   @Override
   public VN dX(String var1) {
      try {
         return new aPx(ed.a(var1));
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public VN abO() {
      return new aPx(new dn());
   }

   @Override
   public Vz abP() {
      return this.cUG;
   }

   @Override
   public WJ dY(String var1) {
      return new aQl(var1);
   }

   @Override
   public WJ n(String var1, String var2) {
      return new aQl(var1, var2);
   }

   @Override
   public Wa cg(float var1) {
      return new aPE(new bbj(var1));
   }

   @Override
   public Wa g(float var1, boolean var2) {
      return new aPE(new bbr(var1, var2));
   }

   @Override
   public Wb a(Wa var1, int var2, int var3) {
      bct var4 = new bct(((aPE)var1).bJs(), var2, var3);
      ((aPE)var1).bJs().s.remove(var4);
      return new aPG(var4);
   }

   @Override
   public Wb a(Wa var1, String var2) {
      bct var3 = new bct(((aPE)var1).bJs(), var2);
      ((aPE)var1).bJs().s.remove(var3);
      return new aPG(var3);
   }

   @Override
   public Uu e(InputStream var1) {
      return null;
   }

   @Override
   public WK a(Vy var1, File var2) {
      return new aQm(((aPd)var1).bJl().new a(var2));
   }

   @Override
   public Xk n(long var1) {
      return new aQt(cj.a(var1));
   }

   @Override
   public Uv a(int var1, Xl var2) {
      return new aOo(var1, var2);
   }

   @Override
   public Wy abQ() {
      return new aPY(new auo());
   }

   @Override
   public <T> Xg<T> a(Xg<T> var1) {
      return var1;
   }

   @Override
   public Wv abR() {
      return this.cUH;
   }

   @Override
   public PP abS() {
      return new PP(new av());
   }

   @Override
   public Wr a(net.badlion.clientcommon.util.ac<Boolean> var1, String var2, String var3) {
      return null;
   }

   @Override
   public Xz abT() {
      return null;
   }
}
