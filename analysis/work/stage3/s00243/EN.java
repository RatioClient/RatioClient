package net.badlion.a;
import mc.*;

public class EN<T extends EN<?>> extends zu<T> {
   private final EC aeP;
   private float afe;
   private final aND Yv = new aND(0.0F, 10.0F);

   public EN() {
      this(LC.b("Search..."));
   }

   public EN(String var1) {
      this(var1, null);
   }

   public EN(net.badlion.clientcommon.util.cx<String> var1) {
      this(LC.b("Search..."), var1);
   }

   public EN(net.badlion.clientcommon.util.cx<String> var1, net.badlion.clientcommon.util.cx<String> var2) {
      this(LC.b("Search..."), var1, var2);
   }

   public EN(String var1, net.badlion.clientcommon.util.cx<String> var2) {
      this(var1, var2, null);
   }

   public EN(String var1, net.badlion.clientcommon.util.cx<String> var2, boolean var3) {
      this(var1, var2, null, null, var3);
   }

   public EN(String var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<String> var3) {
      this(var1, var2, var3, null);
   }

   public EN(
      String var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<String> var3, net.badlion.clientcommon.util.cx<String> var4
   ) {
      this(var1, var2, var3, var4, false);
   }

   public EN(
      String var1,
      net.badlion.clientcommon.util.cx<String> var2,
      net.badlion.clientcommon.util.cx<String> var3,
      net.badlion.clientcommon.util.cx<String> var4,
      boolean var5
   ) {
      this.bT("transparent-search-field")
         .d(
            new zu[]{
               !var5 ? null : new Ae(gP.vr).bT("transparent-search-field-icon"),
               this.aeP = new EC.a().cj(var1).v(var2).w(var3).x(var4).DX().bT((db.eX() ? "lite-" : "") + "transparent-search-field-input")
            }
         );
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.Yv.update();
      gM var2 = this.nv();
      Ji var3 = var2.oe();
      aCN var4 = this.d(var2);
      if (var3 != null && var3.IA()) {
         gI.b(this.x, this.y, this.width - this.afe, this.height, var3.IB(), var4);
      } else {
         gI.a(this.x, this.y, this.width - this.afe, this.height, var4);
      }

      this.a(var2.op(), var3);
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      boolean var4;
      if (var3) {
         var4 = false;
      } else {
         var4 = this.H(var1, var2);
      }

      this.Yv.g(var4 ? 1.0F : 0.0F);
      return var4;
   }

   private aCN d(gM<?> var1) {
      aCN var2;
      if (var1.oh() != null) {
         var2 = var1.getColor().c(var1.oh(), this.Yv.bHo());
         var2.dL(var2.getAlpha());
      } else {
         var2 = var1.getColor();
      }

      return var2;
   }

   public void Ek() {
      this.c(Kc.MOUSE_HOVER);
   }

   public EC Eg() {
      return this.aeP;
   }

   public EN<?> B(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeP.q(var1);
      return this;
   }
}
