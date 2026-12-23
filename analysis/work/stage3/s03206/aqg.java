package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;

public class aqg {
   private final Deque<aqi> bNC = new ArrayDeque<>();
   private final aqw bND = new aqw(this);
   private final aqz bNE = new aqz(this);
   private final aqv bNF = new aqv(this);
   private final aqt bNG = new aqt(this);
   private final aqu bNH = new aqu(this);
   private final aqr bNI = new aqr(this);
   private final aqq bNJ = new aqq(this);
   private final aqs bNK = new aqs(this);
   private final aqp bNL = new aqp(this);
   private final aqn bNM = new aqn(this);
   private final aqm bNN = new aqm(this);
   private final List<aqh> bNO = new ArrayList<>();
   private aqj bNP = aqj.DEFAULT_LIGHT;
   private Wr bNQ = null;
   private String bNR = "";

   public aqg() {
      this.bNO.add(this.bND);
      this.bNO.add(this.bNE);
      this.bNO.add(this.bNF);
      this.bNO.add(this.bNG);
      this.bNO.add(this.bNH);
      this.bNO.add(this.bNI);
      this.bNO.add(this.bNJ);
      this.bNO.add(this.bNK);
      this.bNO.add(this.bNL);
      this.bNO.add(this.bNM);
      this.bNO.add(this.bNN);
   }

   public void a(String var1, Wr var2, int var3, int var4) {
      if (this.bNQ != null) {
         throw new IllegalStateException("Called start twice before calling end!");
      } else {
         this.bNQ = var2;
         this.bNR = var1;
         this.bNM.bx(var3, var4);
         this.bNC.clear();
         this.bNC.add(new aqi());
         db.iW.aej();

         for (aqh var6 : this.bNO) {
            var6.start();
         }
      }
   }

   public void end(String var1) {
      if (this.bNQ == null) {
         throw new IllegalStateException("Called end without calling start!");
      } else {
         for (aqh var3 : this.bNO) {
            var3.end();
         }

         this.bNQ = null;
         this.bNR = "";
         this.bNC.clear();
         db.iW.aei();
      }
   }

   aqi aWd() {
      return this.bNC.peek();
   }

   public void pushState() {
      this.bNC.push(this.aWd().aWv());
   }

   public void aWe() {
      this.bNC.pop();
      this.bNE.update();
   }

   public void ji(String var1) {
      this.bNH.ji(var1);
   }

   public void jj(String var1) {
      this.bND.jp(var1);
   }

   public void R(String var1, String var2) {
      this.bND.R(var1, var2);
   }

   public boolean S(String var1, String var2) {
      return this.bNH.S(var1, var2);
   }

   public void T(String var1, String var2) {
      this.bNH.T(var1, var2);
   }

   public void fV(boolean var1) {
      this.aWd().bNT = var1;
   }

   public void fW(boolean var1) {
      this.aWd().bNY = var1;
   }

   public void fX(boolean var1) {
      this.aWd().bNZ = var1;
   }

   public void jk(String var1) {
      if (var1 == null) {
         this.aWd().bNX = null;
      } else {
         this.aWd().bNX = var1.toLowerCase(Locale.ROOT);
      }
   }

   public void fY(boolean var1) {
      this.aWd().bNU = var1;
   }

   public void fZ(boolean var1) {
      this.aWd().bNV = var1;
   }

   public void w(int var1, int var2, int var3, int var4) {
      this.bNE.w(var1, var2, var3, var4);
   }

   public void x(int var1, int var2, int var3, int var4) {
      this.bNE.x(var1, var2, var3, var4);
   }

   public void y(double var1, double var3, double var5) {
      this.aWd().bOa *= var1;
      this.aWd().bOb *= var3;
      this.aWd().bOc *= var5;
   }

   public int d(Vg var1, int var2, int var3) {
      return this.bNI.a(var1, var2, var3, false);
   }

   public int a(Vg var1, int var2, int var3, boolean var4) {
      return this.bNI.a(var1, var2, var3, var4);
   }

   public void a(String var1, int var2, int var3, boolean var4, float var5) {
      this.bNG.a(var1, var2, var3, var4, var5);
   }

   public void a(String var1, int var2, int var3, boolean var4) {
      this.bNG.a(var1, var2, var3, var4, 1.0F);
   }

   public void b(String var1, int var2, int var3, boolean var4, float var5) {
      this.bNG.b(var1, var2, var3, var4, var5);
   }

