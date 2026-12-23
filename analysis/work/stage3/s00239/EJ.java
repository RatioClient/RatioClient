package net.badlion.a;
import mc.*;

public class EJ extends Ab<EJ> {
   private final EC aeW;
   private final Ab<?> aeX;
   private final Ab<?> aeY;
   private Integer aeZ = null;
   private Integer afa = null;
   private final net.badlion.clientcommon.util.cx<Integer> Pk;

   public EJ() {
      this(null);
   }

   public EJ(String var1) {
      this(var1, null);
   }

   public EJ(String var1, net.badlion.clientcommon.util.cx<Integer> var2) {
      this(var1, "", var2);
   }

   public EJ(String var1, String var2, net.badlion.clientcommon.util.cx<Integer> var3) {
      this.Pk = var3;
      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
      this.bT("transparent-integer-input-element");
      if (var1 != null) {
         this.d(new zu[]{((Ah)new Ah(var1 + ":").bT("transparent-integer-input-element-label")).bT(var2 + "-label")});
      }

      this.aeW = new EC.a().b(EU.afg).bg(11).w(new EK(this, var3)).DX();
      this.d(
         new zu[]{
            this.aeW.bT("transparent-integer-input-element-input").cf("0"),
            ((Ab)new Ab().bT("transparent-integer-input-element-buttons-container"))
               .d(
                  new zu[]{
                     this.aeX = new Ab<Ab<Ab<Ab<Ab<?>>>>>()
                        .bT("transparent-integer-input-element-button-container")
                        .bT("transparent-integer-input-element-plus")
                        .a(new Ji(false, true, false, false))
                        .y(new Ah("+").bT("transparent-integer-input-element-text")),
                     this.aeY = new Ab<Ab<Ab<Ab<Ab<?>>>>>()
                        .bT("transparent-integer-input-element-button-container")
                        .bT("transparent-integer-input-element-minus")
                        .a(new Ji(false, false, false, true))
                        .y(new Ah("-").bT("transparent-integer-input-element-text"))
                  }
               )
         }
      );
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      byte var4 = 0;
      if (this.aeX.H(var1, var2)) {
         var4 = 1;
      } else if (this.aeY.H(var1, var2)) {
         var4 = -1;
      }

      if (var4 != 0) {
         int var5 = this.getValue() + var4;
         if (this.aeZ != null && var5 < this.aeZ) {
            return true;
         } else if (this.afa != null && var5 > this.afa) {
            return true;
         } else {
            this.aeW.cf(Integer.toString(var5));
            if (this.Pk != null) {
               this.Pk.update(var5);
            }

            return true;
         }
      } else {
         return super.m(var1, var2, var3);
      }
   }

   public EJ cl(String var1) {
      try {
         int var2 = Integer.parseInt(var1);
         if (this.aeZ != null && var2 < this.aeZ) {
            return this;
         }

         if (this.afa != null && var2 > this.afa) {
            return this;
         }

         this.aeW.cf(var1);
      } catch (NumberFormatException var3) {
      }

      return this;
   }

   public int getValue() {
      String var1 = this.aeW.DU();
      if (!this.aeW.DT().a(var1)) {
         return this.aeZ != null ? this.aeZ : 0;
      } else {
         try {
            return this.aeZ != null && this.afa != null ? XG.O(Integer.parseInt(var1), this.aeZ, this.afa) : Integer.parseInt(var1);
         } catch (NumberFormatException var3) {
            return this.aeZ != null ? this.aeZ : 0;
         }
      }
   }

   public Integer Eh() {
      return this.aeZ;
   }

   public EJ g(Integer var1) {
      this.aeZ = var1;
      return this;
   }

   public Integer Ei() {
      return this.afa;
   }

   public EJ h(Integer var1) {
      this.afa = var1;
      return this;
   }
}
