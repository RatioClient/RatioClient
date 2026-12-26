package net.badlion.a;
import mc.*;


import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;

public class Ck extends Cq {
   static int a(Ck var0, int var1) {
      var0.aav = var1;
      return var1;
   }

   static void a(Ck var0) {
      var0.CN();
   }

   static dP b(Ck var0) {
      return var0.Cy;
   }

   static List c(Ck var0) {
      return var0.aau;
   }

   static net.badlion.clientcommon.util.cx<Integer> d(Ck var0) {
      return var0.aaw;
   }

   private final boolean aar;
   private final GE aas;
   private final dP Cy;
   private final Function<String, String> aat;
   private final List<Ci> aau = new ArrayList<>();
   private int aav = 1;
   private net.badlion.clientcommon.util.cx<Integer> aaw = null;

   public Ck(boolean var1, dP var2, int var3, Function<String, String> var4) {
      this.aar = var1;
      this.Cy = var2;
      this.aat = var4;
      this.aas = new GE(false, 3).br(var3 > 0 ? var3 : (int)Math.ceil(this.Cy.iT() / 6.0)).H(new Cl(this));

      for (int var5 = 0; var5 < 6; var5++) {
         Ci var6 = this.aO(var5);
         this.aau.add(var5, var6);
         this.aR(var5).a(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE).y(var6);
         this.a(var5, new Cm(this, var5));
      }

      this.n(new Cn(this));
      this.o(new Co(this));
   }

   private void CN() {
      for (Ci var2 : this.aau) {
         var2.rE();
      }

      this.aau.clear();

      for (int var4 = 0; var4 < 6; var4++) {
         Ci var5 = this.aO(var4);
         this.aau.add(var4, var5);
         this.aR(var4).getChildren().clear();
         this.aR(var4).y(var5);
         var5.k(this.Hv);
         this.a(var4, new Cp(this, var4));
      }

      this.Bl();
   }

   public int aN(int var1) {
      return var1 + (this.aav - 1) * 6;
   }

   private Ci aO(int var1) {
      String var2 = this.Cy.U(this.aN(var1));
      return new Ci(this.aar, this.Cy.T(var2), (String)this.aat.apply(var2));
   }

   public Ck m(net.badlion.clientcommon.util.cx<Integer> var1) {
      this.aaw = var1;
      return this;
   }

   public GE CO() {
      return this.aas;
   }

   public List<Ci> CP() {
      return this.aau;
   }
}
