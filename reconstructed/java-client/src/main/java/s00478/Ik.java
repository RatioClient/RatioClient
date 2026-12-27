package net.badlion.a;
import mc.*;


import java.util.List;

public class Ik extends zu<Ik> {
   static int a(Ik var0) {
      return var0.page;
   }

   static int a(Ik var0, int var1) {
      var0.page = var1;
      return var1;
   }

   static net.badlion.clientcommon.util.cx<Integer> b(Ik var0) {
      return var0.aiu;
   }

   private final List<List<zu<?>>> elements;
   private final net.badlion.clientcommon.util.cx<Integer> aiu;
   private final Ik.b akB;
   private final Ik.b akC;
   private final zu<?> akx;
   private int page;

   public Ik(List<List<zu<?>>> var1, net.badlion.clientcommon.util.cx<Integer> var2) {
      this(var1, var2, "");
   }

   public Ik(List<List<zu<?>>> var1, net.badlion.clientcommon.util.cx<Integer> var2, String var3) {
      this.aiu = var2;
      this.elements = var1;
      this.page = 0;
      this.y(this.akB = new Ik.b(gP.vg, -1, null).bT("sba-profile-viewer-page-navigator-arrow"));
      this.y(this.akx = new zt().bT("sba-profile-viewer-page-navigator-container" + var3));
      this.y(this.akC = new Ik.b(gP.vh, 1, null).bT("sba-profile-viewer-page-navigator-arrow"));
      this.a(new Kc[]{Kc.RENDER});
   }

   @Override
   public void init() {
      this.refresh();
      super.init();
   }

   @Override
   public void Bl() {
      this.refresh();
      super.Bl();
   }

   private void refresh() {
      int var1 = this.elements.size();
      if (this.page < 0) {
         this.page = 0;
      }

      if (this.page >= var1) {
         this.page = var1 - 1;
      }

      this.akB.akz = this.page > 0;
      this.akC.akz = this.page < var1 - 1;

      for (zu var3 : this.akx.getChildren()) {
         var3.rE();
      }

      this.akx.Bi();

      for (zu var6 : this.elements.get(this.page)) {
         this.akx.y(var6);
      }

      for (zu var7 : this.akx.getChildren()) {
         var7.k(this.Hv);
      }
   }

   public static enum a {
      ABOVE,
      BELOW;
   }

   private class b extends zu<Ik.b> {
      private final String resource;
      private final int aky;
      private boolean akz;

      private b(String var2, int var3) {
         this.resource = var2;
         this.aky = var3;
         this.akz = false;
         this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK});
      }

      private b(gN var2, int var3) {
         this(var2.nz(), var3);
      }

      private b(gN var2, int var3, Il var4) {
         this(var2, var3);
      }

      @Override
      public void a(IR var1) {
         if (this.akz && db.jl.lZ(this.resource)) {
            gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.height);
         }
      }

      @Override
      public boolean m(int var1, int var2, int var3) {
         if (this.akz && this.H(var1, var2)) {
            Ik var4 = Ik.this;
            var4.page = var4.page + this.aky;
            Ik.this.Bl();
            Ik.this.aiu.update(Ik.this.page);
            return true;
         } else {
            return super.m(var1, var2, var3);
         }
      }
   }
}
