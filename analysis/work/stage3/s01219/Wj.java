package net.badlion.a;
import mc.*;

public class Wj {
   public static final Wj aLJ = new Wj().dP(true);
   public static final Wj aLK = new Wj().dP(false);
   public static final Wj aLL = new Wj().dN(true).q(770, 771, 1, 771);
   public static final Wj aLM = new Wj().dN(false);
   public static final Wj aLN = new Wj().dO(true);
   private boolean aLO;
   private int aLP;
   private int aLQ;
   private int aLR;
   private int aLS;
   private boolean aLT;
   private boolean aLU;
   private boolean aLV;
   private boolean aLW;
   private boolean aLX;
   private boolean aLY;
   private int aLZ;
   private boolean aMa;
   private boolean lighting;
   private boolean aMb = false;
   private boolean aMc = false;
   private boolean aMd = false;
   private boolean aMe = false;
   private boolean aMf = false;
   private boolean aMg = false;
   private boolean aMh = false;
   private boolean aMi = false;
   public boolean aMj;
   public int aMk;
   public int aMl;
   public int aMm;
   public int aMn;
   public boolean aMo;
   public boolean aMp;
   public boolean aMq;
   public boolean aMr;
   public boolean aMs;
   public boolean aMt;
   public int aMu;
   public boolean aMv;
   public boolean aMw;

   public Wj dN(boolean var1) {
      this.aLO = var1;
      this.aMb = true;
      return this;
   }

   public Wj q(int var1, int var2, int var3, int var4) {
      this.aLP = var1;
      this.aLQ = var2;
      this.aLR = var3;
      this.aLS = var4;
      this.aMc = true;
      return this;
   }

   public Wj dO(boolean var1) {
      this.aLT = var1;
      this.aMd = true;
      return this;
   }

   public Wj dP(boolean var1) {
      this.aLU = var1;
      this.aMe = true;
      return this;
   }

   public Wj c(boolean var1, boolean var2, boolean var3, boolean var4) {
      this.aLV = var1;
      this.aLW = var2;
      this.aLX = var3;
      this.aLY = var4;
      this.aMg = true;
      return this;
   }

   public Wj dl(int var1) {
      this.aLZ = var1;
      this.aMf = true;
      return this;
   }

   public Wj dQ(boolean var1) {
      this.aMa = var1;
      this.aMh = true;
      return this;
   }

   public Wj dR(boolean var1) {
      this.lighting = var1;
      this.aMi = true;
      return this;
   }

   public boolean afg() {
      return this.aMb;
   }

   public boolean afh() {
      return this.aMc;
   }

   public boolean afi() {
      return this.aMd;
   }

   public boolean afj() {
      return this.aMe;
   }

   public boolean afk() {
      return this.aMg;
   }

   public boolean afl() {
      return this.aMf;
   }

   public boolean afm() {
      return this.aMh;
   }

   public boolean afn() {
      return this.aMi;
   }

   public void setup() {
      db.iW.a(this);
      if (this.aMb && this.aLO != this.aMj) {
         if (this.aLO) {
            db.iW.adZ();
         } else {
            db.iW.aea();
         }
      }

      if (this.aMc && (this.aLP != this.aMk || this.aLQ != this.aMl || this.aLR != this.aMm || this.aLS != this.aMn)) {
         db.iW.n(this.aLP, this.aLQ, this.aLR, this.aLS);
      }

      if (this.aMd && this.aLT != this.aMo) {
         db.iW.dM(this.aLT);
      }

      if (this.aMe && this.aLU != this.aMp) {
         if (this.aLU) {
            db.iW.adY();
         } else {
            db.iW.adX();
         }
      }

      if (this.aMg && (this.aLV != this.aMq || this.aLW != this.aMr || this.aLX != this.aMs || this.aLY != this.aMt)) {
         db.iW.b(this.aLV, this.aLW, this.aLX, this.aLY);
      }

      if (this.aMf && this.aLZ != this.aMu) {
         db.iW.dd(this.aLZ);
      }

      if (this.aMh && this.aMa != this.aMv) {
         if (this.aMa) {
            db.iW.adT();
         } else {
            db.iW.adS();
         }
      }

      if (this.aMi && this.lighting != this.aMw) {
         if (this.lighting) {
            db.iW.adV();
         } else {
            db.iW.adW();
         }
      }
   }

   public void clear() {
      if (this.aMb && this.aLO != this.aMj) {
         if (this.aMj) {
            db.iW.adZ();
         } else {
            db.iW.aea();
         }
      }

      if (this.aMc && (this.aLP != this.aMk || this.aLQ != this.aMl || this.aLR != this.aMm || this.aLS != this.aMn)) {
         db.iW.n(this.aMk, this.aMl, this.aMm, this.aMn);
      }

      if (this.aMd && this.aLT != this.aMo) {
         db.iW.dM(this.aMo);
      }

      if (this.aMe && this.aLU != this.aMp) {
         if (this.aMp) {
            db.iW.adY();
         } else {
            db.iW.adX();
         }
      }

      if (this.aMg && (this.aLV != this.aMq || this.aLW != this.aMr || this.aLX != this.aMs || this.aLY != this.aMt)) {
         db.iW.b(this.aMq, this.aMr, this.aMs, this.aMt);
      }

      if (this.aMf && this.aLZ != this.aMu) {
         db.iW.dd(this.aMu);
      }

      if (this.aMh && this.aMa != this.aMv) {
         if (this.aMv) {
            db.iW.adT();
         } else {
            db.iW.adS();
         }
      }

      if (this.aMi && this.lighting != this.aMw) {
         if (this.aMw) {
            db.iW.adV();
         } else {
            db.iW.adW();
         }
      }
   }
}