   public void b(String var1, int var2, int var3, boolean var4) {
      this.bNG.b(var1, var2, var3, var4, 1.0F);
   }

   public int cq(String var1) {
      return this.bNG.cq(var1);
   }

   public void c(String var1, int var2, int var3, int var4) {
      this.bNM.c(var1, var2, var3, var4);
   }

   public void d(String var1, int var2, int var3, int var4) {
      this.bNM.d(var1, var2, var3, var4);
   }

   public boolean a(String var1, int var2, char var3, boolean var4) {
      return this.bNN.a(var1, var2, var3, var4);
   }

   public int b(int var1, int var2, List<Vg> var3) {
      return this.a(null, var1, var2, var3);
   }

   public int a(String var1, int var2, int var3, List<Vg> var4) {
      return this.bNJ.a(var1, var2, var3, var4);
   }

   public int a(String var1, int var2, int var3, List<Vg> var4, boolean var5) {
      return this.bNJ.a(var1, var2, var3, var4, var5);
   }

   public void a(String var1, int var2, int var3, List<Vk> var4, boolean var5, boolean var6) {
      this.bNJ.a(var1, var2, var3, var4, var5, var6);
   }

   public int y(int var1, int var2, int var3, int var4) {
      return this.bNL.b(null, var1, var2, var3, var4);
   }

   public int b(String var1, int var2, int var3, int var4, int var5) {
      return this.bNL.b(var1, var2, var3, var4, var5);
   }

   public int a(String var1, int var2, int var3, int var4, int var5, int var6) {
      return this.bNL.a(var1, var2, var3, var4, var5, var6);
   }

   public void z(int var1, int var2, int var3, int var4) {
      this.bNK.z(var1, var2, var3, var4);
   }

   public void A(int var1, int var2, int var3, int var4) {
      this.bNK.A(var1, var2, var3, var4);
   }

   public void aj(int var1, int var2, int var3) {
      this.bNK.aj(var1, var2, var3);
   }

   public aqo B(int var1, int var2, int var3, int var4) {
      return this.bNM.B(var1, var2, var3, var4);
   }

   public int C(int var1, int var2, int var3, int var4) {
      aqo var5 = this.B(var1, var2, var3, var4);
      return var5 == null ? -1 : var5.getButton();
   }

   public boolean D(int var1, int var2, int var3, int var4) {
      return this.bNM.D(var1, var2, var3, var4);
   }

   public void f(int var1, int var2, int var3, int var4, int var5) {
      if (!this.aWj().G(var1, var2, var3, var4)) {
         if (this.aWd().bNY) {
            db.iY.f(var1, var2, var1 + var3, var2 + var4, var5);
         }
      }
   }

   public Wr aWf() {
      return this.bNQ;
   }

   public String a(String var1, int var2, int var3, int var4, int var5, String var6, boolean var7) {
      return this.bNH.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public void c(String var1, int var2, int var3, int var4, int var5) {
      this.bND.c(var1, var2, var3, var4, var5);
   }

   public void jl(String var1) {
      this.bND.jl(var1);
   }

   public void U(String var1, String var2) {
      this.bND.U(var1, var2);
   }

   public void jm(String var1) {
      this.bND.jm(var1);
   }

   public float f(String var1, int var2, int var3) {
      return this.bNG.f(var1, var2, var3);
   }

   public void jn(String var1) {
      this.ji(var1);
   }

   public void aWg() {
      this.bNI.aWg();
   }

   public void a(aqj var1) {
      this.bNP = var1;
   }

   public void au(List<String> var1) {
      this.bNF.au(var1);
   }

   public void c(List<String> var1, boolean var2) {
      this.bNF.c(var1, var2);
   }

   String aWh() {
      return this.bNR;
   }

   aqw aWi() {
      return this.bND;
   }

   aqz aWj() {
      return this.bNE;
   }

   aqv aWk() {
      return this.bNF;
   }

   aqt aWl() {
      return this.bNG;
   }

   aqu aWm() {
      return this.bNH;
   }

   aqr aWn() {
      return this.bNI;
   }

   aqq aWo() {
      return this.bNJ;
   }

   aqs aWp() {
      return this.bNK;
   }

   aqp aWq() {
      return this.bNL;
   }

   aqn aWr() {
      return this.bNM;
   }

   aqm aWs() {
      return this.bNN;
   }

   aqj aWt() {
      return this.bNP;
   }
}
