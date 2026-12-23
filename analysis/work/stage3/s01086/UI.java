package net.badlion.a;
import mc.*;

import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3dc;
import org.joml.Vector3fc;
import org.joml.Vector3ic;

public interface UI {
   int Wy();

   boolean lb();

   boolean Wz();

   boolean WA();

   boolean WB();

   boolean WC();

   double lO();

   double lP();

   double lQ();

   double WD();

   double WE();

   double WF();

   double getMinY();

   void x(double var1, double var3, double var5);

   float getHeight();

   Vector3dc bU(float var1);

   float WG();

   float WH();

   UUID WI();

   void b(VN var1);

   Vector3dc WJ();

   Vector3dc WK();

   void b(String var1, float var2, float var3);

   boolean WL();

   boolean WM();

   String WN();

   String getName();

   void refreshDisplayNameCache();

   boolean WO();

   int WP();

   boolean WQ();

   boolean WR();

   boolean WS();

   boolean WT();

   boolean WU();

   boolean WV();

   boolean WW();

   Ve WX();

   Vg WY();

   int WZ();

   boolean Xa();

   Vg Xb();

   Xe Xc();

   int Xd();

   UI Xe();

   boolean Xf();

   boolean zM();

   double f(UI var1);

   double a(Xk var1);

   boolean Xg();

   double Xh();

   double Xi();

   double Xj();

   boolean Xk();

   boolean Xl();

   boolean Xm();

   boolean Xn();

   boolean Xo();

   boolean Xp();

   boolean Xq();

   boolean Xr();

   float Xs();

   boolean Xt();

   double Xu();

   double Xv();

   double Xw();

   Yc kA();

   int Xx();

   void dO(String var1);

   void B(aCN var1);

   boolean Xy();

   boolean Xz();

   boolean XA();

   boolean isDead();

   Vg XB();

   Xi XC();

   boolean XD();

   boolean XE();

   NA XF();

   MC XG();

   void b(MC var1);

   void dz(boolean var1);

   boolean XH();

   net.badlion.clientcommon.util.bK XI();

   void a(net.badlion.clientcommon.util.bK var1);

   boolean XJ();

   boolean XK();

   UI XL();

   boolean XM();

   String XN();

   boolean XO();

   @Nullable
   XX XP();

   boolean XQ();

   int XR();

   int QQ();

   boolean e(Vg var1);

   default double bV(float var1) {
      return this.Xu() + (this.lO() - this.Xu()) * var1;
   }

   default double bW(float var1) {
      return this.Xv() + (this.lP() - this.Xv()) * var1;
   }

   default double bX(float var1) {
      return this.Xw() + (this.lQ() - this.Xw()) * var1;
   }

   default double a(Vector3ic var1) {
      return Math.pow(var1.x() - this.lO(), 2.0) + Math.pow(var1.y() - this.lP(), 2.0) + Math.pow(var1.z() - this.lQ(), 2.0);
   }

   default double h(Vector3fc var1) {
      return Math.pow(var1.x() - this.lO(), 2.0) + Math.pow(var1.y() - this.lP(), 2.0) + Math.pow(var1.z() - this.lQ(), 2.0);
   }

   default double a(Vector3dc var1) {
      return Math.pow(var1.x() - this.lO(), 2.0) + Math.pow(var1.y() - this.lP(), 2.0) + Math.pow(var1.z() - this.lQ(), 2.0);
   }
}
