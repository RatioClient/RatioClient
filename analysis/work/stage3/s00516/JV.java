package net.badlion.a;
import mc.*;

public class JV implements Cloneable {
   private net.badlion.a.zw.b anT;
   private net.badlion.a.zw.c anU;
   private net.badlion.a.zw.d anV;
   private net.badlion.a.zw.d anW;
   private boolean anX;

   public JV(net.badlion.a.zw.b var1, net.badlion.a.zw.c var2) {
      this(var1, var2, net.badlion.a.zw.d.HIDDEN);
   }

   public JV(net.badlion.a.zw.b var1, net.badlion.a.zw.c var2, net.badlion.a.zw.d var3) {
      this(var1, var2, var3, var3);
   }

   public JV(net.badlion.a.zw.b var1, net.badlion.a.zw.c var2, net.badlion.a.zw.d var3, net.badlion.a.zw.d var4) {
      this(var1, var2, var3, var4, false);
   }

   public JV(net.badlion.a.zw.b var1, net.badlion.a.zw.c var2, net.badlion.a.zw.d var3, net.badlion.a.zw.d var4, boolean var5) {
      this.anT = var1;
      this.anU = var2;
      this.anV = var3;
      this.anW = var4;
      this.anX = var5;
   }

   public net.badlion.a.zw.b Ka() {
      return this.anT;
   }

   public net.badlion.a.zw.c Kb() {
      return this.anU;
   }

   public net.badlion.a.zw.d Bw() {
      return this.anV;
   }

   public net.badlion.a.zw.d Bx() {
      return this.anW;
   }

   public boolean Kc() {
      return this.anX;
   }

   public JV Kd() {
      return new JV(this.anT, this.anU, this.anV, this.anW, this.anX);
   }
}
